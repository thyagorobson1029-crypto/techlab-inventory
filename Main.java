package Techlab;
import java.util.Scanner;
import java.util.InputMismatchException;
import java.time.LocalDate;
public class Main {
 public static boolean verificarDuplicata(AtivoTI[] inventario,AtivoTI novo){for(AtivoTI a:inventario)if(a!=null&&a.equals(novo))return true;return false;}
 public static boolean verificarMesmoAtivo(ChamadoSuporte a,ChamadoSuporte b){return a!=null&&b!=null&&a.getAtivoRelacionado()!=null&&a.getAtivoRelacionado()==b.getAtivoRelacionado();}
 public static ChamadoSuporte buscarChamado(ChamadoSuporte[] chamados,int id){for(ChamadoSuporte c:chamados)if(c!=null&&c.getId()==id)return c;return null;}
 static void verificar(boolean ok,String nome){if(!ok)throw new AssertionError(nome);System.out.println("[OK] "+nome);}
 static AtivoTI[] inventarioDemo(){return new AtivoTI[]{
  new Servidor(1,"PAT-001","Dell R740",LocalDate.now(),"Ativo"),
  new EstacaoTrabalho(2,"PAT-002","HP Z2",LocalDate.now(),"Manutenção"),
  new DispositivoRede(3,"PAT-003","Cisco Catalyst",LocalDate.now(),"Ativo")};}
 public static void main(String[] args){
  if(args.length>0&&"--test".equals(args[0])){testar();return;}
  AtivoService service=new AtivoService();AtivoTI[] inventario=inventarioDemo();
  int totalTentativas=0;boolean rodando=true;
  try(Scanner scanner=new Scanner(System.in)){
   while(rodando&&scanner.hasNext()){
    try{
     System.out.print("Digite o ID do ativo (0 para sair): ");
     int id=scanner.nextInt();scanner.nextLine();
     if(id==0){rodando=false;continue;}
     AtivoTI ativo=service.buscarPorId(id,inventario);
     System.out.println("Sucesso: "+ativo.getModelo()+" encontrado.");
     new ChamadoSuporte(ativo).enviarAlerta("Verificação de rotina concluída.");
    }catch(InputMismatchException e){System.out.println("Erro: digite um número inteiro.");scanner.nextLine();}
    catch(EquipamentoNaoEncontradoException e){System.out.println("Erro de negócio: "+e.getMessage());}
    catch(IllegalArgumentException e){System.out.println("Erro de validação: "+e.getMessage());}
    finally{totalTentativas++;System.out.println("Operação processada. Tentativas: "+totalTentativas);}
   }
  }
  System.out.println("Sistema encerrado. Total de interações: "+totalTentativas);
 }
 static void testar(){
  AtivoTI[] a=inventarioDemo();AtivoService s=new AtivoService();
  try{verificar(s.buscarPorId(1,a)==a[0],"Busca válida");}catch(EquipamentoNaoEncontradoException e){throw new AssertionError(e);}
  try{s.buscarPorId(999,a);throw new AssertionError("Busca inválida");}catch(EquipamentoNaoEncontradoException e){verificar(true,"Exceção checked");}
  try{a[0].setStatus("Quebrado");throw new AssertionError("Status");}catch(StatusAtivoInvalidoException e){verificar("Ativo".equals(a[0].getStatus()),"Exceção de status preserva estado");}
  try{a[0].setModelo("");throw new AssertionError("Modelo");}catch(IllegalArgumentException e){verificar("Dell R740".equals(a[0].getModelo()),"Modelo inválido rejeitado");}
  try{a[0].setDataAquisicao(LocalDate.now().plusDays(1));throw new AssertionError("Data");}catch(IllegalArgumentException e){verificar(true,"Data futura rejeitada");}
  try{new ChamadoSuporte((AtivoTI)null);throw new AssertionError("Ativo nulo");}catch(IllegalArgumentException e){verificar(true,"Chamado sem ativo rejeitado");}
  ChamadoSuporte c=new ChamadoSuporte(101,"Suporte",a[0]);c.enviarAlerta("Teste");
  verificar("Manutenção".equals(a[0].getStatus()),"Vínculo altera status");
  verificar(a[0].calcularCustoManutencaoMensal()+a[1].calcularCustoManutencaoMensal()+a[2].calcularCustoManutencaoMensal()==1250,"Custos da Aula 07");
  verificar(verificarDuplicata(a,new Servidor(4,"PAT-001","Outro",LocalDate.now(),"Ativo")),"Duplicata lógica");
  a[0].setStatus("Desativado");
  try{a[0].setStatus("Ativo");throw new AssertionError("Reativação");}catch(StatusAtivoInvalidoException e){verificar(true,"Desativação definitiva");}
  System.out.println("Testes Aula 07 concluídos.");
 }
}