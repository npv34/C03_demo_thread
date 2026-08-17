package src;

public class BankAccount implements Runnable {
    private int balance;
    private int amount;

    public BankAccount(int amount) {
        this.balance = 8000000;
        this.amount = amount;
    }

    @Override
    public void run() {
        withDraw(amount);
    }

    // sử dụng synchronized để đảm bảo không bị race condition
    public synchronized void withDraw(int amount) {
        // Kiem tra số tiền rút có thỏa mã <= số dư hay không?
        if (balance >= amount) {
            System.out.println(Thread.currentThread().getName() + " đang thực hiện");
            // giả sử hành động rút tiền mất 3s
            try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            balance -= amount;
            System.out.println("Hành động " + Thread.currentThread().getName() + " đã thực hiện xong");
            System.out.println("Số dư sau khi rút là: " + balance);
        } else {
            System.out.println("Hành động " + Thread.currentThread().getName() + " chưa thể thực hiện được");
            System.out.println("Không đủ tiền trong tài khoản");
        }
        
    }
    
}
