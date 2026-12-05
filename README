# Criptocriaturas: Batalha & Cuidado

Jogo de terminal em Java em que o jogador escolhe uma criatura (fera ou ave), alimenta e cuida do seu humor. Animais felizes têm mais força na arena, e os tristes podem se recusar a lutar.

## Sobre o jogo

- Escolha entre **feras** e **aves**.
- Alimente o animal e gerencie o humor dele. Acima de 75% de felicidade, ele fica mais forte para o combate.
- Animais tristes podem se recusar a entrar na arena.
- O progresso pode ser salvo em um arquivo `.txt`.

## Como executar

Pré-requisito: JDK instalado (Java 17 ou superior).

1. Abra o terminal na pasta raiz do projeto.
2. Compile o código:
   ```bash
   javac -d bin src/jogo/**/*.java
   ```
3. Execute:
   ```bash
   java -cp bin jogo.execoes.Principal
   ```

## Conceitos de POO aplicados

- **Encapsulamento:** atributos privados na classe `Animal`, com getters e setters controlados.
- **Herança:** as classes `Fera` e `Ave` herdam da classe abstrata `Animal`.
- **Classe abstrata:** `Animal` serve de molde e não pode ser instanciada diretamente.
- **Polimorfismo:** o cálculo do dano depende do humor atual, e o método `emitirSom()` varia por espécie.
- **Interface:** `ActionCombate` define o comportamento de batalha.
- **Tratamento de exceções:**
  - `AnimalTristeException` (checada)
  - `AlimentoInvalidoException` (não checada)
- **Estruturas de dados:** `ArrayList` para gerenciar o animal e `HashMap` para organizar a despensa de alimentos.
- **Arquivos:** o save do animal é exportado em `.txt`, e o jogo lê o `cheat.txt` para o easter egg.

## Item criativo (funcionalidade extra)

Se você criar um arquivo chamado `cheat.txt` na raiz do jogo com a palavra `FELICIDADE`, o sistema lê esse arquivo e deixa o animal ativo com 100% de felicidade. É um segredo de sorte.

## Estrutura do projeto
```
JogodeAnimais/
├── src/jogo/        # código-fonte
├── diagrama.png     # diagrama de classes
├── cheat.txt        # (opcional) easter egg
└── README.md
```
## Tecnologias

- Java
- Programação orientada a objetos
