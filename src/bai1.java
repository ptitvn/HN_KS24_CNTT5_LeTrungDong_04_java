import java.util.*;

public class bai1 {

    public static void main(String[] args) {
        //      sử dụng list để lưu danh sách điểm thi của sinh viên điểm từ 0.0 đến 10
        List<Double> list = new ArrayList<Double>();
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhập số lượng điểm của bạn cần nhập là ");
        int n = sc.nextInt();
        if (n<0){
            System.out.println("Không được nhập số âm");
            return;
        }
        for (int i = 1; i <= n; i++) {
            System.out.println("Nhập điểm số");
            double diem = sc.nextDouble();
            if (diem<0 && diem> 10){
                System.out.println("Điểm không được dưới 0 và không được trên 10");

            }else {
                list.add(diem);
            }
        }
//        logic tính min max
        double min = list.get(0),  max = list.get(0);
        for (int i = 1; i < list.size(); i++) {
            if (list.get(i) < min) {
                min = list.get(i);
            }else if (list.get(i) > max) {
                max = list.get(i);
            }
        }
        System.out.println("min: "+min);
        System.out.println("max: "+max);
//        logic tính avg
        double avg = 0, sum = 0;
        for (int i = 0; i < list.size(); i++) {
            sum += list.get(i);
        }
        avg = sum / list.size();
        System.out.println("average: " + avg);
//        Unique
        HashSet<Double> set = new HashSet<>(list);
        System.out.println("Unique (Asc):" + set.stream().sorted().toList());
//      Logic Excellent (>=8.0)
        int count = 0;
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i) >= 8.0) {
                count++;
            }
        }
        System.out.println("Excellent (>=8.0):" + count);

    }
}
