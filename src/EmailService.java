package src;

public class EmailService implements Runnable {

    private String email;

    public EmailService(String email) {
        this.email = email;
    }

    @Override
    public void run() {
        // code logic chay trong thread
        
        try {
            System.out.println("Email " + email + " sending.......................");
            Thread.sleep(3000); // giả lập mỗi hành động gửi email mất 3s
            System.out.println("Email sended " + email);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
       
    }


}
