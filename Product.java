public class Product {
    public final String name;
    public final double price;
    public final String imagePath;
    public final String category;    // Shoes, Apparel, Accessories
    public final String subCategory; // Tops, Bottoms, or empty
    public final String description;

    public Product(String name, double price, String imagePath, String category, String subCategory, String description) {
        this.name = name;
        this.price = price;
        this.imagePath = imagePath;
        this.category = category;
        this.subCategory = subCategory;
        this.description = description;
    }

    public static class CartItem {
        public final Product product;
        public final String size;
        public final String color;

        public CartItem(Product product, String size, String color) {
            this.product = product;
            this.size = size;
            this.color = color;
        }

        @Override
        public String toString() {
            return product.name + " - ₱" + String.format("%,.2f", product.price)
                    + "\n  (Size: " + size + ", Color: " + color + ")";
        }
    }
}
