package Techlab;

import java.util.Objects;
public class AtivoTI {
    private int id;
    private String codigoPatrimonio;
    private String modelo;
    private String dataAquisicao;
    private String status;
    private final String[] historicoStatus = new String[5];
    private int ponteiroHistorico = 0;
    private int totalHistorico = 0;

    public AtivoTI() {}

    public AtivoTI(String codigoPatrimonio, String nome, String status, String dataAquisicao) {
        this(1, codigoPatrimonio, nome, dataAquisicao, status);
    }
    public AtivoTI(String codigoPatrimonio, String nome) {
        this(codigoPatrimonio, nome, "Ativo", java.time.LocalDate.now().toString());
    }
    public String getNome() { return this.getModelo(); }
    public void setNome(String nome) { this.setModelo(nome); }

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
        if ("Descartado".equals(this.status) && !"Descartado".equals(status)) {
            System.out.print("Erro: ativo descartado não pode mudar de status.\n");
        } else if ("Ativo".equals(status) || "Em Manutenção".equals(status) || "Descartado".equals(status)) {
            this.status = status;
            this.historicoStatus[this.ponteiroHistorico] = status;
            this.ponteiroHistorico++;
            if (this.ponteiroHistorico == 5) this.ponteiroHistorico = 0;
            if (this.totalHistorico < 5) this.totalHistorico++;
        } else System.out.print("Erro: Status '" + status + "' é inválido para o sistema.\n");
    }
    public String[] getHistoricoStatus() {
        String[] copia = new String[this.totalHistorico];
        int inicio = (this.ponteiroHistorico - this.totalHistorico + 5) % 5;
        for (int i = 0; i < this.totalHistorico; i++) {
            copia[i] = this.historicoStatus[(inicio + i) % 5];
        }
        return copia;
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
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof AtivoTI)) return false;
        AtivoTI outro = (AtivoTI) obj;
        return this.codigoPatrimonio != null && Objects.equals(this.codigoPatrimonio, outro.codigoPatrimonio);
    }
    @Override
    public int hashCode() { return Objects.hash(this.codigoPatrimonio); }

    @Override
    public String toString() {
        return String.format("Ativo: %s | Nome: %s | Status: %s | Adquirido em: %s", this.codigoPatrimonio, this.modelo, this.status, this.dataAquisicao);
    }
}
