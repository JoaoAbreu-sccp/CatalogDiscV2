package ads.catalogdisc.model;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "discos")
@JsonPropertyOrder({"id", "nome", "artista", "genero", "ano", "review"})
public class Disco {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "O nome do disco é obrigatório")
    @Column(nullable = false, length = 150)
    private String nome;

    @NotBlank(message = "O gênero é obrigatório")
    @Column(nullable = false, length = 60)
    private String genero;

    @NotNull(message = "O ano é obrigatório")
    @Min(value = 1900, message = "Ano inválido")
    @Max(value = 2100, message = "Ano inválido")
    private Integer ano;

    @NotBlank(message = "O artista é obrigatório")
    @Column(nullable = false, length = 150)
    private String artista;

    @Size(max = 2000, message = "A review pode ter no máximo 2000 caracteres")
    @Column(length = 2000)
    private String review;

    public Disco() { }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public Integer getAno() {
        return ano;
    }

    public void setAno(Integer ano) {
        this.ano = ano;
    }

    public String getArtista() {
        return artista;
    }

    public void setArtista(String artista) {
        this.artista = artista;
    }

    public String getReview() {
        return review;
    }

    public void setReview(String review) {
        this.review = review;
    }

    
}