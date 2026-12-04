package ads.catalogdisc.repository;

import ads.catalogdisc.model.Disco;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DiscoRepository extends JpaRepository<Disco, Long> {
}