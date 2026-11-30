public class Main {
    public static void main(String[] args) {
        AtivoTI server = new AtivoTI(1, "PAT-001", "Dell PowerEdge", "2023-05-10", "Ativo");
        System.out.println(">>> Estado Inicial do Ativo:");
        System.out.println(server);
        System.out.println("\n>>> Tentando atribuir status inválido...");
        server.setStatus("Quebrado");
        verificar("Ativo".equals(server.getStatus()), "Status inválido rejeitado");
        server.setStatus("Em Manutenção");
        verificar("Em Manutenção".equals(server.getStatus()), "Alteração legítima");
        System.out.println("\n>>> Estado Final Atualizado:");
        System.out.println(server);
        verificar(server.possuiGarantia(2025), "Garantia com dois anos");
        verificar(!server.possuiGarantia(2026), "Garantia encerrada com três anos");
        server.setCodigoPatrimonio("");
        server.setModelo(null);
        verificar("PAT-001".equals(server.getCodigoPatrimonio()), "Patrimônio preservado");
        verificar("Dell PowerEdge".equals(server.getModelo()), "Modelo preservado");
        server.setStatus("Descartado");
        server.setStatus("Em Manutenção");
        verificar("Descartado".equals(server.getStatus()), "Transição proibida");
        server.setStatus("Ativo");
        verificar("Descartado".equals(server.getStatus()), "Descarte definitivo");
        System.out.println("Todos os testes da Aula 01 passaram.");
    }

    private static void verificar(boolean condicao, String teste) {
        if (!condicao) throw new AssertionError(teste);
        System.out.println("[OK] " + teste);
    }
}

