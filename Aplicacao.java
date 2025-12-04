package br.com.exemplo;

import br.com.exemplo.entidade.Usuario;
import br.com.exemplo.repositorio.UsuarioRepositorio;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class Dados {

    @Bean
    CommandLineRunner carregar(UsuarioRepositorio repo, PasswordEncoder encoder) {
        return args -> {
            if (repo.count() == 0) {
                Usuario u = new Usuario("enzo", encoder.encode("12345"));
                repo.save(u);
            }
        };
    }
}
