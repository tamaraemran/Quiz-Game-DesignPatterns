/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quiz.application;

/**
 *
 * @author tamar
 */


public class LifelineCommand implements QuizCommand {

    private final Quiz quiz;
    private final QuizFacade facade;

    public LifelineCommand(Quiz quiz, QuizFacade facade) {
        this.quiz = quiz;
        this.facade = facade;
    }

    @Override
    public void execute() {

        if (quiz.isFinished() || !quiz.isLifelineAvailable()) {
            return;
        }

        String correctAnswer =
                facade.getCurrentQuestion().getCorrectAnswer();

        quiz.applyLifeline(correctAnswer);
    }
}
