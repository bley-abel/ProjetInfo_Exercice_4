public class Main {

    public static void main(String[] args) {

        // Compte Courant
        CheckingAccount checkingAccount = new CheckingAccount("CC-001", 1500.00, 500.00);
        // On accède et modifie les attributs hérités de BankAccount
        checkingAccount.account = "CC-001";
        checkingAccount.balance = 1500.00;

        System.out.println("=== Compte Courant ===");
        checkingAccount.afficherInfos();

        System.out.println(); // ligne vide pour la lisibilité

        // Compte Épargne
        SavingsAccount savingsAccount = new SavingsAccount("CE-002", 5000.00, 3.5);
        // Lecture des attributs hérités
        System.out.println("=== Compte Épargne ===");
        savingsAccount.afficherInfos();
        System.out.println("(account lu : " + savingsAccount.account + ")");
        System.out.println("(balance lue : " + savingsAccount.balance + " F CFA)");

        System.out.println();

        // Certificat de Dépôt
        COD cod = new COD("CD-003", 10000.00, 12);
        System.out.println("=== Certificat de Dépôt ===");
        cod.afficherInfos();
    }
}