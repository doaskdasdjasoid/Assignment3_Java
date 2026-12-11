import javax.swing.*;
import java.awt.*;

public class SpeedView extends JFrame implements ModelObserver {

    private final CarModel model;
    private final JTextArea speedText = new JTextArea();

    public SpeedView(CarModel model) {
        this.model = model;

        setTitle("Car speeds");
        setSize(250, 300);
        setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);

        speedText.setEditable(false);
        speedText.setFont(new Font("Arial", Font.PLAIN, 16));

        add(new JScrollPane(speedText));

        update();
        setVisible(true);
    }

    @Override
    public void update() {
        StringBuilder text = new StringBuilder();

        for (Car car : model.getCars()) {
            text.append(car.getModelName())
                    .append(": ")
                    .append(String.format("%.2f", car.getCurrentSpeed()))
                    .append("\n");
        }

        speedText.setText(text.toString());
    }
}