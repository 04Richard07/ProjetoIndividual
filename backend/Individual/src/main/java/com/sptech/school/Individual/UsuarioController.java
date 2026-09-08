package com.sptech.school.Individual;

import org.jspecify.annotations.NonNull;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.web.bind.annotation.*;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

@CrossOrigin(origins = "*") // Permitir conversar com o Site
@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    private final JdbcTemplate jdbcTemplate; // Cria classe JDBC

    public UsuarioController(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    // GET /usuarios -> pra mostrar tudo
    @GetMapping
    public ResponseEntity<List<Usuario>> listarUsuarios() {
        String sql = "SELECT * FROM usuario";
        List<Usuario> usuarios = jdbcTemplate.query(sql,
                new BeanPropertyRowMapper<>(Usuario.class));
        return ResponseEntity.status(200).body(usuarios); // Devolve a lista com Status OK (200)
    }

    // GET /usuarios/1 -> pega o usuário daquele id
    @GetMapping("/{id}")
    public ResponseEntity<Usuario> listarUsuarioPorId(@PathVariable Integer id) {
        String sql = "SELECT * FROM usuario WHERE id = ?";
        try {
            Usuario usuario = jdbcTemplate.queryForObject(sql,
                    new BeanPropertyRowMapper<>(Usuario.class),
                    id
            );
            return ResponseEntity.status(200).body(usuario);
        } catch (EmptyResultDataAccessException e) { // Se der erro, ele retorna q nn achou (404)
            return ResponseEntity.status(404).build();
        }
    }

    // POST /usuarios -> pra criar um usuário
    @PostMapping
    public ResponseEntity<Usuario> criarUsuario(@RequestBody Usuario usuarioCriado) { // Valida os dados primeiro
        if (usuarioCriado.getNome() == null || usuarioCriado.getNome().isBlank()
                || usuarioCriado.getEmail() == null || !usuarioCriado.getEmail().contains("@")
                || usuarioCriado.getSenha() == null || usuarioCriado.getSenha().isBlank()
                || usuarioCriado.getDataNascimento() == null) {
            return ResponseEntity.status(400).build(); // Retorna pro usuário "Tu fez uma requisição zoada"
        }

        // =================================================================================
        // Verifica se tem usuário com mesmo email
        String sqlEmailExiste = "SELECT COUNT(*) FROM usuario WHERE email = ?";
        Integer count = jdbcTemplate.queryForObject(sqlEmailExiste, Integer.class, usuarioCriado.getEmail());
        if (count != null && count > 0) {
            return ResponseEntity.status(409).build(); // Resulta em um conflito se existe já um email ali (409 conflito)
        }
        // =================================================================================

        String sql = "INSERT INTO usuario (nome, email, senha, data_nascimento, jogo_favorito, personagem_favorito, musica_favorita) VALUES (?, ?, ?, ?, ?, ?, ?)";

        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbcTemplate.update(con -> {
            PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, usuarioCriado.getNome());
            ps.setString(2, usuarioCriado.getEmail());
            ps.setString(3, usuarioCriado.getSenha());
            ps.setDate(4, Date.valueOf(usuarioCriado.getDataNascimento()));
            ps.setString(5, usuarioCriado.getJogoFavorito());
            ps.setString(6, usuarioCriado.getPersonagemFavorito());
            ps.setString(7, usuarioCriado.getMusicaFavorita());
            return ps;
        }, keyHolder);

        Integer idGerado = keyHolder.getKeyAs(Integer.class);
        usuarioCriado.setId(idGerado);

        // 201 = criado com sucesso
        return ResponseEntity.status(201).body(usuarioCriado);
    }

    // DELETE /usuarios/2 -> vai deletar por id
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarUsuario(@PathVariable Integer id) {
        Boolean existePorId = getExistePorId(id);

        if (!existePorId) {
            return ResponseEntity.status(404).build();
        }

        String sql = "DELETE FROM usuario WHERE id = ?";
        jdbcTemplate.update(sql, id);
        return ResponseEntity.status(204).build();
    }

    // PUT -> atualizar o usuário pelo id dele
    @PutMapping
    public ResponseEntity<Usuario> atualizarUsuario(@RequestBody Usuario usuario) {
        if (usuario.getNome() == null || usuario.getNome().isBlank() ||  // nome vazio ou nulo
                usuario.getEmail() == null || !usuario.getEmail().contains("@") || //email vazio ou nulo
                usuario.getSenha() == null || usuario.getSenha().isBlank() || // senha vazio ou nula
                usuario.getDataNascimento() == null) { // data nula
            return ResponseEntity.status(400).build(); // BadRequest caso aqui ele mandr vazio
        }
        Boolean existePorId = getExistePorId(usuario.getId());
        if (!existePorId) { // se o existe por id der falso (no caso, n existe), dá erro de nn encontrado
            return ResponseEntity.status(404).build();
        }

        String sql = "UPDATE usuario SET nome = ?, email = ?, senha = ?, data_nascimento = ?, jogo_favorito = ?, personagem_favorito = ?, musica_favorita = ? WHERE id = ?";
        jdbcTemplate.update(sql,
                usuario.getNome(),
                usuario.getEmail(),
                usuario.getSenha(),
                Date.valueOf(usuario.getDataNascimento()),
                usuario.getJogoFavorito(),
                usuario.getPersonagemFavorito(),
                usuario.getMusicaFavorita(),
                usuario.getId()
        );
        return ResponseEntity.status(200).body(usuario);
    }

    // GET /usuarios/pesquisar?nome=usuarioNome&email=nome@gmail.com
    // Aqui vai pesquisar pelo nome e email daquele usuário
    @GetMapping("/pesquisar")
    public ResponseEntity<List<Usuario>> search(@RequestParam(required = false) String nome,
                                                @RequestParam(required = false) String email) {
        String sql = "SELECT * FROM usuario WHERE 1=1";
        List<Object> filtros = new ArrayList<>();

        if (nome != null) {
            sql += " AND LOWER(nome) LIKE ?";
            filtros.add("%" + nome.toLowerCase() + "%");
        }

        if (email != null) {
            sql += " AND LOWER(email) LIKE ?";
            filtros.add("%" + email.toLowerCase() + "%");
        }

        List<Usuario> usuarios = jdbcTemplate.query(
                sql,
                new BeanPropertyRowMapper<>(Usuario.class),
                filtros.toArray()
        );
        return ResponseEntity.status(200).body(usuarios);
    }

    // ===================================================================
    // GET /usuarios/opcoes
    // Vai servir pra ver todas as opções já existentes com base na lista de personagens e musica
    @GetMapping("/opcoes")
    public ResponseEntity<OpcoesUsuario> listarOpcoes() {
        OpcoesUsuario opcoes = new OpcoesUsuario(
                List.of("Flowey", "Gerson", "Asgore"),
                List.of("Flower Man", "Hammer Of Justice", "ASGORE")
        );
        return ResponseEntity.ok(opcoes);
    }

    // POST /usuario/login -> vai servir pra ver se o login deu certo
    @PostMapping("/login")
    public ResponseEntity<Usuario> login(@RequestBody Usuario login) {
        String sql = "SELECT * FROM usuario WHERE email = ? AND senha = ?";
        try {
            Usuario usuario = jdbcTemplate.queryForObject(
                    sql,
                    new BeanPropertyRowMapper<>(Usuario.class),
                    login.getEmail(),
                    login.getSenha()
            );
            return ResponseEntity.status(200).body(usuario); // Vai retornar que deu tudo certo e retornar em Body o usuario
        } catch (EmptyResultDataAccessException e) {
            return ResponseEntity.status(401).build(); // Se nn, retorna que você não tem autorização deste login
        }
    }


    // ===================================================================================
    private @NonNull Boolean getExistePorId(Integer id) {
        String sqlExistePorId = "SELECT COUNT(*) FROM usuario WHERE id = ?";
        Integer countId = jdbcTemplate.queryForObject(sqlExistePorId, Integer.class, id);
        return countId != null && countId > 0;
    }
}