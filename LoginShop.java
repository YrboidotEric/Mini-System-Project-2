import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Map;

public class LoginShop {
    private static final String USERS_FILE = "users.txt";
    private final Map<String, String> users = new HashMap<>();
    private final SwiftStrideShop shop;

    public LoginShop(SwiftStrideShop shop) {
        this.shop = shop;
        loadUsersFromFile();
    }

    public void openAuthWindow() {
        JDialog dialog = new JDialog(shop.getFrame(), "SurgeFlex - Account Access", true);
        dialog.setSize(780, 500);
        dialog.setLocationRelativeTo(shop.getFrame());
        dialog.setResizable(false);
        dialog.setLayout(new GridLayout(1, 2));

        // Left branding panel (logo image only — no duplicate SurgeFlex text)
        JPanel brandPanel = new JPanel();
        brandPanel.setBackground(Theme.BG_PANEL);
        brandPanel.setLayout(new BoxLayout(brandPanel, BoxLayout.Y_AXIS));
        brandPanel.setBorder(BorderFactory.createEmptyBorder(70, 35, 70, 35));

        JLabel logoLabel = new JLabel();
        ImageIcon logo = Theme.loadScaledIcon("IMG/bglogo.png", 290, 150);
        if (logo == null) {
            logo = Theme.loadScaledIcon("IMG/shop_logo.png", 150, 150);
        }
        if (logo != null) {
            logoLabel.setIcon(logo);
            logoLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            brandPanel.add(logoLabel);
            brandPanel.add(Box.createVerticalStrut(24));
        }

        JLabel tagline = new JLabel("<html><div style='text-align:center;'>Gear up for every game.<br>Sign in to save items to your cart and check out seamlessly.</div></html>");
        tagline.setFont(Theme.FONT_BODY);
        tagline.setForeground(Theme.TEXT_MUTED);
        tagline.setAlignmentX(Component.CENTER_ALIGNMENT);

        brandPanel.add(tagline);

        // Right auth form panel (CardLayout for Login / Sign Up)
        CardLayout cardLayout = new CardLayout();
        JPanel cardPanel = new JPanel(cardLayout);
        cardPanel.setBackground(Theme.BG_DARK);

        cardPanel.add(createLoginPanel(dialog, cardLayout, cardPanel), "LOGIN");
        cardPanel.add(createSignUpPanel(dialog, cardLayout, cardPanel), "SIGNUP");

        dialog.add(brandPanel);
        dialog.add(cardPanel);
        dialog.setVisible(true);
    }

    private JPanel createLoginPanel(JDialog dialog, CardLayout cardLayout, JPanel cardPanel) {
        JPanel panel = new JPanel();
        panel.setBackground(Theme.BG_DARK);
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(55, 40, 40, 40));

        JLabel heading = new JLabel("Welcome Back");
        heading.setFont(new Font("Arial", Font.BOLD, 24));
        heading.setForeground(Theme.TEXT_WHITE);
        heading.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel sub = new JLabel("Log in to your account");
        sub.setFont(Theme.FONT_BODY);
        sub.setForeground(Theme.TEXT_MUTED);
        sub.setAlignmentX(Component.LEFT_ALIGNMENT);

        JTextField usernameField = createStyledTextField();
        JPasswordField passwordField = createStyledPasswordField();

        JButton loginBtn = Theme.createPrimaryButton("Log In");
        loginBtn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));
        loginBtn.setAlignmentX(Component.LEFT_ALIGNMENT);

        JButton switchToSignup = Theme.createSecondaryButton("Don't have an account? Create one");
        switchToSignup.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
        switchToSignup.setAlignmentX(Component.LEFT_ALIGNMENT);

        Runnable doLogin = () -> {
            String username = usernameField.getText().trim();
            String password = new String(passwordField.getPassword());
            if (username.isEmpty() || password.isEmpty()) {
                Theme.showNotice(dialog, "Missing Fields", "Please enter both username and password.", true);
                return;
            }
            if (verifyPassword(users.get(username), password)) {
                shop.setLoggedIn(true, username);
                dialog.dispose();
                Theme.showNotice(shop.getFrame(), "Login Successful", "Welcome back, " + username + "!", false);
            } else {
                Theme.showNotice(dialog, "Login Failed", "Invalid username or password.", true);
                passwordField.setText("");
            }
        };

        loginBtn.addActionListener(e -> doLogin.run());
        passwordField.addActionListener(e -> doLogin.run());
        switchToSignup.addActionListener(e -> cardLayout.show(cardPanel, "SIGNUP"));

        panel.add(heading);
        panel.add(Box.createVerticalStrut(6));
        panel.add(sub);
        panel.add(Box.createVerticalStrut(28));
        panel.add(createFieldLabel("Username"));
        panel.add(Box.createVerticalStrut(6));
        panel.add(usernameField);
        panel.add(Box.createVerticalStrut(16));
        panel.add(createFieldLabel("Password"));
        panel.add(Box.createVerticalStrut(6));
        panel.add(passwordField);
        panel.add(Box.createVerticalStrut(26));
        panel.add(loginBtn);
        panel.add(Box.createVerticalStrut(12));
        panel.add(switchToSignup);

        return panel;
    }

    private JPanel createSignUpPanel(JDialog dialog, CardLayout cardLayout, JPanel cardPanel) {
        JPanel panel = new JPanel();
        panel.setBackground(Theme.BG_DARK);
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(45, 40, 40, 40));

        JLabel heading = new JLabel("Create Account");
        heading.setFont(new Font("Arial", Font.BOLD, 24));
        heading.setForeground(Theme.TEXT_WHITE);
        heading.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel sub = new JLabel("Join the store and start shopping");
        sub.setFont(Theme.FONT_BODY);
        sub.setForeground(Theme.TEXT_MUTED);
        sub.setAlignmentX(Component.LEFT_ALIGNMENT);

        JTextField usernameField = createStyledTextField();
        JPasswordField passwordField = createStyledPasswordField();
        JPasswordField confirmField = createStyledPasswordField();

        JButton createBtn = Theme.createPrimaryButton("Create Account");
        createBtn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));
        createBtn.setAlignmentX(Component.LEFT_ALIGNMENT);

        JButton switchToLogin = Theme.createSecondaryButton("Already have an account? Log in");
        switchToLogin.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
        switchToLogin.setAlignmentX(Component.LEFT_ALIGNMENT);

        createBtn.addActionListener(e -> {
            String username = usernameField.getText().trim();
            String password = new String(passwordField.getPassword());
            String confirm = new String(confirmField.getPassword());

            if (username.isEmpty() || password.isEmpty()) {
                Theme.showNotice(dialog, "Missing Fields", "Username and password cannot be empty.", true);
                return;
            }
            if (username.contains(":")) {
                Theme.showNotice(dialog, "Invalid Username", "Username cannot contain ':'.", true);
                return;
            }
            if (!password.equals(confirm)) {
                Theme.showNotice(dialog, "Password Mismatch", "Passwords do not match.", true);
                return;
            }
            if (users.containsKey(username)) {
                Theme.showNotice(dialog, "Account Creation Failed", "Username already exists. Please choose another.", true);
                return;
            }

            users.put(username, hashPassword(password));
            saveUsersToFile();
            shop.setLoggedIn(true, username);
            dialog.dispose();
            Theme.showNotice(shop.getFrame(), "Account Created", "Account created successfully! Welcome, " + username + ".", false);
        });

        switchToLogin.addActionListener(e -> cardLayout.show(cardPanel, "LOGIN"));

        panel.add(heading);
        panel.add(Box.createVerticalStrut(6));
        panel.add(sub);
        panel.add(Box.createVerticalStrut(22));
        panel.add(createFieldLabel("Choose Username"));
        panel.add(Box.createVerticalStrut(5));
        panel.add(usernameField);
        panel.add(Box.createVerticalStrut(12));
        panel.add(createFieldLabel("Choose Password"));
        panel.add(Box.createVerticalStrut(5));
        panel.add(passwordField);
        panel.add(Box.createVerticalStrut(12));
        panel.add(createFieldLabel("Confirm Password"));
        panel.add(Box.createVerticalStrut(5));
        panel.add(confirmField);
        panel.add(Box.createVerticalStrut(22));
        panel.add(createBtn);
        panel.add(Box.createVerticalStrut(10));
        panel.add(switchToLogin);

        return panel;
    }

    private JLabel createFieldLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(Theme.FONT_BODY_BOLD);
        label.setForeground(Theme.ACCENT_LIME);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        return label;
    }

    private JTextField createStyledTextField() {
        JTextField field = new JTextField();
        field.setFont(Theme.FONT_BODY);
        field.setBackground(Theme.BG_PANEL);
        field.setForeground(Theme.TEXT_WHITE);
        field.setCaretColor(Theme.ACCENT_LIME);
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Theme.BORDER_TEAL, 1),
                BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
        field.setAlignmentX(Component.LEFT_ALIGNMENT);
        return field;
    }

    private JPasswordField createStyledPasswordField() {
        JPasswordField field = new JPasswordField();
        field.setFont(Theme.FONT_BODY);
        field.setBackground(Theme.BG_PANEL);
        field.setForeground(Theme.TEXT_WHITE);
        field.setCaretColor(Theme.ACCENT_LIME);
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Theme.BORDER_TEAL, 1),
                BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
        field.setAlignmentX(Component.LEFT_ALIGNMENT);
        return field;
    }

    private boolean verifyPassword(String stored, String input) {
        if (stored == null) return false;
        return stored.equals(hashPassword(input)) || stored.equals(input);
    }

    private String hashPassword(String password) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] digest = md.digest(password.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder();
            for (byte b : digest) sb.append(String.format("%02x", b));
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            return password;
        }
    }

    private void saveUsersToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(USERS_FILE))) {
            for (Map.Entry<String, String> entry : users.entrySet()) {
                writer.write(entry.getKey() + ":" + entry.getValue());
                writer.newLine();
            }
        } catch (IOException e) {
            System.err.println("Error saving user data: " + e.getMessage());
        }
    }

    private void loadUsersFromFile() {
        File file = new File(USERS_FILE);
        if (!file.exists()) return;
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(":", 2);
                if (parts.length == 2) {
                    users.put(parts[0].trim(), parts[1].trim());
                }
            }
        } catch (IOException e) {
            System.err.println("Error loading user data: " + e.getMessage());
        }
    }
}