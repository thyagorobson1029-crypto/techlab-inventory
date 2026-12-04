# TechLab Inventory & Service Desk

Projeto academico de Programacao Orientada a Objetos e Persistencia. Java 21, SQLite via JDBC, Git e GitHub.

## Execucao (Windows)
Instale JDK 21. Na raiz do repositorio, execute no PowerShell:
    
    powershell -ExecutionPolicy Bypass -File executar.ps1

O script baixa as dependencias do Maven Central, compila e inicia o menu. Para testes:
    
    powershell -ExecutionPolicy Bypass -File executar.ps1 -Teste

## Execucao (Linux/macOS)
Instale JDK 21 e curl. Execute na raiz:
    
    bash executar.sh

Para testes: bash executar.sh --test

## Funcionalidades
CRUD de ativos e chamados, busca por ID, filtro por texto, ordenacao por modelo, custos de manutencao, exportacao CSV. O banco techlab.db e criado automaticamente. Os arquivos CSV sao gravados em export/. Os dados locais e dependencias nao sao versionados.

## Arquitetura
As classes estao organizadas em src/Techlab, com pacotes negocio, dao, db, interfaces, service, dto, exceptions e testes. O SQLite gera os IDs de novos ativos e chamados no menu. As regras de negocio da Aula 07 foram preservadas.

Main (CLI) -> AtivoRepository / ChamadoRepository (DAO) -> IConexaoBD / ConexaoSQLite -> SQLite.
AtivoTI (abstrata) -> Servidor, EstacaoTrabalho, DispositivoRede, Impressora.
ChamadoSuporte associa um AtivoTI e implementa INotificavel. DTOs transportam os dados sem efeitos colaterais ao consultar. IPersistencia define o contrato CRUD. PreparedStatement parametriza entradas SQL. Chaves estrangeiras impedem exclusao de ativos com chamados.

## Regras
Status finais da Aula 07: Ativo, Manutencao (com acento), Desativado. Custos mensais didaticos: servidor 800, estacao 150, rede 300, impressora 80 reais. Os commits das aulas preservam as regras divergentes anteriores. A abertura de chamado coloca o ativo em manutencao. O historico circular de status permanece em memoria, nao e persistido. CSV e uma exportacao local; SQLite e a fonte de dados principal.

## Testes
TestesIntegracao utiliza banco temporario e verifica CRUD, atributos especializados, duplicidade, integridade referencial, SQL parametrizado, CSV, excecoes e persistencia. O banco real nao e alterado pelos testes.
