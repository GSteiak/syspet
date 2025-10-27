package domain;

public enum SexoPet {
    MACHO("Macho"),
    FEMEA("Fêmea");

    private final String nomeAmigavel;

    SexoPet(String nomeAmigavel) {
        this.nomeAmigavel = nomeAmigavel;
    }

    public String getNomeAmigavel() {
        return nomeAmigavel;
    }
}
