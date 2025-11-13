package seventeen.records;

import java.util.Objects;
/*

 */
public record Address(String number, String street, String city, String state, String zip, String country) {
    public Address (String number, String street, String city){
        this(number, street, city, null, null, null);
        Objects.requireNonNull(number, "Cannot be null");
        Objects.requireNonNull(street);
        Objects.requireNonNull(city);
    }
}
