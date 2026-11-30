# TechLab Inventory & Service Desk

Projeto acadêmico de Programação Orientada a Objetos e Persistência, desenvolvido em Java 21.

## Etapa atual: Aula 03
Modelagem de ativos de TI e chamados de suporte com encapsulamento, validações manuais e associação direta de objetos. A prioridade ALTA encaminha o ativo para manutenção.

## Executar
Na pasta do projeto, com JDK 21 instalado:

    javac -encoding UTF-8 AtivoTI.java ChamadoSuporte.java Main.java
    java Main

## Testar

    java Main --test

O menu usa Scanner e mantém um ativo em memória, conforme a restrição da Aula 02 (sem coleções ou bibliotecas externas).

## Evolução
A Aula 02 utiliza os status Disponível, Em Uso e Manutenção, substituindo os status da Aula 01. O histórico Git preserva a implementação anterior. A garantia continua disponível. Persistência, herança e abstração serão implementadas nas etapas posteriores.

## Aula 03
Referências compartilhadas, comparação por identidade, prevenção de NullPointerException e buffer circular dos últimos cinco status válidos. A Aula 03 retoma os status Ativo, Em Manutenção e Descartado. Chamados sem ativo são permitidos apenas como rascunhos, não como chamados completos.
