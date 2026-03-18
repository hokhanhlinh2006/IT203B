import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TransactionBusiness service = new TransactionBusiness();

        while (true) {
            System.out.println("\n===== QUẢN LÝ QUỸ ẨM THỰC (SAO KÊ) =====");
            System.out.println("1. Hiển thị toàn bộ sao kê");
            System.out.println("2. Thêm giao dịch");
            System.out.println("3. Cập nhật giao dịch (theo mã)");
            System.out.println("4. Xóa giao dịch (theo mã)");
            System.out.println("5. Tìm kiếm theo tên");
            System.out.println("6. Lọc danh sách hôi đam mê ẩm thực >250k");
            System.out.println("7. Sắp xếp giảm dần theo tiền");
            System.out.println("8. Thống kê tổng quỹ và người đóng góp nhiều nhất ");
            System.out.println("9. Thoát");

            System.out.print("Lựa chọn của bạn: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    service.displayAll();
                    break;

                case 2:
                    Transaction t = new Transaction();
                    t.inputData(sc);
                    service.add(t);
                    break;

                case 3:
                    System.out.print("Nhập mã cần cập nhật: ");
                    String idUpdate = sc.nextLine();
                    service.update(idUpdate, sc);
                    break;

                case 4:
                    System.out.print("Nhập mã cần xóa: ");
                    service.delete(sc.nextLine());
                    break;

                case 5:
                    System.out.print("Nhập tên cần tìm: ");
                    service.search(sc.nextLine());
                    break;

                case 6:
                    service.filterVIP();
                    break;

                case 7:
                    service.sort();
                    break;

                case 8:
                    service.statistic();
                    break;

                case 9:
                    System.out.println("Thoát chương trình!");
                    return;
            }
        }
    }
}