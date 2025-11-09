// WeatherPanel.java
import javax.swing.*;
import java.awt.*;

public class WeatherPanel extends JPanel implements UiObserver {
    private final JLabel label = new JLabel("Temp: -- °C");
    private double lastTemp = 0.0;

    public WeatherPanel() {
        setLayout(new BorderLayout());
        label.setHorizontalAlignment(SwingConstants.CENTER);
        label.setFont(label.getFont().deriveFont(Font.BOLD, 18f));
        add(label, BorderLayout.CENTER);
        setBorder(BorderFactory.createTitledBorder("Weather"));
    }

    @Override
    public void update(UiUpdate update) {
        Object t = update.payload.get("tempC");
        if (t instanceof Number n) {
            lastTemp = n.doubleValue();
            label.setText(String.format("Temp: %.1f °C", lastTemp));
        }
    }

    @Override
    public void onNotified(UiSubjectRef ref, Channel ch) {
        if (ref instanceof WeatherSubject ws) {
            lastTemp = ws.getTemperature();
            label.setText(String.format("Temp: %.1f °C", lastTemp));
        }
    }
}