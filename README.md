# TechLab Inventory & Service Desk

Projeto acadêmico de Programação Orientada a Objetos e Persistência, desenvolvido em Java 21.

## Etapa atual: Aula 06
Encapsulamento, referências compartilhadas, histórico circular, construtores sobrecarregados, igualdade lógica, arrays fixos e busca de chamados.

## Executar
Na raiz do projeto, com JDK 21:

    javac -encoding UTF-8 -d . AtivoTI.java ChamadoSuporte.java Main.java
    java Techlab.Main

## Testar

    java Techlab.Main --test

O menu mantém até cinco ativos e cinco chamados em memória. Não há persistência nesta etapa.

## Arquitetura
AtivoTI representa equipamentos, com igualdade por patrimônio. ChamadoSuporte representa tickets, com igualdade por ID e referência ao ativo. Main contém a interface de terminal e os testes.

Os status de ativos seguem a Aula 03: Ativo, Em Manutenção e Descartado. O nome é um acesso alternativo ao modelo, preservando os requisitos anteriores. Os construtores simplificados de ativos usam ID provisório 1; a identidade lógica nesta etapa é o patrimônio. Chamados sem ativo permanecem rascunhos.
## Aula 05
Heranca, polimorfismo e especializacoes de ativos. Impressora e alerta critico incluidos.

## Aula 06
AtivoTI abstrata, INotificavel e custos polimorficos. Status estritos da Aula 06 substituem ALERTA_CRITICO; prioridade alta continua notificavel e em manutencao. Impressora: custo didatico de R$ 80. Estacao preserva usuario e departamento, com monitor por setter.
