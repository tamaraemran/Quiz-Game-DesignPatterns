package quiz.application;

import javax.swing.JLabel;
import java.awt.Color;
import java.awt.Font;

// Observer Pattern: Concrete Observer
public class TimerLabel extends JLabel implements TimerObserver {

    public TimerLabel() {
        setForeground(Color.RED);
        setFont(new Font("Tahoma", Font.BOLD, 25));
    }

    @Override
    public void onTick(int secondsLeft) {
        if (secondsLeft > 0) {
            setText("Time left " + secondsLeft + " seconds");
        } else {
            setText("Times Up!");
        }
    }

    @Override
    public void onTimeUp() {
    }
}
