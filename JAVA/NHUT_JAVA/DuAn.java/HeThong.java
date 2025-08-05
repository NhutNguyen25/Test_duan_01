import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;

public class HeThong {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int soDon = 0;
        DonHang[] danhSachDonHang = null;
        boolean daNhapSoLuong = false;
        boolean daNhapThongTin = false;
        boolean daChonNhanVien = false;

        List<NhanVienGiaoHang> danhSachNV = new ArrayList<>();
        danhSachNV.add(new NhanVienGiaoHang("A01", "Nguyen Tien Nhut"));
        danhSachNV.add(new NhanVienGiaoHang("A02", "Nguyen Tien Nhat"));

        
        while (true) {
            System.out.println("                |============ HE THONG GIAO HANG ============|");
            System.out.println("                |                                            |");
            System.out.println("                |1. Nhap so luong don hang                   |");
            System.out.println("                |2. Nhap thong tin don hang                  |");
            System.out.println("                |3. Chon nhan vien giao hang                 |");
            System.out.println("                |4. Xem ngay dat va nhan hang                |");
            System.out.println("                |5. Hien thi don hang                        |");
            System.out.println("                |6. Kiem tra dat hang thanh cong hay khong   |");
            System.out.println("                |7. Thoat chuong trinh                       |");
            System.out.println("                |============================================|");
            System.out.print("Moi ban chon chuc nang: ");
            int chon = sc.nextInt();
            sc.nextLine();

            switch (chon) {
                case 1:
                    System.out.print("Nhap so luong don hang: ");
                    soDon = sc.nextInt();
                    sc.nextLine();
                    if (soDon > 0) {
                        danhSachDonHang = new DonHang[soDon];
                        daNhapSoLuong = true;
                        System.out.println("Da khoi tao " +soDon+ " don hang.");
                    } else {
                        System.out.println("So luong phai lon hon 0.");
                    }
                    break;

                case 2:
                    if (!daNhapSoLuong) {
                        System.out.println("Vui long chon 1 de nhap so luong truoc.");
                        break;
                    }
                    for (int i = 0; i < soDon; i++) {
                        System.out.println("Nhap don hang thu " +(i + 1)+ ": ");
                        System.out.print("Chon san pham (1. Laptop | 2. Smartphone): ");
                        int loai = sc.nextInt(); sc.nextLine();
                        System.out.print("Ma SP: ");
                        String ma = sc.nextLine();
                        System.out.print("Ten SP: ");
                        String ten = sc.nextLine();
                        System.out.print("Gia: ");
                        float gia = sc.nextFloat(); sc.nextLine();

                        SanPham sp;
                        if (loai == 1) {
                            System.out.print("Hang Laptop: ");
                            String hang = sc.nextLine();
                            sp = new Laptop(ma, ten, gia, hang);
                        } else {
                            System.out.print("He dieu hanh: ");
                            String hdh = sc.nextLine();
                            sp = new Smartphone(ma, ten, gia, hdh);
                        }

                        danhSachDonHang[i] = new DonHang(sp, null);
                    }
                    daNhapThongTin = true;
                    break;

                case 3:
                    if (!daNhapThongTin) {
                        System.out.println("Ban phai nhap thong tin don hang truoc (chon 2).");
                        break;
                    }
                    for (int i = 0; i < soDon; i++) {
                        System.out.println("Don " +(i + 1)+ " - Chon nhan vien:");
                        for (int j = 0; j < danhSachNV.size(); j++) {
                            System.out.println((j + 1) + ". " + danhSachNV.get(j).layMaTenNV());
                        }
                        int chonNV = sc.nextInt(); sc.nextLine();
                        danhSachDonHang[i].setNhanVien(danhSachNV.get(chonNV - 1));
                    }
                    daChonNhanVien = true;
                    break;

                case 4:
                    if (!daChonNhanVien) {
                        System.out.println("Ban phai chon nhan vien truoc (chon 3).");
                        break;
                    }
                    System.out.println("Ngay dat va nhan hang cua cac don:");
                    for (int i = 0; i < soDon; i++) {
                        System.out.println("Don hang " +(i + 1)+ ":");
                        System.out.println("Ngay dat: " +danhSachDonHang[i].getNgayDatHang());
                        System.out.println("Ngay nhan: " +danhSachDonHang[i].getNgayGiaoHang());
                    }
                    break;

                case 5:
                    if (daNhapSoLuong && daNhapThongTin && daChonNhanVien) {
                        System.out.println("Don hang cua ban:");
                        for (int i = 0; i < soDon; i++) {
                            System.out.println("Don hang " +(i + 1)+ ":");
                            danhSachDonHang[i].hienThiDonHang();
                        }
                    } else {
                        System.out.println("Ban chua hoan tat viec dat hang.");
                    }
                    break;

                case 6:
                    if (daNhapSoLuong && daNhapThongTin && daChonNhanVien) {
                        System.out.println("Ban da dat hang thanh cong, Don hang se som duoc giao!");
                        System.out.println("Chuc ban mot nagy tot lanh.");
                    } else {
                        System.out.println("Ban chua dat bat ki don hang nao.");
                    }
                    break;

                case 7:
                    System.out.println("Thoat chuong trinh.");
                    return;

                default:
                    System.out.println("Lua chon khong hop le.");
            }
        }
    }
}




