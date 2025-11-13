package seventeen.records;

import java.util.Objects;

public record Name(String firstName, String lastName, String nickname) {

    public Name(String firstName, String lastName) {
        this(firstName, lastName, null);
        Objects.requireNonNull(firstName, "firstName cannot be null");
        Objects.requireNonNull(lastName, "lastName cannot be null");
    }
}
