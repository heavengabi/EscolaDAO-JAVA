# Projeto Escola Utilizando DAO - Java + JDBC
Este projeto foi desnevolvido para demonstrar na prática como funciona a **arquitetura em camadas** utilizando **Java** e **MySQL**, aplicando o padrão **DAO(Data Access Object)**.

O sistema permite cadastrar alunos e listar alunos armazenando em um banco de dados. 

--- 

## Objetivos do Projeto 
- Separar responsabilidades no cõdigo
- Demnonstrar a comunicação entre Java e Banco de Dados
- Aplicar boas práticas como:
- DAO
- MODEL
- Factory de Conexão
- Evitar SQL Injection
- Facilitar a manutenção e evolução do Sistema
---
# Estrutura do Projeto

<img width="410" height="180" alt="image" src="https://github.com/user-attachments/assets/50f32627-fe15-46e6-90bb-f1cc7e38188a" />

---
## Descrição das camadas 

# - Main(app)
  Responsável por :
  
  Interagir com usuário via console
  
  Receber dados

  Chamar DAO para salvar e listar alunos

  Não contém SQL, apenas regras de fluxo de aplicação

# - Aluno (model)

  Representa a tabela alunos do banco de dados.

  Contém:

  Atributos(id, nome)

  Construtores

  Getters e Setters
  
