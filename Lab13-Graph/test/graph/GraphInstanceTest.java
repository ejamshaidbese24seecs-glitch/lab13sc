package graph;

import static org.junit.Assert.*;
import java.util.Map;
import java.util.Set;
import org.junit.Test;

/**
 * Shared tests for every String graph implementation.
 * Partition add/remove by absent vs present; set by absent/existing
 * edge, zero/positive weight, missing/existing endpoints, and self-edge.
 * Partition observers by empty/single/multiple neighbors and direction.
 */
public abstract class GraphInstanceTest {
    /** Supply a fresh graph from the concrete implementation. */
    public abstract Graph<String> emptyInstance();

    @Test public void testInitialVerticesEmpty() {
        assertTrue(emptyInstance().vertices().isEmpty());
    }

    @Test public void testAddAndDuplicate() {
        Graph<String> g = emptyInstance();
        assertTrue(g.add("A"));
        assertFalse(g.add(new String("A")));
        assertTrue(g.add("B"));
        assertEquals(Set.of("A", "B"), g.vertices());
    }

    @Test public void testRemovePresentAndAbsent() {
        Graph<String> g = emptyInstance();
        g.add("A");
        g.add("B");
        assertFalse(g.remove("X"));
        assertTrue(g.remove("A"));
        assertFalse(g.remove("A"));
        assertEquals(Set.of("B"), g.vertices());
    }

    @Test public void testSetCreatesEndpoints() {
        Graph<String> g = emptyInstance();
        assertEquals(0, g.set("A", "B", 3));
        assertEquals(Set.of("A", "B"), g.vertices());
        assertEquals(Map.of("B", 3), g.targets("A"));
        assertEquals(Map.of("A", 3), g.sources("B"));
    }

    @Test public void testSetExistingEndpointsAndUpdate() {
        Graph<String> g = emptyInstance();
        g.add("A");
        g.add("B");
        assertEquals(0, g.set("A", "B", 1));
        assertEquals(1, g.set("A", "B", 7));
        assertEquals(Map.of("B", 7), g.targets("A"));
        assertEquals(Map.of("A", 7), g.sources("B"));
    }

    @Test public void testDeleteEdgeKeepsVertices() {
        Graph<String> g = emptyInstance();
        g.set("A", "B", 5);
        assertEquals(5, g.set("A", "B", 0));
        assertTrue(g.targets("A").isEmpty());
        assertTrue(g.sources("B").isEmpty());
        assertEquals(Set.of("A", "B"), g.vertices());
    }

    @Test public void testZeroAbsentEdgeDoesNotCreateVertices() {
        Graph<String> g = emptyInstance();
        assertEquals(0, g.set("A", "B", 0));
        assertTrue(g.vertices().isEmpty());
    }

    @Test public void testSourcesAndTargetsDirection() {
        Graph<String> g = emptyInstance();
        g.set("A", "B", 2);
        g.set("C", "B", 4);
        g.set("A", "D", 6);
        g.set("B", "A", 8);
        assertEquals(Map.of("A", 2, "C", 4), g.sources("B"));
        assertEquals(Map.of("B", 2, "D", 6), g.targets("A"));
        assertEquals(Map.of("B", 8), g.sources("A"));
        assertEquals(Map.of("A", 8), g.targets("B"));
    }

    @Test public void testUnknownAndIsolatedNeighbors() {
        Graph<String> g = emptyInstance();
        g.add("A");
        assertTrue(g.sources("A").isEmpty());
        assertTrue(g.targets("A").isEmpty());
        assertTrue(g.sources("X").isEmpty());
        assertTrue(g.targets("X").isEmpty());
    }

    @Test public void testRemoveIncidentEdges() {
        Graph<String> g = emptyInstance();
        g.set("A", "B", 2);
        g.set("B", "C", 3);
        g.set("A", "C", 4);
        g.set("B", "B", 5);
        assertTrue(g.remove("B"));
        assertEquals(Set.of("A", "C"), g.vertices());
        assertEquals(Map.of("C", 4), g.targets("A"));
        assertEquals(Map.of("A", 4), g.sources("C"));
        assertTrue(g.sources("B").isEmpty());
        assertTrue(g.targets("B").isEmpty());
    }

    @Test public void testSelfLoop() {
        Graph<String> g = emptyInstance();
        assertEquals(0, g.set("A", "A", 3));
        assertEquals(Map.of("A", 3), g.sources("A"));
        assertEquals(Map.of("A", 3), g.targets("A"));
        assertEquals(3, g.set("A", "A", 0));
        assertEquals(Set.of("A"), g.vertices());
    }
}
