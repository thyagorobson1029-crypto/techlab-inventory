package Techlab;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        if (args.length > 0 && "--test".equals(args[0])) {
            testar();
            return;
        }
        try (Scanner scanner = new Scanner(System.in)) {
            AtivoTI ativo = null;
            AtivoTI[] inventario = new AtivoTI[5];
            ChamadoSuporte[] chamados = new ChamadoSuporte[5];
            int totalAtivos = 0;
            int totalChamados = 0;
            String opcao;
            do {
                System.out.println("\n=== TECHLAB - AULA 04 ===");
                System.out.println("1 - Cadastrar ativo\n2 - Exibir ativo\n3 - Demonstrar chamado\n4 - Histórico de status\n5 - Buscar chamado por ID\n0 - Sair");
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
                            if (verificarDuplicata(inventario, novo)) {
                                System.out.println("ALERTA: patrimônio duplicado.");
                            } else if (totalAtivos == inventario.length) {
                                System.out.println("Inventário cheio.");
                            } else {
                                inventario[totalAtivos++] = novo;
                                ativo = novo;
                                System.out.println("Ativo cadastrado: " + ativo);
                            }
                        } catch (IllegalArgumentException e) {
                            System.out.println("Cadastro não realizado: " + e.getMessage());
                        }
                        break;
                    case "2": System.out.println(ativo == null ? "Nenhum ativo cadastrado." : ativo); break;
                    case "3":
                        if (ativo == null) System.out.println("Cadastre um ativo primeiro.");
                        else {
                            if (totalChamados == chamados.length) {
                                System.out.println("Limite de chamados atingido.");
                            } else {
                                ChamadoSuporte chamado = criarChamado(ativo);
                                chamado.setId(totalChamados + 1);
                                chamado.setPrioridade("ALTA");
                                chamados[totalChamados++] = chamado;
                                chamado.exibirDetalhes();
                            }
                        }
                        break;
                    case "4":
                        if (ativo == null) System.out.print("Nenhum ativo cadastrado.\n");
                        else for (String registro : ativo.getHistoricoStatus()) System.out.print(registro + "\n");
                        break;
                    case "5":
                        System.out.print("ID do chamado:\n");
                        try {
                            int busca = Integer.parseInt(scanner.nextLine().trim());
                            ChamadoSuporte encontrado = buscarChamado(chamados, busca);
                            System.out.println(encontrado == null ? "Chamado não encontrado." : encontrado.toString());
                        } catch (NumberFormatException e) {
                            System.out.println("ID inválido.");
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
    public static boolean verificarMesmoAtivo(ChamadoSuporte c1, ChamadoSuporte c2) {
        return c1 != null && c2 != null && c1.getAtivoRelacionado() != null
            && c1.getAtivoRelacionado() == c2.getAtivoRelacionado();
    }

    private static void testarReferencias() {
        AtivoTI servidor = new AtivoTI(1, "SRV-DELL-01", "PowerEdge R740", "2023-05-20", "Ativo");
        ChamadoSuporte c1 = new ChamadoSuporte(101, "Falha de Hardware", "Troca de ventoinha", "Baixa", "Aberto");
        ChamadoSuporte c2 = new ChamadoSuporte(102, "Dúvida Software", "Como usar o Word", "Baixa", "Aberto");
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

    public static boolean verificarDuplicata(AtivoTI[] inventario, AtivoTI novoAtivo) {
        if (inventario == null || novoAtivo == null) return false;
        for (AtivoTI item : inventario) {
            if (item != null && item.equals(novoAtivo)) return true;
        }
        return false;
    }

    public static ChamadoSuporte buscarChamado(ChamadoSuporte[] chamados, int id) {
        if (chamados != null) {
            for (ChamadoSuporte chamado : chamados) {
                if (chamado != null && chamado.getId() == id) return chamado;
            }
        }
        return null;
    }

    private static void testarPadronizacao() {
        AtivoTI a1 = new AtivoTI("LAB01", "Workstation Dell");
        AtivoTI a2 = new AtivoTI("LAB01", "Outro modelo", "Em Manutenção", "2023-10-10");
        AtivoTI a3 = new AtivoTI("LAB02", "Notebook");
        verificar(a1 != a2 && a1.equals(a2) && a2.equals(a1), "Igualdade lógica por patrimônio");
        verificar(a1.hashCode() == a2.hashCode(), "Contrato hashCode de ativos");
        verificar(!a1.equals(null) && !a1.equals(a3) && !a1.equals("LAB01"), "Igualdade segura");
        verificar("Ativo".equals(a1.getStatus()) && java.time.LocalDate.now().toString().equals(a1.getDataAquisicao()), "Construtor simplificado do ativo");
        AtivoTI[] inventario = new AtivoTI[5];
        inventario[0] = a1;
        verificar(verificarDuplicata(inventario, a2) && !verificarDuplicata(inventario, a3), "Detector de duplicatas no array fixo");
        ChamadoSuporte c1 = new ChamadoSuporte(101, "Falha");
        ChamadoSuporte c2 = new ChamadoSuporte(101, "Outro título", "Alta", "Aberto");
        verificar(c1.equals(c2) && c1.hashCode() == c2.hashCode() && !c1.equals(null), "Igualdade e hashCode de chamados");
        verificar("[CHAMADO #101] - Falha | Média | Aberto".equals(c1.toString()), "Representação padronizada do chamado");
        ChamadoSuporte[] chamados = new ChamadoSuporte[5];
        chamados[2] = c1;
        verificar(buscarChamado(chamados, 101) == c1 && buscarChamado(chamados, 999) == null, "Busca de chamado por ID");
        verificar(a1.toString().contains("Nome: Workstation Dell"), "Representação do ativo");
    }

    private static void testar() {
        testarPadronizacao();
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
        System.out.println("Todos os testes da Aula 04 passaram.");
    }
}
