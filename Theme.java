import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class Theme {
    public static final Color BG_DARK = new Color(0x002B32);
    public static final Color BG_PANEL = new Color(0x00343C);
    public static final Color CARD_BG = new Color(0x0B5650);
    public static final Color BTN_TEAL = new Color(0x004F4F);
    public static final Color BTN_TEAL_HOVER = new Color(0x006A6A);
    public static final Color ACCENT_LIME = new Color(0xADFF2F);
    public static final Color ACCENT_LIME_HOVER = new Color(0xC2FF5C);
    public static final Color TEXT_WHITE = Color.WHITE;
    public static final Color TEXT_MUTED = new Color(0xB8D4D8);
    public static final Color BORDER_TEAL = new Color(0x137069);
    public static final Color DANGER_RED = new Color(0xC62828);

    public static final Font FONT_BRAND = new Font("Artifakt Element Black", Font.BOLD, 30);
    public static final Font FONT_TITLE = new Font("Arial", Font.BOLD, 20);
    public static final Font FONT_SUBTITLE = new Font("Arial", Font.ITALIC, 14);
    public static final Font FONT_BODY = new Font("Arial", Font.PLAIN, 14);
    public static final Font FONT_BODY_BOLD = new Font("Arial", Font.BOLD, 14);
    public static final Font FONT_SMALL = new Font("Arial", Font.PLAIN, 12);

    public static JButton createButton(String text, Color bg, Color fg, Color hoverBg) {
        JButton btn = new JButton(text);
        btn.setFont(FONT_BODY_BOLD);
        btn.setBackground(bg);
        btn.setForeground(fg);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(10, 18, 10, 18));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                btn.setBackground(hoverBg);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                btn.setBackground(bg);
            }
        });
        return btn;
    }

    public static JButton createPrimaryButton(String text) {
        return createButton(text, ACCENT_LIME, BG_DARK, ACCENT_LIME_HOVER);
    }

    public static JButton createSecondaryButton(String text) {
        return createButton(text, BTN_TEAL, TEXT_WHITE, BTN_TEAL_HOVER);
    }

    public static ImageIcon loadScaledIcon(String path, int width, int height) {
        try {
            ImageIcon icon = new ImageIcon(path);
            if (icon.getIconWidth() <= 0) return null;
            Image scaled = icon.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);
            return new ImageIcon(scaled);
        } catch (Exception e) {
            return null;
        }
    }

    public static void showNotice(Component parent, String title, String message, boolean isError) {
        Window owner = parent instanceof Window ? (Window) parent : SwingUtilities.getWindowAncestor(parent);
        JDialog dialog = new JDialog(owner, title, Dialog.ModalityType.APPLICATION_MODAL);
        dialog.setSize(420, 230);
        dialog.setLocationRelativeTo(owner);
        dialog.setResizable(false);
        dialog.getContentPane().setBackground(BG_DARK);
        dialog.setLayout(new BorderLayout());

        JPanel header = new JPanel(new FlowLayout(FlowLayout.LEFT, 18, 12));
        header.setBackground(BG_PANEL);
        header.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, isError ? DANGER_RED : BORDER_TEAL));

        JLabel badge = new JLabel(isError ? "!" : "✓");
        badge.setFont(new Font("Arial", Font.BOLD, 16));
        badge.setForeground(isError ? new Color(0xFF8A80) : ACCENT_LIME);

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 17));
        titleLabel.setForeground(TEXT_WHITE);

        header.add(badge);
        header.add(titleLabel);
        dialog.add(header, BorderLayout.NORTH);

        JTextArea msgArea = new JTextArea(message);
        msgArea.setEditable(false);
        msgArea.setLineWrap(true);
        msgArea.setWrapStyleWord(true);
        msgArea.setFont(FONT_BODY);
        msgArea.setBackground(BG_DARK);
        msgArea.setForeground(TEXT_WHITE);
        msgArea.setBorder(BorderFactory.createEmptyBorder(20, 22, 12, 22));
        dialog.add(msgArea, BorderLayout.CENTER);

        JPanel footer = new JPanel(new FlowLayout(FlowLayout.RIGHT, 16, 12));
        footer.setBackground(BG_PANEL);
        JButton okBtn = isError
                ? createButton("OK", DANGER_RED, TEXT_WHITE, new Color(0xE53935))
                : createPrimaryButton("OK");
        okBtn.addActionListener(e -> dialog.dispose());
        footer.add(okBtn);
        dialog.add(footer, BorderLayout.SOUTH);

        dialog.getRootPane().setDefaultButton(okBtn);
        dialog.setVisible(true);
    }
}