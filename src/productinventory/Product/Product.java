package productinventory.Product;

public class Product {
    private int id;
    private String name;
    private String thumbnail;
    private double price;
    private int qty;
    private String description;

    // Constructor mặc định
    public Product() {
        this.id = 0;
        this.name = "Unknown";
        this.thumbnail = "N/A";
        this.price = 0.0;
        this.qty = 0;
        this.description = "No description";
    }

    // Constructor đầy đủ
    public Product(int id, String name, String thumbnail, double price, int qty, String description) {
        if (id < 0 || price < 0 || qty < 0) {
            throw new IllegalArgumentException("ID, Price và Quantity không được âm!");
        }
        this.id = id;
        this.name = name;
        this.thumbnail = thumbnail;
        this.price = price;
        this.qty = qty;
        this.description = description;
    }

    // Getters và Setters
    public int getId() { return id; }
    public void setId(int id) {
        if (id < 0) throw new IllegalArgumentException("ID không được âm");
        this.id = id;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getThumbnail() { return thumbnail; }
    public void setThumbnail(String thumbnail) { this.thumbnail = thumbnail; }

    public double getPrice() { return price; }
    public void setPrice(double price) {
        if (price < 0) throw new IllegalArgumentException("Price không được âm");
        this.price = price;
    }

    public int getQty() { return qty; }
    public void setQty(int qty) {
        if (qty < 0) throw new IllegalArgumentException("Quantity không được âm");
        this.qty = qty;
    }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    // Hiển thị thông tin sản phẩm
    public void displayInfo() {
        System.out.println("=== PRODUCT INFORMATION ===");
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Thumbnail: " + thumbnail);
        System.out.println("Price: $" + price);
        System.out.println("Quantity in stock: " + qty);
        System.out.println("Description: " + description);
        System.out.println("============================");
    }

    // Kiểm tra số lượng có đủ để đặt hàng không
    public boolean checkAvailability(int orderQty) {
        return orderQty > 0 && orderQty <= qty;
    }

    // Đặt hàng và trả về tổng giá trị đơn hàng
    public double placeOrder(int orderQty) {
        if (!checkAvailability(orderQty)) {
            System.out.println("❌ Không đủ hàng để đặt!");
            return 0;
        }
        qty -= orderQty;
        double total = orderQty * price;
        System.out.println("✅ Đặt hàng thành công! Tổng tiền: $" + total);
        return total;
    }
}
