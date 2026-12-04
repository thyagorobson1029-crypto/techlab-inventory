package Techlab.interfaces;

import java.util.List;
import java.util.Optional;
public interface IPersistencia<T> {
 void criar(T item); Optional<T> buscar(int id); List<T> listar(); void atualizar(T item); void excluir(int id);
}