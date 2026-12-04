package ads.catalogdisc.service;

import ads.catalogdisc.exception.DiscoNaoEncontradoException;
import ads.catalogdisc.model.Disco;
import ads.catalogdisc.repository.DiscoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DiscoService {

    private final DiscoRepository repository;

    public DiscoService(DiscoRepository repository) {
        this.repository = repository;
    }

    public List<Disco> listarTodos() {
        return repository.findAll();
    }

    public Disco buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new DiscoNaoEncontradoException(id));
    }

    public Disco criar(Disco disco) {
        disco.setId(null);
        return repository.save(disco);
    }

    public Disco atualizar(Long id, Disco dados) {
        Disco existente = buscarPorId(id);
        existente.setNome(dados.getNome());
        existente.setGenero(dados.getGenero());
        existente.setAno(dados.getAno());
        existente.setArtista(dados.getArtista());
        existente.setReview(dados.getReview());
        return repository.save(existente);
    }

    public void excluir(Long id) {
        Disco existente = buscarPorId(id);
        repository.delete(existente);
    }
}