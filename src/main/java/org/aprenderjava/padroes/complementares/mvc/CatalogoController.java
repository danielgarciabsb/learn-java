package org.aprenderjava.padroes.complementares.mvc;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.server.ResponseStatusException;

/** Traduz a requisição HTTP para uma consulta ao catálogo e escolhe a vista. */
@Controller
public class CatalogoController {

    /** Construtor utilizado pelo Spring MVC. */
    public CatalogoController() {
    }

    /**
     * Preenche o modelo da página com os assuntos da categoria pedida.
     *
     * @param categoria filtro opcional de categoria
     * @param modelo atributos que o template usa para renderizar
     * @return nome do template Thymeleaf
     * @throws ResponseStatusException para categoria inválida
     */
    @GetMapping("/mvc")
    public String listar(@RequestParam(name = "categoria", required = false) String categoria, Model modelo) {
        try {
            modelo.addAttribute("assuntos", Catalogo.listar(categoria));
        } catch (IllegalArgumentException erro) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, erro.getMessage(), erro);
        }
        return "catalogo";
    }
}
