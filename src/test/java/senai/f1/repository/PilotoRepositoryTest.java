package senai.f1.repository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import senai.f1.model.Piloto;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertFalse;

@SpringBootTest
@ActiveProfiles("test")
class PilotoRepositoryTest {

    @Autowired
    private PilotoRepository pilotoRepository;

    @Test
    void deveBuscarPilotoPorNomeEquipe() {
        List<Piloto> encontrados = pilotoRepository.findByEquipeIgnoreCase("Ferrari");
        assertNotNull(encontrados, "A lista não deveria ser nula");
        assertFalse(encontrados.isEmpty(), "Deveria encontrar pelo menos 1 piloto para a equipe Ferrari");
        assertTrue(
            encontrados.stream().allMatch(piloto ->
                    piloto.getEquipe().equalsIgnoreCase("Ferrari")
            ),
            "Todos os pilotos retornados devem ter pelo menos um piloto da Ferrari."
        );
    }

}