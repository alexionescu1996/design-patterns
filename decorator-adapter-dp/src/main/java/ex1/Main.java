package ex1;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;

public class Main {

    public static void main(String[] args) {

        NotificationSender s1 = new EmailSender(new SMSSender(null));
        s1.send();
        System.out.println();

        NotificationSender f2 = new SMSSender(new EmailSender(null));
        f2.send();

        System.out.println();
        NotificationSender s3 = new SMSSender(new SMSSender(new SMSSender(null)));
        s3.send();
    }

    void useCaseInJDK() throws Exception {
        BufferedReader bufferedReader = new BufferedReader(
                new InputStreamReader(
                        new FileInputStream("")
                )
        );
    }
}
