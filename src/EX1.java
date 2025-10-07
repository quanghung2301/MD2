

import java.util.Scanner;


public class EX1 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        //Thông báo nhập
        System.out.println("Nhập vào tên khách hàng:");
        // Sử dụng các phương thức của Scanner lấy dữ liệu nhập lưu vào biến
        String customenrName = scanner.nextLine();
        System.out.println("Nhập vào tên sản phẩm:");
        String productName = scanner.nextLine();
        System.out.println("Nhập vào giá sản phẩm:");

        float price = Float.parseFloat(scanner.nextLine());
        System.out.println("Nhập vào số lượng sản phẩm:");

        int quantity = Integer.parseInt(scanner.nextLine());
        System.out.println("Bạn có phải là thành viên không (true|false):");

        boolean isMember = Boolean.parseBoolean(scanner.nextLine());


        System.out.println("Nhập vào địa chỉ khách hàng:");
        String address = scanner.nextLine();
        //Thực hiện tính toán các dữ liệu cần thiết
        float totalAmount = price * quantity;
        float vat = totalAmount * 0.08F;
        float discount = isMember ? totalAmount * 0.1F : 0;
        float paymentAmount = totalAmount - discount + vat;
        //Bước 3: In thông tin theo yêu cầu
         System.out.println("Tên khách hàng: " + customenrName);
        System.out.println("Sản phẩm: " + productName);
        System.out.println("Giá: " + price);
        System.out.println("Số lượng: " + quantity);
        System.out.printf("Thành tiền: %,.0f VND\n", totalAmount);
        System.out.printf("Giảm giá: %,.0f VND\n", discount);
        System.out.printf("Tiền vat: %,.0f VND\n", vat);
        System.out.printf("Tổng thanh toán: %,.0f VND\n", paymentAmount);
    }
}
