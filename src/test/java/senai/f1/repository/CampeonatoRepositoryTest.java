package senai.f1.repository;

import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import senai.f1.model.Campeonato;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
class CampeonatoRepositoryTest {

    @Autowired
    private CampeonatoRepository campeonatoRepository;

    @Test
    @Transactional
    void deveEncontrarCampeonatosPorEquipe() {
        List<Campeonato> encontrados = campeonatoRepository.findCampeonatosByEquipe("Ferrari");
        assertNotNull(encontrados, "A lista não deveria ser nula");
        assertFalse(encontrados.isEmpty(), "Deveria encontrar pelo menos 1 campeonato para a equipe Ferrari");
        assertTrue(
            encontrados.stream().allMatch(c ->
                    c.getCorridas().stream().anyMatch(corrida ->
                            corrida.getPodio().stream().anyMatch(piloto -> "Ferrari".equals(piloto.getEquipe()))
                    )
            ),
                "Todos os campeonatos retornados devem ter pelo menos um piloto da Ferrari."
        );
    }

}
