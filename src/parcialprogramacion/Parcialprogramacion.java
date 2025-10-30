
package parcialprogramacion;
import java.util.Date;
 class Persona {
        private String nom;
        private String id;
        private Date fecnac;

        public Persona() {
        }

        public Persona(String nombre, String nif, Date fechaNac) {
            this.nom = nombre;
            this.id = nif;
            this.fecnac = fechaNac;
        }

        
        public String getNombre() {
            return nom;
        }

        public void setNombre(String nombre) {
            this.nom = nombre;
        }

        public String getNif() {
            return id;
        }

        public void setNif(String nif) {
            this.id = nif;
        }

        public Date getFechaNac() {
            return fecnac;
        }

        public void setFechaNac(Date fechaNac) {
            this.fecnac = fechaNac;
        }
    }


    class Jugador extends Persona {
        private int numfed;

        public Jugador() {
            super();
        }

        public Jugador(String nombre, String nif, Date fechaNac, int numFed) {
            super(nombre, nif, fechaNac);
            this.numfed = numFed;
        }


        public int getNumFed() {
            return numfed;
        }

        public void setNumFed(int numFed) {
            this.numfed = numFed;
        }
    }
public class Parcialprogramacion {

    public static void main(String[] args) {
        
    }
    
}
