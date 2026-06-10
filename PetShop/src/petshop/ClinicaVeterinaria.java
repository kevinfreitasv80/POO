package petshop;

public class ClinicaVeterinaria {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		AtendivelNoEstetica[] filaEstetica = new AtendivelNoEstetica[1];
		
		filaEstetica[0] = new Cachorro("Alfred", "Batman", 2);
		// filaAtendimento[1] = new Gato("Garfield", 1, true);
		
		for (AtendivelNoEstetica animal : filaEstetica) {
			animal.darBanho();
			animal.cortarUnhas();
		}
	}

}
