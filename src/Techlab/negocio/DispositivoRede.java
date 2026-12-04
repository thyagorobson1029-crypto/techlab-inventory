package Techlab.negocio;

public class DispositivoRede extends AtivoTI {
 private int quantidadePortas;
 private String tipoDispositivo;
 public DispositivoRede(int id,String patrimonio,String modelo,String data,String status,int portas){
  super(id,patrimonio,modelo,data,status);
  this.setQuantidadePortas(portas);this.setTipoDispositivo("Switch");
 }
 public void setQuantidadePortas(int portas){this.quantidadePortas=positivo(portas);}
 public int getQuantidadePortas(){return this.quantidadePortas;}
 public void testarPortas(){System.out.println("Iniciando varredura em "+this.quantidadePortas+" portas do modelo "+this.getModelo()+" (simulação).");}
 public DispositivoRede(int id,String patrimonio,String modelo,String data,String status,String tipo,int portas){
  this(id,patrimonio,modelo,data,status,portas);this.setTipoDispositivo(tipo);
 }
 public String getTipoDispositivo(){return this.tipoDispositivo;}
 public void setTipoDispositivo(String tipo){this.tipoDispositivo=texto(tipo);}
 public DispositivoRede(int id,String pat,String mod,java.time.LocalDate data,String st){this(id,pat,mod,java.util.Objects.requireNonNull(data,"Data obrigatória").toString(),st,"Switch",24);}
 @Override public double calcularCustoManutencaoMensal(){return 300.0;}
 @Override public String toString(){return super.toString()+" | DispositivoRede: "+this.quantidadePortas+" portas";}
}
