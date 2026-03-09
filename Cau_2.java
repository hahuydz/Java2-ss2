import java.util.*;

public class Cau_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập chuỗi: ");
        String input = sc.nextLine().trim();
        if (input.isEmpty()) {
            System.out.println("Lỗi: Chuỗi không được để trống");
            return;
        }
        String cleanInput = input.toLowerCase().replaceAll("[,.]", "");
        String[] words = cleanInput.split("\\s+");
        Map<Integer, Set<String>> map = new TreeMap<>();
        for (String word : words) {
            int length = word.length();
            map.putIfAbsent(length, new TreeSet<>());
            map.get(length).add(word);
        }
        System.out.println("Phân loại theo độ dài:");
        for (var entry : map.entrySet()) {
            System.out.println("- " + entry.getKey() + " ký tự: " + entry.getValue());
        }
    }
}