import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class LeerVariasFuentes {
    static final String FILE = "testFileInputStream.txt";

    public static void main(String[] args) throws FileNotFoundException {
        //File fichero = new File(recurso);

        try(FileInputStream fis = new FileInputStream(FILE)){

            System.out.println("A punto de leer: " + fis.available() + "bytes");
            System.out.println("Resultado: ");

            int contador = 0 , caracter = 0;

            while ((caracter = fis.read()) != -1) {

                //Leerá 20 caracteteres
                if (++contador == 20){

                    //Salta 10 posiciones
                    fis.skip(10);

                    System.out.print((char) caracter);
                }

                //Leerá los bytes
                System.out.println("Bytes leidos: " + contador);
            }
        } catch (IOException e){
            e.printStackTrace();

        }
    }
}
