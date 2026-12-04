package Techlab.dto;
import Techlab.negocio.ChamadoSuporte;
public record ChamadoDTO(int id,String titulo,String descricao,String prioridade,String status,String data,int ativoId){
 public ChamadoDTO {
  if(id<=0||ativoId<=0||titulo==null||titulo.isBlank()||descricao==null||descricao.isBlank())throw new IllegalArgumentException("Dados obrigatorios invalidos");
  if(!java.util.Set.of("ALTA","MEDIA","BAIXA").contains(prioridade))throw new IllegalArgumentException("Prioridade inválida");
  if(!java.util.Set.of("Aberto","Em Atendimento","Fechado").contains(status))throw new IllegalArgumentException("Status de chamado inválido");
  java.time.LocalDate.parse(data);
 }
 public static ChamadoDTO de(ChamadoSuporte c){return new ChamadoDTO(c.getId(),c.getTitulo(),c.getDescricao(),c.getPrioridade(),c.getStatus(),c.getDataAbertura(),c.getAtivoRelacionado().getId());}
}