package graph;

import java.util.Map;
import java.util.Set;

/** Mutable weighted directed graph with distinct immutable vertex labels. */
public interface Graph<L> {
    /** Create an empty graph with String vertex labels. */
    static Graph<String> empty() {
        return new ConcreteEdgesGraph();
    }

    /** Add a vertex; return true if it was absent. */
    boolean add(L vertex);

    /**
     * Add or update a weighted edge, creating missing endpoints for a
     * positive weight. Zero removes only the edge. Return its old weight,
     * or zero if absent. Weight must be nonnegative.
     */
    int set(L source, L target, int weight);

    /** Remove the vertex and all its incident edges; return whether present. */
    boolean remove(L vertex);

    /** Return the labels of all vertices. */
    Set<L> vertices();

    /** Return incoming neighbors and their positive weights. */
    Map<L, Integer> sources(L target);

    /** Return outgoing neighbors and their positive weights. */
    Map<L, Integer> targets(L source);
}
