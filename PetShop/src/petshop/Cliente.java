package petshop;

public class Cliente {
	private String nome;
	private String telefone;
	
	Cliente(String nome, String telefone){
		System.out.println("Cliente criado!");
	}
	
	public String getNome(){
		return nome;
	}
	
	public void setNome(String nome){
		if (nome == null) return;
		this.nome = nome;
	}
	
	public String getTelefone() {
		return telefone;
	}
	
	public void setTelefone(String telefone) {
		this.telefone = telefone;
	}
	
	public void exibirInformacoes() {
		System.out.printf("Nome: %s\nTelefone: %s\n", nome, telefone);
	}
}
