
package holamundo;

public class Persona {
    private String nombre;
    int edad;
    
    public Persona(String nombre, int edad)
    {
        this.nombre = nombre;
        this.edad = edad;
    }

    public Persona(String nombre) 
    {
        this.nombre = nombre;
    }
    
    public void AsignarNombre(String nombre)
    {
        this.nombre = nombre;
    }
    public void saludar()
    {
        System.out.println("Hola mi nombre es: " + nombre);
    }
    public void MiEdad()
    {
        System.out.println("Tengo: " + edad + " Años");
    }
}
