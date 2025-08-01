package ex2;

public class Main {
    public static void main(String[] args) {

        GameManager gameManager = new GameManager();
        MaxHealth maxHealth = new MaxHealth();
        gameManager.addEvent(maxHealth);

        gameManager.addEvent(new WeaponEvent());
        gameManager.removeEvent(maxHealth);

        gameManager.notifyEvents();
    }
}
