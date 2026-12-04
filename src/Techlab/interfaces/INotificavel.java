package Techlab.interfaces;

public interface INotificavel {
 void enviarAlerta(String mensagem);
 default void enviarNotificacao(String mensagem){this.enviarAlerta(mensagem);}
}