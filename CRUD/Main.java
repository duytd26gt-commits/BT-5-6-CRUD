import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== HỆ THỐNG QUẢN LÝ NHÂN SỰ TECH MASTER ===\n");

        // 1. Khởi tạo danh sách nhân viên (Áp dụng tính Đa hình - Polymorphism)
        List<Nhanvien> danhSachNV = new ArrayList<>();

        danhSachNV.add(new LapTrinhVien("NV01", "Nguyễn Văn An", 15000000, 10));
        danhSachNV.add(new KiemThuVien("NV02", "Trần Thị Bình", 12000000, 25));
        danhSachNV.add(new TruongDuAn("NV03", "Lê Hoàng Cường", 25000000, 5));

        // 2. Duyệt danh sách và thực thi các phương thức
        double tongQuyLuong = 0;
        for (Nhanvien nv : danhSachNV) {
            nv.inThongTin();
            System.out.print(" - Công việc: ");
            nv.lamViec();

            double luong = nv.tinhLuong();
            System.out.printf(" - Thực lãnh: %,.0f VNĐ\n", luong);
            System.out.println("--------------------------------------------------");

            tongQuyLuong += luong;
        }

        System.out.printf("=> TỔNG QUỸ LƯƠNG CÔNG TY: %,.0f VNĐ\n\n", tongQuyLuong);

        // 3. Kiểm thử Validation (luongCoBan >= 0)
        System.out.println("=== KIỂM THỬ VALIDATION LƯƠNG CƠ BẢN ===");
        Nhanvien nvTest = new LapTrinhVien("NV04", "Phạm Minh Duy", -5000000, 5);
        nvTest.inThongTin();
        System.out.printf(" - Lương cơ bản sau validate: %,.0f VNĐ\n", nvTest.getLuongCoBan());

        nvTest.setLuongCoBan(-1000); // Thử gán số âm qua setter
        System.out.printf(" - Lương cơ bản sau khi set(-1000): %,.0f VNĐ\n", nvTest.getLuongCoBan());
    }
}
