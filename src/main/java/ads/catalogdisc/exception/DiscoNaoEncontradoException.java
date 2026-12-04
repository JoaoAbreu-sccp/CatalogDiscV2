package ads.catalogdisc.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class DiscoNaoEncontradoException extends RuntimeException {

    public DiscoNaoEncontradoException(Long id) {
        super("Disco com id " + id + " não encontrado");
    }
}