package Game;

import java.util.ArrayList;
import java.util.Random;

public class TableRandom extends Table implements JugadaMaquina{

    public TableRandom() {
        super();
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


        ArrayList<int[]> posicionesDisponibles = new ArrayList<>();

        for(int i = 0; i < 3; i++){
            for(int j = 0; j < 3; j++){
                if(matrixTable[i][j] == '\u0000'){
                    posicionesDisponibles.add(new int[]{i, j});
                }
            }
        }

        Random random = new Random();

        int posicionElegida = random.nextInt(posicionesDisponibles.size());

        return posicionesDisponibles.get(posicionElegida);

    }

}
