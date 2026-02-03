package lesonss.lesson5;

public class Main {
    public static void main(String[] args) {
        String text = "Lorem Ipsum is simply dummy text of the printing and typesetting industry. " +
                "Lorem Ipsum has been the industry's standard dummy text ever since the 1500s, " +
                "when an unknown printer took a galley of type and scrambled it to make a type specimen book. " +
                "It has survived not only five centuries, but also the leap into electronic typesetting, " +
                "remaining essentially unchanged. It was popularised in the 1960s with the release of Letraset " +
                "sheets containing Lorem Ipsum passages, and more recently with desktop publishing software like " +
                "Aldus PageMaker including versions of Lorem Ipsum.";

        String longText = lesson1(text);
        System.out.println(longText);
        String text2 = "Шалаш";

        System.out.println(lesson2(text2));
        String text3 = "Бяка, Нормальный,Бяка";
        String result = lesson3(text3);
        System.out.println(result);
        String text4 = "Как работает java, java";
        String text5 = "java";
        String result2 = String.valueOf(lesson4(text4, text5));
        System.out.println(result2);
        String input = "This is a test string";
        System.out.printf("The given string is: %s\n", input);
        String resul2 = lesson5(input);
        System.out.printf("The string reversed word by word is: %s\n", resul2);
    }

    public static String lesson1(String text) {
        String[] tex = text.split("\\P{L}+ ");
        String longe = "";
        for (String texs : tex) {
            if (texs.length() > longe.length()) {
                longe = texs;
            }
        }
        return longe;
    }

    public static Boolean lesson2(String text) {
        String textMin = text.toLowerCase();
        String revers = new
                StringBuilder(textMin).reverse().toString();
        return textMin.equals(revers);
    }

    public static String lesson3(String text) {
        return text.replaceAll("Бяка", "[вырезано цензурой]");
    }

    public static Integer lesson4(String text1, String text2) {
        int count = 0;
        int index = 0;
        while ((index = text1.indexOf(text2, index)) != -1) {
            count++;
            index += text2.length();
        }
        return count;
    }

    public static String lesson5(String input) {
        String[] text = input.split(" ");
        StringBuilder finalText = new StringBuilder();
        for (String tex : text) {
            StringBuilder revers = new StringBuilder(tex);
            revers.reverse();
            finalText.append(revers).append(" ");
        }
        return finalText.toString().trim();
    }
}
