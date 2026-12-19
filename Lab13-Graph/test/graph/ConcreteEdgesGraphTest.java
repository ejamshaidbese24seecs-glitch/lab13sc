package graph;

import static org.junit.Assert.*;
import java.util.Map;
import org.junit.Test;
import graph.ConcreteEdgesGraph.Edge;

/** Tests of the edge-list representation and immutable Edge type. */
public class ConcreteEdgesGraphTest extends GraphInstanceTest {
    @Override public Graph<String> emptyInstance() {
        return new ConcreteEdgesGraph();
    }

    // Edge constructor: positive/zero weights, null endpoints, negative weight.
    // Observers: distinct labels, self-edge, and exact readable format.
    @Test public void testEdgeObservers() {
        Edge e = new Edge("A", "B", 4);
        assertEquals("A", e.getSource());
        assertEquals("B", e.getTarget());
        assertEquals(4, e.getWeight());
        assertEquals("A -> B (4)", e.toString());
        assertEquals(0, new Edge("A", "A", 0).getWeight());
    }

    @Test public void testInvalidEdges() {
        assertThrows(IllegalArgumentException.class, () -> new Edge(null, "B", 1));
        assertThrows(IllegalArgumentException.class, () -> new Edge("A", null, 1));
        assertThrows(IllegalArgumentException.class, () -> new Edge("A", "B", -1));
    }

    @Test public void testToString() {
        Graph<String> g = emptyInstance();
        assertEquals("Vertices: []; Edges: []", g.toString());
        g.set("B", "A", 2);
        g.add("C");
        assertEquals("Vertices: [A, B, C]; Edges: [B -> A (2)]", g.toString());
    }

    @Test public void testNoRepExposure() {
        Graph<String> g = emptyInstance();
        g.set("A", "B", 3);
        assertThrows(UnsupportedOperationException.class, () -> g.vertices().clear());
        g.targets("A").clear();
        g.sources("B").clear();
        assertEquals(Map.of("B", 3), g.targets("A"));
        assertEquals(Map.of("A", 3), g.sources("B"));
    }
}
