import java.util.Scanner;

public class Transaction {
    private String transactionId;
    private String studentName;
    private String message;
    private double amount;

    public Transaction() {}

    public Transaction(String transactionId, String studentName, String message, double amount) {
        this.transactionId = transactionId;
        this.studentName = studentName;
        this.message = message;
        this.amount = amount;
    }
    public String getTransactionId() { return transactionId; }
    public String getStudentName() { return studentName; }
    public String getMessage() { return message; }
    public double getAmount() { return amount; }

    public void setStudentName(String studentName) { this.studentName = studentName; }
    public void setMessage(String message) { this.message = message; }
    public void setAmount(double amount) { this.amount = amount; }

    public void inputData(Scanner sc) {
        System.out.print("Nhập mã GD: ");
        transactionId = sc.nextLine();

        do {
            System.out.print("Nhập tên: ");
            studentName = sc.nextLine();
        } while (studentName.isEmpty());

        System.out.print("Nhập lời nhắn: ");
        message = sc.nextLine();

        do {
            System.out.print("Nhập số tiền: ");
            amount = Double.parseDouble(sc.nextLine());
        } while (amount <= 0);
    }

    public void displayData() {
        System.out.printf("%-10s | %-15s | %-20s | %.0f\n",
                transactionId, studentName, message, amount);
    }
}