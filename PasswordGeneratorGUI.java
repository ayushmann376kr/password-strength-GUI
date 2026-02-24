import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.security.SecureRandom;

public class PasswordGeneratorGUI {

    private static final String UPPERCASE = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String LOWERCASE = "abcdefghijklmnopqrstuvwxyz";
    private static final String NUMBERS = "0123456789";
    private static final String CHARACTERS = "!@#$%^&*()_+{[}]";
    private static boolean isDarkMode = false;

    public static void main(String[] args) {
        // Create the frame
        JFrame frame = new JFrame("Password Generator");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(700, 600);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new BorderLayout());

        // Create the main panel with gradient background
        JPanel mainPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                Color color1 = isDarkMode ? Color.DARK_GRAY : new Color(135, 206, 250);
                Color color2 = isDarkMode ? Color.BLACK : Color.WHITE;
                GradientPaint gp = new GradientPaint(0, 0, color1, 0, getHeight(), color2);
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        mainPanel.setLayout(new GridBagLayout());

        // Components
        JLabel lengthLabel = new JLabel("Enter password length (6 - 32): ");
        JTextField lengthField = new JTextField(10);
        JCheckBox includeUppercase = new JCheckBox("Include Uppercase Letters", true);
        JCheckBox includeLowercase = new JCheckBox("Include Lowercase Letters", true);
        JCheckBox includeNumbers = new JCheckBox("Include Numbers", true);
        JCheckBox includeSpecial = new JCheckBox("Include Special Characters", true);
        JButton generateButton = new JButton("Generate Password");
        JLabel passwordLabel = new JLabel("Generated Password:");
        JTextField passwordField = new JTextField(20);
        passwordField.setEditable(false);
        passwordField.setFont(new Font("Arial", Font.BOLD, 16));
        JButton copyButton = new JButton("Copy to Clipboard");
        JProgressBar strengthBar = new JProgressBar(0, 100);
        JLabel strengthLabel = new JLabel("Password Strength: ");
        JToggleButton darkModeToggle = new JToggleButton("Toggle Dark Mode");
        JLabel referenceLabel = new JLabel("Reference (e.g., Instagram): ");
        JTextField referenceField = new JTextField(15);
        JButton saveButton = new JButton("Save Password");
        JTextArea savedPasswordsArea = new JTextArea(10, 30);
        savedPasswordsArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(savedPasswordsArea);

        // Styling components
        lengthLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        passwordLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        strengthLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        generateButton.setBackground(new Color(60, 179, 113));
        generateButton.setForeground(Color.WHITE);
        copyButton.setBackground(new Color(30, 144, 255));
        copyButton.setForeground(Color.WHITE);
        saveButton.setBackground(new Color(255, 140, 0));
        saveButton.setForeground(Color.WHITE);
        darkModeToggle.setBackground(new Color(128, 128, 128));
        darkModeToggle.setForeground(Color.WHITE);

        // Add hover effect for buttons
        addHoverEffect(generateButton);
        addHoverEffect(copyButton);
        addHoverEffect(saveButton);

        // Layout setup
        // Layout setup with improved alignment
GridBagConstraints gbc = new GridBagConstraints();
gbc.insets = new Insets(10, 10, 10, 10);
gbc.fill = GridBagConstraints.HORIZONTAL;
gbc.anchor = GridBagConstraints.WEST;

// First row: Length Label and Field
gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 1;
mainPanel.add(lengthLabel, gbc);

gbc.gridx = 1; gbc.gridwidth = 2;
mainPanel.add(lengthField, gbc);

// Second row: Checkboxes
gbc.gridx = 0; gbc.gridy = 1; gbc.gridwidth = 1;
mainPanel.add(includeUppercase, gbc);

gbc.gridx = 1;
mainPanel.add(includeLowercase, gbc);

gbc.gridx = 0; gbc.gridy = 2;
mainPanel.add(includeNumbers, gbc);

gbc.gridx = 1;
mainPanel.add(includeSpecial, gbc);

// Third row: Generate Button
gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
mainPanel.add(generateButton, gbc);

// Fourth row: Password Label and Field
gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 1;
mainPanel.add(passwordLabel, gbc);

gbc.gridx = 1;
mainPanel.add(passwordField, gbc);

// Fifth row: Copy Button
gbc.gridx = 0; gbc.gridy = 5; gbc.gridwidth = 2;
mainPanel.add(copyButton, gbc);

// Sixth row: Strength Label and Bar
gbc.gridx = 0; gbc.gridy = 6; gbc.gridwidth = 1;
mainPanel.add(strengthLabel, gbc);

gbc.gridx = 1;
mainPanel.add(strengthBar, gbc);

// Seventh row: Dark Mode Toggle
gbc.gridx = 0; gbc.gridy = 7; gbc.gridwidth = 2;
mainPanel.add(darkModeToggle, gbc);

// Eighth row: Reference Label and Field
gbc.gridx = 0; gbc.gridy = 8; gbc.gridwidth = 1;
mainPanel.add(referenceLabel, gbc);

gbc.gridx = 1;
mainPanel.add(referenceField, gbc);

// Ninth row: Save Button
gbc.gridx = 0; gbc.gridy = 9; gbc.gridwidth = 2;
mainPanel.add(saveButton, gbc);

// Tenth row: Saved Passwords Area
gbc.gridx = 0; gbc.gridy = 10; gbc.gridwidth = 2;
mainPanel.add(scrollPane, gbc);


        // Add main panel to frame
        frame.add(mainPanel, BorderLayout.CENTER);

        // Generate password action
        generateButton.addActionListener(e -> generatePasswordAction(lengthField, includeUppercase, includeLowercase, includeNumbers, includeSpecial, passwordField, strengthBar, strengthLabel, frame));

        // Add "Enter" key functionality for lengthField
        lengthField.addActionListener(e -> generatePasswordAction(lengthField, includeUppercase, includeLowercase, includeNumbers, includeSpecial, passwordField, strengthBar, strengthLabel, frame));

        // Copy to clipboard action
        copyButton.addActionListener(e -> {
            String password = passwordField.getText();
            if (!password.isEmpty()) {
                Toolkit.getDefaultToolkit().getSystemClipboard().setContents(new java.awt.datatransfer.StringSelection(password), null);
                JOptionPane.showMessageDialog(frame, "Password copied to clipboard.", "Info", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(frame, "No password to copy.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        // Dark mode toggle action
        darkModeToggle.addActionListener(e ->
        
        {
            isDarkMode = !isDarkMode;
            frame.repaint();
        });

        // Save Password Action
        saveButton.addActionListener(e -> {
            String reference = referenceField.getText().trim();
            String password = passwordField.getText().trim();
            if (reference.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Both reference and password must be provided.", "Error", JOptionPane.ERROR_MESSAGE);
            } else {
                savedPasswordsArea.append(reference + " : " + password + "\n");
                referenceField.setText("");
                JOptionPane.showMessageDialog(frame, "Password saved successfully.", "Info", JOptionPane.INFORMATION_MESSAGE);
            }
        });

        // Show the frame
        frame.setVisible(true);
    }

    public static void generatePasswordAction(JTextField lengthField, JCheckBox includeUppercase, JCheckBox includeLowercase, JCheckBox includeNumbers, JCheckBox includeSpecial, JTextField passwordField, JProgressBar strengthBar, JLabel strengthLabel, JFrame frame) {
        String input = lengthField.getText();
        try {
            int length = Integer.parseInt(input);
            if (length < 6 || length > 32) {
                JOptionPane.showMessageDialog(frame, "Password length must be between 6 and 32.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            boolean useUppercase = includeUppercase.isSelected();
            boolean useLowercase = includeLowercase.isSelected();
            boolean useNumbers = includeNumbers.isSelected();
            boolean useSpecial = includeSpecial.isSelected();

            if (!useUppercase && !useLowercase && !useNumbers && !useSpecial) {
                JOptionPane.showMessageDialog(frame, "Select at least one character type.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            String password = generatePassword(length, useUppercase, useLowercase, useNumbers, useSpecial);
            passwordField.setText(password);
            updateStrengthBar(password, strengthBar, strengthLabel);

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(frame, "Please enter a valid number.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static String generatePassword(int length, boolean useUppercase, boolean useLowercase, boolean useNumbers, boolean useSpecial) {
        StringBuilder characterPool = new StringBuilder();
        StringBuilder password = new StringBuilder();
        SecureRandom secureRandom = new SecureRandom();

        if (useUppercase) {
            password.append(UPPERCASE.charAt(secureRandom.nextInt(UPPERCASE.length())));
            characterPool.append(UPPERCASE);
        }
        if (useLowercase) {
            password.append(LOWERCASE.charAt(secureRandom.nextInt(LOWERCASE.length())));
            characterPool.append(LOWERCASE);
        }
        if (useNumbers) {
            password.append(NUMBERS.charAt(secureRandom.nextInt(NUMBERS.length())));
            characterPool.append(NUMBERS);
        }
        if (useSpecial) {
            password.append(CHARACTERS.charAt(secureRandom.nextInt(CHARACTERS.length())));
            characterPool.append(CHARACTERS);
        }

        for (int i = password.length(); i < length; i++) {
            password.append(characterPool.charAt(secureRandom.nextInt(characterPool.length())));
        }

        char[] passwordArray = password.toString().toCharArray();
        for (int i = 0; i < passwordArray.length; i++) {
            int randomIndex = secureRandom.nextInt(passwordArray.length);
            char temp = passwordArray[i];
            passwordArray[i] = passwordArray[randomIndex];
            passwordArray[randomIndex] = temp;
        }

        return new String(passwordArray);
    }

    public static void updateStrengthBar(String password, JProgressBar strengthBar, JLabel strengthLabel) {
        int strength = 0;
        if (password.length() >= 12) strength += 30;
        if (password.matches(".*[A-Z].*")) strength += 20;
        if (password.matches(".*[a-z].*")) strength += 20;
        if (password.matches(".*\\d.*")) strength += 15;
        if (password.matches(".*[!@#$%^&*()_+\\[\\]{}].*")) strength += 15;

        strengthBar.setValue(strength);

        if (strength < 50) {
            strengthLabel.setText("Password Strength: Weak");
            strengthBar.setForeground(Color.RED);
        } else if (strength < 80) {
            strengthLabel.setText("Password Strength: Medium");
            strengthBar.setForeground(Color.ORANGE);
        } else {
            strengthLabel.setText("Password Strength: Strong");
            strengthBar.setForeground(Color.GREEN);
        }
    }

    public static void addHoverEffect(JButton button) {
        button.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent evt) {
                button.setBackground(button.getBackground().darker());
            }

            public void mouseExited(MouseEvent evt) {
                button.setBackground(button.getBackground().brighter());
            }
        });
    }
}

