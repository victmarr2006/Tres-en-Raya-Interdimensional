package Game;

import TDA.Tree;

public class TableEyestree extends Table implements JugadaMaquina{

    public TableEyestree(){
        super();
    }

    public TableEyestree(Table otra){
        super(otra);
    }

    @Override
    public int[] obtenerPosicion(char simboloMaquina, char simboloJugador){

        Tree<Table> aux = new Tree<>(this);

        Table tableroNuevo = aux.mejorJugada(simboloMaquina, simboloJugador);

        int[] coord = Table.obtenerPosicionReciente(this, tableroNuevo, simboloMaquina);

        return coord;

    }

}
