package src;

public class SendEmailThread extends Thread {
    private String email;

    public SendEmailThread(String email) {
        this.email = email;
    }

    public void run() {
        // code logic chay trong thread
        System.out.println("Email sending.......................");
        System.out.println("Email sended" + email);
    }
}
    