package nicolegode.infnet;

import java.net.HttpURLConnection;
import java.net.URL;

public class Exercicio11 {
    public static void main(String[] args) throws Exception {
        HttpURLConnection con = (HttpURLConnection) new URL("https://apichallenges.eviltester.com/sim/entities").openConnection();
        con.setRequestMethod("OPTIONS");

        System.out.println("Status: " + con.getResponseCode());
        System.out.println("Métodos permitidos: " + con.getHeaderField("Allow"));
    }
}