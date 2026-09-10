# ProjetoIndividual
Projeto Individual de PI / Desenvolvimento Web Back End

O Projeto foi feito utilizando de HTML Vanilla - HTML, CSS e JavaScript
Junto disso, foi criado uma API para o BackEnd conectando Banco de Dados H2 utilizando Java Maven.

===========================================================================================

Para o passo a passo de inicialização, você deve:

1. **Baixar e extrair o arquivo (.zip)** do projeto em uma pasta de sua preferência.
2. **Abrir o Back-End no IntelliJ IDEA**:
   - Abra a pasta do projeto Java na IDE.
   - Aguarde o Maven baixar todas as dependências do projeto automaticamente.
   - Execute a classe principal da aplicação para rodar a API no servidor local (`http://localhost:8080`).
3. **Abrir o Front-End via Live Server**:
   - Abra a pasta do projeto no VS Code.
   - Clique com o botão direito no arquivo `login.html` ou `cadastro.html` e selecione **Open with Live Server**.
   - A interface Web será executada na porta padrão `http://127.0.0.1:5500`.

---

### 📂 Endpoints Principais da API (`http://localhost:8080/usuarios`)

* **GET `/usuarios/opcoes`**: Carrega as opções de personagens e músicas nos campos de seleção.
* **POST `/usuarios`**: Cadastra um novo usuário no banco de dados H2.
* **POST `/usuarios/login`**: Valida o e-mail e senha do usuário.
* **GET `/usuarios`**: Lista todos os usuários cadastrados.
