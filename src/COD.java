public class COD extends BankAccount {

    // Attribut spécifique au certificat de dépôt
    int durationMonths; // durée du dépôt en mois

    // Constructeur : appelle le constructeur parent + initialise la durée
    public COD(String account, double balance, int durationMonths) {
        super(account, balance);
        this.durationMonths = durationMonths;
    }

    // Affiche les infos du certificat de dépôt
    public void afficherInfos() {
        super.afficherInfos();
        System.out.println("Durée du dépôt : " + durationMonths + " mois");
    }
}