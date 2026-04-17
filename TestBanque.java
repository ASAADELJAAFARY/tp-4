package SmartBank;

public class TestBanque {

	
	public static void main(String[] args) {
        Compte[] comptes = new Compte[4];
        
        comptes[0] = new CompteCourant("4981", "asaad", 1000, 0.04);
        comptes[1] = new CompteEpargne("556", "mohamed", 2000, 3.5);
        comptes[2] = new ComptePremium("327487", "hameza", 4000, 2000);
        comptes[3] = new CompteCourant("Ci8402", "ayoub", 300, 200);
      

        for (Compte c : comptes) {
            c.deposer(700);
            c.retirer(900);
            c.afficher();
        }
        
 
        
        for (Compte c : comptes) {
    	    if (c instanceof CompteEpargne) {
    	        System.out.println("Compte et trouvé :");
    	        c.afficher();
    	    }  
    	}  
        Compte c = new CompteEpargne("43841", "asaad", 1000, 0.04);
	    
	}   
	
}

	
        
	

	

