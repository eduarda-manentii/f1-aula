package senai.f1.service;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import senai.f1.dtos.request.PaisRequestDTO;
import senai.f1.dtos.response.PaisResponseDTO;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
class PaisServiceTest {

    @Autowired
    private PaisService service;

    @Test
    void deveCriarEPesquisarPais() {
        PaisRequestDTO dto = new PaisRequestDTO("Brasil");

        PaisResponseDTO salvo = service.create(dto);
        assertNotNull(salvo);
        assertEquals("Brasil", salvo.nome());

        PaisResponseDTO encontrado = service.findById(salvo.id());
        assertEquals("Brasil", encontrado.nome());
    }

    @Test
    void deveListarTodos() {
        service.create(new PaisRequestDTO("Brasil"));
        service.create(new PaisRequestDTO("Ítalia"));
        List<PaisResponseDTO> lista = service.listAll();
        assertTrue(lista.size() >= 2);
    }

    @Test
    void deveAtualizarPais() {
        PaisResponseDTO salvo = service.create(new PaisRequestDTO("Uruguai"));
        PaisResponseDTO atualizado = service.update(salvo.id(), new PaisRequestDTO("Paraguai"));
        assertEquals("Paraguai", atualizado.nome());
    }

    @Test
    void deveDeletarPais() {
        PaisResponseDTO salvo = service.create(new PaisRequestDTO("Brasil"));
        service.delete(salvo.id());
        RuntimeException ex = assertThrows(RuntimeException.class, () -> {
            service.findById(salvo.id());
        });
        assertEquals("Pais não encontrado", ex.getMessage());
    }

    @Test
    void deveBuscarPorNome() {
        service.create(new PaisRequestDTO("Canadá"));
        PaisResponseDTO encontrado = service.findByNome("Canadá");
        assertEquals("Canadá", encontrado.nome());
    }

}