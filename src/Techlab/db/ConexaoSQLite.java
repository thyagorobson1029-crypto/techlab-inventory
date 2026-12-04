package Techlab.db;
import Techlab.exceptions.FalhaConexaoBDException;
import Techlab.interfaces.IConexaoBD;
import java.sql.*;
public class ConexaoSQLite implements IConexaoBD {
 private final String url;
 public ConexaoSQLite(String arquivo){this.url="jdbc:sqlite:"+arquivo;}
 public Connection conectar(){
  try {Connection c=DriverManager.getConnection(this.url);try(Statement s=c.createStatement()){s.execute("PRAGMA foreign_keys=ON");}return c;}
  catch(SQLException e){throw new FalhaConexaoBDException("Falha na conexão SQLite",e);}
 }
 public void inicializar(){
  try(Connection c=this.conectar();Statement s=c.createStatement()){
   s.execute("CREATE TABLE IF NOT EXISTS ativos(id INTEGER PRIMARY KEY, patrimonio TEXT NOT NULL UNIQUE, modelo TEXT NOT NULL, data TEXT NOT NULL, status TEXT NOT NULL, tipo TEXT NOT NULL, extra1 TEXT, extra2 TEXT, extra3 TEXT, extra4 TEXT, numero INTEGER)");
   s.execute("CREATE TABLE IF NOT EXISTS chamados(id INTEGER PRIMARY KEY, titulo TEXT NOT NULL, descricao TEXT NOT NULL, prioridade TEXT NOT NULL, status TEXT NOT NULL, data TEXT NOT NULL, ativo_id INTEGER NOT NULL REFERENCES ativos(id) ON DELETE RESTRICT)");
  }catch(SQLException e){throw new FalhaConexaoBDException("Falha ao criar tabelas",e);}
 }
}