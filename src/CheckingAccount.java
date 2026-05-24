public class CheckingAccount extends BankAccount {

    // Attribut spécifique au compte courant
    double limit; // limite de découvert autorisée

    // Constructeur : appelle le constructeur parent + initialise la limite
    public CheckingAccount(String account, double balance, double limit) {
        super(account, balance); // appel au constructeur de BankAccount
        this.limit = limit;
    }

    // Affiche les infos du compte courant
    public void afficherInfos() {
        super.afficherInfos(); // réutilise la méthode du parent
        System.out.println("Limite de découvert : " + limit + " F CFA");
    }
}