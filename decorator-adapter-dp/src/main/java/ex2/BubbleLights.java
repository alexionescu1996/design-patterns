package ex2;

public class BubbleLights
        implements TreeDecorator {

    private final TreeDecorator treeDecorator;

    public BubbleLights(TreeDecorator treeDecorator) {
        this.treeDecorator = treeDecorator;
    }

    @Override
    public void decorate() {
        if (treeDecorator != null)
            treeDecorator.decorate();

        System.out.println("Bubble lights");
    }
}
