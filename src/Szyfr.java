public class Szyfr {
    public static String szyfrujCezarem(String slowo, int klucz){
        String zaszyfrowane = "";
        klucz = klucz %26;

        String alfabet = "abcdefghijklmnopqrstuvwxyz";
        String alfabetPrzesuniety = "";
        if(klucz>0){
            alfabetPrzesuniety = alfabet.substring(klucz)+alfabet.substring(0,klucz);
        }else{
            klucz = -klucz;
            alfabetPrzesuniety =alfabet.substring(alfabet.length()-klucz) +
                    alfabet.substring(0,alfabet.length()-klucz);
        }
        for (int i = 0; i < slowo.length() ; i++) {
            char litera = slowo.charAt(i);
            if(litera == ' '){
                zaszyfrowane = zaszyfrowane + ' ';
            }else {
                int index = alfabet.indexOf(litera);
                zaszyfrowane = zaszyfrowane + alfabetPrzesuniety.charAt(index);
            }
        }

        return zaszyfrowane;
    }

}
