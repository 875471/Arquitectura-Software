package Subject;


import java.util.HashMap;
import java.util.Map;


public class WeatherStation extends AbstractSubject {
    private final Map<String, String> latestAlerts = new HashMap<>();

    @Override
    protected void setState(String category, String alertText) {
        latestAlerts.put(category, alertText);
        System.out.println("Nueva alerta en " + category + ": " + alertText);
    }

    public void publishAlert(String category, String alertText) {
        if (!hasCategory(category)) {
            System.out.println("ERROR: La categoría '" + category + "' no existe.");
            return;
        }
        updateAndNotify(category, alertText);
    }

    public String getState(String category) {
        return latestAlerts.getOrDefault(category, "No hay alertas todavía");
    }
}
