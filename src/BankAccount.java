public class BankAccount {

    // Attributs du compte bancaire
    String account; // numéro ou nom du compte
    double balance; // solde du compte

    // Constructeur : initialise le compte avec un numéro et un solde
    public BankAccount(String account, double balance) {
        this.account = account;
        this.balance = balance;
    }

    // Affiche les infos du compte
    public void afficherInfos() {
        System.out.println("Compte : " + account);
        System.out.println("Solde  : " + balance + " F CFA");
    }
}