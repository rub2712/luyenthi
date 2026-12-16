
import java.util.ArrayList;
import java.util.List;

public class SinhVienService {
    private void validate(SinhVien sv){
        if (sv == null)
            throw new IllegalArgumentException("ko dc bo trong");
        if (sv.getMaSV() == null || sv.getMaSV().trim().isEmpty())
            throw new IllegalArgumentException("ko dc bo trong");
        if (sv.getTen() == null || sv.getTen().trim().isEmpty())
            throw new IllegalArgumentException("ko dc bo trong");
        if (sv.getChuyenNganh() == null || sv.getChuyenNganh().trim().isEmpty())
            throw new IllegalArgumentException("ko dc bo trong");
        if (sv.getTuoi() <= 0)
            throw new IllegalArgumentException("Phai lon hon 0");
        if (sv.getKyHoc() <= 0)
            throw new IllegalArgumentException("Phai lon hon 0");
        if (sv.getDiemTB() < 0f || sv.getDiemTB() > 10f)
            throw new IllegalArgumentException("Phan tu phai tu 0-10");
    }
    private final List<SinhVien> danhSach = new ArrayList<>();

    private List<SinhVien> getDanhSach(){
        return danhSach;
    }

    public void them(SinhVien sv){
        validate(sv);
        danhSach.add(sv);
    }

    public SinhVien timtheoMa(String maSV){
        for (SinhVien sv : danhSach){
            if (sv.getMaSV().equals(maSV))
                return sv;
        }
        return null;
    }

    public boolean sua(SinhVien svMoi){
        validate(svMoi);
        SinhVien svCu = timtheoMa(svMoi.getMaSV());
        if (svCu == null)
            return false;
        svCu.setChuyenNganh(svMoi.getChuyenNganh());
        svCu.setDiemTB(svMoi.getDiemTB());
        svCu.setTuoi(svMoi.getTuoi());
        svCu.setKyHoc(svMoi.getKyHoc());
        svCu.setChuyenNganh(svMoi.getChuyenNganh());
        svCu.setMaSV(svMoi.getMaSV());
        return true;
    }
}
