package ex2;

public class WeaponEvent
        implements GameEvent {

    @Override
    public void action() {
        System.out.println("Found Weapon");
    }
}
