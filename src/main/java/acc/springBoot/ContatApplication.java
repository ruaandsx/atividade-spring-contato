package acc.springBoot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;

@SpringBootApplication
@RestController
@RequestMapping("/contato")
public class ContatApplication {

    public static void main(String[] args) {
        SpringApplication.run(ContatApplication.class, args);
    }

    @GetMapping
    public String buscar() {
        return "Sucesso: Chamada GET realizada!";
    }

    @PostMapping
    public String criar() {
        return "Sucesso: Chamada POST realizada!";
    }

    @PutMapping
    public String atualizar() {
        return "Sucesso: Chamada PUT realizada!";
    }

    @DeleteMapping
    public String deletar() {
        return "Sucesso: Chamada DELETE realizada!";
    }
}