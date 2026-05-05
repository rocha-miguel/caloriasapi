package br.com.miguel.calorias.controller;

import br.com.miguel.calorias.dto.UsuarioRequest;
import br.com.miguel.calorias.model.Usuario;
import br.com.miguel.calorias.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/usuario")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @PostMapping("/salvar")
    @ResponseStatus(HttpStatus.CREATED)
    public Usuario salvar(@RequestBody UsuarioRequest request) {

        Usuario usuario = new Usuario();
        usuario.setNome(request.getNome());
        usuario.setEmail(request.getEmail());
        usuario.setSenha(request.getSenha());

        return usuarioService.salvarUsuario(usuario);
    }

    @GetMapping("/listar")
    @ResponseStatus(HttpStatus.OK)
    public List<Usuario> listarTodos() {
        return usuarioService.listarTodos();
    }

    @GetMapping("/buscar-por-id/{id}")
    public Usuario buscarPorId(@PathVariable UUID id) {

        return usuarioService.buscarPorId(id);
    }

    @PutMapping("/atualizar/{id}")
    @ResponseStatus(HttpStatus.OK)
    public Usuario atualizar(@PathVariable UUID id, @RequestBody UsuarioRequest request) {

        Usuario usuario = new Usuario();
        usuario.setUsuarioId(id);
        usuario.setNome(request.getNome());
        usuario.setEmail(request.getEmail());
        usuario.setSenha(request.getSenha());

        return usuarioService.atualizar(usuario);
    }

    @DeleteMapping("/excluir/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable UUID id) {

        usuarioService.excluir(id);
    }
}
