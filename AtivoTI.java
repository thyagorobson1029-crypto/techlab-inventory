public class AtivoTI {
    private int id;
    private String codigoPatrimonio;
    private String modelo;
    private String dataAquisicao;
    private String status;

    public AtivoTI(int id, String codigoPatrimonio, String modelo, String dataAquisicao, String status) {
        this.id = id;
        this.setCodigoPatrimonio(codigoPatrimonio);
        this.setModelo(modelo);
        this.dataAquisicao = dataAquisicao;
        this.setStatus(status);
    }

    public int getId() { return this.id; }
    public String getCodigoPatrimonio() { return this.codigoPatrimonio; }
    public String getModelo() { return this.modelo; }
    public String getDataAquisicao() { return this.dataAquisicao; }
    public String getStatus() { return this.status; }

    public void setCodigoPatrimonio(String codigoPatrimonio) {
        if (codigoPatrimonio != null && !codigoPatrimonio.trim().isEmpty()) {
            this.codigoPatrimonio = codigoPatrimonio;
        } else {
            System.out.println("ERRO: Código de Patrimônio não pode ser vazio.");
        }
    }

    public void setModelo(String modelo) {
        if (modelo != null && !modelo.trim().isEmpty()) {
            this.modelo = modelo;
        } else {
            System.out.println("ERRO: Modelo do ativo não pode ser nulo/vazio.");
        }
    }

    public void setStatus(String status) {
        if ("Descartado".equals(this.status) && !"Descartado".equals(status)) {
            System.out.println("ERRO: Um ativo descartado não pode mudar de status.");
        } else if ("Ativo".equals(status) || "Em Manutenção".equals(status) || "Descartado".equals(status)) {
            this.status = status;
        } else {
            System.out.println("ERRO: Status '" + status + "' é inválido para o sistema.");
        }
    }

    public boolean possuiGarantia(int anoAtual) {
        int anoAquisicao = java.time.LocalDate.parse(this.dataAquisicao).getYear();
        int anosUso = anoAtual - anoAquisicao;
        return anosUso >= 0 && anosUso < 3;
    }

    @Override
    public String toString() {
        return String.format("[ID: %d] PAT: %-10s | MOD: %-15s | STATUS: %s",
                this.id, this.codigoPatrimonio, this.modelo, this.status);
    }
}

