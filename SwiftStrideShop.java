import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class SwiftStrideShop {
    private boolean isLoggedIn = false;
    private String currentUser = "";

    private JFrame frame;
    private JButton loginButton;
    private JLabel userBadge;
    private JPanel productGridContainer;
    private JPanel cartItemsPanel;
    private JLabel cartCountBadge;
    private JLabel totalLabel;
    private JTextField searchField;

    private JButton shoesBtn, apparelBtn, accessoriesBtn;
    private String activeCategory = "Shoes";

    private final List<Product> allProducts = ProductCatalog.getAllProducts();
    private final List<Product.CartItem> cartItems = new ArrayList<>();
    private double totalAmount = 0;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(SwiftStrideShop::new);
    }

    public SwiftStrideShop() {
        createAndShowGUI();
    }

    public JFrame getFrame() {
        return frame;
    }

    public void createAndShowGUI() {
        frame = new JFrame("SurgeFlex - Online Sportswear Shop");
        frame.setSize(1260, 780);
        frame.setMinimumSize(new Dimension(1040, 650));
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.getContentPane().setBackground(Theme.BG_DARK);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(Theme.BG_DARK);

        mainPanel.add(createHeader(), BorderLayout.NORTH);
        mainPanel.add(createCartPanel(), BorderLayout.EAST);

        productGridContainer = new JPanel(new BorderLayout());
        productGridContainer.setBackground(Theme.BG_DARK);
        productGridContainer.setBorder(BorderFactory.createEmptyBorder(10, 15, 15, 10));
        mainPanel.add(productGridContainer, BorderLayout.CENTER);

        frame.add(mainPanel);
        renderProducts("Shoes", "");
        renderCartItems();
        frame.setVisible(true);
    }

    private JPanel createHeader() {
        JPanel mainHeader = new JPanel(new BorderLayout());
        mainHeader.setBackground(Theme.BG_PANEL);
        mainHeader.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, Theme.BORDER_TEAL));

        JPanel topRow = new JPanel(new BorderLayout());
        topRow.setBackground(Theme.BG_PANEL);
        topRow.setBorder(BorderFactory.createEmptyBorder(14, 24, 10, 24));

        JPanel brandBox = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 0));
        brandBox.setOpaque(false);
        ImageIcon logo = Theme.loadScaledIcon("IMG/shop_logo.png", 60, 60);
        if (logo != null) brandBox.add(new JLabel(logo));

        JPanel textBox = new JPanel();
        textBox.setLayout(new BoxLayout(textBox, BoxLayout.Y_AXIS));
        textBox.setOpaque(false);
        JLabel shopName = new JLabel("SurgeFlex");
        shopName.setFont(Theme.FONT_BRAND);
        shopName.setForeground(Theme.ACCENT_LIME);
        JLabel subtitle = new JLabel("Your One-Stop Shop for Sportswear");
        subtitle.setFont(Theme.FONT_SUBTITLE);
        subtitle.setForeground(Theme.TEXT_WHITE);
        textBox.add(shopName);
        textBox.add(subtitle);
        brandBox.add(textBox);

        JPanel authBox = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 10));
        authBox.setOpaque(false);
        userBadge = new JLabel("Guest");
        userBadge.setFont(Theme.FONT_BODY_BOLD);
        userBadge.setForeground(Theme.TEXT_MUTED);

        loginButton = Theme.createPrimaryButton("Login / Create Account");
        loginButton.addActionListener(e -> {
            if (isLoggedIn) {
                int confirm = JOptionPane.showConfirmDialog(frame, "Sign out of " + currentUser + "?", "Sign Out", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    setLoggedIn(false, "");
                    Theme.showNotice(frame, "Signed Out", "You have successfully signed out.", false);
                }
            } else {
                new LoginShop(this).openAuthWindow();
            }
        });
        authBox.add(userBadge);
        authBox.add(loginButton);

        topRow.add(brandBox, BorderLayout.WEST);
        topRow.add(authBox, BorderLayout.EAST);

        JPanel navRow = new JPanel(new BorderLayout());
        navRow.setBackground(Theme.BG_DARK);
        navRow.setBorder(BorderFactory.createEmptyBorder(10, 24, 10, 24));

        JPanel categoryPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        categoryPanel.setOpaque(false);
        shoesBtn = Theme.createPrimaryButton("Footwear");
        apparelBtn = Theme.createSecondaryButton("Apparel");
        accessoriesBtn = Theme.createSecondaryButton("Accessories");

        shoesBtn.addActionListener(e -> switchCategory("Shoes"));
        apparelBtn.addActionListener(e -> switchCategory("Apparel"));
        accessoriesBtn.addActionListener(e -> switchCategory("Accessories"));

        categoryPanel.add(shoesBtn);
        categoryPanel.add(apparelBtn);
        categoryPanel.add(accessoriesBtn);

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        searchPanel.setOpaque(false);
        searchField = new JTextField(20);
        searchField.setFont(Theme.FONT_BODY);
        searchField.setBackground(Theme.BG_PANEL);
        searchField.setForeground(Theme.TEXT_WHITE);
        searchField.setCaretColor(Theme.ACCENT_LIME);
        searchField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Theme.BORDER_TEAL),
                BorderFactory.createEmptyBorder(6, 10, 6, 10)
        ));
        JButton searchBtn = Theme.createSecondaryButton("Search");
        searchBtn.addActionListener(e -> renderProducts(activeCategory, searchField.getText().trim()));
        searchField.addActionListener(e -> renderProducts(activeCategory, searchField.getText().trim()));

        searchPanel.add(searchField);
        searchPanel.add(searchBtn);

        navRow.add(categoryPanel, BorderLayout.WEST);
        navRow.add(searchPanel, BorderLayout.EAST);

        mainHeader.add(topRow, BorderLayout.NORTH);
        mainHeader.add(navRow, BorderLayout.SOUTH);
        return mainHeader;
    }

    private void switchCategory(String category) {
        activeCategory = category;
        searchField.setText("");
        styleCategoryButton(shoesBtn, "Shoes".equals(category));
        styleCategoryButton(apparelBtn, "Apparel".equals(category));
        styleCategoryButton(accessoriesBtn, "Accessories".equals(category));
        renderProducts(category, "");
    }

    private void styleCategoryButton(JButton btn, boolean active) {
        btn.setBackground(active ? Theme.ACCENT_LIME : Theme.BTN_TEAL);
        btn.setForeground(active ? Theme.BG_DARK : Theme.TEXT_WHITE);
    }

    private JPanel createCartPanel() {
        JPanel cartBox = new JPanel(new BorderLayout(0, 10));
        cartBox.setPreferredSize(new Dimension(320, 0));
        cartBox.setBackground(Theme.BG_PANEL);
        cartBox.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 2, 0, 0, Theme.BORDER_TEAL),
                BorderFactory.createEmptyBorder(16, 14, 16, 14)
        ));

        JPanel cartHeader = new JPanel(new BorderLayout());
        cartHeader.setOpaque(false);
        JLabel cartTitle = new JLabel("Shopping Cart");
        cartTitle.setFont(Theme.FONT_TITLE);
        cartTitle.setForeground(Theme.ACCENT_LIME);

        cartCountBadge = new JLabel("0 items");
        cartCountBadge.setFont(Theme.FONT_SMALL);
        cartCountBadge.setForeground(Theme.TEXT_MUTED);

        cartHeader.add(cartTitle, BorderLayout.WEST);
        cartHeader.add(cartCountBadge, BorderLayout.EAST);
        cartBox.add(cartHeader, BorderLayout.NORTH);

        cartItemsPanel = new JPanel();
        cartItemsPanel.setLayout(new BoxLayout(cartItemsPanel, BoxLayout.Y_AXIS));
        cartItemsPanel.setBackground(Theme.BG_DARK);
        cartItemsPanel.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));

        JScrollPane scroll = new JScrollPane(cartItemsPanel);
        scroll.setBorder(BorderFactory.createLineBorder(Theme.BORDER_TEAL));
        scroll.getVerticalScrollBar().setUnitIncrement(12);
        cartBox.add(scroll, BorderLayout.CENTER);

        JPanel footer = new JPanel();
        footer.setLayout(new BoxLayout(footer, BoxLayout.Y_AXIS));
        footer.setOpaque(false);

        totalLabel = new JLabel("Total: ₱0.00");
        totalLabel.setFont(new Font("Arial", Font.BOLD, 17));
        totalLabel.setForeground(Theme.TEXT_WHITE);
        totalLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JButton checkoutButton = Theme.createPrimaryButton("Proceed to Checkout");
        checkoutButton.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
        checkoutButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        checkoutButton.addActionListener(e -> {
            if (isLoggedIn) {
                Checkout.handleCheckout(this);
            } else {
                Theme.showNotice(frame, "Login Required", "Please login or create an account to checkout.", true);
                new LoginShop(this).openAuthWindow();
            }
        });

        JButton clearButton = Theme.createSecondaryButton("Clear Cart");
        clearButton.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        clearButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        clearButton.addActionListener(e -> clearCart());

        footer.add(totalLabel);
        footer.add(Box.createVerticalStrut(10));
        footer.add(checkoutButton);
        footer.add(Box.createVerticalStrut(8));
        footer.add(clearButton);

        cartBox.add(footer, BorderLayout.SOUTH);
        return cartBox;
    }

    private void renderCartItems() {
        cartItemsPanel.removeAll();

        if (cartItems.isEmpty()) {
            JLabel empty = new JLabel("<html><div style='text-align:center;'>Your cart is empty.<br>Select size & color to add gear.</div></html>", SwingConstants.CENTER);
            empty.setFont(Theme.FONT_SMALL);
            empty.setForeground(Theme.TEXT_MUTED);
            empty.setAlignmentX(Component.CENTER_ALIGNMENT);
            cartItemsPanel.add(Box.createVerticalGlue());
            cartItemsPanel.add(empty);
            cartItemsPanel.add(Box.createVerticalGlue());
        } else {
            for (int i = 0; i < cartItems.size(); i++) {
                final int index = i;
                Product.CartItem item = cartItems.get(i);

                JPanel row = new JPanel(new BorderLayout(8, 2));
                row.setBackground(Theme.CARD_BG);
                row.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(Theme.BORDER_TEAL, 1),
                        BorderFactory.createEmptyBorder(8, 8, 8, 8)
                ));
                row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 76));

                ImageIcon thumb = Theme.loadScaledIcon(item.product.imagePath, 42, 42);
                if (thumb != null) {
                    JLabel img = new JLabel(thumb);
                    img.setOpaque(true);
                    img.setBackground(Color.WHITE);
                    row.add(img, BorderLayout.WEST);
                }

                JPanel details = new JPanel();
                details.setLayout(new BoxLayout(details, BoxLayout.Y_AXIS));
                details.setOpaque(false);

                JLabel name = new JLabel(item.product.name);
                name.setFont(Theme.FONT_SMALL);
                name.setForeground(Theme.TEXT_WHITE);

                JLabel meta = new JLabel(item.size + " • " + item.color);
                meta.setFont(new Font("Arial", Font.PLAIN, 11));
                meta.setForeground(Theme.TEXT_MUTED);

                JLabel price = new JLabel("₱" + String.format("%,.2f", item.product.price));
                price.setFont(Theme.FONT_SMALL);
                price.setForeground(Theme.ACCENT_LIME);

                details.add(name);
                details.add(meta);
                details.add(price);
                row.add(details, BorderLayout.CENTER);

                JButton removeBtn = new JButton("×");
                removeBtn.setFont(new Font("Arial", Font.BOLD, 14));
                removeBtn.setForeground(Theme.TEXT_WHITE);
                removeBtn.setBackground(Theme.BTN_TEAL);
                removeBtn.setFocusPainted(false);
                removeBtn.setMargin(new Insets(2, 6, 2, 6));
                removeBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
                removeBtn.addActionListener(e -> removeCartItem(index));
                row.add(removeBtn, BorderLayout.EAST);

                cartItemsPanel.add(row);
                cartItemsPanel.add(Box.createVerticalStrut(8));
            }
        }

        cartCountBadge.setText(cartItems.size() + (cartItems.size() == 1 ? " item" : " items"));
        totalLabel.setText("Total: ₱" + String.format("%,.2f", totalAmount));
        cartItemsPanel.revalidate();
        cartItemsPanel.repaint();
    }

    private void removeCartItem(int index) {
        if (index < 0 || index >= cartItems.size()) return;
        Product.CartItem removed = cartItems.remove(index);
        totalAmount = Math.max(0, totalAmount - removed.product.price);
        renderCartItems();
    }

    private void renderProducts(String category, String query) {
        productGridContainer.removeAll();
        String q = query.toLowerCase();

        JPanel grid = new JPanel(new GridLayout(0, 4, 14, 14));
        grid.setBackground(Theme.BG_DARK);

        int count = 0;
        for (Product p : allProducts) {
            if (p.category.equals(category) && (q.isEmpty() || p.name.toLowerCase().contains(q))) {
                grid.add(createProductCard(p));
                count++;
            }
        }

        if (count == 0) {
            JLabel empty = new JLabel("No products found matching \"" + query + "\".", SwingConstants.CENTER);
            empty.setFont(Theme.FONT_TITLE);
            empty.setForeground(Theme.TEXT_MUTED);
            productGridContainer.add(empty, BorderLayout.CENTER);
        } else {
            JScrollPane scrollPane = new JScrollPane(grid);
            scrollPane.setBorder(null);
            scrollPane.getVerticalScrollBar().setUnitIncrement(16);
            scrollPane.getViewport().setBackground(Theme.BG_DARK);
            productGridContainer.add(scrollPane, BorderLayout.CENTER);
        }

        productGridContainer.revalidate();
        productGridContainer.repaint();
    }

    private JPanel createProductCard(Product p) {
        JPanel card = new JPanel(new BorderLayout(0, 8));
        card.setBackground(Theme.CARD_BG);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Theme.BORDER_TEAL, 1),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));

        JLabel imgLabel = new JLabel("", SwingConstants.CENTER);
        imgLabel.setPreferredSize(new Dimension(160, 140));
        imgLabel.setOpaque(true);
        imgLabel.setBackground(Color.WHITE);
        ImageIcon icon = Theme.loadScaledIcon(p.imagePath, 140, 140);
        if (icon != null) imgLabel.setIcon(icon);
        card.add(imgLabel, BorderLayout.NORTH);

        JPanel info = new JPanel();
        info.setLayout(new BoxLayout(info, BoxLayout.Y_AXIS));
        info.setOpaque(false);

        JLabel nameLabel = new JLabel("<html><div style='text-align:center;'>" + p.name + "</div></html>", SwingConstants.CENTER);
        nameLabel.setFont(Theme.FONT_BODY_BOLD);
        nameLabel.setForeground(Theme.TEXT_WHITE);
        nameLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel priceLabel = new JLabel("₱" + String.format("%,.2f", p.price));
        priceLabel.setFont(new Font("Arial", Font.BOLD, 15));
        priceLabel.setForeground(Theme.ACCENT_LIME);
        priceLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JPanel btnRow = new JPanel(new FlowLayout(FlowLayout.CENTER, 6, 4));
        btnRow.setOpaque(false);

        JButton addBtn = Theme.createPrimaryButton("Add to Cart");
        addBtn.setBorder(BorderFactory.createEmptyBorder(7, 12, 7, 12));
        addBtn.addActionListener(e -> openProductOptions(p));

        JButton infoBtn = Theme.createSecondaryButton("Info");
        infoBtn.setBorder(BorderFactory.createEmptyBorder(7, 10, 7, 10));
        infoBtn.addActionListener(e -> openProductInfoDialog(p));

        btnRow.add(addBtn);
        btnRow.add(infoBtn);

        info.add(nameLabel);
        info.add(Box.createVerticalStrut(4));
        info.add(priceLabel);
        info.add(Box.createVerticalStrut(6));
        info.add(btnRow);

        card.add(info, BorderLayout.CENTER);
        return card;
    }

    private void openProductInfoDialog(Product p) {
        JDialog dialog = new JDialog(frame, p.name + " - Details", true);
        dialog.setSize(460, 420);
        dialog.setLocationRelativeTo(frame);
        dialog.setResizable(false);
        dialog.getContentPane().setBackground(Theme.BG_DARK);
        dialog.setLayout(new BorderLayout());

        JPanel header = new JPanel(new FlowLayout(FlowLayout.LEFT, 18, 12));
        header.setBackground(Theme.BG_PANEL);
        header.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, Theme.BORDER_TEAL));
        JLabel title = new JLabel(p.name);
        title.setFont(new Font("Arial", Font.BOLD, 18));
        title.setForeground(Theme.ACCENT_LIME);
        header.add(title);
        dialog.add(header, BorderLayout.NORTH);

        JPanel body = new JPanel(new BorderLayout(16, 12));
        body.setBackground(Theme.BG_DARK);
        body.setBorder(BorderFactory.createEmptyBorder(18, 20, 14, 20));

        JLabel img = new JLabel("", SwingConstants.CENTER);
        img.setPreferredSize(new Dimension(150, 150));
        img.setOpaque(true);
        img.setBackground(Color.WHITE);
        img.setBorder(BorderFactory.createLineBorder(Theme.BORDER_TEAL, 1));
        ImageIcon icon = Theme.loadScaledIcon(p.imagePath, 136, 136);
        if (icon != null) img.setIcon(icon);
        body.add(img, BorderLayout.WEST);

        JTextArea descArea = new JTextArea(p.description);
        descArea.setEditable(false);
        descArea.setLineWrap(true);
        descArea.setWrapStyleWord(true);
        descArea.setFont(Theme.FONT_BODY);
        descArea.setBackground(Theme.BG_PANEL);
        descArea.setForeground(Theme.TEXT_WHITE);
        descArea.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Theme.BORDER_TEAL, 1),
                BorderFactory.createEmptyBorder(14, 14, 14, 14)
        ));
        body.add(descArea, BorderLayout.CENTER);
        dialog.add(body, BorderLayout.CENTER);

        JPanel footer = new JPanel(new FlowLayout(FlowLayout.RIGHT, 14, 12));
        footer.setBackground(Theme.BG_PANEL);
        JButton closeBtn = Theme.createSecondaryButton("Close");
        JButton addBtn = Theme.createPrimaryButton("Select Size & Color");
        closeBtn.addActionListener(e -> dialog.dispose());
        addBtn.addActionListener(e -> {
            dialog.dispose();
            openProductOptions(p);
        });
        footer.add(closeBtn);
        footer.add(addBtn);
        dialog.add(footer, BorderLayout.SOUTH);

        dialog.setVisible(true);
    }

    private void openProductOptions(Product p) {
        if (!isLoggedIn) {
            Theme.showNotice(frame, "Login Required", "Please Login / Create Account to add items to the cart.", true);
            new LoginShop(this).openAuthWindow();
            return;
        }

        JDialog dialog = new JDialog(frame, "Select Options - " + p.name, true);
        dialog.setSize(400, 320);
        dialog.setLocationRelativeTo(frame);
        dialog.getContentPane().setBackground(Theme.BG_DARK);
        dialog.setLayout(new BorderLayout());

        JPanel panel = new JPanel();
        panel.setBackground(Theme.BG_DARK);
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 28, 20, 28));

        JLabel title = new JLabel(p.name + "  (₱" + String.format("%,.2f", p.price) + ")");
        title.setFont(Theme.FONT_BODY_BOLD);
        title.setForeground(Theme.ACCENT_LIME);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JComboBox<String> sizeBox = new JComboBox<>(new String[]{"Small", "Medium", "Large", "Extra Large"});
        sizeBox.setFont(Theme.FONT_BODY);
        sizeBox.setMaximumSize(new Dimension(260, 36));
        sizeBox.setAlignmentX(Component.CENTER_ALIGNMENT);

        JPanel colorPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        colorPanel.setOpaque(false);
        String[] colors = {"Red", "Blue", "Yellow", "Black", "White"};
        String[] hexes = {"#cc0000", "#2986cc", "#f5f10e", "#000000", "#FFFFFF"};
        String[] selectedColor = {""};

        for (int i = 0; i < colors.length; i++) {
            JButton cb = new JButton();
            cb.setPreferredSize(new Dimension(34, 34));
            cb.setBackground(Color.decode(hexes[i]));
            cb.setBorder(BorderFactory.createLineBorder(Color.GRAY, 2));
            cb.setFocusPainted(false);
            cb.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            int idx = i;
            cb.addActionListener(e -> {
                selectedColor[0] = colors[idx];
                for (Component c : colorPanel.getComponents()) {
                    ((JButton) c).setBorder(BorderFactory.createLineBorder(Color.GRAY, 2));
                }
                cb.setBorder(BorderFactory.createLineBorder(Theme.ACCENT_LIME, 3));
            });
            colorPanel.add(cb);
        }

        JButton confirmBtn = Theme.createPrimaryButton("Confirm & Add");
        confirmBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        confirmBtn.addActionListener(e -> {
            if (selectedColor[0].isEmpty()) {
                Theme.showNotice(dialog, "Color Required", "Please select a color.", true);
                return;
            }
            Product.CartItem item = new Product.CartItem(p, (String) sizeBox.getSelectedItem(), selectedColor[0]);
            cartItems.add(item);
            totalAmount += p.price;
            renderCartItems();
            dialog.dispose();
        });

        panel.add(title);
        panel.add(Box.createVerticalStrut(18));
        JLabel sLabel = new JLabel("Size:");
        sLabel.setForeground(Theme.TEXT_WHITE);
        sLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(sLabel);
        panel.add(Box.createVerticalStrut(6));
        panel.add(sizeBox);
        panel.add(Box.createVerticalStrut(16));
        JLabel cLabel = new JLabel("Color:");
        cLabel.setForeground(Theme.TEXT_WHITE);
        cLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(cLabel);
        panel.add(Box.createVerticalStrut(6));
        panel.add(colorPanel);
        panel.add(Box.createVerticalStrut(20));
        panel.add(confirmBtn);

        dialog.add(panel, BorderLayout.CENTER);
        dialog.setVisible(true);
    }

    public String getCartDetails() {
        if (cartItems.isEmpty()) return "";
        StringBuilder sb = new StringBuilder();
        for (Product.CartItem item : cartItems) {
            sb.append(item.toString()).append("\n\n");
        }
        return sb.toString().trim();
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void clearCart() {
        cartItems.clear();
        totalAmount = 0;
        renderCartItems();
    }

    public void setLoggedIn(boolean loggedIn, String username) {
        this.isLoggedIn = loggedIn;
        this.currentUser = username;
        userBadge.setText(loggedIn ? "Signed in: " + username : "Guest");
        loginButton.setText(loggedIn ? "Sign Out" : "Login / Create Account");
    }
}