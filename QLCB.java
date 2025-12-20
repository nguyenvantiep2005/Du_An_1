import java.util.ArrayList;
import java.util.Scanner;

class QuanLiDanhSach {
    private String name;
    private int age;
    private String gender;
    private String address;

    public QuanLiDanhSach (String name, int age, String gender, String address){
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.address = address;
    }

    String getName (){
        return name;
    }

    void setname(String name){
        this.name = name;
    }

    int age (){
        return age;
    }

    void setAgege(int age){
        this.age = age;
    }

    String getGender(){
        return gender;
    }

    void setGender(String gender){
        this.gender = gender;
    }

    String getAddress(){
        return address;
    }

    void setAddress(String address){
        this.address = address;
    }

    void print(){
        System.out.println("Ten : " + name);
        System.out.println("Tuoi : " + age);
        System.out.println("Gioi tinh : " + gender);
        System.out.println("Dia chi : " + address);
    }
}

// CONG NHAN
class CongNhan extends QuanLiDanhSach {
    private int capbac;

    public CongNhan(String name, int age, String gender, String address, int capbac){
        super(name, age, gender, address);
        this.capbac = capbac;
    }

    int getCapbac(){
        return capbac;
    }

    public void setCapbac(int capbac) {
        this.capbac = capbac;
    }

    @Override
    void print(){
        System.out.println("      CONG NHAN");
        super.print();
        System.out.println("Nganh dao tao : " + capbac);
    }
}

// KI SU
class KiSu extends QuanLiDanhSach {
    private String nganhdaotao;

    public KiSu(String name, int age, String gender, String address, String nganhdaotao){
        super(name, age, gender, address);
        this.nganhdaotao = nganhdaotao;
    }

    String getNganhdaotao(){
        return nganhdaotao;
    }

    public void setNganhdaotao(String nganhdaotao) {
        this.nganhdaotao = nganhdaotao;
    }

    @Override
    void print(){
        System.out.println("      KI SU");
        super.print();
        System.out.println("Nganh dao tao : " + nganhdaotao);
    }
}

class NhanVien extends QuanLiDanhSach{
    private String congviec;

    public NhanVien(String name, int age, String gender, String address, String congviec){
        super(name, age, gender, address);
        this.congviec = congviec;
    }

    String getCongviec(){
        return congviec;
    }

    public void setCongviec(String congviec) {
        this.congviec = congviec;
    }

    @Override
    void print(){
        System.out.println("      NHAN VIEN");
        super.print();
        System.out.println("Cong viec  : " + congviec);
    }
}

class QuanLi {
    private ArrayList<QuanLiDanhSach> array;

    public QuanLi() {
        this.array = new ArrayList<>();
    }

    // Them moi
    void ThemMoi(QuanLiDanhSach Quanlidanhsach) {
        array.add(Quanlidanhsach);
        System.out.println("Da them thanh cong vao danh sach !");
    }

    // Tim kiem theo ten
    void TimKiem(String tim) {
        boolean check = true;
        for (int i = 0; i < array.size(); i++) {
            QuanLiDanhSach seach = array.get(i);
            if (seach.getName().equalsIgnoreCase(tim)) {
                seach.print();
                check = false;
                break;
            }
        }
        if (check) {
            System.out.println("Khong tim thay trong danh sach !");
        }
    }

    // Hien thi danh sach
    void HienThi() {
        System.out.println("Toan bo danh sach");
        for (QuanLiDanhSach a : array) {
            a.print();
        }
    }
}

    public class QLCB {
        public static void main(String[] args) {
            QuanLi QuanLi = new QuanLi();
            Scanner scanner = new Scanner(System.in);
            boolean check = true;

            while (check) {
                System.out.println("1 . Them vao danh sach");
                System.out.println("2. Tim kiem trong danh sach");
                System.out.println("3. Toan bo danh sach");
                System.out.println("4. Thoat chuong trinh !");
                System.out.println("=========================");
                System.out.print("Xin moi nhap lua chon : ");
                int luachon = scanner.nextInt();
                scanner.nextLine();

                switch (luachon) {
                    case 1: {
                        System.out.println("-----------------------");
                        System.out.println(" a: Ki su");
                        System.out.println(" b: Nhan vien");
                        System.out.println(" c: Cong nhan");
                        System.out.print("Xin moi nhap : ");
                        String type = scanner.nextLine();
                        switch (type) {
                            case "a": {
                                System.out.print("Xin moi nhap ten : ");
                                String name = scanner.nextLine();
                                System.out.print("Xin moi tuoi : ");
                                int age = scanner.nextInt();
                                scanner.nextLine();
                                System.out.print("Xin moi gioi tinh : ");
                                String gioitinh = scanner.nextLine();
                                System.out.print("Xin moi dia chi : ");
                                String diachi = scanner.nextLine();
                                System.out.print("Xin moi nhap nganh dao tao : ");
                                String nganh = scanner.nextLine();

                                QuanLiDanhSach kisu = new KiSu(name, age, gioitinh, diachi, nganh);
                                QuanLi.ThemMoi(kisu);
                                break;
                            }

                            case "c": {
                                System.out.print("Xin moi nhap ten : ");
                                String name = scanner.nextLine();
                                System.out.print("Xin moi tuoi : ");
                                int age = scanner.nextInt();
                                scanner.nextLine();
                                System.out.print("Xin moi gioi tinh : ");
                                String gioitinh = scanner.nextLine();
                                System.out.print("Xin moi dia chi : ");
                                String diachi = scanner.nextLine();
                                System.out.print("Xin moi nhap cap bac (1 - 10) : ");
                                int capbac = scanner.nextInt();

                                QuanLiDanhSach congnhan = new CongNhan(name, age, gioitinh, diachi, capbac);
                                QuanLi.ThemMoi(congnhan);
                                break;
                            }

                            case "b": {
                                System.out.print("Xin moi nhap ten : ");
                                String name = scanner.nextLine();
                                System.out.print("Xin moi tuoi : ");
                                int age = scanner.nextInt();
                                scanner.nextLine();
                                System.out.print("Xin moi gioi tinh : ");
                                String gioitinh = scanner.nextLine();
                                System.out.print("Xin moi dia chi : ");
                                String diachi = scanner.nextLine();
                                System.out.print("Xin moi nhap cong viec : ");
                                String congviec = scanner.nextLine();

                                QuanLi.ThemMoi(new NhanVien(name, age, gioitinh, diachi, congviec));
                                break;
                            }

                            default:
                                System.out.println("Nhap sai !");
                                break;
                        }
                        break;
                    }

                    case 2:
                        System.out.print("Xin moi nhap ten can tim : ");
                        String tim = scanner.nextLine();
                        QuanLi.TimKiem(tim);
                        break;

                    case 3:
                        QuanLi.HienThi();
                        break;

                    case 4:
                        check = false;
                        break;

                    default:
                        System.out.println("Nhap sai xin moi nhap lai !");
                }

                System.out.println();
            }

        }
    }