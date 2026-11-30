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
                System.out.println("\n=== TECHLAB - AULA 03 ===");
                System.out.println("1 - Cadastrar ativo\n2 - Exibir ativo\n3 - Demonstrar chamado\n4 - Histórico de status\n0 - Sair");
                if (!scanner.hasNextLine()) break;
                opcao = scanner.nextLine().trim();
                switch (opcao) {
                    case "1":
                        try {
                            System.out.println("ID:"); int id = Integer.parseInt(scanner.nextLine().trim());
                            System.out.println("Patrimônio:"); String patrimonio = scanner.nextLine();
                            System.out.println("Modelo:"); String modelo = scanner.nextLine();
                            System.out.println("Data (AAAA-MM-DD):"); String data = scanner.nextLine();
                            System.out.println("Status (Ativo, Em Manutenção, Descartado):"); String status = scanner.nextLine();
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
                    case "4":
                        if (ativo == null) System.out.print("Nenhum ativo cadastrado.\n");
                        else for (String registro : ativo.getHistoricoStatus()) System.out.print(registro + "\n");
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
    public static boolean verificarMesmoAtivo(ChamadoSuporte c1, ChamadoSuporte c2) {
        return c1 != null && c2 != null && c1.getAtivoRelacionado() != null
            && c1.getAtivoRelacionado() == c2.getAtivoRelacionado();
    }

    private static void testarReferencias() {
        AtivoTI servidor = new AtivoTI(1, "SRV-DELL-01", "PowerEdge R740", "2023-05-20", "Ativo");
        ChamadoSuporte c1 = new ChamadoSuporte(101, "Falha de Hardware", "Troca de ventoinha", "Baixa");
        ChamadoSuporte c2 = new ChamadoSuporte(102, "Dúvida Software", "Como usar o Word", "Baixa");
        verificar(!verificarMesmoAtivo(c1, c2), "Duas referências nulas não representam um ativo");
        if (c2.getAtivoRelacionado() == null)
            System.out.print("Segurança: chamado sem ativo. Operação abortada para evitar NPE.\n");
        c1.setAtivoRelacionado(servidor);
        c2.setAtivoRelacionado(servidor);
        verificar(verificarMesmoAtivo(c1, c2), "Mesma instância no Heap");
        if (c1.getAtivoRelacionado() != null) c1.getAtivoRelacionado().setStatus("Em Manutenção");
        verificar("Em Manutenção".equals(servidor.getStatus()), "Mutação compartilhada");
        AtivoTI outro = new AtivoTI(1, "SRV-DELL-01", "PowerEdge R740", "2023-05-20", "Ativo");
        c2.setAtivoRelacionado(outro);
        verificar(!verificarMesmoAtivo(c1, c2), "Dados iguais não significam mesma instância");
        servidor.setStatus("Ativo");
        servidor.setStatus("Em Manutenção");
        servidor.setStatus("Ativo");
        servidor.setStatus("Em Manutenção");
        servidor.setStatus("Ativo");
        String[] h = servidor.getHistoricoStatus();
        verificar(h.length == 5 && "Ativo".equals(h[0]) && "Em Manutenção".equals(h[1])
            && "Ativo".equals(h[2]) && "Em Manutenção".equals(h[3]) && "Ativo".equals(h[4]), "Buffer circular em ordem cronológica");
        h[0] = "Falso";
        verificar("Ativo".equals(servidor.getHistoricoStatus()[0]), "Histórico protegido contra alteração externa");
        servidor.setStatus(null);
        verificar(java.util.Arrays.equals(servidor.getHistoricoStatus(), new String[]{"Ativo","Em Manutenção","Ativo","Em Manutenção","Ativo"}), "Status inválido não entra no histórico");
        servidor.setStatus("Descartado");
        servidor.setStatus("Ativo");
        verificar("Descartado".equals(servidor.getStatus()), "Descarte definitivo");
    }

    private static void testar() {
        testarReferencias();
        AtivoTI ativo = new AtivoTI(101, "PAT-001", "Dell PowerEdge", "2025-05-10", "Ativo");
        ativo.setId(0);
        verificar(ativo.getId() == 101, "ID zero rejeitado");
        ativo.setCodigoPatrimonio("");
        ativo.setModelo(null);
        verificar("PAT-001".equals(ativo.getCodigoPatrimonio()) && "Dell PowerEdge".equals(ativo.getModelo()), "Textos inválidos rejeitados");
        ativo.setStatus("Quebrado");
        ativo.setStatus(null);
        verificar("Ativo".equals(ativo.getStatus()), "Status inválido e nulo rejeitados");
        ChamadoSuporte chamado = criarChamado(ativo);
        chamado.setAtivoRelacionado(null);
        verificar(chamado.getAtivoRelacionado() == ativo, "Referência preservada");
        chamado.setPrioridade("ALTA");
        verificar("Em Manutenção".equals(ativo.getStatus()), "Prioridade ALTA altera ativo");
        ativo.setStatus("Ativo");
        verificar("Ativo".equals(chamado.getAtivoRelacionado().getStatus()), "Referência compartilhada");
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
        System.out.println("Todos os testes da Aula 03 passaram.");
    }
}
