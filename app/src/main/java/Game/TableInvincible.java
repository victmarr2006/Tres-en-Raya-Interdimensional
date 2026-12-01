package Game;

import java.util.ArrayList;

public class TableInvincible extends Table implements JugadaMaquina{

    public TableInvincible(){
        super();
    }


    public int[] obtenerPrimeraPosicionVacia(){

        char[][] matrixTable = this.getElements();

        for(int i = 0; i < 3; i++){
            for(int j = 0; j < 3; j++){
                if(matrixTable[i][j] == '\u0000'){
                    return new int[]{i, j};
                }
            }
        }
        // Jamás se va a dar porque siempre habrá al menos un espacio vacío
        return null;
    }



    public int[] obtenerInterseccionColumnas(char simboloJugador){
        char[][] matrixTable = this.getElements();

        int[] salida = new int[]{0, 0};

        ArrayList<int[]> posicionesX = new ArrayList<>();

        for(int i = 0; i < 3; i++){
            for(int j = 0; j < 3; j++){
                if(matrixTable[i][j] == simboloJugador){
                    posicionesX.add(new int[]{i, j});
                }
            }
        }

        // Si están en columnas o filas "Paralelas", retorna la posición (0, 0)
        if (posicionesX.get(0)[0] == posicionesX.get(1)[0] || posicionesX.get(0)[1] == posicionesX.get(1)[1]) {
            return salida;
        }


        // Si no es así, calculamos intersección de columnas o filas que contienen al menos un símbolo del jugador
        if(posicionesX.get(0)[0] == 1 || posicionesX.get(1)[1] == 1){
            salida[0] = posicionesX.get(1)[0];
            salida[1] = posicionesX.get(0)[1];
        } else if (posicionesX.get(0)[1] == 1 || posicionesX.get(1)[0] == 1){
            salida[0] = posicionesX.get(0)[0];
            salida[1] = posicionesX.get(1)[1];
        }

        return salida;

    }



    @Override
    public int[] obtenerPosicion(char simboloMaquina, char simboloJugador){

        char[][] matrixTable = this.getElements();

        // Identificar si ya se puede ganar
        for(int i = 0; i < 3; i++){
            for(int j = 0; j < 3; j++){
                if(matrixTable[i][j] == '\u0000'){
                    matrixTable[i][j] = simboloMaquina;
                    if(isWinnerMatrix(matrixTable, simboloMaquina)){
                        matrixTable[i][j] = '\u0000';
                        return new int[]{i, j};
                    }
                    matrixTable[i][j] = '\u0000';
                }
            }
        }

        // Prevenir que gane el jugador
        for(int i = 0; i < 3; i++){
            for(int j = 0; j < 3; j++){
                if(matrixTable[i][j] == '\u0000'){
                    matrixTable[i][j] = simboloJugador;
                    if(isWinnerMatrix(matrixTable, simboloJugador)){
                        matrixTable[i][j] = '\u0000';
                        return new int[]{i, j};
                    }
                    matrixTable[i][j] = '\u0000';
                }
            }
        }

        int cantidadFichasMatrix = this.getCantidadFichasMatrix();


        // Basado en una estrategia que yo usaba cuando era niño :)
        // Si la cantidad es par, entonces la máquina inició la partida

        if(cantidadFichasMatrix % 2 == 0){

            if(cantidadFichasMatrix == 0) return new int[]{0, 0};

            if(cantidadFichasMatrix == 2){

                if(matrixTable[1][1] != '\u0000'){
                    return new int[]{2, 2};
                }

                if(matrixTable[0][1] == '\u0000' && matrixTable[0][2] == '\u0000'){

                    return new int[]{0, 2};

                }

                return new int[]{2, 0};

            }

            if(cantidadFichasMatrix == 4 && matrixTable[1][1] == '\u0000'){

                if(matrixTable[0][2] == simboloMaquina && matrixTable[1][0] == '\u0000' && matrixTable[2][0] == '\u0000'){

                    return new int[]{2, 0};

                }

                return new int[]{2, 2};

            }

            return obtenerPrimeraPosicionVacia();

        }


        // Si la cantidad es impar, entonces el jugador inició la partida                     +++++++
        else {

            if (cantidadFichasMatrix == 1 && matrixTable[1][1] == '\u0000') {

                return new int[]{1, 1};

            }

            if (cantidadFichasMatrix == 3 && matrixTable[1][1] == simboloJugador && matrixTable[2][2] == simboloJugador) {

                return new int[]{2, 0};

            }

            if (cantidadFichasMatrix == 3 && matrixTable[1][1] == simboloMaquina){

                // Si las casillas en esquinas opuestas están llenas con los símbolos del jugador:

                if(matrixTable[0][0] == simboloJugador && matrixTable[2][2] == simboloJugador ||
                        matrixTable[0][2] == simboloJugador && matrixTable[2][0] == simboloJugador){
                    return new int[]{0, 1};
                }

                // Si no se da lo de arriba, calcular intersección de columnas de las fichas del jugador

                return obtenerInterseccionColumnas(simboloJugador);

            }

            return obtenerPrimeraPosicionVacia();

        }
    }
}
