
import java.util.Scanner;

public class EX2 {
    public static void main(String[] args) {

        //Hiển thị menu và thực hiện các chức năng theo menu
        Scanner scanner = new Scanner(System.in);

        int cntStudents = 0;
        float sumMark = 0;
        float minMark = 10;
        do {
            float maxMark = 0;
            System.out.println("********************MENU NHẬP ĐIỂM********************");
            System.out.println("1. Nhập điểm học viên");
            System.out.println("2. Hiển thị thống kê");
            System.out.println("3. Thoát");
            System.out.print("Lựa chọn của bạn: ");
            int choice = Integer.parseInt(scanner.nextLine());
            switch (choice) {
                case 1:
                    do {
                        System.out.println("Nhập điểm sinh viên:");
                        float mark = Float.parseFloat(scanner.nextLine());
                        if (mark == -1) {
                            break;
                        } else if (mark >= 0 && mark <= 10) {
                            //Thực hiện tiếp chức năng 1
                            if (mark < 5) {
                                System.out.println("Xếp loại: Yếu");
                            } else if (mark < 7) {
                                System.out.println("Xếp loại: Trung bình");
                            } else if (mark < 8) {
                                System.out.println("Xếp loại: Khá");
                            } else if (mark < 9) {
                                System.out.println("Xếp loại: Giỏi");
                            } else {
                                System.out.println("Xếp loại: Xuất sắc");
                            }

                            cntStudents++;
                            sumMark += mark;
                            if (minMark > mark) {
                                minMark = mark;
                            }
                            if (maxMark < mark) {
                                maxMark = mark;
                            }
                        } else {
                            System.err.println("Điểm sinh viên có giá trị từ 0-10, vui lòng nhập lại");
                        }
                    } while (true);
                    break;
                case 2:
                    if (cntStudents == 0) {
                        System.out.println("Chưa có dữ liệu");
                    } else {
                        System.out.printf("Tổng sinh viên: %d - Tổng điểm: %.1f - Điểm cao nhất: %.1f - Điểm thấp nhất: %.1f - Điểm TB: %.1f\n",
                                cntStudents, sumMark, maxMark, minMark, sumMark / cntStudents);

                    }
                    break;
                case 3:
                    System.exit(0);
                default:
                    System.err.println("Vui lòng chọn từ 1-3");
            }
        } while (true);

    }
}
