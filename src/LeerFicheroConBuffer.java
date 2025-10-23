import jdk.internal.icu.impl.StringPrepDataReader;

import java.io.*;
import java.text.SimpleDateFormat;
import java.util.TimeZone;

/*
public class LeerFicheroConBuffer {
    static final String
            FILE_NAME1 = "./complementos/datos_1_de_2.txt",
            FILE_NAME2 = "./complementos/datos_2_de_2.txt",

            FILE_NAME3 = "./complementos/datos_extra.txt",
            recurso1 = LeerVariasFuentes.class.getResource(FILE_NAME1).getFile(),
            recurso2 = LeerVariasFuentes.class.getResource(FILE_NAME2).getFile(),
            recursos3 = LeerVariasFuentes.class.getResource(FILE_NAME3).getFile();

    public static void main(String[] args) throws FileNotFoundException {
        System.out.println("Procesando sin buffer...");

        InputStream is = new FileInputStream("a.html");

        int dat;
        long comienzoL = System.currentTimeMillis();

        StringPrepDataReader fis;
        while ((dat = fis.read())!=-1){
            System.out.println((char) dat);
        };

        long finL = System.currentTimeMillis();
        long intervalo = finL - comienzoL;

        //Formateo del tiempo
        SimpleDateFormat dateFormat = new SimpleDateFormat("HH:mm:ss:SS");
        dateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
        System.out.println("");

        //Maquillaje, Formateo para mostrarlo bien
        SimpleDateFormat dateFormat = new SimpleDateFormat("HH:mm:ss:SS");
        dateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));

        System.out.println("\nFin del programa");
        }
           // catch(IOException e) {
            //e.printStackTrace();
        }
    */
