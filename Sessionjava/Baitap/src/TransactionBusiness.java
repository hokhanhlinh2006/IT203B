import java.util.*;
import java.util.stream.Collectors;

public class TransactionBusiness {
    private List<Transaction> list = new ArrayList<>();

    // Hiển thị toàn bộ sao kê quỹ lớp
    public void displayAll() {
        if (list.isEmpty()) {
            System.out.println("Chưa có giao dịch!");
            return;
        }
        list.forEach(Transaction::displayData);
    }

    // Thêm giao dịch đóng góp mới
    public void add(Transaction t) {
        boolean exists = list.stream()
                .anyMatch(x -> x.getTransactionId().equals(t.getTransactionId()));

        if (exists) {
            System.out.println("Trùng mã!");
        } else {
            list.add(t);
        }
    }

    // Cập nhật thông tin giao dịch
    public void update(String id, Scanner sc) {
        Transaction t = list.stream()
                .filter(x -> x.getTransactionId().equals(id))
                .findFirst()
                .orElse(null);

        if (t == null) {
            System.out.println("Không tìm thấy!");
            return;
        }

        System.out.println("1. Sửa tên");
        System.out.println("2. Sửa lời nhắn");
        System.out.println("3. Sửa số tiền");

        int choice = Integer.parseInt(sc.nextLine());

        switch (choice) {
            case 1:
                System.out.print("Tên mới: ");
                t.setStudentName(sc.nextLine());
                break;

            case 2:
                System.out.print("Lời nhắn mới: ");
                t.setMessage(sc.nextLine());
                break;

            case 3:
                double money;
                do {
                    System.out.print("Tiền mới: ");
                    money = Double.parseDouble(sc.nextLine());
                } while (money <= 0);
                t.setAmount(money);
                break;

            default:
                System.out.println("Lựa chọn không hợp lệ!");
        }
    }

    // Xóa giao dịch
    public void delete(String id) {
        boolean removed = list.removeIf(x -> x.getTransactionId().equals(id));
        if (!removed) System.out.println("Không tìm thấy!");
    }

    // Tìm kiếm sao kê theo tên người đóng góp
    public void search(String name) {
        List<Transaction> result = list.stream()
                .filter(x -> x.getStudentName().toLowerCase().contains(name.toLowerCase()))
                .collect(Collectors.toList());

        if (result.isEmpty()) {
            System.out.println("Không tìm thấy!");
        } else {
            result.forEach(Transaction::displayData);
        }
    }

    // Sắp xếp sao kê giảm dần theo số tiền
    public void sort() {
        list.sort((a, b) -> Double.compare(b.getAmount(), a.getAmount()));
        System.out.println("Đã sắp xếp!");
    }

    // Lọc danh sách hội đam mê ẩm thực > 250k
    public void filterVIP() {
        list.stream()
                .filter(x -> x.getAmount() > 250000)
                .forEach(Transaction::displayData);
    }

    // sắp xếp sao kê giảm dần theo số tiền
    public void statistic() {
        double total = list.stream()
                .mapToDouble(Transaction::getAmount)
                .sum();

        Optional<Transaction> max = list.stream()
                .max(Comparator.comparing(Transaction::getAmount));

        System.out.println("Tổng số tiền: " + total);

        if (max.isPresent()) {
            System.out.println("Đóng nhiều nhất là: " + max.get().getStudentName());
        }
    }
}