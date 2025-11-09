// WeatherSubject.java
import javax.swing.Timer;
import javax.swing.SwingUtilities; // if you need it
import java.util.Map;

public class WeatherSubject extends SubjectBase {
    private double temperature = 20.0;
    private final Timer timer;

    public WeatherSubject() {
        timer = new Timer(1000, e -> tick());
        timer.start();
    }

    private void tick() {
        temperature += (Math.random() - 0.5);
        Map<String, Object> diff = Map.of("tempC", temperature);
        notifyObservers(Channel.WEATHER, new UiUpdate(Channel.WEATHER, diff));
    }

    public void setTemperature(double t) {
        temperature = t;
        Map<String, Object> diff = Map.of("tempC", temperature);
        notifyObservers(Channel.WEATHER, new UiUpdate(Channel.WEATHER, diff));
    }

    public double getTemperature() { return temperature; }

    @Override
    public Channel getChannel() { return Channel.WEATHER; }

    @Override
public void notify(Channel ch) {
    // Generate an update when this subject is asked to notify explicitly.
    Map<String, Object> diff = Map.of("tempC", temperature);
    notifyObservers(ch, new UiUpdate(ch, diff));
}
}