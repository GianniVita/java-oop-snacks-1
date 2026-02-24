import java.util.Scanner;

public class appStudente {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        System.out.println("inserisci nome:");
        String nome = scanner.nextLine();

        System.out.println("inserisci cognome:");
        String cognome = scanner.nextLine();

        System.out.println("inserisci età:");
        int eta = Integer.parseInt(scanner.nextLine());

        Studente studente = new Studente(nome, cognome, eta);
        System.out.println("your BIO: " + studente.getDescrizione());

        scanner.close();
    }
}
