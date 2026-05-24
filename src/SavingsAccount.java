public class SavingsAccount extends BankAccount {

    // Attribut spécifique au compte épargne
    double interestRate; // taux d'intérêt annuel (en %)

    // Constructeur : appelle le constructeur parent + initialise le taux
    public SavingsAccount(String account, double balance, double interestRate) {
        super(account, balance);
        this.interestRate = interestRate;
    }

    // Affiche les infos du compte épargne
    public void afficherInfos() {
        super.afficherInfos();
        System.out.println("Taux d'intérêt : " + interestRate + " %");
    }
}