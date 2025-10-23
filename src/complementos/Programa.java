package complementos;

import javax.imageio.IIOException;
import java.io.FileNotFoundException;
import java.io.IOException;

public class Programa {
    public static void main(String[] args) throws IOException {
        FicheroAleatorio fa = new FicheroAleatorio("random.bin", "rw");

        fa.crear();

        Alumno al1 = new Alumno("Lucas", "Garcia", 20);
        fa.insertar(al1,1);

        Alumno al2 = new Alumno("Pamela", "Guardia", 22);
        fa.insertar(al2,3);

        fa.cerrar();
        System.out.println("Programa finalizado");
        }
    }

