package Techlab;
public class Main {
 public static boolean verificarDuplicata(AtivoTI[] inventario,AtivoTI novo){for(AtivoTI a:inventario)if(a!=null&&a.equals(novo))return true;return false;}
 public static boolean verificarMesmoAtivo(ChamadoSuporte a,ChamadoSuporte b){return a!=null&&b!=null&&a.getAtivoRelacionado()!=null&&a.getAtivoRelacionado()==b.getAtivoRelacionado();}
 public static ChamadoSuporte buscarChamado(ChamadoSuporte[] chamados,int id){for(ChamadoSuporte c:chamados)if(c!=null&&c.getId()==id)return c;return null;}
 static void verificar(boolean ok,String nome){if(!ok)throw new AssertionError(nome);System.out.println("[OK] "+nome);}
 public static void main(String[] args){
  AtivoTI[] inventario=new AtivoTI[5];
  inventario[0]=new Servidor(1,"PAT-001","Dell PowerEdge","2024-01-10","Ativo","10.0.0.1","Ubuntu Server");
  inventario[1]=new EstacaoTrabalho(2,"PAT-002","HP Z2","2024-02-15","Ativo","Dev","Desenvolvimento");
  inventario[2]=new DispositivoRede(3,"PAT-003","Cisco Catalyst","2024-02-20","Ativo",48);
  inventario[3]=new Impressora(4,"PAT-004","HP Laser","2024-02-20","Ativo",0);
  for(AtivoTI a:inventario)if(a!=null)System.out.println(a);
  ((DispositivoRede)inventario[2]).testarPortas();
  Impressora imp=(Impressora)inventario[3];imp.executarImpressao(12);verificar(imp.getContagemPaginas()==12,"Contador de impressão");
  ChamadoSuporte c=new ChamadoSuporte(101,"Instalação de RAM",inventario[1]);
  verificar("Em Manutenção".equals(inventario[1].getStatus()),"Vínculo altera status");
  c.setPrioridade("ALTA");verificar("Em Manutenção".equals(inventario[1].getStatus()),"Prioridade alta mantém manutenção");
  c.imprimirRelatorio();
  INotificavel notificavel=c;notificavel.enviarNotificacao("Manutenção preventiva");
  double total=0;for(AtivoTI a:inventario)if(a!=null){double custo=a.calcularCustoManutencaoMensal();total+=custo;System.out.printf("%s: R$ %.2f%n",a.getModelo(),custo);}
  System.out.printf("Custo total mensal: R$ %.2f%n",total);
  verificar(total==3268.0,"Soma dos custos mensais");
  verificar(verificarDuplicata(inventario,new Servidor(5,"PAT-001","Outro","2024-01-01","Ativo",16,"Xeon")),"Duplicata por patrimônio");
  verificar(verificarMesmoAtivo(c,c),"Referência compartilhada");
  verificar(buscarChamado(new ChamadoSuporte[]{c},101)==c,"Busca por ID");
 }
}
