public class AtivoTI {
    private int id;
    private String codigoPatrimonio;
    private String modelo;
    private String dataAquisicao;
    private String status;

    public AtivoTI() {}

    public AtivoTI(int id, String codigoPatrimonio, String modelo, String dataAquisicao, String status) {
        this.setId(id);
        this.setCodigoPatrimonio(codigoPatrimonio);
        this.setModelo(modelo);
        this.setDataAquisicao(dataAquisicao);
        this.setStatus(status);
        if (!this.estaCompleto()) throw new IllegalArgumentException("Dados do ativo incompletos.");
    }

    public int getId() { return this.id; }
    public String getCodigoPatrimonio() { return this.codigoPatrimonio; }
    public String getModelo() { return this.modelo; }
    public String getDataAquisicao() { return this.dataAquisicao; }
    public String getStatus() { return this.status; }

    public void setId(int id) {
        if (id > 0) this.id = id;
        else System.out.println("Erro: ID deve ser positivo.");
    }
    public void setCodigoPatrimonio(String codigoPatrimonio) {
        if (codigoPatrimonio != null && !codigoPatrimonio.trim().isEmpty())
            this.codigoPatrimonio = codigoPatrimonio;
        else System.out.println("Erro: patrimônio obrigatório.");
    }
    public void setModelo(String modelo) {
        if (modelo != null && !modelo.trim().isEmpty()) this.modelo = modelo;
        else System.out.println("Erro: modelo obrigatório.");
    }
    public void setDataAquisicao(String dataAquisicao) {
        if (dataAquisicao != null && !dataAquisicao.trim().isEmpty()) {
            try {
                java.time.LocalDate.parse(dataAquisicao);
                this.dataAquisicao = dataAquisicao;
            } catch (java.time.format.DateTimeParseException e) {
                System.out.println("Erro: data deve ser válida (AAAA-MM-DD).");
            }
        } else System.out.println("Erro: data obrigatória.");
    }
    public void setStatus(String status) {
        if ("Disponível".equals(status) || "Em Uso".equals(status) || "Manutenção".equals(status))
            this.status = status;
        else System.out.println("Erro: Status '" + status + "' é inválido para o sistema.");
    }
    public boolean estaCompleto() {
        return this.id > 0 && this.codigoPatrimonio != null && this.modelo != null
            && this.dataAquisicao != null && this.status != null;
    }
    public boolean possuiGarantia(int anoAtual) {
        if (this.dataAquisicao == null) return false;
        int anos = anoAtual - java.time.LocalDate.parse(this.dataAquisicao).getYear();
        return anos >= 0 && anos < 3;
    }
    @Override
    public String toString() {
        return String.format("[ID: %d] PAT: %s | MOD: %s | STATUS: %s",
            this.id, this.codigoPatrimonio, this.modelo, this.status);
    }
}
