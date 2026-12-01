package com.example.estructurasgrupo_01;

import android.os.Bundle;

import Game.Table;

final class EstadoTablero {
    static final String CASILLAS = "casillas";

    private EstadoTablero() {
    }

    static void guardar(Bundle estado, Table table) {
        char[] casillas = new char[9];
        char[][] fichas = table.getElements();
        for (int fila = 0; fila < 3; fila++) {
            System.arraycopy(fichas[fila], 0, casillas, fila * 3, 3);
        }
        estado.putCharArray(CASILLAS, casillas);
    }

    static void restaurar(Bundle estado, Table table, VistaCasilla vista) {
        char[] casillas = estado.getCharArray(CASILLAS);
        for (int posicion = 0; posicion < casillas.length; posicion++) {
            char simbolo = casillas[posicion];
            if (simbolo != '\u0000') {
                int fila = posicion / 3;
                int columna = posicion % 3;
                table.insert(fila, columna, simbolo);
                vista.mostrar(fila, columna, simbolo);
            }
        }
    }

    interface VistaCasilla {
        void mostrar(int fila, int columna, char simbolo);
    }
}
