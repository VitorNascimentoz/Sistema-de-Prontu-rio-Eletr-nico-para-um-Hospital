package prontuarioEletronico;

import java.util.ArrayList;

public class historicoMedico {
	
	private ArrayList<String> doencas = new ArrayList<>();
	private ArrayList<String> alergias = new ArrayList<>();
	private ArrayList<String> medicamentos = new ArrayList<>();
	private ArrayList<String> cirurgias  = new ArrayList<>();
	private StringBuilder  observacoes = new StringBuilder();
	
	//---------------------------------------------------------
	
	public void adiconarDoeca(String d) { doencas.add(d); }
	public void adiconarAlergia(String a) { alergias.add(a); }
	public void adiconarMedicamento(String m) { medicamentos.add(m); }
	public void adiconarCirurgia(String c) { cirurgias.add(c); }
	public void adicionarObservacao(String obs) { observacoes.append("- ").append(obs).append("\n"); }
	
	//---------------------------------------------------------
	
	public void removerDoenca(String d) { doencas.remove(d); }
	public void removerAlergia(String a) { alergias.remove(a); }
	public void removerMedicamento(String m) { medicamentos.remove(m); }
	public void removerCirurgia(String c) { cirurgias.remove(c); }
	
	//---------------------------------------------------------
	
	public void listarHistorico() {
		System.out.println("=== HISTÓRICO MÉDICO ===");
	    System.out.println("Doenças: " + doencas);
	    System.out.println("Alergias: " + alergias);
	    System.out.println("Medicamentos: " + medicamentos);
	    System.out.println("Cirurgias: " + cirurgias);
	    System.out.println("Observações:");
	    System.out.println(observacoes.toString());
	}
}
