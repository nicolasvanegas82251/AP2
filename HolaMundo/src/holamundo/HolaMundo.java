
package holamundo;

public class HolaMundo {

    public static void main(String[] args) {
        Persona persona1 = new Persona("Nicolas",26);
        persona1.saludar();
        persona1.MiEdad();
        
        Persona persona2 = new Persona("Andres");
        persona2.edad = 98;
        
        persona2.saludar();
        persona2.MiEdad();
    }
    
}
