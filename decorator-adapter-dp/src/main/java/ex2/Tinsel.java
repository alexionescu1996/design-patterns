package ex2;

public class Tinsel
        implements TreeDecorator {

    private final TreeDecorator treeDecorator;

    public Tinsel(TreeDecorator treeDecorator) {
        this.treeDecorator = treeDecorator;
    }

    @Override
    public void decorate() {
        if (treeDecorator != null)
            treeDecorator.decorate();

        System.out.println("Tinsel");
    }
}
