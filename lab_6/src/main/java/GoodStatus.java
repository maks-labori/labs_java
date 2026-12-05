
public enum GoodStatus {
    IN_STOCK("В наличии"),
    ISSUED("Выдано"),
    WRITTEN_OFF("Списано");

    private final String label;

    GoodStatus(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
