package prontuarioEletronico;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Pronturario {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int opc = -1;

        while (opc != 0) {
            System.out.println("\n=== PRONTUÁRIO ELETRÔNICO ===");
            System.out.println("1 - Cadastrar paciente");
            System.out.println("2 - Listar pacientes");
            System.out.println("3 - Buscar paciente por CPF");
            System.out.println("4 - Remover paciente");
            System.out.println("5 - Adicionar informação ao histórico");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            opc = sc.nextInt();
            sc.nextLine(); // limpar buffer

            switch (opc) {

                case 1 -> {
                    System.out.println("=== Cadastro de Paciente ===");

                    System.out.print("Nome: ");
                    String nome = sc.nextLine();

                    System.out.print("CPF: ");
                    String cpf = sc.nextLine();

                    System.out.print("Data de nascimento (dd/MM/yyyy): ");
                    String dataStr = sc.nextLine();
                    LocalDate data = LocalDate.parse(dataStr, DateTimeFormatter.ofPattern("dd/MM/yyyy"));

                    System.out.print("Sexo (MASCULINO/FEMININO): ");
                    sexo sx = sexo.valueOf(sc.nextLine().toUpperCase());

                    System.out.print("Endereço: ");
                    String endereco = sc.nextLine();

                    System.out.print("Telefone: ");
                    String telefone = sc.nextLine();

                    historicoMedico historico = new historicoMedico();

                    Cadastro_Paciente p = new Cadastro_Paciente(
                            data, sx, endereco, telefone, nome, cpf, historico
                    );

                    ProntuarioEletronico.adiconarPaciente(p);
                }

                case 2 -> {
                    System.out.println("\n=== Lista de Pacientes ===");
                    ProntuarioEletronico.listarPacientes();
                }

                case 3 -> {
                    System.out.print("Digite o CPF para buscar: ");
                    String cpfBusca = sc.nextLine();

                    Cadastro_Paciente encontrado = ProntuarioEletronico.buscarPorCPF(cpfBusca);

                    if (encontrado != null) {
                        System.out.println("\n=== Paciente Encontrado ===");
                        System.out.println("Nome: " + encontrado.getNome());
                        System.out.println("CPF: " + encontrado.getCpf());
                        System.out.println("Nascimento: " + encontrado.getDataNascimento());
                        System.out.println("Sexo: " + encontrado.getSexo());
                        System.out.println("Endereço: " + encontrado.getEndereco());
                        System.out.println("Telefone: " + encontrado.getTelefone());
                        encontrado.getHistorico().listarHistorico();
                    }
                }

                case 4 -> {
                    System.out.print("CPF do paciente a remover: ");
                    String cpfRemover = sc.nextLine();
                    ProntuarioEletronico.removerPaciente(cpfRemover);
                }

                case 5 -> {
                    System.out.print("CPF do paciente: ");
                    String cpfHist = sc.nextLine();

                    Cadastro_Paciente pac = ProntuarioEletronico.buscarPorCPF(cpfHist);

                    if (pac == null) break;

                    historicoMedico h = pac.getHistorico();

                    System.out.println("\n1 - Adicionar doença");
                    System.out.println("2 - Adicionar alergia");
                    System.out.println("3 - Adicionar medicamento");
                    System.out.println("4 - Adicionar cirurgia");
                    System.out.println("5 - Adicionar observação");
                    System.out.print("Escolha: ");
                    int opHist = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Digite a informação: ");
                    String info = sc.nextLine();

                    switch (opHist) {
                        case 1 -> h.adiconarDoeca(info);
                        case 2 -> h.adiconarAlergia(info);
                        case 3 -> h.adiconarMedicamento(info);
                        case 4 -> h.adiconarCirurgia(info);
                        case 5 -> h.adicionarObservacao(info);
                        default -> System.out.println("Opção inválida.");
                    }

                    System.out.println("Informação adicionada com sucesso!");
                }

                case 0 -> System.out.println("Encerrando o sistema...");

                default -> System.out.println("Opção inválida.");
            }
        }

        sc.close();
    }
}
