package Techlab.negocio;
import Techlab.interfaces.INotificavel;
import java.time.LocalDate;
import java.util.Objects;
public class ChamadoSuporte implements INotificavel {
 private int id;
 private String titulo,descricao,prioridade,status,dataAbertura;
 private AtivoTI ativoRelacionado;
 public ChamadoSuporte(int id,String titulo){this(id,titulo,"Descrição pendente","MEDIA","Aberto");}
 public ChamadoSuporte(int id,String titulo,String prioridade,String status){this(id,titulo,"Descrição pendente",prioridade,status);}
 public ChamadoSuporte(int id,String titulo,String descricao,String prioridade,String status){
  this.setId(id);this.setTitulo(titulo);this.setDescricao(descricao);this.setPrioridade(prioridade);this.setStatus(status);this.setDataAbertura(LocalDate.now().toString());
 }
 public ChamadoSuporte(int id,String titulo,AtivoTI ativo){this(id,titulo);this.setAtivoRelacionado(ativo);this.enviarAlerta("Chamado aberto: "+this.titulo);}
 public ChamadoSuporte(AtivoTI ativo){this(1,"Verificação de rotina",ativo);}
 public int getId(){return this.id;}
 public String getTitulo(){return this.titulo;}
 public String getDescricao(){return this.descricao;}
 public String getPrioridade(){return this.prioridade;}
 public String getStatus(){return this.status;}
 public String getDataAbertura(){return this.dataAbertura;}
 public AtivoTI getAtivoRelacionado(){return this.ativoRelacionado;}
 public void setId(int id){this.id=AtivoTI.positivo(id);}
 public void setTitulo(String titulo){this.titulo=AtivoTI.texto(titulo);}
 public void setDescricao(String descricao){this.descricao=AtivoTI.texto(descricao);}
 public void setDataAbertura(String data){this.dataAbertura=LocalDate.parse(AtivoTI.texto(data)).toString();}
 public void setStatus(String status){status=AtivoTI.texto(status);if(!"Aberto".equals(status)&&!"Em Atendimento".equals(status)&&!"Fechado".equals(status))throw new IllegalArgumentException("Status de chamado inválido.");this.status=status;}
 public void setPrioridade(String prioridade){prioridade=AtivoTI.texto(prioridade).toUpperCase(java.util.Locale.ROOT).replace("É","E");if(!"ALTA".equals(prioridade)&&!"MEDIA".equals(prioridade)&&!"BAIXA".equals(prioridade))throw new IllegalArgumentException("Prioridade inválida.");if(this.ativoRelacionado!=null&&"ALTA".equals(prioridade))this.ativoRelacionado.setStatus("Manutenção");this.prioridade=prioridade;}
 public void setAtivoRelacionado(AtivoTI ativo){if(ativo==null)throw new IllegalArgumentException("Ativo obrigatório.");ativo.setStatus("Manutenção");this.ativoRelacionado=ativo;}
 @Override public void enviarAlerta(String mensagem){System.out.println("[ALERTA SERVICE DESK] Ativo ID "+(this.ativoRelacionado==null?"não vinculado":this.ativoRelacionado.getId())+": "+AtivoTI.texto(mensagem));}
 public void imprimirRelatorio(){System.out.println(this);System.out.println(this.ativoRelacionado==null?"Sem ativo vinculado":this.ativoRelacionado);}
 public void exibirDetalhes(){this.imprimirRelatorio();}
 @Override public boolean equals(Object obj){return this==obj||obj instanceof ChamadoSuporte outro&&this.id==outro.id;}
 @Override public int hashCode(){return Objects.hash(this.id);}
 @Override public String toString(){return String.format("[CHAMADO #%d] - %s | %s | %s",this.id,this.titulo,"MEDIA".equals(this.prioridade)?"Média":this.prioridade,this.status);}
}
