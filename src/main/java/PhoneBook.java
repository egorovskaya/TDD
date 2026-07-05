import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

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

    public String findByNumber(String number) {
        if (mapPhoneBook.containsValue(number)) {
            List result = mapPhoneBook.entrySet().stream()
                    .filter(e -> e.getValue().equals(number))
                    .map(Map.Entry::getKey)
                    .collect(Collectors.toList());
            String resultName = result.get(0).toString();
            return resultName;
        }
        return "Такого номера нет";
    }

    public String findByName(String name) {
        if (mapPhoneBook.get(name) != null) {
            return mapPhoneBook.get(name);
        }
        return "Такого имени нет";
    }

    public List<String> printAllNames() {
        return null;
    }
}
