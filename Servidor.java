package Techlab;
public class Servidor extends AtivoTI {
 private String ipEstatico,sistemaOperacional;
 public Servidor(int id,String patrimonio,String modelo,String data,String status,String ip,String so){
  super(id,patrimonio,modelo,data,status);
  this.setIpEstatico(ip);this.setSistemaOperacional(so);
 }
 public void setIpEstatico(String ip){this.ipEstatico=texto(ip);}
 public void setSistemaOperacional(String so){this.sistemaOperacional=texto(so);}
 public String getIpEstatico(){return this.ipEstatico;}
 public String getSistemaOperacional(){return this.sistemaOperacional;}
 @Override public String toString(){return super.toString()+" | Servidor: "+this.ipEstatico+" | "+this.sistemaOperacional;}
}
