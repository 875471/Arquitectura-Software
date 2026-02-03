package Observer;

import Subject.WeatherStation;

public abstract class AbstractObserver {
    protected final String name;

    public AbstractObserver(String name) {
        this.name = name;
    }

    public abstract void update(String category);

    public abstract void pullUpdate(WeatherStation station, String category);
}
