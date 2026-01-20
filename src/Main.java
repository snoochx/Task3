import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Map<Integer, List<User>> usersMap = new HashMap<>();

        for (int i = 1; i <= 5; i++) {
            System.out.print("Введите имя пользователя " + i + " > ");
            String name = scanner.nextLine();
            System.out.print("Введите возраст пользователя " + i + " > ");
            Integer age = scanner.nextInt();
            scanner.nextLine();

            User user = new User(name, age);
            if (usersMap.containsKey(age)) {
                usersMap.get(age).add(user);
            } else {
                List<User> list = new ArrayList<>();
                list.add(user);
                usersMap.put(age, list);
            }
        }

        System.out.print("Введите требуемый возраст > ");
        Integer requiredAge = scanner.nextInt();

        if (usersMap.containsKey(requiredAge)) {

            List<User> result = usersMap.get(requiredAge);
            Collections.sort(result, new Comparator<User>() {
                @Override
                public int compare(User u1, User u2) {
                    return u1.getName().compareTo(u2.getName());
                }
            });

            for (User user : result) {
                System.out.println(user);
            }

        } else {
            System.out.println("Пользователь с возрастом '" + requiredAge + "' не найден");
        }
    }
}
