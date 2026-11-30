package Techlab;
public class EstacaoTrabalho extends AtivoTI {
 private String usuarioAlocado,departamento,monitorModelo;
 public EstacaoTrabalho(int id,String patrimonio,String modelo,String data,String status,String usuario,String depto){
  super(id,patrimonio,modelo,data,status);
  this.setUsuarioAlocado(usuario);this.setDepartamento(depto);this.setMonitorModelo("Não informado");
 }
 public void setUsuarioAlocado(String usuario){this.usuarioAlocado=texto(usuario);}
 public void setDepartamento(String depto){this.departamento=texto(depto);}
 public String getUsuarioAlocado(){return this.usuarioAlocado;}
 public String getDepartamento(){return this.departamento;}
 public String getMonitorModelo(){return this.monitorModelo;}
 public void setMonitorModelo(String monitor){this.monitorModelo=texto(monitor);}
 @Override public double calcularCustoManutencaoMensal(){return 120.0;}
 @Override public String toString(){return super.toString()+" | EstacaoTrabalho: "+this.usuarioAlocado+" | "+this.departamento;}
}
