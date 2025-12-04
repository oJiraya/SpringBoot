package br.com.exemplo.servico;

import br.com.exemplo.dto.Login;
import br.com.exemplo.entidade.Usuario;
import br.com.exemplo.repositorio.UsuarioRepositorio;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class LoginServico {

    private final UsuarioRepositorio repositorio;
    private final PasswordEncoder encoder;

    public LoginServico(UsuarioRepositorio repositorio, PasswordEncoder encoder) {
        this.repositorio = repositorio;
        this.encoder = encoder;
    }

    public String entrar(Login login) {
        Optional<Usuario> opt = repositorio.findByNome(login.getNome());

        if (opt.isEmpty()) {
            return "Usuário não existe.";
        }

        Usuario usuario = opt.get();

        if (!encoder.matches(login.getSenha(), usuario.getSenha())) {
            return "Senha incorreta.";
        }

        return "Autenticação realizada com sucesso!";
    }
}
