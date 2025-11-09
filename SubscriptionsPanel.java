import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SubscriptionsPanel extends JPanel {
    private final JCheckBox weatherCb = new JCheckBox("Weather", true);
    private final JToggleButton weatherMode = new JToggleButton("Push");

    public SubscriptionsPanel(WeatherSubject weatherSubject, WeatherPanel weatherPanel) {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBorder(BorderFactory.createTitledBorder("Subscriptions Manager"));

        // Weather row
        JPanel row = new JPanel(new FlowLayout(FlowLayout.LEFT));
        weatherMode.setPreferredSize(new Dimension(70, 24));
        weatherMode.addItemListener(e -> {
            boolean push = weatherMode.isSelected();
            weatherMode.setText(push ? "Push" : "Pull");
            weatherSubject.setPushMode(push);
        });
        weatherMode.setSelected(true); // default Push

        weatherCb.addItemListener(e -> {
            if (weatherCb.isSelected()) weatherSubject.register(weatherPanel, Channel.WEATHER);
            else weatherSubject.unregister(weatherPanel, Channel.WEATHER);
        });

        row.add(weatherCb);
        row.add(weatherMode);
        add(row);

        // Add glue so panel shrinks nicely
        add(Box.createVerticalGlue());
    }
}