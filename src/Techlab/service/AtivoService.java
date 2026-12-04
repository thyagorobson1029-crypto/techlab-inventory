package Techlab.service;
import Techlab.negocio.AtivoTI;
import Techlab.exceptions.EquipamentoNaoEncontradoException;
public class AtivoService {
 public AtivoTI buscarPorId(int id,AtivoTI[] inventario) throws EquipamentoNaoEncontradoException {
  if(inventario!=null)for(AtivoTI ativo:inventario)if(ativo!=null&&ativo.getId()==id)return ativo;
  throw new EquipamentoNaoEncontradoException("Equipamento com ID "+id+" não encontrado.");
 }
}