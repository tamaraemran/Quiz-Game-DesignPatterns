package quiz.application;

// Observer Pattern: Concrete Observer
public class TimeoutHandler implements TimerObserver {

    private final QuizFacade facade;
    private final QuizCommand nextCommand;
    private final QuizCommand submitCommand;

    public TimeoutHandler(QuizFacade facade,
                          QuizCommand nextCommand,
                          QuizCommand submitCommand) {
        this.facade = facade;
        this.nextCommand = nextCommand;
        this.submitCommand = submitCommand;
    }

    @Override
    public void onTick(int secondsLeft) {
    }

    @Override
    public void onTimeUp() {
        if (facade.isLastQuestion()) {
            submitCommand.execute();
        } else {
            nextCommand.execute();
        }
    }
}
