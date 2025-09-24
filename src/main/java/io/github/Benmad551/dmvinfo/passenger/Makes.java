package io.github.Benmad551.dmvinfo.passenger;

public enum Makes {
    FORD("Ford"),
    TOYOTA("Toyota"),
    CHEVORLET("Chevrolet"),
    TESLA("Tesla"),
    HONDA("Honda");

    private final String displayName;

    Makes(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    @Override
    public String toString() {
        return displayName;
    }
}
