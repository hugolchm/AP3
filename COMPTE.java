

abstract public class COMPTE {
	protected int numero;
	protected float solde;
	protected String devise;
	protected CLIENT titulaire;
	
	public COMPTE(int numero, float solde, String devise, CLIENT titulaire) {
		super();
		this.numero = numero;
		this.solde = solde;
		this.devise = devise;
		this.titulaire = titulaire;
	}
	public int getNumero() {
		return numero;
	}
	public void setNumero(int numero) {
		this.numero = numero;
	}
	public float getSolde() {
		return solde;
	}
	public void setSolde(float solde) {
		this.solde = solde;
	}
	public String getDevise() {
		return devise;
	}
	public void setDevise(String devise) {
		this.devise = devise;
	}
	public CLIENT getTitulaire() {
		return titulaire;
	}
	public void setTitulaire(CLIENT titulaire) {
		this.titulaire = titulaire;
	}
	
	public void debiter(float montant)
	{
		solde=solde-montant;
	}
	public void crediter(float montant)
	{
		solde=solde+montant;
	}
	public String decrire() 
	{
		return "n� : "+numero+" - solde : "+solde+" "+devise;
	}
	


}
