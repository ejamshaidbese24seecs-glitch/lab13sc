package graph;

import java.util.*;

/** A weighted directed graph represented by a set of labels and a list of edges. */
public class ConcreteEdgesGraph implements Graph<String> {
    private final Set<String> vertices = new HashSet<>();
    private final List<Edge> edges = new ArrayList<>();

    // AF: vertices are the graph's labels; each Edge(s,t,w) is s -> t with weight w.
    // RI: vertices and edges are non-null; labels are non-null; every edge
    // has positive weight and endpoints in vertices; no ordered pair repeats.
    // Rep exposure: fields are private, Edge is immutable, and returned
    // collections are detached from the representation.

    /** Construct an empty graph. */
    public ConcreteEdgesGraph() {
        checkRep();
    }

    /** Check every endpoint, weight, and ordered pair. */
    private void checkRep() {
        if (vertices == null || edges == null || vertices.contains(null))
            throw new IllegalStateException("Invalid collections");
        Set<List<String>> pairs = new HashSet<>();
        for (Edge e : edges) {
            if (e == null || e.getWeight() <= 0
                    || !vertices.contains(e.getSource())
                    || !vertices.contains(e.getTarget())
                    || !pairs.add(List.of(e.getSource(), e.getTarget())))
                throw new IllegalStateException("Invalid edge");
        }
    }

    @Override public boolean add(String vertex) {
        boolean changed = vertices.add(Objects.requireNonNull(vertex));
        checkRep();
        return changed;
    }

    @Override public int set(String source, String target, int weight) {
        Objects.requireNonNull(source);
        Objects.requireNonNull(target);
        if (weight < 0) throw new IllegalArgumentException("Negative weight");
        int previous = 0;
        Iterator<Edge> iterator = edges.iterator();
        while (iterator.hasNext()) {
            Edge e = iterator.next();
            if (e.getSource().equals(source) && e.getTarget().equals(target)) {
                previous = e.getWeight();
                iterator.remove();
                break;
            }
        }
        if (weight > 0) {
            vertices.add(source);
            vertices.add(target);
            edges.add(new Edge(source, target, weight));
        }
        checkRep();
        return previous;
    }

    @Override public boolean remove(String vertex) {
        boolean changed = vertices.remove(vertex);
        if (changed) edges.removeIf(e -> e.getSource().equals(vertex)
                || e.getTarget().equals(vertex));
        checkRep();
        return changed;
    }

    @Override public Set<String> vertices() {
        return Collections.unmodifiableSet(new HashSet<>(vertices));
    }

    @Override public Map<String, Integer> sources(String target) {
        Map<String, Integer> result = new HashMap<>();
        for (Edge e : edges)
            if (e.getTarget().equals(target))
                result.put(e.getSource(), e.getWeight());
        return result;
    }

    @Override public Map<String, Integer> targets(String source) {
        Map<String, Integer> result = new HashMap<>();
        for (Edge e : edges)
            if (e.getSource().equals(source))
                result.put(e.getTarget(), e.getWeight());
        return result;
    }

    /** Return sorted labels and sorted "source -> target (weight)" strings. */
    @Override public String toString() {
        List<String> descriptions = new ArrayList<>();
        for (Edge e : edges) descriptions.add(e.toString());
        Collections.sort(descriptions);
        return "Vertices: " + new TreeSet<>(vertices) + "; Edges: " + descriptions;
    }

    /** An immutable directed edge with a nonnegative weight. */
    static final class Edge {
        private final String source;
        private final String target;
        private final int weight;

        // AF: a directed connection source -> target with associated weight.
        // RI: source and target are non-null; weight >= 0.
        // Rep exposure: all fields are private and final; String is immutable.

        /** Construct an edge; reject null endpoints or negative weight. */
        public Edge(String source, String target, int weight) {
            if (source == null || target == null || weight < 0)
                throw new IllegalArgumentException("Invalid edge");
            this.source = source;
            this.target = target;
            this.weight = weight;
            checkRep();
        }

        /** Check endpoint labels and nonnegative weight. */
        private void checkRep() {
            if (source == null || target == null || weight < 0)
                throw new IllegalStateException("Invalid edge");
        }

        /** Return the start label. */
        public String getSource() { return source; }

        /** Return the end label. */
        public String getTarget() { return target; }

        /** Return the edge weight. */
        public int getWeight() { return weight; }

        /** Return "source -> target (weight)". */
        @Override public String toString() {
            return source + " -> " + target + " (" + weight + ")";
        }
    }
}
