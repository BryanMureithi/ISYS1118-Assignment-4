import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.ResolverStyle;

public class updatePersonalDetails {
    public static boolean isValidPerson(String personID) {
        if (personID == null || personID.length() !=10) return false;

        //first two characters are digits 2 - 9
        char firstChar = personID.charAt(0);
        char secondChar = personID.charAt(1);
        if(firstChar < '2' || firstChar > '9') return false;
        if(secondChar < '2' || secondChar > '9') return false;

        //last two characters: uppercase A-Z
        char lastChar = personID.charAt(9);
        char secondLastChar = personID.charAt(8);
        if(lastChar < 'A' || lastChar > 'Z') return false;
        if(secondLastChar < 'A' || secondLastChar > 'Z') return false;

        //the characters 3 - 8 must contain at least two special characters
        int count = 0;
        for (int i = 2; i <= 7; i++) {
            char ch = personID.charAt(i);
            boolean isLetter = (ch >= 'A' && ch <= 'Z' || (ch >= 'a' && ch <= 'z'));
            boolean isDigit = (ch >= 0 && ch <= '9');
            if (!isLetter && !isDigit) count++;
        }
        return count >= 2;
    }

    public static boolean isValidAddress(String address) {
        if (address == null) return false;

        String[] parts = address.split("\\|", -1); //Keeps empty strings
        if (parts.length != 5) return false;

        String streetNumber = parts[0].trim();
        String street = parts[1].trim();
        String city = parts[2].trim();
        String state = parts[3].trim();
        String country = parts[4].trim();

        if(streetNumber.isEmpty() || street.isEmpty() || city.isEmpty() || state.isEmpty() || country.isEmpty()) return false;

        //street number should be digits only
        for (int i = 0; i < streetNumber.length(); i++) {
            char ch = streetNumber.charAt(i);
            if (ch < '0' || ch > '9') return false;
        }

        //The state must match 'Victoria'
        return state.equals("Victoria");
    }

    public static boolean isValidBirthDate(String birthDate) {
        if (birthDate == null) return false;

        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd-MM-uuuu")
                .withResolverStyle(ResolverStyle.STRICT);

        try {
            LocalDate.parse(birthDate, fmt);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
