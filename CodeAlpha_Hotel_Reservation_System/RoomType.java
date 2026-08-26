public enum RoomType {
    STANDARD("Standard"), DELUXE("Deluxe"), SUITE("Suite");
    private final String displayName;
    RoomType(String displayName) { this.displayName = displayName; }
    public String getDisplayName() { return displayName; }
    public static RoomType fromText(String text) {
        for (RoomType type : values()) if (type.displayName.equalsIgnoreCase(text.trim())) return type;
        throw new IllegalArgumentException("Invalid room type. Choose Standard, Deluxe, or Suite.");
    }
}