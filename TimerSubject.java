package quiz.application;

// Observer Pattern: Subject
public interface TimerSubject {

    void attach(TimerObserver observer);

    void detach(TimerObserver observer);

    void notifyObservers();
}
