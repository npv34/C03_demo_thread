import src.BankAccount;

public class App {
    public static void main(String[] args) {
       // Ví dụ rút tiền ngân hàng.
       /*
          Bạn A có 1 tài khoản ngân hàng có dư 1.000.000
          Bạn A có 1 người bạn rút hộ tiên ở cây ATM: 800.000
          đồng thời A thanh toán online 800.000
          Theo cách xử lý bình thường: 

          - Có 2 thread:
          + Thread 1 xử lý rút tiền
          + Thread 2 xử lý thanh toán online
       */
       BankAccount bankAccount = new BankAccount(800000);
       
       Thread thread1 = new Thread(bankAccount, "Rut tien");
       Thread thread2 = new Thread(bankAccount, "Thanh toán online");
       thread1.start();
       thread2.start();
      
    }
}
