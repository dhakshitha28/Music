import java.math.BigInteger;
import java.util.Scanner;

public class Main{
    public static void main(String[] args) {
        System.out.println("======Listener1=========");
        ListenerInterface listener1=new Listener();
        Scanner scanner=new Scanner(System.in);
        System.out.println("Enter the account type:");
        String aT=scanner.nextLine();
        listener1.setAccountType(aT);
        System.out.println("Enter the No of songs:");
        BigInteger s=new BigInteger(scanner.nextLine());
        listener1.setSongs(s.intValue());
        System.out.println("======Listener2=========");

        System.out.println("Enter the account type:");
        String accT=scanner.nextLine();
        System.out.println("Enter the No of songs:");
        BigInteger song=new BigInteger(scanner.nextLine());
        Listener listener2=new Listener(accT,song.intValue());

        if (listener1.getAccountType().equals("Free")){
            System.out.println("======Listener1=========");
            FreeAccountInterface free=new FreeAccount("asd1234",3,listener1);
            listener1.setFree(free);
            free.playSong();
        }
        else if (listener1.getAccountType().equals("Premium")) {
            System.out.println("======Listener1=========");
            PremiumAccountInterface premium=new PremiumAccount("dfg123",5,listener1);
            listener1.setPremium(premium);
            premium.playSong();

        }
        else {
            System.out.println("======Listener1=========");
            System.out.println("Account type not available");
        }
        if (listener2.getAccountType().equals("Free")){
            System.out.println("======Listener2=========");
            FreeAccountInterface free=new FreeAccount("asd1234",3,listener2);
            listener2.setFree(free);
            free.playSong();
        }
        else if (listener2.getAccountType().equals("Premium")) {
            System.out.println("======Listener2=========");
            PremiumAccountInterface premium=new PremiumAccount("dfg123",5,listener2);
            listener2.setPremium(premium);
            premium.playSong();

        }
        else {
            System.out.println("======Listener2=========");
            System.out.println("Account type not available");
        }

    }
}