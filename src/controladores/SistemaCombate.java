package controladores;

public class SistemaCombate {

    /**
     * Calcula el daño final que recibe un personaje.
     * * Reglas:
     * 1. Si el ataque o la defensa son negativos, retorna -1 (Error).
     * 2. Si es golpe crítico, el ataque base se duplica ANTES de restar la defensa.
     * 3. El daño final es: (Ataque - Defensa).
     * 4. El daño mínimo debe ser siempre 0 (no puedes curar golpeando).
     * * @param ataque Puntos de ataque del enemigo.
     * @param defensa Puntos de defensa del jugador.
     * @param esCritico Si el golpe fue crítico (doble daño).
     * @return El daño final.
     */
    public static int calcularDanio(int ataque, int defensa, boolean esCritico) {

       
        if (ataque < 0 || defensa < 0) {
            return -1;
        }

        int ataqueFinal = ataque;

      
        if (esCritico) {
            ataqueFinal = ataque * 2;
        }

        int danio = ataqueFinal - defensa;
        //Arreglo del daño negativo
        if(danio<0) {
        	danio=0;
        }
        //fin del arreglo        
        return danio; 
    }
}