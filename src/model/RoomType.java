package model;

// The two kinds of rooms a hotel can offer.
public enum RoomType {
    SINGLE,
    DOUBLE;

    // Turns user typed text into a RoomType. Accepts either the word
    // (SINGLE / DOUBLE) or the numbers 1 and 2 for convenience.
    public static RoomType valueOfLabel(String label) {
        if (label == null) {
            return null;
        }

        String cleaned = label.trim().toUpperCase();

        switch (cleaned) {
            case "1":
            case "SINGLE":
                return SINGLE;
            case "2":
            case "DOUBLE":
                return DOUBLE;
            default:
                return null;
        }
    }
}
