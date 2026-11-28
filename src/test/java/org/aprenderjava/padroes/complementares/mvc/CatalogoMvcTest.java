package org.aprenderjava.padroes.complementares.mvc;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.not;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/** Verifica o encaminhamento ao controller, o modelo e a vista renderizada. */
@SpringBootTest
@AutoConfigureMockMvc
class CatalogoMvcTest {

    @Autowired
    private MockMvc mvc;

    /** Confirma a lista completa na requisição sem filtro. */
    @Test
    void exemplosDoCapitulo() throws Exception {
        mvc.perform(get("/mvc"))
                .andExpect(status().isOk())
                .andExpect(view().name("catalogo"))
                .andExpect(model().attribute("assuntos", List.of(
                        new Catalogo.Assunto("Threads virtuais", "java"),
                        new Catalogo.Assunto("Coleções sequenciadas", "java"),
                        new Catalogo.Assunto("Builder", "padroes"),
                        new Catalogo.Assunto("Strategy", "padroes"))))
                .andExpect(content().string(containsString("Catálogo de assuntos")))
                .andExpect(content().string(containsString("<li>Threads virtuais</li>")))
                .andExpect(content().string(containsString("<li>Builder</li>")));
    }

    /** Confere as categorias válidas e a ausência de resultados da outra categoria. */
    @Test
    void solucaoDoExercicio() throws Exception {
        mvc.perform(get("/mvc").param("categoria", "java"))
                .andExpect(status().isOk())
                .andExpect(model().attribute("assuntos", List.of(
                        new Catalogo.Assunto("Threads virtuais", "java"),
                        new Catalogo.Assunto("Coleções sequenciadas", "java"))))
                .andExpect(content().string(containsString("<li>Coleções sequenciadas</li>")))
                .andExpect(content().string(not(containsString("<li>Builder</li>"))));

        mvc.perform(get("/mvc").param("categoria", "padroes"))
                .andExpect(status().isOk())
                .andExpect(model().attribute("assuntos", List.of(
                        new Catalogo.Assunto("Builder", "padroes"),
                        new Catalogo.Assunto("Strategy", "padroes"))))
                .andExpect(content().string(containsString("<li>Strategy</li>")))
                .andExpect(content().string(not(containsString("<li>Threads virtuais</li>"))));
    }

    /** Verifica o mapeamento de erros de categoria para HTTP 400. */
    @Test
    void rejeitaCategoriaInvalida() throws Exception {
        mvc.perform(get("/mvc").param("categoria", "desconhecida"))
                .andExpect(status().isBadRequest());
        mvc.perform(get("/mvc").param("categoria", ""))
                .andExpect(status().isBadRequest());
    }
}
