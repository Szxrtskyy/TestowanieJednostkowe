import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SzyfrTest {

    @Test
    void szyfrujCezarem_JezeliDanePodstawowe() {
        Assertions.assertEquals("def",Szyfr.szyfrujCezarem("abc", 3));

    }

    @Test
    void szyfrujCezarem_JezeliZawijanie(){
        Assertions.assertEquals("abc", Szyfr.szyfrujCezarem("xyz",3));
    }
    @Test
    void szyfrujCezarem_JezeliOdszyfrowanie(){
        Assertions.assertEquals("abc", Szyfr.szyfrujCezarem("def",-3));
    }
    @Test
    void szyfrujCezarem_JezeliKluczWiekszyOdDlugosciAlfabetu(){
        Assertions.assertEquals("def", Szyfr.szyfrujCezarem("abc", 29));
    }
    @Test
    void szyfrujCezarem_JezeliSpacja(){
        Assertions.assertEquals("cd ef", Szyfr.szyfrujCezarem("ab cd" ,2) );
    }
}