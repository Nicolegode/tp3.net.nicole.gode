package nicolegode.infnet;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class Exercicio12 {
    public static void main(String[] args) throws Exception {
        // 12 a - GET todos os itens
        HttpURLConnection con = (HttpURLConnection) new URL("https://apichallenges.eviltester.com/simpleapi/items").openConnection();
        System.out.println("GET itens: " + con.getResponseCode());

        // b -  Gerar ISBN
        con = (HttpURLConnection) new URL("https://apichallenges.eviltester.com/simpleapi/randomisbn").openConnection();
        BufferedReader reader = new BufferedReader(new InputStreamReader(con.getInputStream()));
        String isbn = reader.readLine();
        reader.close();
        System.out.println("ISBN: " + isbn);

        // c - Criar item com POST
        con = (HttpURLConnection) new URL("https://apichallenges.eviltester.com/simpleapi/items").openConnection();
        con.setRequestMethod("POST");
        con.setRequestProperty("Content-Type", "application/json");
        con.setDoOutput(true);
        con.getOutputStream().write(("{'type': 'book', 'isbn13: '' + isbn + '', 'price': 5.99, 'numberinstock': 5}").getBytes());
        System.out.println("POST: " + con.getResponseCode());

        // d - Atualizar com PUT
        con = (HttpURLConnection) new URL("https://apichallenges.eviltester.com/simpleapi/items/" + isbn).openConnection();
        con.setRequestMethod("PUT");
        con.setRequestProperty("Content-Type", "application/json");
        con.setDoOutput(true);
        con.getOutputStream().write(("{'type': 'book', 'isbn13': '' + isbn + '', 'price': 9.99, 'numberinstock: 10}").getBytes());
        System.out.println("PUT: " + con.getResponseCode());

        // e - Remover item com DELET
        con = (HttpURLConnection) new URL("https://apichallenges.eviltester.com/simpleapi/items/" + isbn).openConnection();
        con.setRequestMethod("DELETE");
        System.out.println("DELETE: " + con.getResponseCode());
    }
}