public class tinhtong {
    public int tinhtong(int[]arr){
        int tong = 0;
        for (int x : arr){
            if (x < 1 || x > 1000)
                throw new IllegalArgumentException("Phai co phan tu");
            tong += x;
        }
        return tong;
    }
}
