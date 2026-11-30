package Techlab;
import java.sql.Connection;
public interface IConexaoBD { Connection conectar() throws FalhaConexaoBDException; }