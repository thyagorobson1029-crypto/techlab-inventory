package Techlab.negocio;

public class Servidor extends AtivoTI {
 private String ipEstatico,sistemaOperacional,processador;
 private int quantidadeRAM;
 public Servidor(int id,String patrimonio,String modelo,String data,String status,String ip,String so){
  super(id,patrimonio,modelo,data,status);
  this.setIpEstatico(ip);this.setSistemaOperacional(so);this.setQuantidadeRAM(16);this.setProcessador("Não informado");
 }
 public void setIpEstatico(String ip){this.ipEstatico=texto(ip);}
 public void setSistemaOperacional(String so){this.sistemaOperacional=texto(so);}
 public String getIpEstatico(){return this.ipEstatico;}
 public String getSistemaOperacional(){return this.sistemaOperacional;}
 public Servidor(int id,String patrimonio,String modelo,String data,String status,int ram,String cpu){
  this(id,patrimonio,modelo,data,status,"Não informado","Não informado");this.setQuantidadeRAM(ram);this.setProcessador(cpu);
 }
 public int getQuantidadeRAM(){return this.quantidadeRAM;}
 public String getProcessador(){return this.processador;}
 public void setQuantidadeRAM(int ram){this.quantidadeRAM=positivo(ram);}
 public void setProcessador(String cpu){this.processador=texto(cpu);}
 public Servidor(int id,String pat,String mod,java.time.LocalDate data,String st){this(id,pat,mod,java.util.Objects.requireNonNull(data,"Data obrigatória").toString(),st,16,"Não informado");}
 @Override public double calcularCustoManutencaoMensal(){return 800.0;}
 @Override public String toString(){return super.toString()+" | Servidor: "+this.ipEstatico+" | "+this.sistemaOperacional;}
}
