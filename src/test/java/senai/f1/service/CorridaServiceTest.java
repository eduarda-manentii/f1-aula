package senai.f1.service;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import senai.f1.dtos.request.CorridaRequestDTO;
import senai.f1.dtos.response.CorridaResponseDTO;
import senai.f1.enums.Dificuldade;
import senai.f1.model.Pais;
import senai.f1.model.Piloto;
import senai.f1.model.Pista;
import senai.f1.repository.PaisRepository;
import senai.f1.repository.PilotoRepository;
import senai.f1.repository.PistaRepository;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
class CorridaServiceTest {

    @Autowired
    private CorridaService service;

    @Autowired
    private PistaRepository pistaRepository;

    @Autowired
    private PilotoRepository pilotoRepository;

    @Autowired
    private PaisRepository paisRepository;

    private Pista criarPista() {
        Pais pais = paisRepository.save(new Pais(null, "Brasil"));
        return pistaRepository.save(new Pista(null, pais, 2.3, Dificuldade.DIFICIL));
    }

    private Piloto criarPiloto(String nome, String equipe) {
        return pilotoRepository.save(new Piloto(null, nome, equipe));
    }

    @Test
    void deveCriarEBuscarCorrida() {
        Pista pista = criarPista();
        Piloto piloto = criarPiloto("Lewis Hamilton", "Mercedes");

        CorridaRequestDTO dto = new CorridaRequestDTO(
                pista.getId(),
                List.of(piloto.getId())
        );

        CorridaResponseDTO corrida = service.create(dto);
        assertNotNull(corrida);

        CorridaResponseDTO encontrada = service.findById(corrida.id());
        assertEquals(corrida.id(), encontrada.id());
    }

    @Test
    void deveListarTodasCorridas() {
        Pista pista = criarPista();
        Piloto piloto = criarPiloto("Charles Leclerc", "Ferrari");
        service.create(new CorridaRequestDTO(pista.getId(), List.of(piloto.getId())));
        List<CorridaResponseDTO> corridas = service.listAll();
        assertFalse(corridas.isEmpty());
    }

    @Test
    void deveAtualizarCorrida() {
        Pista pista1 = criarPista();
        Piloto piloto1 = criarPiloto("Max Verstappen", "Red Bull");

        CorridaResponseDTO corrida = service.create(
                new CorridaRequestDTO(pista1.getId(), List.of(piloto1.getId()))
        );

        Pista pista2 = pistaRepository.save(new Pista(null, pista1.getPais(), 2.3, Dificuldade.DIFICIL));
        Piloto piloto2 = criarPiloto("Sergio Perez", "Red Bull");

        CorridaResponseDTO atualizada = service.update(
                corrida.id(),
                new CorridaRequestDTO(pista2.getId(), List.of(piloto2.getId()))
        );
        assertEquals("Sergio Perez", atualizada.podio().get(0).nome());
    }

    @Test
    void deveDeletarCorrida() {
        Pista pista = criarPista();
        Piloto piloto = criarPiloto("Lando Norris", "McLaren");

        CorridaResponseDTO corrida = service.create(
                new CorridaRequestDTO(pista.getId(), List.of(piloto.getId()))
        );
        service.delete(corrida.id());
        RuntimeException ex = assertThrows(RuntimeException.class,
                () -> service.findById(corrida.id()));
        assertEquals("Corrida não encontrada", ex.getMessage());
    }






}