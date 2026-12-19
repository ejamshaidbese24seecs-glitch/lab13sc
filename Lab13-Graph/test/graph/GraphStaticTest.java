package graph;

import static org.junit.Assert.*;
import org.junit.Test;

/** Tests for the static factory: empty state and independence. */
public class GraphStaticTest {
    @Test public void testEmptyGraph() {
        Graph<String> graph = Graph.empty();
        assertTrue(graph.vertices().isEmpty());
    }

    @Test public void testIndependentGraphs() {
        Graph<String> first = Graph.empty();
        Graph<String> second = Graph.empty();
        first.add("A");
        assertTrue(second.vertices().isEmpty());
    }
}
