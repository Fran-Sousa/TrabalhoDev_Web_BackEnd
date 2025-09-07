
# Locadora - API de Cadastro de Filmes

API para gerenciar o **cadastro de filmes em uma locadora**, permitindo registrar, atualizar, consultar e remover filmes disponíveis no acervo.

## Como rodar a API
1. Clone este repositório.
2. Abra o projeto no IntelliJ IDEA.
3. Certifique-se de que o Maven está configurado e sincronize as dependências.
4. Execute a aplicação (`FilmApiApplication`).
5. Acesse o H2 Console: `http://localhost:8080/h2-console`
    - **Usuário:** sa
    - **Senha:** 1234

## Rotas Disponíveis
 2 rotas GET
 2 rotas POST
 1 rota PUT
 1 rota Delete

### Listar todos os filmes
`GET /films`
- **Lista dos dos filmes com mesmo nome:
-** http://localhost:8080/films?nome=Cinderela


### Buscar um filme por ID
- **Lista filme pelo Id
-** http://localhost:8080/films/d3331c5e-5e67-4135-918b-34618a50ff9f

### Cadastrar um novo filme
`POST /films`  
**Solicitação Cadastro do Filme:**
```json
{
  "nome": "Cinderela III",
  "preco": 69.90,
  "categoria": "Animação"
}
```
### Resposta: 201 Created
Retorna os dados do filme cadastrado com o id gerado automaticamente.
```json
{
"id": "d94e4fbb-9621-4b76-bcdf-40c7fed6dd2a",
"nome": "Cinderela III",
"preco": 69.9,
"categoria": "Animação"
}
```
### Atualizar um filme existente
`PUT /films/{id}`
Permite modificar informações como preço, categoria ou nome.

### Remover um filme pelo id

`DELETE /films/{id}`
Resposta: 200 OK

### Status Codes Utilizados

- 200 OK → Requisição bem-sucedida (GET, PUT).

- 201 Created → Filme cadastrado com sucesso (POST).

- 400 Bad Request → Dados inválidos (validação falhou).

### Documentação completa está no link do Postman, logo abaixo:

https://documenter.getpostman.com/view/47021740/2sB3HkrgJA