public class Szyfr {
    public static String szyfrujCezarem(String slowoDoSzyfrowania, int klucz){
        String zaszyfrowana = "";
        String alfabet = "abcdefghijklmnopqrstuvwxyz";
        klucz = ((klucz % 26) + 26) % 26;
        String alfabetPrzesuniety = alfabet.substring(klucz)+alfabet.substring(0,klucz);
        for(int i = 0; i < slowoDoSzyfrowania.length(); i++){
            char litera = slowoDoSzyfrowania.charAt(i);
            if(litera == ' '){
                zaszyfrowana = zaszyfrowana + ' ';
            }
            else{
                int indeks = alfabet.indexOf(litera);
                zaszyfrowana = zaszyfrowana + alfabetPrzesuniety.charAt(indeks);
            }

        }
        return zaszyfrowana;
    }

}
