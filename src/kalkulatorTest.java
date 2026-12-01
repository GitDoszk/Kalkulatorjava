import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
class kalkulatorTest {

    @Test
    void suma() {
        Assertions.assertEquals(5,kalkulator.suma(2,3));
    }


    @Test
    void  testPodzielJezeliWynikCalkowity(){
        Assertions.assertEquals(2.5,kalkulator.podziel(10,4));
    }
    @Test
    void testCzyPierwszaJezeliNieparzystaPierwsza(){
        Assertions.assertTrue(kalkulator.czyPierwsza(1));
    }
    @Test
    void testCzyPierwszaJezeliParzystaPierwsza(){
        Assertions.assertTrue(kalkulator.czyPierwsza(2));
    }

}