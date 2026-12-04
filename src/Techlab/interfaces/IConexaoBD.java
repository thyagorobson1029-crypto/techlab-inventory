package Techlab.interfaces;
import Techlab.exceptions.FalhaConexaoBDException;
import java.sql.Connection;
public interface IConexaoBD { Connection conectar() throws FalhaConexaoBDException; }