package graph;

import static org.junit.Assert.*;
import java.util.Map;
import org.junit.Test;
import graph.ConcreteVerticesGraph.Vertex;

/** Tests of the vertex-list representation and mutable Vertex type. */
public class ConcreteVerticesGraphTest extends GraphInstanceTest {
    @Override public Graph<String> emptyInstance() {
        return new ConcreteVerticesGraph();
    }

    // Vertex partitions: fresh/used, absent/existing target,
    // positive/zero/negative weight, multiple neighbors and defensive copies.
    @Test public void testVertexObservers() {
        Vertex v = new Vertex("A");
        assertEquals("A", v.getLabel());
        assertTrue(v.targets().isEmpty());
        assertEquals(0, v.setTarget("B", 2));
        assertEquals(2, v.setTarget("B", 5));
        assertEquals(0, v.setTarget("C", 4));
        assertEquals(Map.of("B", 5, "C", 4), v.targets());
        assertEquals("A -> {B=5, C=4}", v.toString());
        assertEquals(5, v.setTarget("B", 0));
        assertEquals(0, v.setTarget("B", 0));
        assertEquals(Map.of("C", 4), v.targets());
    }

    @Test public void testVertexProtectsRep() {
        Vertex v = new Vertex("A");
        v.setTarget("B", 3);
        v.targets().clear();
        assertEquals(Map.of("B", 3), v.targets());
        assertThrows(IllegalArgumentException.class, () -> v.setTarget("B", -1));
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
