import java.io.*;

public class LeerFicheroBytePorByte {
    static final String
            FILE_NAME1 = "./complementos/datos_1_de_2.txt",
            FILE_NAME2 = "./complementos/datos_2_de_2.txt",

            FILE_NAME3 = "./complementos/datos_extra.txt",
            recurso1 = LeerVariasFuentes.class.getResource(FILE_NAME1).getFile(),
            recurso2 = LeerVariasFuentes.class.getResource(FILE_NAME2).getFile(),
            recursos3 = LeerVariasFuentes.class.getResource(FILE_NAME3).getFile();

    public static void main(String[] args) throws FileNotFoundException {
        try(InputStream fis =
                    new SequenceInputStream(
                            new FileInputStream(recurso1),
                            new FileInputStream(recurso2)))
        {
            int caracter = 0;
            while( (caracter = fis.read()) != -1) {
                System.out.print((char)caracter);
            }
            System.out.println("\nFin del programa");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}