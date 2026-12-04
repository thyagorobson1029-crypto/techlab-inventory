package Techlab.negocio;

public class Impressora extends AtivoTI {
 private int contagemPaginas;
 public Impressora(int id,String patrimonio,String modelo,String data,String status,int paginas){
  super(id,patrimonio,modelo,data,status);
  this.setContagemPaginas(paginas);
 }
 public void setContagemPaginas(int paginas){if(paginas<0)throw new IllegalArgumentException("Contagem inválida.");this.contagemPaginas=paginas;}
 public int getContagemPaginas(){return this.contagemPaginas;}
 public void executarImpressao(int total){this.contagemPaginas=Math.addExact(this.contagemPaginas,positivo(total));System.out.println("Impressão de "+total+" páginas realizada no patrimônio "+this.getCodigoPatrimonio());}
 @Override public double calcularCustoManutencaoMensal(){return 80.0;}
 @Override public String toString(){return super.toString()+" | Impressora: "+this.contagemPaginas+" páginas";}
}
