package ex2;

public class Main {

    public static void main(String[] args) {
        BubbleLights bubbleLights = new BubbleLights(new Tinsel(null));

        bubbleLights.decorate();

        System.out.println();
        Tinsel tinsel = new Tinsel(new BubbleLights(new Tinsel(null)));
        tinsel.decorate();
    }
}
