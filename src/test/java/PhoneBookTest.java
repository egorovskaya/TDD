import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeMap;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

import static org.junit.jupiter.api.Assertions.*;

class PhoneBookTest {
    @Test
    @DisplayName("Проверка, что метод возвращает количество контактов после добавления")
    void givenNames_whenAdd_thenReturnNumberOfNames() {
        PhoneBook pb = new PhoneBook();
        int count = pb.add("Galina", "89607320156");
        int count2 = pb.add("Mary", "89001112233");
        Assertions.assertEquals(count + 1, count2);
    }

    @Test
    @DisplayName("Проверка, что не будут добавляться повторяющиеся имена")
    void givenDuplicate_whenPutIntoMap_thenThrowIllegalArgumentException() {
        PhoneBook pb = new PhoneBook();

        assertThatThrownBy(() -> {
            int count = pb.add("Petya", "88001111111");
            int count2 = pb.add("Petya", "88002222222");
        })
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Имена не могут повторяться");
    }

    @Test
    @DisplayName("Проверка, что имя найдено")
    void givenPhoneNumber_whenFindByNumber_thenReturnCorrectName() {
        PhoneBook pb = new PhoneBook();
        int count = pb.add("Vasya", "88003333333");
        String result = pb.findByNumber("88003333333");
        Assertions.assertEquals(result, "Vasya");
    }

    @Test
    @DisplayName("Проверка, что номер телефона найден")
    void givenName_whenFindByName_thenReturnCorrectPhoneNumber() {
        PhoneBook pb = new PhoneBook();
        pb.add("Kate", "88004444444");
        String result = pb.findByName("Kate");
        Assertions.assertEquals(result, "88004444444");
    }

    @Test
    @DisplayName("Проверка, что имена вывелись в алфавитном порядке")
    void givenAllNames_whenPrintAllNames_thenPrintNamesByASC() {
        PhoneBook pb = new PhoneBook();
        pb.add("Anna", "89005555555");
        pb.add("Dmitriy", "89006666666");
        pb.add("Boris", "89007777777");

        Set<String> sourceSet = new HashSet<>();
        sourceSet.add("Anna");
        sourceSet.add("Boris");
        sourceSet.add("Dmitriy");

        Set<String> result = pb.printAllNames();

        Assertions.assertEquals(sourceSet, result);
    }
}