package senai.f1.repository;

import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import senai.f1.model.Corrida;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
class CorridaRepositoryTest {

    @Autowired
    private CorridaRepository corridaRepository;

    @Test
    @Transactional
    void deveBuscarCorridasPorPiloto() {
        String nomePiloto = "Charles Leclerc";
        List<Corrida> encontradas = corridaRepository.findCorridasByPiloto(nomePiloto);
        assertNotNull(encontradas, "A lista não deveria ser nula");
        assertFalse(encontradas.isEmpty(),
                "Deveria encontrar pelo menos 1 corrida para o piloto " + nomePiloto
        );
        assertTrue(
                encontradas.stream().allMatch(corrida ->
                        corrida.getPodio().stream().anyMatch(
                                podio ->
                                        podio.getNome().equals(nomePiloto)
                        )
            ),
            "Todos as corridas retornadas devem ter o piloto " + nomePiloto
        );
    }

    @Test
    void deveBuscarPistaPorNomeDoPais() {
        String nomeDoPais = "Brasil";
        List<Corrida> encontradas = corridaRepository.findByPista_Pais_Nome(nomeDoPais);
        assertNotNull(encontradas, "A lista não deveria ser nula");
        assertFalse(encontradas.isEmpty(),
                "Deveria encontrar pelo menos 1 corrida para o pais " + nomeDoPais
        );
        assertTrue(
                encontradas.stream().allMatch(corrida ->
                        corrida.getPista().getPais().getNome().equals(nomeDoPais)
                ),
                "Todos as corridas retornadas devem ter sido no " + nomeDoPais
        );
    }

}