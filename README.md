# ProjetoIndividual
Projeto Individual de PI / Desenvolvimento Web Back End

O Projeto foi feito utilizando de HTML Vanilla - HTML, CSS e JavaScript
Junto disso, foi criado uma API para o BackEnd conectando Banco de Dados H2 utilizando Java Maven.

===========================================================================================

Para o passo a passo de inicialização, você deve:

1. **Baixar e extrair o arquivo (.zip)** do projeto em uma pasta que for melhor pra você usar.
2. **Abrir o Back-End (onde está a API) utilizando a IDE do IntelliJ**:
   - Abra a pasta do projeto Java na IDE.
   - Espere o Maven baixar todas as dependências do projeto enquanto inicia.
   - Execute a classe principal (IndividualApplication.java) da aplicação para rodar a API no servidor local (`http://localhost:8080`).
3. **Abrir o Front-End pela Extensão do Live Server no VSCode**:
   - Abra a pasta do projeto no VSCode.
   - Clique com o botão direito no arquivo em algum dos arquivos `html` e selecione **Open with Live Server**.
   - E então será executado na porta padrão da Extensão: `http://127.0.0.1:5500`.
   - Vá no seu navegador, digite `http://localhost:5500/home.html` pra abrir a página inicial e poder navegar

---

### Endpoints da API (`http://localhost:8080/usuarios`) que adicionei:

* **GET `/usuarios/opcoes`**: Carrega as opções de personagens e músicas nos campos de seleção.
* **GET `/usuarios`**: Lista todos os usuários cadastrados.
* **POST `/usuarios`**: Cadastra um novo usuário no banco de dados H2.
* Foi adicionado outros métodos copiados de outras aulas apenas pra usar como base
