package Techlab;
public class EstacaoTrabalho extends AtivoTI {
 private String usuarioAlocado,departamento;
 public EstacaoTrabalho(int id,String patrimonio,String modelo,String data,String status,String usuario,String depto){
  super(id,patrimonio,modelo,data,status);
  this.setUsuarioAlocado(usuario);this.setDepartamento(depto);
 }
 public void setUsuarioAlocado(String usuario){this.usuarioAlocado=texto(usuario);}
 public void setDepartamento(String depto){this.departamento=texto(depto);}
 public String getUsuarioAlocado(){return this.usuarioAlocado;}
 public String getDepartamento(){return this.departamento;}
 @Override public String toString(){return super.toString()+" | EstacaoTrabalho: "+this.usuarioAlocado+" | "+this.departamento;}
}
