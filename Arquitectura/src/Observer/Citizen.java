package Observer;

import Subject.WeatherStation;

public class Citizen extends AbstractObserver {

    public Citizen(String name) {
        super(name);
    }

    @Override
    public void update(String category) {
        System.out.println(name + " recibió una notificación: Nueva alerta en " + category);
    }

    @Override
    public void pullUpdate(WeatherStation station, String category) {
        if (!station.hasCategory(category)) {
            System.out.println("ERROR: La categoría '" + category + "' no existe.");
            return;
        }

        System.out.println(name + " consultó la última alerta en " + category + ": "
                + station.getState(category));
    }
}
