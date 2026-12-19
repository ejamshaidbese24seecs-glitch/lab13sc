package graph;

import java.util.*;

/** A weighted directed graph represented by vertices with outgoing adjacency maps. */
public class ConcreteVerticesGraph implements Graph<String> {
    private final List<Vertex> vertices = new ArrayList<>();

    // AF: each vertex contributes its label; its outgoing map contributes
    // one directed edge to each target label with the associated weight.
    // RI: list and elements are non-null; labels are unique; each outgoing
    // target is a label in the list, and all weights are positive.
    // Rep exposure: Vertex objects remain private to the graph.
    // Returned sets and maps are detached copies; labels are immutable.

    /** Construct an empty graph. */
    public ConcreteVerticesGraph() {
        checkRep();
    }

    /** Return the vertex with this label, or null if absent. */
    private Vertex find(String label) {
        for (Vertex v : vertices)
            if (v.getLabel().equals(label)) return v;
        return null;
    }

    /** Check unique labels, valid targets, and positive weights. */
    private void checkRep() {
        if (vertices == null) throw new IllegalStateException("Null list");
        Set<String> labels = new HashSet<>();
        for (Vertex v : vertices)
            if (v == null || !labels.add(v.getLabel()))
                throw new IllegalStateException("Duplicate or null vertex");
        for (Vertex v : vertices)
            for (Map.Entry<String, Integer> e : v.targets().entrySet())
                if (!labels.contains(e.getKey()) || e.getValue() <= 0)
                    throw new IllegalStateException("Invalid adjacency");
    }

    @Override public boolean add(String vertex) {
        Objects.requireNonNull(vertex);
        if (find(vertex) != null) return false;
        vertices.add(new Vertex(vertex));
        checkRep();
        return true;
    }

    @Override public int set(String source, String target, int weight) {
        Objects.requireNonNull(source);
        Objects.requireNonNull(target);
        if (weight < 0) throw new IllegalArgumentException("Negative weight");
        if (weight > 0) {
            add(source);
            add(target);
        }
        Vertex from = find(source);
        int previous = from == null ? 0 : from.setTarget(target, weight);
        checkRep();
        return previous;
    }

    @Override public boolean remove(String vertex) {
        Vertex found = find(vertex);
        if (found == null) return false;
        vertices.remove(found);
        for (Vertex v : vertices) v.setTarget(vertex, 0);
        checkRep();
        return true;
    }

    @Override public Set<String> vertices() {
        Set<String> result = new HashSet<>();
        for (Vertex v : vertices) result.add(v.getLabel());
        return Collections.unmodifiableSet(result);
    }

    @Override public Map<String, Integer> sources(String target) {
        Map<String, Integer> result = new HashMap<>();
        for (Vertex v : vertices) {
            Integer weight = v.targets().get(target);
            if (weight != null) result.put(v.getLabel(), weight);
        }
        return result;
    }

    @Override public Map<String, Integer> targets(String source) {
        Vertex found = find(source);
        return found == null ? new HashMap<>() : found.targets();
    }

    /** Return sorted labels and sorted "source -> target (weight)" strings. */
    @Override public String toString() {
        List<String> descriptions = new ArrayList<>();
        for (Vertex v : vertices)
            for (Map.Entry<String, Integer> e : v.targets().entrySet())
                descriptions.add(v.getLabel() + " -> " + e.getKey()
                        + " (" + e.getValue() + ")");
        Collections.sort(descriptions);
        return "Vertices: " + new TreeSet<>(vertices()) + "; Edges: " + descriptions;
    }

    /** Mutable vertex with an immutable label and outgoing weighted neighbors. */
    static final class Vertex {
        private final String label;
        private final Map<String, Integer> outgoing = new HashMap<>();

        // AF: label identifies this vertex; outgoing maps each target to weight.
        // RI: label and outgoing are non-null; target labels are non-null;
        // every stored weight is positive.
        // Rep exposure: private fields, immutable labels, and defensive map copies.

        /** Create a vertex with no outgoing edges. */
        public Vertex(String label) {
            this.label = Objects.requireNonNull(label);
            checkRep();
        }

        /** Check the label and all stored adjacency entries. */
        private void checkRep() {
            if (label == null || outgoing == null)
                throw new IllegalStateException("Invalid vertex");
            for (Map.Entry<String, Integer> e : outgoing.entrySet())
                if (e.getKey() == null || e.getValue() == null || e.getValue() <= 0)
                    throw new IllegalStateException("Invalid adjacency");
        }

        /** Return the vertex label. */
        public String getLabel() { return label; }

        /** Set a target weight; zero removes it. Return previous weight or zero. */
        public int setTarget(String target, int weight) {
            Objects.requireNonNull(target);
            if (weight < 0) throw new IllegalArgumentException("Negative weight");
            Integer old = weight == 0 ? outgoing.remove(target)
                    : outgoing.put(target, weight);
            checkRep();
            return old == null ? 0 : old;
        }

        /** Return a detached copy of the outgoing adjacency map. */
        public Map<String, Integer> targets() {
            return new HashMap<>(outgoing);
        }

        /** Return the label and sorted outgoing neighbors with their weights. */
        @Override public String toString() {
            return label + " -> " + new TreeMap<>(outgoing);
        }
    }
}
