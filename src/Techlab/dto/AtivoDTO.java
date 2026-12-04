package Techlab.dto;
import Techlab.negocio.AtivoTI;
import Techlab.negocio.DispositivoRede;
import Techlab.negocio.EstacaoTrabalho;
import Techlab.negocio.Impressora;
import Techlab.negocio.Servidor;
public record AtivoDTO(int id,String patrimonio,String modelo,String data,String status,String tipo,String extra1,String extra2,String extra3,String extra4,int numero){
 public static AtivoDTO de(AtivoTI a){
  String x="",y="",z="",w="";int n=0;
  if(a instanceof Servidor s){x=s.getIpEstatico();y=s.getSistemaOperacional();z=s.getProcessador();n=s.getQuantidadeRAM();}
  else if(a instanceof EstacaoTrabalho s){x=s.getUsuarioAlocado();y=s.getDepartamento();z=s.getMonitorModelo();}
  else if(a instanceof DispositivoRede s){x=s.getTipoDispositivo();n=s.getQuantidadePortas();}
  else if(a instanceof Impressora s){n=s.getContagemPaginas();}
  return new AtivoDTO(a.getId(),a.getCodigoPatrimonio(),a.getModelo(),a.getDataAquisicao().toString(),a.getStatus(),a.getClass().getSimpleName(),x,y,z,w,n);
 }
 public AtivoTI objeto(){
  return switch(this.tipo){
   case "Servidor" -> {Servidor s=new Servidor(id,patrimonio,modelo,data,status,extra1,extra2);s.setProcessador(extra3);s.setQuantidadeRAM(numero);yield s;}
   case "EstacaoTrabalho" -> {EstacaoTrabalho s=new EstacaoTrabalho(id,patrimonio,modelo,data,status,extra1,extra2);s.setMonitorModelo(extra3);yield s;}
   case "DispositivoRede" -> new DispositivoRede(id,patrimonio,modelo,data,status,extra1,numero);
   case "Impressora" -> new Impressora(id,patrimonio,modelo,data,status,numero);
   default -> throw new IllegalArgumentException("Tipo desconhecido");
  };
 }
}