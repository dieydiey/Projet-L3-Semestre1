package sn.ism.brasilburger.entity.enums;

public enum TypeComplement {
    BOISSON("boisson"),
    FRITES("frites");

    private final String value;

    TypeComplement(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
