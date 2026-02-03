package Subject;

import Observer.AbstractObserver;
import java.util.*;

public abstract class AbstractSubject {
    protected final Map<String, List<AbstractObserver>> categoryObservers = new HashMap<>();

    public void addCategory(String category) {
        categoryObservers.putIfAbsent(category, new ArrayList<>());
    }

    public void attach(AbstractObserver observer, String category) {
        categoryObservers.putIfAbsent(category, new ArrayList<>());
        categoryObservers.get(category).add(observer);
    }

    public void detach(AbstractObserver observer, String category) {
        categoryObservers.getOrDefault(category, new ArrayList<>()).remove(observer);
    }

    public void notifyObservers(String category) {
        if (categoryObservers.containsKey(category)) {
            for (AbstractObserver observer : categoryObservers.get(category)) {
                observer.update(category);
            }
        }
    }

    public boolean hasCategory(String category) {
        return categoryObservers.containsKey(category);
    }

    protected abstract void setState(String category, String data);

    public final void updateAndNotify(String category, String data) {
        setState(category, data);
        notifyObservers(category);
    }
}
