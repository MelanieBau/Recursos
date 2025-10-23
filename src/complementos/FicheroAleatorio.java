package complementos;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

public class FicheroAleatorio {

    private RandomAccessFile salida;


    //Constructor para crear un nuevo fichero aleatorio
    public FicheroAleatorio(String nombre, String modo) {
        try{
            salida = new RandomAccessFile(nombre, modo);

        }catch (FileNotFoundException e){
            throw new RuntimeException(e);
        }
    }

    //Metodo que permite crear nuevo nuevo registro de Alumno
    public void crear() throws IOException {
        for (int i = 1; i <51; i++){
            salida.writeInt(0);
            salida.write(new byte[10]);
            salida.write(new byte[15]);

        }
    }


    //Objeto
    public void insertar(Alumno alumno, int id) throws IOException{

        //Eligira alumno de manera random
        salida.seek((id - 1) * 33);
        salida.writeInt(alumno.getEdad());
        salida.writeUTF(alumno.getNombre());
        salida.writeUTF(alumno.getApellido());

    }
    public void cerrar() throws IOException{
        salida.close();
    }
}
