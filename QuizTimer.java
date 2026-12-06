package quiz.application;

import javax.swing.Timer;
import java.util.ArrayList;
import java.util.List;

// Observer Pattern: Concrete Subject
public class QuizTimer implements TimerSubject {

    public static final int SECONDS_PER_QUESTION = 15;

    private final List<TimerObserver> observers = new ArrayList<>();

    private final int duration;
    private int secondsLeft;
    private final Timer swingTimer;

    public QuizTimer() {
        this(SECONDS_PER_QUESTION, 1000);
    }

    QuizTimer(int duration, int tickMillis) {
        this.duration = duration;
        this.secondsLeft = duration;
        this.swingTimer = new Timer(tickMillis, e -> tick());
    }

    @Override
    public void attach(TimerObserver observer) {
        if (observer != null && !observers.contains(observer)) {
            observers.add(observer);
        }
    }

    @Override
    public void detach(TimerObserver observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers() {
        for (TimerObserver observer : new ArrayList<>(observers)) {
            if (secondsLeft < 0) {
                observer.onTimeUp();
            } else {
                observer.onTick(secondsLeft);
            }
        }
    }

    public void start() {
        secondsLeft = duration;
        notifyObservers();
        swingTimer.restart();
    }

    public void stop() {
        swingTimer.stop();
    }

    public int getSecondsLeft() {
        return secondsLeft;
    }

    private void tick() {
        secondsLeft--;
        if (secondsLeft < 0) {
            swingTimer.stop();
        }
        notifyObservers();
    }
}
