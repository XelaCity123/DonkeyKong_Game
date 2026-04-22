# 🦍 Donkey Kong - Projeto de POO 2024/25

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=java&logoColor=white)
![ISCTE](https://img.shields.io/badge/University-ISCTE--IUL-blue?style=for-the-badge)

Este projeto consiste no desenvolvimento de um motor de jogo para um clone do clássico **Donkey Kong**, realizado no âmbito da unidade curricular de **Programação Orientada a Objetos**.

## 🎮 Resumo do Jogo
O jogador controla o **Jump-Man**, que deve percorrer diversas salas repletas de plataformas e escadas. O objetivo é evitar os ataques do **Donkey Kong** (bananas, armadilhas) e interagir com objetos estratégicos (espadas, bifes) até chegar ao objetivo final: salvar a princesa.

### Principais Mecânicas Implementadas:
- **Movimentação Realista:** Sistema de gravidade ("queda") e subida de escadas.
- **Interação com Objetos:** Itens de interação única (Bife para restaurar vida, Espada para ataque) e múltipla (Armadilhas).
- **IA do Adversário:** Movimentação autónoma e lançamentos de projéteis (bananas).
- **Persistência de Dados:** Sistema de *Highscores* que armazena os 10 melhores tempos em ficheiros.
- **Progressão:** Leitura dinâmica de níveis através de ficheiros de configuração (`levelN.txt`).

## 🛠️ Arquitetura e Conceitos Aplicados
O projeto foi estruturado com foco na flexibilidade e extensibilidade, utilizando os pilares de POO:

- **Singleton Pattern:** Implementado na classe `GameEngine` para centralizar a gestão do jogo.
- **Herança e Polimorfismo:** Classe base abstrata para todos os elementos do jogo, permitindo a gestão uniforme de diferentes entidades.
- **Interfaces:** Utilização da interface `ImageTile` para renderização gráfica e interfaces customizadas para definir comportamentos (ex: `Interatível`, `Atacável`).
- **Padrão Observer:** Integração com a GUI fornecida através do método `update()`.
- **Tratamento de Exceções:** Gestão de erros na leitura de ficheiros de nível e escrita de pontuações.

## 🚀 Como Executar
1. Certifica-te de que tens o **Java 17** (ou superior) instalado.
2. Clona este repositório.
3. Importa o projeto para o **Eclipse** (ou o teu IDE de preferência).
4. Adiciona a biblioteca **GraphPack** ao Build Path.
5. Executa a partir da classe que contém o método `main`.

## 📂 Estrutura de Ficheiros
- `src/`: Contém toda a lógica do motor de jogo.
- `levels/`: Ficheiros `.txt` com a configuração de cada nível.
- `images/`: Sprites e assets visuais (Pixel Dungeon assets).

---

## 👨‍💻 Autores
* **Alexandre Duarte** - 122657
* **Rafael Costa** - 122645

---
*Projeto desenvolvido para a disciplina de Programação Orientada a Objetos (2024/2025).*
