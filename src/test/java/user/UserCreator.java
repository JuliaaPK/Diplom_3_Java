package user;

import java.util.Random;

public class UserCreator {

    public static User create() {
        return new User(generateEmail(), generatePassword(8), generateName(5));
    }

    public static String generateText(int length) {
        String randomString = "abcdefghijklmnopqrstuvwxyz0123456789";
        StringBuilder sb = new StringBuilder();
        Random random = new Random();

        for (int i = 0; i < length; i++) {
            int indexOfCharacter = random.nextInt(randomString.length());
            sb.append(randomString.charAt(indexOfCharacter));
        }
        return sb.toString();
    }

    public static String generateEmail() {
        Random random = new Random();
        return String.format("%s%s@yandex.ru", generateText(10), random.nextInt(1000) + 10);
    }

    public static String generatePassword(int length) {
        return generateText(length);
    }

    public static String generateName(int length) {
        return generateText(length);
    }
}