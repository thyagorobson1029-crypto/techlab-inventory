package Techlab;

import java.util.Objects;
public class ChamadoSuporte {
    private int id;
    private String titulo;
    private String descricao;
    private String prioridade;
    private String status = "Aberto";
    private String dataAbertura;
    private AtivoTI ativoRelacionado;

    public ChamadoSuporte() {}
    public ChamadoSuporte(int id, String titulo) {
        this(id, titulo, "MEDIA", "Aberto");
    }
    public String getStatus() { return this.status; }
    public void setStatus(String status) {
        if ("Aberto".equals(status) || "Em Atendimento".equals(status) || "Fechado".equals(status)) this.status = status;
        else System.out.print("Erro: status de chamado inválido.\n");
    }
    public ChamadoSuporte(int id, String titulo, String prioridade, String status) {
        this(id, titulo, "Descrição pendente", prioridade, status);
    }
    public ChamadoSuporte(int id, String titulo, String descricao, String prioridade, String status) {
        this.setId(id);
        this.setTitulo(titulo);
        this.setDescricao(descricao);
        this.setDataAbertura(java.time.LocalDate.now().toString());
        this.ativoRelacionado = null;
        this.setStatus(status);
        if ("ALTA".equalsIgnoreCase(prioridade)) {
            this.prioridade = "ALTA";
        } else {
            this.setPrioridade(prioridade == null ? null : prioridade.toUpperCase(java.util.Locale.ROOT).replace("É", "E"));
        }
        if (this.id <= 0 || this.titulo == null || this.descricao == null || this.prioridade == null)
            throw new IllegalArgumentException("Dados do chamado inválidos.");
    }

    public int getId() { return this.id; }
    public String getTitulo() { return this.titulo; }
    public String getDescricao() { return this.descricao; }
    public String getPrioridade() { return this.prioridade; }
    public String getDataAbertura() { return this.dataAbertura; }
    public AtivoTI getAtivoRelacionado() { return this.ativoRelacionado; }

    public void setId(int id) {
        if (id > 0) this.id = id;
        else System.out.println("Erro: ID deve ser positivo.");
    }
    public void setTitulo(String titulo) {
        if (titulo != null && !titulo.trim().isEmpty()) this.titulo = titulo;
        else System.out.println("Erro: título obrigatório.");
    }
    public void setDescricao(String descricao) {
        if (descricao != null && !descricao.trim().isEmpty()) this.descricao = descricao;
        else System.out.println("Erro: descrição obrigatória.");
    }
    public void setDataAbertura(String dataAbertura) {
        if (dataAbertura != null && !dataAbertura.trim().isEmpty()) {
            try {
                java.time.LocalDate.parse(dataAbertura);
                this.dataAbertura = dataAbertura;
            } catch (java.time.format.DateTimeParseException e) {
                System.out.println("Erro: data deve ser válida (AAAA-MM-DD).");
            }
        } else System.out.println("Erro: data obrigatória.");
    }
    public void setAtivoRelacionado(AtivoTI ativoRelacionado) {
        if (ativoRelacionado != null && ativoRelacionado.estaCompleto()) {
            this.ativoRelacionado = ativoRelacionado;
            if ("ALTA".equals(this.prioridade)) this.ativoRelacionado.setStatus("Em Manutenção");
        } else System.out.println("Erro: não é possível vincular um ativo nulo ou incompleto.");
    }
    public void setPrioridade(String prioridade) {
        if ("BAIXA".equals(prioridade) || "MEDIA".equals(prioridade) || "ALTA".equals(prioridade)) {
            if ("ALTA".equals(prioridade) && this.ativoRelacionado == null) {
                System.out.println("Erro: vincule um ativo antes de definir prioridade ALTA.");
                return;
            }
            this.prioridade = prioridade;
            if ("ALTA".equals(prioridade)) this.ativoRelacionado.setStatus("Em Manutenção");
        } else System.out.println("Erro: prioridade inválida.");
    }
    public boolean estaCompleto() {
        return this.id > 0 && this.titulo != null && this.descricao != null
            && this.prioridade != null && this.dataAbertura != null && this.ativoRelacionado != null;
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof ChamadoSuporte)) return false;
        ChamadoSuporte outro = (ChamadoSuporte) obj;
        return this.id > 0 && this.id == outro.id;
    }
    @Override
    public int hashCode() { return Objects.hash(this.id); }
    @Override
    public String toString() {
        String prioridadeExibida = "MEDIA".equals(this.prioridade) ? "Média" : this.prioridade;
        return String.format("[CHAMADO #%d] - %s | %s | %s", this.id, this.titulo, prioridadeExibida, this.status);
    }
    public void exibirDetalhes() {
        System.out.println("--- TICKET DE SUPORTE ---");
        System.out.println("ID: " + this.id + " | Título: " + this.titulo);
        System.out.println("Descrição: " + this.descricao + " | Prioridade: " + this.prioridade);
        System.out.println("Abertura: " + this.dataAbertura);
        if (this.ativoRelacionado != null)
            System.out.println("Ativo: " + this.ativoRelacionado.getModelo() + " [Status: " + this.ativoRelacionado.getStatus() + "]");
        else System.out.println("Aviso: nenhum ativo vinculado corretamente.");
    }
}
