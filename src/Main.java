import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double score;
        String result; // biến để gán xếp loại
        int count = 0; // biến để đếm số lượng sinh viên
        double avgcore = 0;
        double sumcore = 0;
        double maxscore = Double.MIN_VALUE;
        double minscore = Double.MAX_VALUE;
        while (true){
            System.out.println("************* MENU NHẬP ĐIỂM *************");
            System.out.println("1.Nhập điểm học viên: ");
            System.out.println("2. Hiển thị thống kê: ");
            System.out.println("3. Thoát");

            System.out.println("Nhập vào lựa chọn của bạn: ");
            int choice = Integer.parseInt(sc.nextLine());
            while (choice < 1 || choice > 3) {
                System.err.println("Lựa chọn ko hợp lệ vui lòng nhập lại: ");
                choice = Integer.parseInt(sc.nextLine());
            }
            switch (choice) {
                case 1:
                    while (true){
                        System.out.println("Nhập tên học viên: ");
                        String nameStudent = sc.nextLine();
                        System.out.println("Nhập điểm học viên (Nhập -1 để dừng nhập): ");
                        score = Double.parseDouble(sc.nextLine());
                        if (score == -1){
                            break;
                        }

                        if (score < 0 || score > 10){
                            System.err.println("Điểm ko hợp lệ vui lòng nhập từ 1 đến 10: ");
                            continue;
                        }

                        count++;
                        sumcore += score;

                        if (count == 1){
                            maxscore = score;
                            minscore = score;
                        } else {
                            if (maxscore < score){
                                maxscore = score;
                            }
                            if (minscore > score){
                                minscore = score;
                            }
                        }

                        if (score < 5){
                            result = "Yếu";
                        } else if (score < 7) {
                            result = "Trung bình";
                        } else if (score < 8 ) {
                            result = "Khá";
                        } else if (score < 9) {
                            result = "Giỏi";
                        } else {
                            result = "Xuất sắc";
                        }
                        System.out.println("Bạn xếp loại: " + result);
                    }

                    break;
                case 2:
                    if (count == 0){
                        System.out.println("Chưa có dữ liệu học viên!");
                    }
                    avgcore = sumcore / count;
                    System.out.println("Số lượng học viên đã nhập là: " + count);
                    System.out.println("Tổng trung bình : " + avgcore);
                    System.out.println("Điểm cao nhất: " + maxscore);
                    System.out.println("Điểm thấp nhất: " + minscore);
                    break;
                case 3:
                    System.exit(0);
                    sc.close();
                    return;
            }
        }
    }
}