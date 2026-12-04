
package quiz.application;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;

public class Quiz extends JFrame implements ActionListener {

    // Builder Pattern
    private final List<Question> questions = new ArrayList<>();

    private JLabel qno, question;
    private JRadioButton opt1, opt2, opt3, opt4;
    private JButton next, lifeline, submit;
    private ButtonGroup groupoptions;

    // Original Timer
    public static int timer = 15;
    public static int ans_given = 0;

    private boolean finished = false;

    // Singleton Pattern
    private final QuizSession session =
            QuizSession.getInstance();

    // Facade Pattern
    private final QuizFacade facade =
            new QuizFacade(session, questions);

    // Command Pattern
    private final QuizCommand nextCommand;
    private final QuizCommand submitCommand;
    private final QuizCommand lifelineCommand;

    Quiz() {

        setBounds(0, 0, 1440, 800);
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        ImageIcon i1 = new ImageIcon(
                ClassLoader.getSystemResource("Icons/quiz.jpg")
        );

        JLabel image = new JLabel(i1);
        image.setBounds(0, 0, 1400, 350);
        add(image);

        qno = new JLabel();
        qno.setBounds(100, 400, 50, 30);
        qno.setFont(new Font("Tahoma", Font.PLAIN, 24));
        add(qno);

        question = new JLabel();
        question.setBounds(150, 400, 900, 30);
        question.setFont(new Font("Tahoma", Font.PLAIN, 24));
        add(question);

        opt1 = new JRadioButton();
        opt1.setBounds(170, 440, 700, 30);
        opt1.setBackground(Color.WHITE);
        opt1.setFont(new Font("Dialog", Font.PLAIN, 20));
        add(opt1);

        opt2 = new JRadioButton();
        opt2.setBounds(170, 480, 700, 30);
        opt2.setBackground(Color.WHITE);
        opt2.setFont(new Font("Dialog", Font.PLAIN, 20));
        add(opt2);

        opt3 = new JRadioButton();
        opt3.setBounds(170, 520, 700, 30);
        opt3.setBackground(Color.WHITE);
        opt3.setFont(new Font("Dialog", Font.PLAIN, 20));
        add(opt3);

        opt4 = new JRadioButton();
        opt4.setBounds(170, 560, 700, 30);
        opt4.setBackground(Color.WHITE);
        opt4.setFont(new Font("Dialog", Font.PLAIN, 20));
        add(opt4);

        groupoptions = new ButtonGroup();
        groupoptions.add(opt1);
        groupoptions.add(opt2);
        groupoptions.add(opt3);
        groupoptions.add(opt4);

        next = new JButton("Next");
        next.setBounds(1000, 480, 200, 40);
        next.setFont(new Font("Tahoma", Font.PLAIN, 22));
        next.setBackground(new Color(30, 144, 254));
        next.setForeground(Color.WHITE);
        next.addActionListener(this);
        add(next);

        lifeline = new JButton("50-50 LifeLine");
        lifeline.setBounds(1000, 530, 200, 40);
        lifeline.setFont(new Font("Tahoma", Font.PLAIN, 22));
        lifeline.setBackground(new Color(30, 144, 254));
        lifeline.setForeground(Color.WHITE);
        lifeline.addActionListener(this);
        add(lifeline);

        submit = new JButton("Submit");
        submit.setBounds(1000, 580, 200, 40);
        submit.setFont(new Font("Tahoma", Font.PLAIN, 22));
        submit.setBackground(new Color(30, 144, 254));
        submit.setForeground(Color.WHITE);
        submit.addActionListener(this);
        submit.setEnabled(false);
        add(submit);

        // Create questions using Builder Pattern
        loadQuestions();

        // Command Pattern: Client
        nextCommand = new NextQuestionCommand(this, facade);

        submitCommand = new SubmitQuizCommand(this, facade);

        lifelineCommand = new LifelineCommand(this, facade);

        // Display the current question
        start(facade.getCurrentIndex());

        updateNavigationButtons();

        timer = 15;
        ans_given = 0;

        setVisible(true);
    }

    // Builder Pattern
    private void loadQuestions() {

        questions.add(new QuestionBuilder()
                .setText("Which is used to find and fix bugs in the Java programs.?")
                .addOption("JVM")
                .addOption("JDB")
                .addOption("JDK")
                .addOption("JRE")
                .setCorrectAnswer("JDB")
                .build());

        questions.add(new QuestionBuilder()
                .setText("What is the return type of the hashCode() method in the Object class?")
                .addOption("int")
                .addOption("Object")
                .addOption("long")
                .addOption("void")
                .setCorrectAnswer("int")
                .build());

        questions.add(new QuestionBuilder()
                .setText("Which package contains the Random class?")
                .addOption("java.util package")
                .addOption("java.lang package")
                .addOption("java.awt package")
                .addOption("java.io package")
                .setCorrectAnswer("java.util package")
                .build());

        questions.add(new QuestionBuilder()
                .setText("An interface with no fields or methods is known as?")
                .addOption("Runnable Interface")
                .addOption("Abstract Interface")
                .addOption("Marker Interface")
                .addOption("CharSequence Interface")
                .setCorrectAnswer("Marker Interface")
                .build());

        questions.add(new QuestionBuilder()
                .setText("In which memory a String is stored,\nwhen we create a string using new operator?")
                .addOption("Stack")
                .addOption("String memory")
                .addOption("Random storage space")
                .addOption("Heap memory")
                .setCorrectAnswer("Heap memory")
                .build());

        questions.add(new QuestionBuilder()
                .setText("Which of the following is a marker interface?")
                .addOption("Runnable interface")
                .addOption("Remote interface")
                .addOption("Readable interface")
                .addOption("Result interface")
                .setCorrectAnswer("Remote interface")
                .build());

        questions.add(new QuestionBuilder()
                .setText("Which keyword is used for accessing the features of a package?")
                .addOption("import")
                .addOption("package")
                .addOption("extends")
                .addOption("export")
                .setCorrectAnswer("import")
                .build());

        questions.add(new QuestionBuilder()
                .setText("In java, jar stands for?")
                .addOption("Java Archive Runner")
                .addOption("Java Archive")
                .addOption("Java Application Resource")
                .addOption("Java Application Runner")
                .setCorrectAnswer("Java Archive")
                .build());

        questions.add(new QuestionBuilder()
                .setText("Which of the following is a mutable class in java?")
                .addOption("java.lang.StringBuilder")
                .addOption("java.lang.Short")
                .addOption("java.lang.Byte")
                .addOption("java.lang.String")
                .setCorrectAnswer("java.lang.StringBuilder")
                .build());

        questions.add(new QuestionBuilder()
                .setText("Which of the following option leads to the portability and security of Java?")
                .addOption("Bytecode is executed by JVM")
                .addOption("The applet makes the Java code secure and portable")
                .addOption("Use of exception handling")
                .addOption("Dynamic binding between objects")
                .setCorrectAnswer("Bytecode is executed by JVM")
                .build());
    }

    // Command Pattern: Invoker
    @Override
    public void actionPerformed(ActionEvent ae) {

        if (finished) {
            return;
        }

        if (ae.getSource() == next) {

            nextCommand.execute();

        } else if (ae.getSource() == lifeline) {

            lifelineCommand.execute();

        } else if (ae.getSource() == submit) {

            submitCommand.execute();
        }
    }

    // Original Timer Management
    @Override
    public void paint(Graphics g) {

        super.paint(g);

        if (finished) {
            return;
        }

        String time = "Time left " + timer + " seconds";

        g.setColor(Color.RED);
        g.setFont(new Font("Tahoma", Font.BOLD, 25));

        if (timer > 0) {

            g.drawString(time, 1000, 450);

        } else {

            g.drawString("Times Up!", 1000, 450);
        }

        timer--;

        try {

            Thread.sleep(1000);
            repaint();

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();
            return;
        }

        if (ans_given == 1) {

            ans_given = 0;
            timer = 15;

        } else if (timer < 0) {

            timer = 15;

            // Command Pattern: Reuse commands on timeout
            if (facade.isLastQuestion()) {

                submitCommand.execute();

            } else {

                nextCommand.execute();
            }
        }
    }

    // Reset the timer for the next question
    void resetTimer() {

        if (finished) {
            return;
        }

        ans_given = 1;
        timer = 15;

        repaint();
    }

    // Returns the selected answer
    String getSelectedAnswer() {

        if (groupoptions.getSelection() == null) {
            return "";
        }

        return groupoptions.getSelection().getActionCommand();
    }

    // Enable all options for the next question
    void enableOptions() {

        opt1.setEnabled(true);
        opt2.setEnabled(true);
        opt3.setEnabled(true);
        opt4.setEnabled(true);
    }

    // Update Next and Submit buttons
    void updateNavigationButtons() {

        boolean lastQuestion = facade.isLastQuestion();

        next.setEnabled(!lastQuestion);
        submit.setEnabled(lastQuestion);
    }

    // Check whether the lifeline is still available
    boolean isLifelineAvailable() {

        return lifeline.isEnabled();
    }

    // Apply 50-50 lifeline
    void applyLifeline(String correctAnswer) {

        JRadioButton[] options = {
            opt1, opt2, opt3, opt4
        };

        int disabledCount = 0;

        for (JRadioButton option : options) {

            if (!option.getActionCommand().equals(correctAnswer)
                    && disabledCount < 2) {

                if (option.isSelected()) {
                    groupoptions.clearSelection();
                }

                option.setEnabled(false);

                disabledCount++;
            }
        }

        lifeline.setEnabled(false);
    }

    // Check whether the quiz has finished
    boolean isFinished() {

        return finished;
    }

    // Close the quiz and display the score
    void showScoreScreen() {

        if (finished) {
            return;
        }

        finished = true;

        next.setEnabled(false);
        submit.setEnabled(false);
        lifeline.setEnabled(false);

        dispose();

        new Score();
    }

    // Display the current Question object
    public void start(int count) {

        Question current = questions.get(count);

        qno.setText("" + (count + 1) + ". ");
        question.setText(current.getText());

        String[] options = current.getOptions();

        opt1.setText(options[0]);
        opt1.setActionCommand(options[0]);

        opt2.setText(options[1]);
        opt2.setActionCommand(options[1]);

        opt3.setText(options[2]);
        opt3.setActionCommand(options[2]);

        opt4.setText(options[3]);
        opt4.setActionCommand(options[3]);

        groupoptions.clearSelection();
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            QuizSession.getInstance().reset();

            QuizSession.getInstance().setPlayerName("User");

            new Quiz();
        });
    }
}
