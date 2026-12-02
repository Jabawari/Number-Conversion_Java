
import javax.swing.*;
import java.awt.*;
import java.math.BigInteger;

public class Main extends JFrame{

    private JTextField numberField;
    private JLabel resultLabel;

    public Main() {
        setTitle("Number to Words Converter");
        setSize(450, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Main panel
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(5, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panel.setBackground(Color.GRAY);

        // Title
        JLabel titleLabel = new JLabel(
                "Number to Words Converter",
                SwingConstants.CENTER
        );
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));

        // Input field
        numberField = new JTextField();
        numberField.setFont(new Font("Arial", Font.PLAIN, 16));

        // Buttons
        JButton convertButton = new JButton("Convert");
        JButton clearButton = new JButton("Clear");

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(convertButton);
        buttonPanel.add(clearButton);

        // Result label
        resultLabel = new JLabel("Result will appear here");
        resultLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        resultLabel.setHorizontalAlignment(SwingConstants.CENTER);

        // Add components
        panel.add(titleLabel);
        panel.add(new JLabel("Enter a number:"));
        panel.add(numberField);
        panel.add(buttonPanel);
        panel.add(resultLabel);

        add(panel);

        // Convert button action
        convertButton.addActionListener(e -> {
            try {
                String input = numberField.getText().trim();

                if (input.isEmpty()) {
                    resultLabel.setText("Please enter a number.");
                    return;
                }

                BigInteger number = new BigInteger(input);

                if (number.abs().compareTo(
                        new BigInteger("999999999999")) > 0) {
                    resultLabel.setText("Number is too large.");
                    return;
                }

                String words = convertToWords(number);
                resultLabel.setText(words);

            } catch (NumberFormatException ex) {
                resultLabel.setText("Invalid number input.");
            }
        });

        // Clear button action
        clearButton.addActionListener(e -> {
            numberField.setText("");
            resultLabel.setText("Result will appear here");
        });
    }

    // Convert number into words
    public static String convertToWords(BigInteger number) {

        if (number.equals(BigInteger.ZERO)) {
            return "Zero";
        }

        if (number.signum() < 0) {
            return "Negative " +
                    convertToWords(number.abs());
        }

        String[] units = {
                "", "One", "Two", "Three", "Four",
                "Five", "Six", "Seven", "Eight", "Nine",
                "Ten", "Eleven", "Twelve", "Thirteen",
                "Fourteen", "Fifteen", "Sixteen",
                "Seventeen", "Eighteen", "Nineteen"
        };

        String[] tens = {
                "", "", "Twenty", "Thirty", "Forty",
                "Fifty", "Sixty", "Seventy", "Eighty",
                "Ninety"
        };

        String[] thousands = {
                "", "Thousand", "Million", "Billion"
        };

        StringBuilder result = new StringBuilder();

        int group = 0;

        while (number.compareTo(BigInteger.ZERO) > 0) {

            int part = number
                    .mod(BigInteger.valueOf(1000))
                    .intValue();

            if (part != 0) {

                String words = convertHundreds(
                        part, units, tens
                );

                if (!thousands[group].isEmpty()) {
                    words += " " + thousands[group];
                }

                if (result.length() == 0) {
                    result.insert(0, words);
                } else {
                    result.insert(0, words + " ");
                }
            }

            number = number.divide(
                    BigInteger.valueOf(1000)
            );

            group++;
        }

        return result.toString().trim();
    }

    // Convert numbers from 1 to 999
    private static String convertHundreds(
            int number,
            String[] units,
            String[] tens) {

        StringBuilder words = new StringBuilder();

        if (number >= 100) {
            words.append(units[number / 100])
                    .append(" Hundred");

            number %= 100;

            if (number > 0) {
                words.append(" ");
            }
        }

        if (number >= 20) {
            words.append(tens[number / 10]);

            number %= 10;

            if (number > 0) {
                words.append(" ");
            }
        }

        if (number > 0 && number < 20) {
            words.append(units[number]);
        }

        return words.toString();
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Main gui = new Main();
            gui.setVisible(true);
        });

    }
}