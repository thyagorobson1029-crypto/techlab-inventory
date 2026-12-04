package Techlab.testes;
import Techlab.dao.AtivoRepository;
import Techlab.service.AtivoService;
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
import java.nio.file.*;
import java.util.*;
public class TestesIntegracao{
 static void ok(boolean b,String msg){if(!b)throw new AssertionError(msg);System.out.println("[OK] "+msg);}
 public static void executar()throws Exception{
  Path pasta=Files.createTempDirectory("techlab-test");
  try{
   String arquivo=pasta.resolve("teste.db").toString();ConexaoSQLite bd=new ConexaoSQLite(arquivo);bd.inicializar();
   AtivoRepository ar=new AtivoRepository(bd);ChamadoRepository cr=new ChamadoRepository(bd);
   Servidor s=new Servidor(1,"PAT-1","Dell","2024-01-01","Ativo","10.0.0.1","Linux");s.setQuantidadeRAM(32);s.setProcessador("Xeon");ar.criar(s);
   ar.criar(new EstacaoTrabalho(2,"PAT-2","HP","2024-01-01","Ativo","User","TI"));
   ar.criar(new DispositivoRede(3,"PAT-3","Cisco","2024-01-01","Ativo","Switch",48));
   ar.criar(new Impressora(4,"PAT-4","Laser","2024-01-01","Ativo",10));
   ok(ar.listar().size()==4,"CRUD ativos: cadastro e listagem dos quatro tipos");
   ok(((Servidor)ar.buscar(1).orElseThrow()).getQuantidadeRAM()==32,"DTO preserva atributos especializados");
   s.setModelo("Dell ' OR 1=1 --");ar.atualizar(s);
   ok(ar.buscar(1).orElseThrow().getModelo().equals(s.getModelo())&&ar.listar().size()==4,"SQL parametrizado e atualizacao");
   try{ar.criar(new Impressora(5,"PAT-1","X","2024-01-01","Ativo",0));throw new AssertionError("Duplicata");}catch(FalhaConexaoBDException e){ok(true,"Patrimonio duplicado rejeitado");}
   ChamadoDTO c=new ChamadoDTO(1,"Falha","Descricao","ALTA","Aberto","2024-01-01",1);cr.criar(c);
   ok(cr.buscar(1).orElseThrow().equals(c)&&cr.listar().size()==1,"CRUD chamado: cadastro, busca e listagem");
   ok("Manutenção".equals(ar.buscar(1).orElseThrow().getStatus()),"Status de ativo atualizado na transacao");
   cr.atualizar(new ChamadoDTO(1,"Resolvido","Descricao","MEDIA","Fechado","2024-01-01",1));
   ok("Fechado".equals(cr.buscar(1).orElseThrow().status()),"Atualizacao chamado");
   try{ar.excluir(1);throw new AssertionError("FK");}catch(FalhaConexaoBDException e){ok(true,"Integridade referencial");}
   new PersistenciaCSV().salvar(pasta,ar.listar(),cr.listar());
   ok(Files.readString(pasta.resolve("ativos.csv")).contains("PAT-1")&&Files.readString(pasta.resolve("chamados.csv")).contains("Resolvido"),"Exportacao CSV");
   AtivoRepository reaberto=new AtivoRepository(new ConexaoSQLite(arquivo));ok(reaberto.listar().size()==4,"Persistencia apos nova conexao");
   cr.excluir(1);ar.excluir(1);ok(cr.listar().isEmpty()&&ar.buscar(1).isEmpty(),"Exclusao de chamado e ativo");
   try{new AtivoService().buscarPorId(999,ar.listar().toArray(AtivoTI[]::new));throw new AssertionError("Busca");}catch(EquipamentoNaoEncontradoException e){ok(true,"Excecao checked");}
   int idAuto=ar.criarAutomatico(new Impressora(1,"PAT-AUTO","Auto","2024-01-01","Ativo",0));ok(idAuto>4&&ar.buscar(idAuto).isPresent(),"ID automatico de ativo");int idChamado=cr.criarAutomatico(new ChamadoDTO(1,"Auto","Teste","MEDIA","Aberto","2024-01-01",idAuto));ok(cr.buscar(idChamado).orElseThrow().ativoId()==idAuto,"ID automatico de chamado");try{s.setStatus("Invalido");throw new AssertionError("Status");}catch(StatusAtivoInvalidoException e){ok(true,"Excecao unchecked");}
  }finally{try(var paths=Files.walk(pasta)){for(Path p:paths.sorted(Comparator.reverseOrder()).toList())Files.deleteIfExists(p);}}
 }
}