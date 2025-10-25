package productinventory.Main;

import productinventory.Product.Product;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Nhập thông tin sản phẩm
        System.out.println("=== NHẬP THÔNG TIN SẢN PHẨM ===");
        System.out.print("Nhập ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Nhập tên sản phẩm: ");
        String name = sc.nextLine();

        System.out.print("Nhập đường dẫn hình ảnh: ");
        String thumbnail = sc.nextLine();

        System.out.print("Nhập giá sản phẩm: ");
        double price = sc.nextDouble();

        System.out.print("Nhập số lượng tồn kho: ");
        int qty = sc.nextInt();
        sc.nextLine();

        System.out.print("Nhập mô tả: ");
        String description = sc.nextLine();

        // Tạo đối tượng Product
        Product product = new Product(id, name, thumbnail, price, qty, description);

        // Hiển thị thông tin sản phẩm
        product.displayInfo();

        // Đặt hàng
        System.out.println("\n=== ĐẶT HÀNG ===");
        System.out.print("Nhập số lượng muốn đặt: ");
        int orderQty = sc.nextInt();

        if (product.checkAvailability(orderQty)) {
            double total = product.placeOrder(orderQty);
            System.out.println("Tổng tiền đơn hàng: $" + total);
        } else {
            System.out.println("❌ Số lượng đặt không hợp lệ hoặc không đủ hàng!");
        }

        // Hiển thị lại tồn kho sau đặt hàng
        System.out.println("\nSố lượng còn lại sau khi đặt: " + product.getQty());
        sc.close();
    }
}
