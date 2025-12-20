import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// Class quan li danh ba
class QuanLiDanhba {
    private String name;
    private String soDienThoai;

    public QuanLiDanhba(String name, String soDienThoai) {
        this.name = name;
        this.soDienThoai = soDienThoai;
    }

    public String getName() {
        return name;
    }

    public String getSoDienThoai() {
        return soDienThoai;
    }

    // Hàm in kết quả
    public void print() {
        System.out.println("Họ tên: " + name);
        System.out.println("Số điện thoại: " + soDienThoai);
    }
}

// Class PhoneBook
class PhoneBook {
    private List<QuanLiDanhba> array;

    // Khởi tạo danh sách liên hệ
    public PhoneBook() {
        this.array = new ArrayList<>();
    }

    // 1. Thêm liên hệ
    public void ThemLienHe(QuanLiDanhba quanLiDanhBa) {
        array.add(quanLiDanhBa);
    }

    // 2. Xóa liên hệ
    public void XoaLienHe(String name) {
        boolean found = false;
        for (int i = 0; i < array.size(); i++) {
            QuanLiDanhba seach = array.get(i);
            if (seach.getName().equalsIgnoreCase(name)) {
                array.remove(i);
                System.out.println("Đã xóa liên hệ: " + name);
                found = true;
                break; // Thoát vòng lặp sau khi xóa
            }
        }
        if (!found) {
            System.out.println("Không tìm thấy tên cần xóa!");
        }
    }

    // 4. Hiển thị liên hệ
    public void HienThiLienHe() {
        if (array.isEmpty()) {
            System.out.println("Danh bạ trống!");
        } else {
            System.out.println("Tất cả danh bạ:");
            for (QuanLiDanhba ql : array) {
                ql.print();
            }
        }
    }
}

// Hàm Main
public class QL_danhba {
    public static void main(String[] args) {
        System.out.println("QUẢN LÝ DANH BẠ");
        PhoneBook phoneBook = new PhoneBook();
        Scanner scanner = new Scanner(System.in);
        boolean nhap = true;

        while (nhap) {
            System.out.println("1. Thêm liên hệ");
            System.out.println("2. Xóa liên hệ");
            System.out.println("3. Tìm kiếm liên hệ");
            System.out.println("4. Hiển thị liên hệ");
            System.out.println("5. Thoát!");
            System.out.print("Xin mời nhập lựa chọn: ");
            int luachon = scanner.nextInt();
            scanner.nextLine(); // Đọc dòng mới

            switch (luachon) {
                case 1:
                    System.out.print("Xin mời nhập tên: ");
                    String name = scanner.nextLine();
                    System.out.print("Xin mời nhập SDT: ");
                    String soDienThoai = scanner.nextLine();
                    phoneBook.ThemLienHe(new QuanLiDanhba(name, soDienThoai));
                    System.out.println("Thêm liên hệ thành công!");
                    break;

                case 2:
                    System.out.print("Nhập tên cần xóa: ");
                    String xoaName = scanner.nextLine();
                    phoneBook.XoaLienHe(xoaName);
                    break;

                case 4:
                    phoneBook.HienThiLienHe();
                    break;

                case 5:
                    nhap = false; // Thoát vòng lặp
                    break;

                default:
                    System.out.println("Nhập sai, xin mời nhập lại!");
            }

            System.out.println();
        }
        scanner.close();
    }
}
