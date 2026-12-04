package Techlab.dao;
import Techlab.dto.ChamadoDTO;
import Techlab.exceptions.FalhaConexaoBDException;
import Techlab.interfaces.IConexaoBD;
import Techlab.interfaces.IPersistencia;
import java.sql.*;
import java.util.*;
public class ChamadoRepository implements IPersistencia<ChamadoDTO>{
 private final IConexaoBD bd;
 public ChamadoRepository(IConexaoBD bd){this.bd=bd;}
 private ChamadoDTO ler(ResultSet r)throws SQLException{return new ChamadoDTO(r.getInt("id"),r.getString("titulo"),r.getString("descricao"),r.getString("prioridade"),r.getString("status"),r.getString("data"),r.getInt("ativo_id"));}
 private void gravar(ChamadoDTO a,boolean novo){
  String sql=novo?"INSERT INTO chamados(titulo,descricao,prioridade,status,data,ativo_id,id) VALUES(?,?,?,?,?,?,?)":"UPDATE chamados SET titulo=?,descricao=?,prioridade=?,status=?,data=?,ativo_id=? WHERE id=?";
  try(Connection c=this.bd.conectar()){
   c.setAutoCommit(false);
   try(PreparedStatement p=c.prepareStatement(sql)){
    p.setString(1,a.titulo());p.setString(2,a.descricao());p.setString(3,a.prioridade());p.setString(4,a.status());p.setString(5,a.data());p.setInt(6,a.ativoId());p.setInt(7,a.id());if(p.executeUpdate()!=1)throw new IllegalArgumentException("Chamado não encontrado");
    if(novo||"ALTA".equals(a.prioridade()))try(PreparedStatement q=c.prepareStatement("UPDATE ativos SET status=? WHERE id=? AND status<>?")){q.setString(1,"Manutenção");q.setInt(2,a.ativoId());q.setString(3,"Desativado");if(q.executeUpdate()!=1)throw new IllegalArgumentException("Ativo desativado ou inexistente");}
    c.commit();
   }catch(SQLException|RuntimeException e){c.rollback();throw e;}
  }catch(SQLException e){throw new FalhaConexaoBDException("Falha ao gravar chamado: "+e.getMessage(),e);}
 }
 public void criar(ChamadoDTO item){this.gravar(item,true);}
 public void atualizar(ChamadoDTO item){this.gravar(item,false);}
 public Optional<ChamadoDTO> buscar(int id){try(Connection c=this.bd.conectar();PreparedStatement p=c.prepareStatement("SELECT * FROM chamados WHERE id=?")){p.setInt(1,id);try(ResultSet r=p.executeQuery()){return r.next()?Optional.of(this.ler(r)):Optional.empty();}}catch(SQLException e){throw new FalhaConexaoBDException("Falha na busca",e);}}
 public List<ChamadoDTO> listar(){List<ChamadoDTO> lista=new ArrayList<>();try(Connection c=this.bd.conectar();PreparedStatement p=c.prepareStatement("SELECT * FROM chamados ORDER BY id");ResultSet r=p.executeQuery()){while(r.next())lista.add(this.ler(r));return lista;}catch(SQLException e){throw new FalhaConexaoBDException("Falha na listagem",e);}}
 public void excluir(int id){try(Connection c=this.bd.conectar();PreparedStatement p=c.prepareStatement("DELETE FROM chamados WHERE id=?")){p.setInt(1,id);if(p.executeUpdate()!=1)throw new IllegalArgumentException("Chamado não encontrado");}catch(SQLException e){throw new FalhaConexaoBDException("Falha na exclusão",e);}}
}