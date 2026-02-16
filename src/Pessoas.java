public class Pessoas {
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

    private String nome;
    private String genero;

    public Pessoas(String nome, String genero) {
        this.genero = genero;
        this.nome = nome;
    }
}
