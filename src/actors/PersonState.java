package actors;

public enum PersonState {
    SLEEPING,
    AWAKE_CALM,
    AWAKE_SCARED;

    @Override
    public String toString() {
        return switch (this) {
            case SLEEPING -> "спит";
            case AWAKE_CALM -> "бодрствует и спокоен";
            case AWAKE_SCARED -> "бодрствует и напуган";
        };
    }
}
