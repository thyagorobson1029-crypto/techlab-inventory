package Techlab.dao;
import Techlab.dto.AtivoDTO;
import Techlab.negocio.AtivoTI;
import Techlab.exceptions.FalhaConexaoBDException;
import Techlab.interfaces.IConexaoBD;
import Techlab.interfaces.IPersistencia;
import java.sql.*;
import java.util.*;
public class AtivoRepository implements IPersistencia<AtivoTI>{
 private final IConexaoBD bd;
 public AtivoRepository(IConexaoBD bd){this.bd=bd;}
 private AtivoTI ler(ResultSet r)throws SQLException{return new AtivoDTO(r.getInt("id"),r.getString("patrimonio"),r.getString("modelo"),r.getString("data"),r.getString("status"),r.getString("tipo"),r.getString("extra1"),r.getString("extra2"),r.getString("extra3"),r.getString("extra4"),r.getInt("numero")).objeto();}
 private int gravar(AtivoTI item,boolean novo,boolean automatico){
  AtivoDTO a=AtivoDTO.de(item);
  String sql=novo?"INSERT INTO ativos(patrimonio,modelo,data,status,tipo,extra1,extra2,extra3,extra4,numero,id) VALUES(?,?,?,?,?,?,?,?,?,?,?)":"UPDATE ativos SET patrimonio=?,modelo=?,data=?,status=?,tipo=?,extra1=?,extra2=?,extra3=?,extra4=?,numero=? WHERE id=?";
  try(Connection c=this.bd.conectar();PreparedStatement p=c.prepareStatement(sql)){
   p.setString(1,a.patrimonio());p.setString(2,a.modelo());p.setString(3,a.data());p.setString(4,a.status());p.setString(5,a.tipo());p.setString(6,a.extra1());p.setString(7,a.extra2());p.setString(8,a.extra3());p.setString(9,a.extra4());p.setInt(10,a.numero());if(automatico)p.setNull(11,Types.INTEGER);else p.setInt(11,a.id());if(p.executeUpdate()!=1)throw new IllegalArgumentException("Ativo não encontrado");
  if(automatico)try(Statement q=c.createStatement();ResultSet r=q.executeQuery("SELECT last_insert_rowid()")){if(r.next()){int id=r.getInt(1);item.setId(id);return id;}throw new SQLException("ID nao retornado");}return a.id();}catch(SQLException e){throw new FalhaConexaoBDException("Falha ao gravar ativo: "+e.getMessage(),e);}
 }
 public int criarAutomatico(AtivoTI item){return this.gravar(item,true,true);} public void criar(AtivoTI item){this.gravar(item,true,false);}
 public void atualizar(AtivoTI item){this.gravar(item,false,false);}
 public Optional<AtivoTI> buscar(int id){try(Connection c=this.bd.conectar();PreparedStatement p=c.prepareStatement("SELECT * FROM ativos WHERE id=?")){p.setInt(1,id);try(ResultSet r=p.executeQuery()){return r.next()?Optional.of(this.ler(r)):Optional.empty();}}catch(SQLException e){throw new FalhaConexaoBDException("Falha na busca",e);}}
 public List<AtivoTI> listar(){List<AtivoTI> lista=new ArrayList<>();try(Connection c=this.bd.conectar();PreparedStatement p=c.prepareStatement("SELECT * FROM ativos ORDER BY id");ResultSet r=p.executeQuery()){while(r.next())lista.add(this.ler(r));return lista;}catch(SQLException e){throw new FalhaConexaoBDException("Falha na listagem",e);}}
 public void excluir(int id){try(Connection c=this.bd.conectar();PreparedStatement p=c.prepareStatement("DELETE FROM ativos WHERE id=?")){p.setInt(1,id);if(p.executeUpdate()!=1)throw new IllegalArgumentException("Ativo não encontrado");}catch(SQLException e){throw new FalhaConexaoBDException("Não foi possível excluir ativo (verifique chamados vinculados)",e);}}
}