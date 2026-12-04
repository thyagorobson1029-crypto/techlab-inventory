package Techlab.dao;
import Techlab.dto.AtivoDTO;
import Techlab.negocio.AtivoTI;
import Techlab.dto.ChamadoDTO;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.io.IOException;
import java.util.*;
public class PersistenciaCSV {
 private static String linha(Object... campos){return Arrays.stream(campos).map(v->"\""+String.valueOf(v).replace("\"","\"\"")+"\"").reduce((a,b)->a+","+b).orElse("");}
 public void salvar(Path pasta,List<AtivoTI> ativos,List<ChamadoDTO> chamados)throws IOException{
  Files.createDirectories(pasta);
  List<String> a=new ArrayList<>(),c=new ArrayList<>();
  a.add("id,patrimonio,modelo,data,status,tipo,extra1,extra2,extra3,extra4,numero");
  for(AtivoTI item:ativos){AtivoDTO d=AtivoDTO.de(item);a.add(linha(d.id(),d.patrimonio(),d.modelo(),d.data(),d.status(),d.tipo(),d.extra1(),d.extra2(),d.extra3(),d.extra4(),d.numero()));}
  c.add("id,titulo,descricao,prioridade,status,data,ativoId");
  for(ChamadoDTO d:chamados)c.add(linha(d.id(),d.titulo(),d.descricao(),d.prioridade(),d.status(),d.data(),d.ativoId()));
  Files.write(pasta.resolve("ativos.csv"),a,StandardCharsets.UTF_8);Files.write(pasta.resolve("chamados.csv"),c,StandardCharsets.UTF_8);
 }
}