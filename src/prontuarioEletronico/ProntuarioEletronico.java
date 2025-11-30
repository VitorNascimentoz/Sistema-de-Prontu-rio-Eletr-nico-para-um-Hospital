package prontuarioEletronico;
import java.util.ArrayList;

public class ProntuarioEletronico {
	
	 private static ArrayList<Cadastro_Paciente> pacientes = new ArrayList<>();
	 
	 public static void adiconarPaciente(Cadastro_Paciente p) {
		 pacientes.add(p);
		 System.out.println("Paciente adicionado com sucesso!");
	 }
	 
	 public static void removerPaciente(String cpf) {
		 for (int i = 0; i<pacientes.size(); i++) {
			 if (pacientes.get(i).getCpf().equals(cpf)){
				 System.out.println("Paciente removido com sucesso!");
				 pacientes.remove(i);
				 i=pacientes.size();
			 }
		 }
	 }
	 
	 public static Cadastro_Paciente buscarPorCPF(String cpf) {
		    for (Cadastro_Paciente p : pacientes) {
		        if (p.getCpf().equals(cpf)) return p;
		    }
		    System.out.println("Paciente não encontrado para o CPF: " + cpf);
		    return null;
		}
	 
	 public static void listarPacientes() {
		  if (pacientes.isEmpty()) {
		        System.out.println("Ainda não temos pacientes cadastrados.");
		        return;
		    }
		 for (Cadastro_Paciente p : pacientes) {
			 
		        System.out.println(p.getNome() + " - " + p.getCpf());
		    }
		
		   
	 }
	 
	
	
}

