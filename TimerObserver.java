package quiz.application;

// Observer Pattern: Observer
public interface TimerObserver {

    void onTick(int secondsLeft);

    void onTimeUp();
}
