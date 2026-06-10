package petshop;

public class Cachorro extends Animal implements AtendivelNoEstetica {
	private String raca;
	
	private static int totalCachorros = 0;
	
	Cachorro(String nome, String raca, int idade){
		super(nome, idade);
		this.raca = raca;
		
		System.out.println("Cachorro criado!");
		totalCachorros++;
	}
	
	public static int getTotalCachorros() {
		return totalCachorros;
	}
	
	@Override
	public void emitirSom() {
		System.out.printf("O(a) %s diz: AU AU\n", nome);
	}
	
	public void setRaca(String raca) {
		this.raca = raca;
	}
	
	public String getRaca() {
		return raca;
	}
	
	public void exibirDados() {
		if (dono == null) {			
			System.out.println("Dono Inválido!");
			return;
		}
		
		String donoNome = dono.getNome(); 
		System.out.printf("Nome: %s\nRaça: %s\nIdade: %d\nFaminto: %b\nDono: %s\n", nome, raca, idade, faminto, donoNome);
	}
	
	@Override
	public void darBanho() {
		System.out.println("Dando banho no cachorro...");
	}
	
	@Override
	public void cortarUnhas() {
		System.out.println("Cortando as unhas do cachorro...");
	}
}
