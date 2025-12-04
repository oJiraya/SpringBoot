package br.com.exemplo.controle;

import br.com.exemplo.dto.Login;
import br.com.exemplo.servico.LoginServico;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/login")
public class LoginControle {

    private final LoginServico servico;

    public LoginControle(LoginServico servico) {
        this.servico = servico;
    }

    @PostMapping
    public ResponseEntity<String> entrar(@RequestBody Login login) {

        String resultado = servico.entrar(login);

        if (!resultado.equals("Autenticação realizada com sucesso!")) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(resultado);
        }

        return ResponseEntity.ok(resultado);
    }
}
