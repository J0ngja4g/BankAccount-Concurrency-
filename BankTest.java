import java.util.ArrayList;

public class BankTest {
    public static void main(String[] args) {
        BankAccount a = new BankAccount();
        ArrayList<Thread> t = new ArrayList<>();
        int NUM_DEPOSITER = 3;
        int NUM_WITHDRAWER = 2 ;
        int VALUE = 100;
        int ROUND =1000;
        // สร้างคนฝาก
        for (int i = 0; i < NUM_DEPOSITER; i++) {
            Thread x = new Thread(new Depositer(a,VALUE,ROUND));
            t.add(x);
        }
        //ไม่ต้องส้รางคนถอนเพราะไม่ถอนเงิน
         for (int i = 0; i < NUM_WITHDRAWER; i++) {
            Thread x = new Thread(new Withdrawer(a,VALUE,ROUND));
            t.add(x);
        }
        //สั่งการทำงาน
        for(Thread thread : t){
            thread.start();
        }
        //จบการืำงาน กลับมาjoin
        try {
            for(Thread thread : t){
                thread.join();
            }
        } catch (Exception e) {
            System.out.println(e);
        }
        System.out.println("Expected Value :"+(NUM_DEPOSITER-NUM_WITHDRAWER)*VALUE*ROUND);
        System.out.println("Real Value : "+a.getBalance());
    }
}
