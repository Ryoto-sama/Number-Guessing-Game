import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class Gui extends JFrame implements ActionListener, KeyListener {
    BackEnd backend = new BackEnd();
    private JLabel wlabel;
    private JButton submitNumberButton;
    private JTextField inputNumber;
    private final int num;

    private JLabel noOfAttemptsLabel;

    private int noOfAttempts;
    private String result;
    private JDialog dialog;
    Gui(){
        super("Number Guessing");
        setSize(CommonConstants.mainWindowSize);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);
        setLayout(new BorderLayout());
        setLocationRelativeTo(null);
        setVisible(true);

        num = backend.generateRandomNumber();
        noOfAttempts = 10;


        addGuiComponents();
    }

    private JDialog instructionsDialog;

    public void instructions() {
        instructionsDialog = new JDialog(this, "Instructions");
        instructionsDialog.setSize(CommonConstants.mainWindowSize.width-100, CommonConstants.mainWindowSize.height-20);
        instructionsDialog.setLayout(new BorderLayout());
        instructionsDialog.setLocationRelativeTo(null);

        JLabel resultLabel = new JLabel("<html>Instructions-<br> 1. A random number between 0 and 100 will be generated.<br>" +
                " 2. You shall enter a number between 0 and 100." +
                "<br> 3. You have 10 attempts to guess the number." +
                "<br> 4. After submitting(By pressing either the button or enter key on keyboard) a number a message will show." +
                "<br> 5. If the message is \"High\" then that means the number you enterred is greater than the number to find and the difference between the 2 numbers is in between 10-20 numbers." +
                "<br> 6. If the message is \"Low\" then that means the number you enterred is smaller than the number to find and the difference between the 2 numbers if in between 1-20 numbers." +
                "<br> 7. If word \"Very\" is used then that means the difference between the numbers is more than 20." +
                "<br> 8. If word \"Close\" is used then that means the difference is less than 10 numbers." +
                "</html>");
        resultLabel.setHorizontalAlignment(SwingConstants.CENTER);
        resultLabel.setBorder(new EmptyBorder(0,10,0,0));
        resultLabel.setFont(new Font("Comic relief", Font.BOLD, 13));

        JButton closeButton = new JButton("Close Instructions");
        closeButton.setSize(CommonConstants.submitNumberButton.width, CommonConstants.submitNumberButton.height);
        closeButton.addActionListener(this);
        closeButton.setFocusable(false);
        closeButton.setBackground(Color.WHITE);

        instructionsDialog.add(resultLabel);
        instructionsDialog.add(closeButton, BorderLayout.SOUTH);

        instructionsDialog.setVisible(true);
    }

    public void addGuiComponents() {
        //Title Label
        JLabel titleLabel = new JLabel("Number Guessing Game");
        titleLabel.setSize(CommonConstants.titleLabelSize);
        titleLabel.setFont(new Font("Comic relief", Font.BOLD, 26));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        titleLabel.setVerticalAlignment(SwingConstants.CENTER);

        add(titleLabel, BorderLayout.NORTH);

        //Main Panel
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new GridLayout(3,0));

        //Changing or working label
        wlabel = new JLabel("Guess The Number (between 0-100)");
        wlabel.setSize(CommonConstants.titleLabelSize.width, CommonConstants.titleLabelSize.height-40);
        wlabel.setFont(new Font("Comic relief", Font.BOLD, 23));
        wlabel.setHorizontalAlignment(SwingConstants.CENTER);
        wlabel.setVerticalAlignment(SwingConstants.CENTER);

        mainPanel.add(wlabel);

        //Number Of Attempts Label
        noOfAttemptsLabel = new JLabel("No. of attempts = "+noOfAttempts);
        noOfAttemptsLabel.setSize(CommonConstants.titleLabelSize.width, CommonConstants.titleLabelSize.height-40);
        noOfAttemptsLabel.setFont(new Font("Comic relief", Font.BOLD, 23));
        noOfAttemptsLabel.setHorizontalAlignment(SwingConstants.CENTER);
        noOfAttemptsLabel.setVerticalAlignment(SwingConstants.CENTER);

        mainPanel.add(noOfAttemptsLabel);

        //Textfield Panel
        JPanel textFieldPanel = new JPanel();

        //TextField to enter Number
        inputNumber = new JTextField();
        inputNumber.setPreferredSize(CommonConstants.textFieldSize);
        inputNumber.setFont(new Font("Comic relief", Font.BOLD, 30));
        inputNumber.addKeyListener(this);

        textFieldPanel.add(inputNumber);

        mainPanel.add(textFieldPanel);

        add(mainPanel, BorderLayout.CENTER);

        //Submit Number Button
        submitNumberButton = new JButton("Submit Number");
        submitNumberButton.setSize(CommonConstants.submitNumberButton);
        submitNumberButton.setFocusable(false);
        submitNumberButton.setBackground(Color.WHITE);
        submitNumberButton.setFont(new Font("Comic relief", Font.BOLD, 18));
        submitNumberButton.addActionListener(this);

        //Submit Number Button Panel
        JPanel submitNumberPanel = new JPanel();
        submitNumberPanel.add(submitNumberButton);

        add(submitNumberPanel, BorderLayout.SOUTH);

        instructions();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getActionCommand().equalsIgnoreCase("Submit Number")) {
            result = backend.inputNumber(Integer.parseInt(inputNumber.getText()), num);
            wlabel.setText(result);
            noOfAttempts -= 1;
            noOfAttemptsLabel.setText("No. of attempts = "+noOfAttempts);
            inputNumber.setText("");
            check();
        }

        if (e.getActionCommand().equalsIgnoreCase("Close")) {
            this.dispose();
        }

        if(e.getActionCommand().equalsIgnoreCase("Close Instructions")) {
            instructionsDialog.dispose();
        }

        if(e.getActionCommand().equalsIgnoreCase("Retry")) {
            retry();
        }
    }

    public void check() {
        if(result.equalsIgnoreCase("Correct Guess")) {
            won();
        }

        else if(noOfAttempts==0) {
            lose();
        }
    }

    public void won() {
        submitNumberButton.setEnabled(false);
        dialog = new JDialog(this, "Result");
        dialog.setSize(CommonConstants.mainWindowSize.width-200, CommonConstants.mainWindowSize.height-200);
        dialog.setLayout(new GridLayout(2,0));
        dialog.setLocationRelativeTo(null);

        JLabel resultLabel = new JLabel("You WON, Congratulations!");
        resultLabel.setHorizontalAlignment(SwingConstants.CENTER);
        resultLabel.setFont(new Font("Comic relief", Font.BOLD, 20));

        //Button panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(0,2));

        JButton closeButton = new JButton("Close");
        closeButton.setSize(CommonConstants.submitNumberButton.width-50, CommonConstants.submitNumberButton.height-50);
        closeButton.addActionListener(this);
        closeButton.setFocusable(false);
        closeButton.setBackground(Color.WHITE);

        JButton retryButton = new JButton("Retry");
        retryButton.setSize(CommonConstants.submitNumberButton.width-50, CommonConstants.submitNumberButton.height-50);
        retryButton.addActionListener(this);
        retryButton.setFocusable(false);
        retryButton.setBackground(Color.WHITE);

        buttonPanel.add(retryButton);
        buttonPanel.add(closeButton);

        dialog.add(resultLabel);
        dialog.add(buttonPanel);

        dialog.setVisible(true);
    }

    public void lose() {
        submitNumberButton.setEnabled(false);
        dialog = new JDialog(this, "Result");
        dialog.setSize(CommonConstants.mainWindowSize.width-200, CommonConstants.mainWindowSize.height-200);
        dialog.setLayout(new GridLayout(2,0));
        dialog.setLocationRelativeTo(null);

        JLabel resultLabel = new JLabel("You lose, Try again later :)");
        resultLabel.setHorizontalAlignment(SwingConstants.CENTER);
        resultLabel.setFont(new Font("Comic relief", Font.BOLD, 20));

        //Button panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(0,2));

        JButton closeButton = new JButton("Close");
        closeButton.setSize(CommonConstants.submitNumberButton.width-50, CommonConstants.submitNumberButton.height-50);
        closeButton.addActionListener(this);
        closeButton.setFocusable(false);
        closeButton.setBackground(Color.WHITE);

        JButton retryButton = new JButton("Retry");
        retryButton.setSize(CommonConstants.submitNumberButton.width-50, CommonConstants.submitNumberButton.height-50);
        retryButton.addActionListener(this);
        retryButton.setFocusable(false);
        retryButton.setBackground(Color.WHITE);

        buttonPanel.add(retryButton);
        buttonPanel.add(closeButton);

        dialog.add(resultLabel);
        dialog.add(buttonPanel);

        dialog.setVisible(true);
    }

    public void retry() {
        dialog.dispose();
        wlabel.setText("Guess the Number(between 0 and 100)");
        noOfAttempts = 10;
        noOfAttemptsLabel.setText("No. of Attempts = "+noOfAttempts);
        backend.generateRandomNumber();
        submitNumberButton.setEnabled(true);
    }

    @Override
    public void keyTyped(KeyEvent e) {

    }

    @Override
    public void keyPressed(KeyEvent e) {
        if(e.getKeyCode() == KeyEvent.VK_ENTER) {
            result = backend.inputNumber(Integer.parseInt(inputNumber.getText()), num);
            wlabel.setText(result);
            noOfAttempts -= 1;
            noOfAttemptsLabel.setText("No. of attempts = "+noOfAttempts);
            inputNumber.setText("");
            check();
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {

    }
}