package graph;

import java.util.List;

/** Show the edge cases of both graph representations. */
public class GraphEdgeCasesDemo {
    /** Run self-loop, vertex removal, and invalid input examples. */
    public static void main(String[] args) {
        System.out.println("Graph.empty(): " + Graph.empty());
        System.out.println();
        for (Graph<String> g : List.of(
                new ConcreteEdgesGraph(), new ConcreteVerticesGraph())) {
            System.out.println(g.getClass().getSimpleName());
            g.set("A", "B", 2);
            g.set("B", "C", 3);
            g.set("A", "C", 4);
            g.set("B", "B", 5);
            System.out.println("Start: " + g);
            System.out.println("self-loop sources(B): " + g.sources("B"));
            System.out.println("remove B: " + g.remove("B"));
            System.out.println("After remove: " + g);
            System.out.println("remove X (absent): " + g.remove("X"));
            System.out.println("set X -> Y weight 0: " + g.set("X", "Y", 0));
            System.out.println("targets(X): " + g.targets("X"));
            try {
                g.set("A", "C", -1);
            } catch (IllegalArgumentException e) {
                System.out.println("negative weight: " + e.getMessage());
            }
            try {
                g.vertices().add("Z");
            } catch (UnsupportedOperationException e) {
                System.out.println("vertices() is read-only");
            }
            System.out.println("Final graph: " + g);
            System.out.println();
        }
    }
}
