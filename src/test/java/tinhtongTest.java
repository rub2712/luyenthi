import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class tinhtongTest {
    public tinhtong tinhtong;

    @BeforeEach
    public void setup(){
        tinhtong = new tinhtong();
    }

    @Test
    public void HL_bien1() {
        int thucte = tinhtong.tinhtong(new int[]{1});
        int mongmuon = 1;
    }

    @Test
    public void HL_bien1000() {
        int thucte = tinhtong.tinhtong(new int[]{1000});
        int mongmuon = 1000;
    }

    @Test
    public void KHL_0() {
        assertThrows(IllegalArgumentException.class, () -> tinhtong.tinhtong(new int[]{0}));
    }

    @Test
    public void KHL_1001() {
        assertThrows(IllegalArgumentException.class, () -> tinhtong.tinhtong(new int[]{1001}));
    }
}