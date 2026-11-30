package Techlab;
public record ChamadoDTO(int id,String titulo,String descricao,String prioridade,String status,String data,int ativoId){
 public ChamadoDTO {
  AtivoTI.positivo(id);AtivoTI.positivo(ativoId);AtivoTI.texto(titulo);AtivoTI.texto(descricao);
  if(!java.util.Set.of("ALTA","MEDIA","BAIXA").contains(prioridade))throw new IllegalArgumentException("Prioridade inválida");
  if(!java.util.Set.of("Aberto","Em Atendimento","Fechado").contains(status))throw new IllegalArgumentException("Status de chamado inválido");
  java.time.LocalDate.parse(data);
 }
 public static ChamadoDTO de(ChamadoSuporte c){return new ChamadoDTO(c.getId(),c.getTitulo(),c.getDescricao(),c.getPrioridade(),c.getStatus(),c.getDataAbertura(),c.getAtivoRelacionado().getId());}
}