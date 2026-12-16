public class SinhVien {
    private String maSV;
    private String ten;
    private String chuyenNganh;
    private int tuoi;
    private float diemTB;
    private int kyHoc;

    public String getMaSV() {
        return maSV;
    }

    public void setMaSV(String maSV) {
        this.maSV = maSV;
    }

    public String getTen() {
        return ten;
    }

    public void setTen(String ten) {
        this.ten = ten;
    }

    public String getChuyenNganh() {
        return chuyenNganh;
    }

    public void setChuyenNganh(String chuyenNganh) {
        this.chuyenNganh = chuyenNganh;
    }

    public int getTuoi() {
        return tuoi;
    }

    public void setTuoi(int tuoi) {
        this.tuoi = tuoi;
    }

    public float getDiemTB() {
        return diemTB;
    }

    public void setDiemTB(float diemTB) {
        this.diemTB = diemTB;
    }

    public int getKyHoc() {
        return kyHoc;
    }

    public void setKyHoc(int kyHoc) {
        this.kyHoc = kyHoc;
    }

    public SinhVien(String maSV, String ten, String chuyenNganh, int tuoi, float diemTB, int kyHoc) {
        this.maSV = maSV;
        this.ten = ten;
        this.chuyenNganh = chuyenNganh;
        this.tuoi = tuoi;
        this.diemTB = diemTB;
        this.kyHoc = kyHoc;
    }
}
