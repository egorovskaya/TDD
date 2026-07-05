import java.util.HashMap;
import java.util.Map;

public class PhoneBook {

    Map<String, String> mapPhoneBook = new HashMap<>();
    public int add(String name, String phoneNumber) {
        if (mapPhoneBook.containsKey(name)) {
            throw new IllegalArgumentException("Имена не могут повторяться");
        } else {
            mapPhoneBook.put(name, phoneNumber);
        }
        return mapPhoneBook.size();
    }

    public String findByNumber(String name) {
        return null;
    }
}
