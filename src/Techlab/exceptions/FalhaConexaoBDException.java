package Techlab.exceptions;

public class FalhaConexaoBDException extends RuntimeException {
 public FalhaConexaoBDException(String mensagem,Throwable causa){super(mensagem,causa);}
}