package ex2;

import java.util.ArrayList;
import java.util.List;

public class GameManager {

    private final List<GameEvent> gameEventsList = new ArrayList<>();

    void addEvent(GameEvent gameEvent) {
        gameEventsList.add(gameEvent);
    }

    void removeEvent(GameEvent gameEvent) {
        gameEventsList.remove(gameEvent);
    }

    void notifyEvents() {
        gameEventsList.forEach(GameEvent::action);
    }
}
