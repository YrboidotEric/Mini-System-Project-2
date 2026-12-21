import javax.swing.*;
import java.awt.*;

public class Checkout {
    private static final double VAT_RATE = 0.12;

    public static void handleCheckout(SwiftStrideShop shop) {
        if (shop.getTotalAmount() <= 0) {
            Theme.showNotice(shop.getFrame(), "Empty Cart", "Your cart is empty! Add items before checking out.", false);
            return;
        }

        double subtotal = shop.getTotalAmount();
        double vat = subtotal * VAT_RATE;
        double grandTotal = subtotal + vat;

        JDialog dialog = new JDialog(shop.getFrame(), "SurgeFlex - Checkout", true);
        dialog.setSize(560, 560);
        dialog.setLocationRelativeTo(shop.getFrame());
        dialog.setLayout(new BorderLayout());
        dialog.getContentPane().setBackground(Theme.BG_DARK);

        JPanel header = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 15));
        header.setBackground(Theme.BG_PANEL);
        JLabel title = new JLabel("Order Summary & Payment");
        title.setFont(Theme.FONT_TITLE);
        title.setForeground(Theme.ACCENT_LIME);
        header.add(title);
        dialog.add(header, BorderLayout.NORTH);

        JPanel body = new JPanel();
        body.setBackground(Theme.BG_DARK);
        body.setLayout(new BoxLayout(body, BoxLayout.Y_AXIS));
        body.setBorder(BorderFactory.createEmptyBorder(18, 22, 18, 22));

        JTextArea summaryArea = new JTextArea(shop.getCartDetails());
        summaryArea.setEditable(false);
        summaryArea.setFont(Theme.FONT_SMALL);
        summaryArea.setBackground(Theme.BG_PANEL);
        summaryArea.setForeground(Theme.TEXT_WHITE);
        summaryArea.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        JScrollPane scrollPane = new JScrollPane(summaryArea);
        scrollPane.setPreferredSize(new Dimension(500, 130));
        scrollPane.setBorder(BorderFactory.createLineBorder(Theme.BORDER_TEAL));
        scrollPane.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel totalsPanel = new JPanel(new GridLayout(3, 2, 5, 4));
        totalsPanel.setBackground(Theme.BG_DARK);
        totalsPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 70));
        totalsPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        addTotalRow(totalsPanel, "Subtotal:", "₱" + String.format("%,.2f", subtotal), Theme.TEXT_WHITE);
        addTotalRow(totalsPanel, "VAT (12%):", "₱" + String.format("%,.2f", vat), Theme.TEXT_MUTED);
        addTotalRow(totalsPanel, "Grand Total:", "₱" + String.format("%,.2f", grandTotal), Theme.ACCENT_LIME);

        JLabel payLabel = new JLabel("Payment Method");
        payLabel.setFont(Theme.FONT_BODY_BOLD);
        payLabel.setForeground(Theme.ACCENT_LIME);
        payLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JComboBox<String> paymentBox = new JComboBox<>(new String[]{"Cash on Delivery", "E-Wallet (GCash / Maya)", "Credit / Debit Card"});
        paymentBox.setFont(Theme.FONT_BODY);
        paymentBox.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        paymentBox.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel detailLabel = new JLabel("Account / Reference Detail (not needed for COD):");
        detailLabel.setFont(Theme.FONT_SMALL);
        detailLabel.setForeground(Theme.TEXT_MUTED);
        detailLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JTextField detailField = new JTextField();
        detailField.setFont(Theme.FONT_BODY);
        detailField.setBackground(Theme.BG_PANEL);
        detailField.setForeground(Theme.TEXT_WHITE);
        detailField.setCaretColor(Theme.ACCENT_LIME);
        detailField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Theme.BORDER_TEAL),
                BorderFactory.createEmptyBorder(6, 10, 6, 10)
        ));
        detailField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        detailField.setAlignmentX(Component.LEFT_ALIGNMENT);
        detailField.setEnabled(false);

        paymentBox.addActionListener(e -> {
            String method = (String) paymentBox.getSelectedItem();
            boolean needsDetail = !"Cash on Delivery".equals(method);
            detailField.setEnabled(needsDetail);
            if (!needsDetail) detailField.setText("");
            detailLabel.setText(method.startsWith("E-Wallet")
                    ? "Enter E-Wallet Phone Number:"
                    : method.startsWith("Credit") ? "Enter Card Number:" : "Account / Reference Detail (not needed for COD):");
        });

        JLabel shipLabel = new JLabel("Shipping Option");
        shipLabel.setFont(Theme.FONT_BODY_BOLD);
        shipLabel.setForeground(Theme.ACCENT_LIME);
        shipLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JComboBox<String> shippingBox = new JComboBox<>(new String[]{"Door-to-Door Delivery", "Store Pickup"});
        shippingBox.setFont(Theme.FONT_BODY);
        shippingBox.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        shippingBox.setAlignmentX(Component.LEFT_ALIGNMENT);

        body.add(scrollPane);
        body.add(Box.createVerticalStrut(12));
        body.add(totalsPanel);
        body.add(Box.createVerticalStrut(16));
        body.add(payLabel);
        body.add(Box.createVerticalStrut(6));
        body.add(paymentBox);
        body.add(Box.createVerticalStrut(10));
        body.add(detailLabel);
        body.add(Box.createVerticalStrut(4));
        body.add(detailField);
        body.add(Box.createVerticalStrut(14));
        body.add(shipLabel);
        body.add(Box.createVerticalStrut(6));
        body.add(shippingBox);
        dialog.add(body, BorderLayout.CENTER);

        JPanel footer = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 12));
        footer.setBackground(Theme.BG_PANEL);

        JButton cancelBtn = Theme.createSecondaryButton("Cancel");
        JButton confirmBtn = Theme.createPrimaryButton("Confirm & Pay");

        cancelBtn.addActionListener(e -> dialog.dispose());
        confirmBtn.addActionListener(e -> {
            String method = (String) paymentBox.getSelectedItem();
            String shipping = (String) shippingBox.getSelectedItem();
            if (!"Cash on Delivery".equals(method) && detailField.getText().trim().isEmpty()) {
                Theme.showNotice(dialog, "Payment Failed", "Please enter your payment details for " + method + ".", true);
                return;
            }
            dialog.dispose();
            showOrderConfirmation(shop, method, shipping, subtotal, vat, grandTotal);
            shop.clearCart();
        });

        footer.add(cancelBtn);
        footer.add(confirmBtn);
        dialog.add(footer, BorderLayout.SOUTH);

        dialog.setVisible(true);
    }

    private static void showOrderConfirmation(SwiftStrideShop shop, String method, String shipping,
                                             double subtotal, double vat, double grandTotal) {
        JDialog receipt = new JDialog(shop.getFrame(), "SurgeFlex - Order Confirmed", true);
        receipt.setSize(470, 380);
        receipt.setLocationRelativeTo(shop.getFrame());
        receipt.setResizable(false);
        receipt.getContentPane().setBackground(Theme.BG_DARK);
        receipt.setLayout(new BorderLayout());

        JPanel header = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 14));
        header.setBackground(Theme.BG_PANEL);
        header.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, Theme.ACCENT_LIME));
        JLabel title = new JLabel("✓ Order Confirmed");
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setForeground(Theme.ACCENT_LIME);
        header.add(title);
        receipt.add(header, BorderLayout.NORTH);

        JPanel body = new JPanel();
        body.setBackground(Theme.BG_DARK);
        body.setLayout(new BoxLayout(body, BoxLayout.Y_AXIS));
        body.setBorder(BorderFactory.createEmptyBorder(20, 24, 16, 24));

        JLabel thanks = new JLabel("Thank you for shopping with SurgeFlex!");
        thanks.setFont(Theme.FONT_BODY_BOLD);
        thanks.setForeground(Theme.TEXT_WHITE);
        thanks.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel meta = new JPanel(new GridLayout(5, 2, 6, 8));
        meta.setBackground(Theme.BG_PANEL);
        meta.setBorder(BorderFactory.createEmptyBorder(14, 16, 14, 16));
        meta.setMaximumSize(new Dimension(Integer.MAX_VALUE, 180));
        meta.setAlignmentX(Component.LEFT_ALIGNMENT);

        addTotalRow(meta, "Payment Method:", method, Theme.TEXT_WHITE);
        addTotalRow(meta, "Shipping Option:", shipping, Theme.TEXT_WHITE);
        addTotalRow(meta, "Subtotal:", "₱" + String.format("%,.2f", subtotal), Theme.TEXT_MUTED);
        addTotalRow(meta, "VAT (12%):", "₱" + String.format("%,.2f", vat), Theme.TEXT_MUTED);
        addTotalRow(meta, "Grand Total Paid:", "₱" + String.format("%,.2f", grandTotal), Theme.ACCENT_LIME);

        body.add(thanks);
        body.add(Box.createVerticalStrut(14));
        body.add(meta);
        receipt.add(body, BorderLayout.CENTER);

        JPanel footer = new JPanel(new FlowLayout(FlowLayout.RIGHT, 18, 12));
        footer.setBackground(Theme.BG_PANEL);
        JButton doneBtn = Theme.createPrimaryButton("Continue Shopping");
        doneBtn.addActionListener(e -> receipt.dispose());
        footer.add(doneBtn);
        receipt.add(footer, BorderLayout.SOUTH);

        receipt.getRootPane().setDefaultButton(doneBtn);
        receipt.setVisible(true);
    }

    private static void addTotalRow(JPanel panel, String labelText, String valueText, Color color) {
        JLabel label = new JLabel(labelText);
        label.setFont(Theme.FONT_BODY_BOLD);
        label.setForeground(color);

        JLabel value = new JLabel(valueText, SwingConstants.RIGHT);
        value.setFont(Theme.FONT_BODY_BOLD);
        value.setForeground(color);

        panel.add(label);
        panel.add(value);
    }
}