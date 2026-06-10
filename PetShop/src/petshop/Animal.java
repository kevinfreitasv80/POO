package petshop;

public abstract class Animal {
	protected String nome;
	protected int idade;
	protected boolean faminto = true;
	protected Cliente dono;
	
	private static int quantAnimais = 0;
	
	Animal(String nome, int idade){
		this.nome = nome;
		this.idade = idade;
		
		quantAnimais++;
	}
	
	protected static int contarAnimais() {
		return quantAnimais;
	}
	
	protected String getNome() {
		return nome;
	}
	
	protected int getIdade() {
		return idade;
	}
	
	protected boolean getFaminto() {
		return faminto;
	}
	
	protected Cliente getDono() {
		return dono;
	}
	
	protected void setNome(String nome) {
		this.nome = nome;
	}
	
	protected void setIdade(int idade) {
		if (idade < 0) {
			System.out.println("Idade não pode ser negativa!");
			return;
		}
		
		this.idade = idade;
	}
	
	protected void setFaminto(boolean faminto) {
		this.faminto = faminto;
	}
	
	protected void setDono(Cliente dono) {
		this.dono = dono;
	}
	
	protected abstract void emitirSom();
	
	protected void comer() {
		if (!faminto) {
			faminto = !faminto;
			System.out.printf("O(a) %s comeu!", nome);
			return;
		}
		
		System.out.printf("%s já está satisfeito(a)", nome);
	}
}
