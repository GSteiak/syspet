package domain;

public enum TipoPet {
    CACHORRO("Cachorro"),
    GATO("Gato");

    private final String nomeAmigavel;

    TipoPet(String nomeAmigavel) {
        this.nomeAmigavel = nomeAmigavel;
    }

    public String getNomeAmigavel() {
        return nomeAmigavel;
    }
}
