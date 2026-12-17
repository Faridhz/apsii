# Análise e Projeto de Sistemas II

Exercícios acadêmicos em Java sobre orientação a objetos, com exemplos de cadastros, folha de pagamento e cálculo de áreas.

## Demonstrações

Capturas das atividades executadas no terminal com Java 21. Os dados apresentados nas demonstrações são exemplos.

### Atividade 4 · Figuras geométricas

O programa lista um triângulo e dois losangos e calcula a área total.

![Execução da Atividade 4: um triângulo, dois losangos e área total de 35.0](docs/screenshots/atividade-4-figuras.png)

### Atividade 3 · Produtos

O programa recebe os dados de um livro e de um CD e exibe as informações do CD cadastrado.

![Execução interativa da Atividade 3: cadastro de livro e CD, com resumo do CD Demo](docs/screenshots/atividade-3-produtos.png)

### Atividade 2 · Folha de pagamento

O programa mostra o salário e o desconto de quatro perfis de exemplo: funcionário, funcionário CLT, gerente e estagiário.

![Execução da Atividade 2: folha de pagamento com quatro perfis de exemplo](docs/screenshots/atividade-2-folha.png)

## Como executar

Com o JDK 21 instalado, rode os comandos na raiz do repositório. Os exemplos abaixo usam Bash (no Windows, use o Git Bash).

```bash
mkdir -p out/{atividade2,atividade3,atividade4}

javac -encoding UTF-8 -d out/atividade2 atividade2/*.java
java -cp out/atividade2 atividade2.main

javac -encoding UTF-8 -d out/atividade3 Atividade3/src/pr/apsII/atividade3/*.java
java -Duser.language=en -Duser.country=US -cp out/atividade3 pr.apsII.atividade3.Principal

javac -encoding UTF-8 -d out/atividade4 atividade4/src/aula4/*.java
java -cp out/atividade4 aula4.ProgramaDasFiguras
```

Na Atividade 3, use ponto como separador decimal (por exemplo, `29.90`). O diretório `exercicio01` contém as classes da agenda de aniversários, sem um ponto de entrada para execução direta.
