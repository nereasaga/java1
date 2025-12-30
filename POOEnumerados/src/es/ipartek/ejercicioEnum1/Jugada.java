package es.ipartek.ejercicioEnum1;

public enum Jugada {
    PIEDRA {
        @Override
        public boolean vence(Jugada jugada) {
            return jugada == Jugada.TIJERA;
        }
    },
    PAPEL {
        @Override
        public boolean vence(Jugada jugada) {
            return jugada == Jugada.PIEDRA;
        }
    },
    TIJERA {
        @Override
        public boolean vence(Jugada jugada) {
            return jugada == Jugada.PAPEL;
        }
    };

    public abstract boolean vence(Jugada jugada);

}
