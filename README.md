===========================================
Trabalho de Infraestrutura de Software
Problema dos Barbeiros (Deadlocks e Monitores)
===========================================

Turma: B

Integrantes do grupo:
- Artur Antunes de Souza
- Rodrigo Lucena Cavalcanti

-------------------------------------------
1. Descrição do projeto
-------------------------------------------

Este projeto implementa o clássico problema de sincronização conhecido como
"Problema dos Barbeiros Dorminhocos".

O objetivo é desenvolver uma solução em Java que utilize **exclusivamente monitores**
(synchronized, wait e notifyAll) para coordenar a execução concorrente entre
múltiplas threads representando barbeiros e clientes.

A barbearia contém:
- n barbeiros (cada um com sua cadeira de corte)
- m cadeiras de espera
- um número total de clientes que entram e saem continuamente

A implementação garante:
- Atendimento em **ordem de chegada** (fila FIFO)
- Acordar o **cliente correto** para cada barbeiro
- Comportamento correto quando a barbearia está cheia (cliente sai)
- Barbeiros **dormem** quando não há clientes e **acordam** quando um novo chega
- Nenhum deadlock, starvation ou condição de corrida

-------------------------------------------
2. Estrutura do projeto
-------------------------------------------

O projeto é composto pelos seguintes arquivos:

- Main.java ............. Classe principal que inicializa as threads
- Barbearia.java ........ Monitor que controla a sincronização
- Barbeiro.java ......... Classe que representa os barbeiros (threads)
- Cliente.java .......... Classe que representa os clientes (threads)
- Pessoa.java ........... Classe base com o identificador comum

-------------------------------------------
3. Como compilar e executar
-------------------------------------------

### Passo 1: Compilar
Abra o terminal na pasta onde estão os arquivos `.java` e execute:
    javac *.java

Isso gera os arquivos `.class` correspondentes.

### Passo 2: Executar
Para rodar a simulação, execute o comando:
    java Main <nBarbeiros> <mCadeirasEspera> <totalClientes>

Exemplo:
    java Main 3 5 15

Onde:
- 3  → número de barbeiros
- 5  → número de cadeiras de espera
- 15 → número total de clientes

### Passo 3: Encerramento automático
Por ser apenas um exemplo o programa foi configurado para rodar por **30 segundos**
e encerrar automaticamente, exibindo a mensagem:
    "⏹ Tempo limite atingido. Encerrando a simulação..."

Durante a execução, o sistema imprimirá mensagens informando os estados
dos barbeiros e clientes (esperando, cortando, saindo, dormindo, etc.).

-------------------------------------------
4. Observações técnicas
-------------------------------------------

- Sincronização feita **apenas com monitores Java** (synchronized, wait, notifyAll).
- Fila de espera implementada com estrutura FIFO (`LinkedList`).
- Sem uso de semáforos, ReentrantLock ou classes auxiliares de concorrência.
- Clientes e barbeiros operam em loops contínuos, simulando uma barbearia em funcionamento.
- Cada cliente aguarda entre 3 e 5 segundos antes de retornar à barbearia.
- Cada barbeiro aguarda entre 1 e 3 segundos entre cortes.

-------------------------------------------
5. Execução e encerramento
-------------------------------------------

A simulação roda por tempo determinado (30 segundos).  
Para interromper manualmente antes disso, pressione **Ctrl + C** no terminal.
