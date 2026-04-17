package SmartBank;

public class CompteEpargne extends Compte  {
	private double tauxInteret;
	
	
	public CompteEpargne(String numero, String titulaire,double solde,double tauxInteret) {
		
		super(numero,titulaire,solde);
		this.tauxInteret=tauxInteret;
		
	}
	public void calculerInteret() {
		this.solde=this.solde*(1+tauxInteret);
	}
	
	public void retirer(double montant) {
		if(montant <= solde)
			solde -= montant ;
		else 
			System.out.println("Retrait interdit : solde insuffisant");
	}
	
}
