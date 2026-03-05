import java.util.*;

public class bai2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Nhập chuỗi lịch sử phương tiện (cách nhau bởi dấu phẩy):");
        String input = sc.nextLine().trim();

        if (input.isEmpty()) {
            System.out.println("không hợp lệ");
            return;
        }

        Map<String, Integer> vehicleCount = new HashMap<>();

        // Tách chuỗi theo dấu phẩy
        String[] vehicles = input.split(",");
        for (String v : vehicles) {
            String vehicle = v.trim().toLowerCase();
            if (!vehicle.isEmpty()) {
                vehicleCount.put(vehicle, vehicleCount.getOrDefault(vehicle, 0) + 1);
            }
        }

        if (vehicleCount.isEmpty()) {
            System.out.println("không hợp lệ");
            return;
        }

        // In thống kê
        for (Map.Entry<String, Integer> entry : vehicleCount.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }

        // Tìm kiếm
        System.out.println("Nhập loại phương tiện cần tra cứu:");
        String search = sc.nextLine().trim().toLowerCase();
        if (vehicleCount.containsKey(search)) {
            System.out.println("Search \"" + search + "\": " + vehicleCount.get(search));
        } else {
            System.out.println("Không tìm thấy phương tiện \"" + search + "\"");
        }
    }
}
