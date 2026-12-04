package ads.catalogdisc.controller;

import ads.catalogdisc.model.Disco;
import ads.catalogdisc.service.DiscoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/discos")
public class DiscoController {

    private final DiscoService service;

    public DiscoController(DiscoService service) {
        this.service = service;
    }

    @GetMapping
    public List<Disco> listar() {
        return service.listarTodos();
    }

    @GetMapping("/{id}")
    public Disco buscar(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PostMapping
    public ResponseEntity<Disco> criar(@Valid @RequestBody Disco disco) {
        Disco salvo = service.criar(disco);
        return ResponseEntity.status(HttpStatus.CREATED).body(salvo);
    }

    @PutMapping("/{id}")
    public Disco atualizar(@PathVariable Long id, @Valid @RequestBody Disco disco) {
        return service.atualizar(id, disco);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        service.excluir(id);
        return ResponseEntity.noContent().build();
    }
}