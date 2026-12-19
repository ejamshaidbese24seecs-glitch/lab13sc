package graph;

/** Demonstrate the same operations against both graph representations. */
public class GraphDemo {
    /** Run a small directed weighted graph example. */
    public static void main(String[] args) {
        for (Graph<String> g : java.util.List.of(
                new ConcreteEdgesGraph(), new ConcreteVerticesGraph())) {
            System.out.println(g.getClass().getSimpleName());
            System.out.println("add A: " + g.add("A"));
            System.out.println("duplicate A: " + g.add("A"));
            System.out.println("set A -> B: old weight " + g.set("A", "B", 3));
            System.out.println("update A -> B: old weight " + g.set("A", "B", 7));
            g.set("C", "B", 5);
            System.out.println(g);
            System.out.println("sources(B): " + g.sources("B"));
            System.out.println("targets(A): " + g.targets("A"));
            System.out.println("delete A -> B: old weight " + g.set("A", "B", 0));
            System.out.println("remove C: " + g.remove("C"));
            System.out.println("Final graph: " + g);
            System.out.println();
        }
    }
}
