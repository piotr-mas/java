package seventeen.records;

/**
 * Person - immutable record class
 * @param name
 * @param age
 * @param address
 */
public record Person(Name name, DateOfBirth age, Address address) {
}
