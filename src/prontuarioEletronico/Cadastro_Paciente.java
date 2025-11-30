package prontuarioEletronico;

import java.time.LocalDate;


public class Cadastro_Paciente {

	private LocalDate dataNascimento;
    private sexo sexo;
    private String endereco;
    private String telefone;
	private String nome;
	private String cpf;
	private historicoMedico historico;
	
	public Cadastro_Paciente(LocalDate dataNascimento, prontuarioEletronico.sexo sexo, String endereco, String telefone,
			String nome, String cpf, historicoMedico historico) {
		super();
		this.dataNascimento = dataNascimento;
		this.sexo = sexo;
		this.endereco = endereco;
		this.telefone = telefone;
		this.nome = nome;
		this.cpf = cpf;
		this.historico = historico;
	}
	
	public LocalDate getDataNascimento() {
		return dataNascimento;
	}
	public void setDataNascimento(LocalDate dataNascimento) {
		this.dataNascimento = dataNascimento;
	}
	public sexo getSexo() {
		return sexo;
	}
	public void setSexo(sexo sexo) {
		this.sexo = sexo;
	}
	public String getEndereco() {
		return endereco;
	}
	public void setEndereco(String endereco) {
		this.endereco = endereco;
	}
	public String getTelefone() {
		return telefone;
	}
	public void setTelefone(String telefone) {
		this.telefone = telefone;
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public String getCpf() {
		return cpf;
	}
	public void setCpf(String cpf) {
		this.cpf = cpf;
	}
	public historicoMedico getHistorico() {
		return historico;
	}
	public void setHistorico(historicoMedico historico) {
		this.historico = historico;
	}
	
	
	
	
	

}