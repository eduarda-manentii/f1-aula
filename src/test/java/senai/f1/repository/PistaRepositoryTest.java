package senai.f1.repository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import senai.f1.enums.Dificuldade;
import senai.f1.model.Pista;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
class PistaRepositoryTest {

    @Autowired
    private PistaRepository pistaRepository;

    @Test
    void deveBuscarPistaPorNomePais() {
        List<Pista> encontradas = pistaRepository.findByPais_NomeIgnoreCase("BRASIL");
        assertNotNull(encontradas, "A lista não deveria ser nula");
        assertFalse(encontradas.isEmpty(), "Deveria encontrar pelo menos 1 pista");
        assertTrue(
            encontradas.stream().allMatch(pista ->
                    pista.getPais().getNome().equalsIgnoreCase("BRASIL")
            ),
            "Todos as pistas retornadas devem ter o pais Brasil."
        );
    }

    @Test
    void deveBuscarPorDificuldade() {
        List<Pista> encontradas = pistaRepository.findByDificuldade(Dificuldade.DIFICIL);
        assertNotNull(encontradas, "A lista não deveria ser nula");
        assertFalse(encontradas.isEmpty(), "Deveria encontrar pelo menos 1 pista");
        assertTrue(
                encontradas.stream().allMatch(pista ->
                        pista.getDificuldade().name().equalsIgnoreCase("DIFICIL")
                ),
                "Todos as pistas retornadas devem ter a dificuldade DIFICIL."
        );
    }


}