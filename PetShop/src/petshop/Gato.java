package petshop;

public class Gato extends Animal {
	private boolean arranhaMoveis;
	
	private static int totalGatos = 0;
	
	Gato(String nome, int idade, boolean arranhaMoveis){
		super(nome, idade);
		
		this.arranhaMoveis = arranhaMoveis;
		
		System.out.println("Gato criado!");
		totalGatos++;
	}
	
	public static int getTotalGatos() {
		return totalGatos;
	}
	
	@Override
	public void emitirSom() {
		System.out.printf("O(a) %s diz: MIAU MIAU\n", nome);
	}
	
	public void exibirDados() {
		if (dono == null) {			
			System.out.println("Dono Inválido!");
			return;
		}
		
		String donoNome = dono.getNome();
		System.out.printf("Nome: %s\nArranha Móveis: %b\nIdade: %d\nFaminto: %b\nDono: %s\n", nome, arranhaMoveis, idade, faminto, donoNome);
	}
}
