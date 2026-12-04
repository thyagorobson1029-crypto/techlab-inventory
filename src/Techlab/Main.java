package Techlab;
import Techlab.dao.AtivoRepository;
import Techlab.negocio.AtivoTI;
import Techlab.dto.ChamadoDTO;
import Techlab.dao.ChamadoRepository;
import Techlab.db.ConexaoSQLite;
import Techlab.negocio.DispositivoRede;
import Techlab.exceptions.EquipamentoNaoEncontradoException;
import Techlab.negocio.EstacaoTrabalho;
import Techlab.exceptions.FalhaConexaoBDException;
import Techlab.negocio.Impressora;
import Techlab.dao.PersistenciaCSV;
import Techlab.negocio.Servidor;
import Techlab.exceptions.StatusAtivoInvalidoException;
import Techlab.testes.TestesIntegracao;
import java.util.*;
import java.nio.file.*;
import java.time.LocalDate;
public class Main {
 private static String ler(Scanner s,String pergunta){System.out.println(pergunta);return s.nextLine().trim();}
 private static int numero(Scanner s,String pergunta){return Integer.parseInt(ler(s,pergunta));}
 private static AtivoTI ativo(Scanner s,int id){
  String tipo=ler(s,"Tipo: 1 Servidor / 2 Estacao / 3 Rede / 4 Impressora"),pat=ler(s,"Patrimonio:"),mod=ler(s,"Modelo:"),data=ler(s,"Data AAAA-MM-DD:"),st=ler(s,"Status: Ativo / Manutenção / Desativado");
  return switch(tipo){
   case "1" -> {Servidor a=new Servidor(id,pat,mod,data,st,ler(s,"IP:"),ler(s,"Sistema operacional:"));a.setQuantidadeRAM(numero(s,"RAM GB:"));a.setProcessador(ler(s,"Processador:"));yield a;}
   case "2" -> {EstacaoTrabalho a=new EstacaoTrabalho(id,pat,mod,data,st,ler(s,"Usuario:"),ler(s,"Departamento:"));a.setMonitorModelo(ler(s,"Monitor:"));yield a;}
   case "3" -> new DispositivoRede(id,pat,mod,data,st,ler(s,"Tipo de rede:"),numero(s,"Portas:"));
   case "4" -> new Impressora(id,pat,mod,data,st,numero(s,"Paginas:"));
   default -> throw new IllegalArgumentException("Tipo invalido");
  };
 }
 private static ChamadoDTO chamado(Scanner s,int id,String data){
  return new ChamadoDTO(id,ler(s,"Titulo:"),ler(s,"Descricao:"),ler(s,"Prioridade BAIXA / MEDIA / ALTA:").toUpperCase(Locale.ROOT),ler(s,"Status Aberto / Em Atendimento / Fechado:"),data,numero(s,"ID do ativo:"));
 }
 public static void main(String[] args)throws Exception{
  if(args.length>0&&"--test".equals(args[0])){TestesIntegracao.executar();return;}
  ConexaoSQLite bd=new ConexaoSQLite("techlab.db");bd.inicializar();
  AtivoRepository ar=new AtivoRepository(bd);ChamadoRepository cr=new ChamadoRepository(bd);int tentativas=0;
  try(Scanner s=new Scanner(System.in,java.nio.charset.StandardCharsets.UTF_8)){
   while(true){
    System.out.println("\nTECHLAB INVENTORY & SERVICE DESK\n1 Cadastrar ativo | 2 Listar | 3 Buscar | 4 Alterar | 5 Excluir\n6 Abrir chamado | 7 Listar chamados | 8 Buscar chamado | 9 Alterar chamado | 10 Excluir chamado\n11 Filtrar e ordenar | 12 Exportar CSV | 13 Custos mensais | 0 Sair");
    if(!s.hasNextLine())break;
    String op=s.nextLine().trim();if("0".equals(op))break;
    try{
     switch(op){
      case "1" -> {int id=ar.criarAutomatico(ativo(s,1));System.out.println("Ativo cadastrado. ID: "+id);}
      case "2" -> ar.listar().forEach(System.out::println);
      case "3" -> System.out.println(ar.buscar(numero(s,"ID:")).orElseThrow(()->new EquipamentoNaoEncontradoException("Ativo nao encontrado")));
      case "4" -> {int id=numero(s,"ID:");AtivoTI antigo=ar.buscar(id).orElseThrow(()->new EquipamentoNaoEncontradoException("Ativo nao encontrado"));AtivoTI novo=ativo(s,id);if("Desativado".equals(antigo.getStatus())&&!"Desativado".equals(novo.getStatus()))throw new StatusAtivoInvalidoException("Desativacao definitiva");ar.atualizar(novo);}
      case "5" -> ar.excluir(numero(s,"ID:"));
      case "6" -> {ChamadoDTO c=chamado(s,1,LocalDate.now().toString());int id=cr.criarAutomatico(c);System.out.println("[ALERTA SERVICE DESK] Chamado aberto: "+c.titulo()+" | ID: "+id);}
      case "7" -> cr.listar().forEach(System.out::println);
      case "8" -> System.out.println(cr.buscar(numero(s,"ID:")).orElseThrow(()->new IllegalArgumentException("Chamado nao encontrado")));
      case "9" -> {int id=numero(s,"ID:");ChamadoDTO anterior=cr.buscar(id).orElseThrow(()->new IllegalArgumentException("Chamado nao encontrado"));cr.atualizar(chamado(s,id,anterior.data()));}
      case "10" -> cr.excluir(numero(s,"ID:"));
      case "11" -> {String filtro=ler(s,"Texto do modelo, patrimonio ou status:").toLowerCase(Locale.ROOT);ar.listar().stream().filter(a->(a.getModelo()+" "+a.getPatrimonio()+" "+a.getStatus()).toLowerCase(Locale.ROOT).contains(filtro)).sorted(Comparator.comparing(AtivoTI::getModelo)).forEach(System.out::println);}
      case "12" -> {new PersistenciaCSV().salvar(Path.of("export"),ar.listar(),cr.listar());System.out.println("CSV salvo em export/");}
      case "13" -> {double total=0;for(AtivoTI a:ar.listar()){double custo=a.calcularCustoManutencaoMensal();total+=custo;System.out.printf("%s: R$ %.2f%n",a.getModelo(),custo);}System.out.printf("Total: R$ %.2f%n",total);}
      default -> System.out.println("Opcao invalida");
     }
    }catch(EquipamentoNaoEncontradoException|IllegalArgumentException|FalhaConexaoBDException|java.io.IOException e){System.out.println("Erro: "+e.getMessage());}
    finally{System.out.println("Operacao processada. Tentativas: "+(++tentativas));}
   }
  }
  System.out.println("Sistema encerrado. Total: "+tentativas);
 }
}