package ex4;

public class PersonFormatter {
    public static String firstNameFirst(Person person) {
        StringBuilder text = new StringBuilder(person.first);
        if (person.middle != null) {
            text.append(' ').append(person.middle);
        }
        return text.append(' ').append(person.last).toString();
    }

    public static String lastNameFirst(Person person) {
        StringBuilder text = new StringBuilder(person.last).append(", ").append(person.first);
        if (person.middle != null) {
            text.append(' ').append(person.middle);
        }
        return text.toString();
    }
}
