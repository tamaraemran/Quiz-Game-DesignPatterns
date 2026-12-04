/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quiz.application;

/**
 *
 * @author tamar
 */


public class NextQuestionCommand implements QuizCommand {

    private final Quiz quiz;
    private final QuizFacade facade;

    public NextQuestionCommand(Quiz quiz, QuizFacade facade) {
        this.quiz = quiz;
        this.facade = facade;
    }

    @Override
    public void execute() {

        if (quiz.isFinished() || facade.isLastQuestion()) {
            return;
        }

        facade.saveAnswer(quiz.getSelectedAnswer());

        facade.nextQuestion();

        quiz.enableOptions();

        quiz.updateNavigationButtons();

        quiz.start(facade.getCurrentIndex());

        quiz.resetTimer();
    }
}