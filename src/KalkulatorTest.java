import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class KalkulatorTest {

    @Test
    void suma() {
        assertEquals(5, Kalkulator.suma(2, 3));
    }
    @Test
    void testPodziel_JezeliWynikCałkowity(){
        Assertions.assertEquals(3,Kalkulator.podziel(12,4));
    }
    @Test
    void testPodziel_JezeliWynikRzeczywisty(){
        Assertions.assertEquals(2.5,Kalkulator.podziel(10,4));
    }
    @Test
    void testCzyPierwsza_JezeliAniPierwzsaAniZlozona(){
        Assertions.assertFalse(Kalkulator.czyPierwsza(1));
    }
    @Test
    void testCzyPierwsza_JezeliLiczbaZlozona(){
        Assertions.assertFalse(Kalkulator.czyPierwsza(10));
    }
    @Test
    void testCzyPierwsza_JezeliLiczbaZlozonaKwadratPierwszej(){
        Assertions.assertFalse(Kalkulator.czyPierwsza(25));
    }
    @Test
    void testCzyPierwsza_JezeliLiczbaPierwszaParzysta(){
        Assertions.assertTrue(Kalkulator.czyPierwsza(2));
    }
    @Test
    void testCzyPierwsza_JezeliLiczbaPierwszaNieParzysta(){
        Assertions.assertTrue(Kalkulator.czyPierwsza(17));
    }

}