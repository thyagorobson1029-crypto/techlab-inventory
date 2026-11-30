package Techlab;
public class DispositivoRede extends AtivoTI {
 private int quantidadePortas;
 public DispositivoRede(int id,String patrimonio,String modelo,String data,String status,int portas){
  super(id,patrimonio,modelo,data,status);
  this.setQuantidadePortas(portas);
 }
 public void setQuantidadePortas(int portas){this.quantidadePortas=positivo(portas);}
 public int getQuantidadePortas(){return this.quantidadePortas;}
 public void testarPortas(){System.out.println("Iniciando varredura em "+this.quantidadePortas+" portas do modelo "+this.getModelo()+" (simulação).");}
 @Override public String toString(){return super.toString()+" | DispositivoRede: "+this.quantidadePortas+" portas";}
}
