
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


import java.util.Scanner;
public class EX3 {



        public static void main(String[] args) {

            Scanner scanner = new Scanner(System.in);

            // Lưu danh sách lương (triệu VND) để tính thưởng theo bậc
            List<Double> salaries = new ArrayList<>();

            // Biến thống kê
            int cntEmployees = 0;
            double sumSalary = 0.0;
            double minSalary = 500000000; // vì lương hợp lệ tối đa 500 triệu
            double maxSalary = 0.0;

            do {
                System.out.println("***************MENU NHẬP LƯƠNG***************");
                System.out.println("1. Nhập lương nhân viên");
                System.out.println("2. Hiển thị thống kê");
                System.out.println("3. Tính tổng số tiền thưởng cho nhân viên");
                System.out.println("4. Thoát");
                System.out.print("Lựa chọn của bạn: ");

                int choice;
                try {
                    choice = Integer.parseInt(scanner.nextLine());
                } catch (NumberFormatException e) {
                    System.err.println("Vui lòng nhập số từ 1-4.");
                    continue; // dùng continue để quay lại menu
                }

                switch (choice) {
                    case 1:
                        // Nhập lương liên tục đến khi nhập -1
                        do {
                            System.out.print("Nhập lương nhân viên (triệu VND) [-1 để dừng]: ");
                            double salary;
                            try {
                                salary = Double.parseDouble(scanner.nextLine());
                            } catch (NumberFormatException e) {
                                System.err.println("Giá trị không hợp lệ, vui lòng nhập số.");
                                continue; // yêu cầu nhập lại
                            }

                            if (salary == -1) {
                                // kết thúc nhập
                                break;
                            } else if (salary >= 0 && salary <= 500000000) {
                                // Phân loại thu nhập
                                if (salary < 5000000) {
                                    System.out.println("Phân loại: Thu nhập thấp");
                                } else if (salary < 15000000) {
                                    System.out.println("Phân loại: Thu nhập trung bình");
                                } else if (salary < 50000000) {
                                    System.out.println("Phân loại: Thu nhập khá");
                                } else {
                                    System.out.println("Phân loại: Thu nhập cao");
                                }

                                // Cập nhật thống kê
                                salaries.add(salary);
                                cntEmployees++;
                                sumSalary += salary;
                                if (salary < minSalary) minSalary = salary;
                                if (salary > maxSalary) maxSalary = salary;

                            } else {
                                System.err.println("Lương phải từ 0 đến 500 (triệu VND). Vui lòng nhập lại.");
                                // tiếp tục vòng lặp nhập
                            }
                        } while (true);
                        break;

                    case 2:
                        // Hiển thị thống kê
                        if (cntEmployees == 0) {
                            System.out.println("Chưa có dữ liệu");
                        } else {
                            double avg = sumSalary / cntEmployees;
                            System.out.printf(
                                    "Số nhân viên: %d\nLương TB: %.2f triệu\nLương cao nhất: %.2f triệu\nLương thấp nhất: %.2f triệu\nTổng tiền lương: %.2f triệu\n",
                                    cntEmployees, avg, maxSalary, minSalary, sumSalary
                            );
                        }
                        break;

                    case 3:
                        // Tính tổng tiền thưởng theo bậc
                        if (cntEmployees == 0) {
                            System.out.println("Chưa có dữ liệu");
                        } else {
                            double totalBonus = 0.0;
                            for (double s : salaries) {
                                double rate;
                                if (s < 5000000) rate = 0.05;             // 0-<5
                                else if (s < 15000000) rate = 0.10;        // 5-<15
                                else if (s < 50000000) rate = 0.15;        // 15-<50
                                else if (s <= 100000000) rate = 0.20;      // 50-<=100
                                else rate = 0.25;                    // >100
                                totalBonus += s * rate;
                            }
                            System.out.printf("Tổng số tiền thưởng: %.2f triệu VND\n", totalBonus);
                        }
                        break;

                    case 4:
                        System.out.println("Kết thúc chương trình. Tạm biệt!");
                        System.exit(0);
                        return; // phòng hờ

                    default:
                        System.err.println("Vui lòng chọn từ 1-4.");
                }
            } while (true);
        }


}
