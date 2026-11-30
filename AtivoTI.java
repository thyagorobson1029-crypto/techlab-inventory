package Techlab;
import java.time.LocalDate;
import java.util.Objects;
public abstract class AtivoTI {
 private int id;
 private String codigoPatrimonio, modelo, dataAquisicao, status;
 private final String[] historicoStatus=new String[5];
 private int ponteiroHistorico=0,totalHistorico=0;
 public AtivoTI(int id,String patrimonio,String modelo,String data,String status){
  this.setId(id);this.setCodigoPatrimonio(patrimonio);this.setModelo(modelo);this.setDataAquisicao(data);this.setStatus(status);
 }
 public AtivoTI(String patrimonio,String nome){this(1,patrimonio,nome,LocalDate.now().toString(),"Ativo");}
 protected static String texto(String valor){if(valor==null||valor.trim().isEmpty())throw new IllegalArgumentException("Texto obrigatório.");return valor.trim();}
 protected static int positivo(int valor){if(valor<=0)throw new IllegalArgumentException("Valor deve ser positivo.");return valor;}
 public abstract double calcularCustoManutencaoMensal();
 public int getId(){return this.id;}
 public String getCodigoPatrimonio(){return this.codigoPatrimonio;}
 public String getModelo(){return this.modelo;}
 public String getNome(){return this.modelo;}
 public String getDataAquisicao(){return this.dataAquisicao;}
 public String getStatus(){return this.status;}
 public void setId(int id){this.id=positivo(id);}
 public void setCodigoPatrimonio(String codigoPatrimonio){this.codigoPatrimonio=texto(codigoPatrimonio);}
 public void setModelo(String modelo){this.modelo=texto(modelo);}
 public void setDataAquisicao(String data){this.dataAquisicao=LocalDate.parse(texto(data)).toString();}
 public void setStatus(String status){
  status=texto(status);
  switch(status){case "Ativo": case "Em Manutenção": case "Descartado": break; default: throw new IllegalArgumentException("Status inválido.");}
  if("Descartado".equals(this.status)&&!"Descartado".equals(status))throw new IllegalArgumentException("Descarte definitivo.");
  this.status=status;this.historicoStatus[this.ponteiroHistorico]=status;this.ponteiroHistorico=(this.ponteiroHistorico+1)%5;if(this.totalHistorico<5)this.totalHistorico++;
 }
 public String[] getHistoricoStatus(){String[] copia=new String[this.totalHistorico];for(int i=0;i<copia.length;i++)copia[i]=this.historicoStatus[(this.ponteiroHistorico-this.totalHistorico+5+i)%5];return copia;}
 public boolean possuiGarantia(int ano){int idade=ano-LocalDate.parse(this.dataAquisicao).getYear();return idade>=0&&idade<3;}
 @Override public boolean equals(Object obj){return this==obj||obj instanceof AtivoTI outro&&Objects.equals(this.codigoPatrimonio,outro.codigoPatrimonio);}
 @Override public int hashCode(){return Objects.hash(this.codigoPatrimonio);}
 @Override public String toString(){return "[ID: "+this.id+" | Patrimônio: "+this.codigoPatrimonio+" | Modelo: "+this.modelo+" | Status: "+this.status+"]";}
}
