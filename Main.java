import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        if (args.length > 0 && "--test".equals(args[0])) {
            testar();
            return;
        }
        try (Scanner scanner = new Scanner(System.in)) {
            AtivoTI ativo = null;
            String opcao;
            do {
                System.out.println("\n=== TECHLAB - AULA 02 ===");
                System.out.println("1 - Cadastrar ativo\n2 - Exibir ativo\n3 - Demonstrar chamado\n0 - Sair");
                if (!scanner.hasNextLine()) break;
                opcao = scanner.nextLine().trim();
                switch (opcao) {
                    case "1":
                        try {
                            System.out.println("ID:"); int id = Integer.parseInt(scanner.nextLine().trim());
                            System.out.println("Patrimônio:"); String patrimonio = scanner.nextLine();
                            System.out.println("Modelo:"); String modelo = scanner.nextLine();
                            System.out.println("Data (AAAA-MM-DD):"); String data = scanner.nextLine();
                            System.out.println("Status (Disponível, Em Uso, Manutenção):"); String status = scanner.nextLine();
                            AtivoTI novo = new AtivoTI(id, patrimonio, modelo, data, status);
                            ativo = novo;
                            System.out.println("Ativo cadastrado: " + ativo);
                        } catch (IllegalArgumentException e) {
                            System.out.println("Cadastro não realizado: " + e.getMessage());
                        }
                        break;
                    case "2": System.out.println(ativo == null ? "Nenhum ativo cadastrado." : ativo); break;
                    case "3":
                        if (ativo == null) System.out.println("Cadastre um ativo primeiro.");
                        else {
                            ChamadoSuporte chamado = criarChamado(ativo);
                            chamado.setPrioridade("ALTA");
                            chamado.exibirDetalhes();
                        }
                        break;
                    case "0": System.out.println("Encerrando."); break;
                    default: System.out.println("Opção inválida.");
                }
            } while (!"0".equals(opcao));
        }
    }
    private static ChamadoSuporte criarChamado(AtivoTI ativo) {
        ChamadoSuporte chamado = new ChamadoSuporte();
        chamado.setId(1);
        chamado.setTitulo("Falha crítica de hardware");
        chamado.setDescricao("Verificar equipamento.");
        chamado.setDataAbertura(java.time.LocalDate.now().toString());
        chamado.setAtivoRelacionado(ativo);
        chamado.setPrioridade("MEDIA");
        return chamado;
    }
    private static void verificar(boolean condicao, String teste) {
        if (!condicao) throw new AssertionError(teste);
        System.out.println("[OK] " + teste);
    }
    private static void testar() {
        AtivoTI ativo = new AtivoTI(101, "PAT-001", "Dell PowerEdge", "2025-05-10", "Disponível");
        ativo.setId(0);
        verificar(ativo.getId() == 101, "ID zero rejeitado");
        ativo.setCodigoPatrimonio("");
        ativo.setModelo(null);
        verificar("PAT-001".equals(ativo.getCodigoPatrimonio()) && "Dell PowerEdge".equals(ativo.getModelo()), "Textos inválidos rejeitados");
        ativo.setStatus("Quebrado");
        ativo.setStatus(null);
        verificar("Disponível".equals(ativo.getStatus()), "Status inválido e nulo rejeitados");
        ChamadoSuporte chamado = criarChamado(ativo);
        chamado.setAtivoRelacionado(null);
        verificar(chamado.getAtivoRelacionado() == ativo, "Referência preservada");
        chamado.setPrioridade("ALTA");
        verificar("Manutenção".equals(ativo.getStatus()), "Prioridade ALTA altera ativo");
        ativo.setStatus("Em Uso");
        verificar("Em Uso".equals(chamado.getAtivoRelacionado().getStatus()), "Referência compartilhada");
        verificar(chamado.estaCompleto(), "Chamado completo");
        verificar(ativo.possuiGarantia(2026) && !ativo.possuiGarantia(2028), "Garantia preservada");
        ChamadoSuporte semAtivo = new ChamadoSuporte();
        semAtivo.setPrioridade("ALTA");
        verificar(semAtivo.getPrioridade() == null, "Prioridade ALTA sem ativo rejeitada");
        boolean rejeitado = false;
        try { new AtivoTI(-1, "", "", "invalida", null); }
        catch (IllegalArgumentException e) { rejeitado = true; }
        verificar(rejeitado, "Construtor rejeita ativo incompleto");
        chamado.exibirDetalhes();
        System.out.println("Todos os testes da Aula 02 passaram.");
    }
}
