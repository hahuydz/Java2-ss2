import java.util.*;

public class Cau_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập số lượng mã học sinh: ");
        int n = sc.nextInt();
        if (n <= 0) {
            System.out.println("Số lượng không hợp lệ");
            return;
        }
        Set<Integer> setIds = new HashSet<>();
        System.out.println("Nhập danh sách mã:");
        for (int i = 0; i < n; i++) {
            setIds.add(sc.nextInt());
        }
        List<Integer> sortedList = new ArrayList<>(setIds);
        Collections.sort(sortedList);
        System.out.println("Số học sinh nhận học bổng: " + sortedList.size());
        System.out.print("Danh sách đã sắp xếp: ");
        for (int id : sortedList) {
            System.out.print(id + " ");
        }
    }
}
