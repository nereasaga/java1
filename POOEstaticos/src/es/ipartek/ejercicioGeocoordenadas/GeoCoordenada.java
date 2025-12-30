package es.ipartek.ejercicioGeocoordenadas;

public class GeoCoordenada {

    double latitud;
    double longitud;

    public GeoCoordenada(double latitud, double longitud) {
        this.latitud = latitud;
        this.longitud = longitud;
    }

    public double getLatitud() {
        return latitud;
    }

    public double getLongitud() {
        return longitud;
    }

    /**
     * Método estático para convertir grados sexagesimales en grados decimales
     * @param grados grados
     * @param minutos minutos
     * @param segundos segundos
     * @return grados decimales
     * @throws MinutoInvalidoException lanza la excepción si minutos está fuera de rango 0-59
     * @throws SegundoInvalidoException lanza la excepción si segundos está fuera de rango 0-59
     */
    public static double fromGms(int grados, int minutos, int segundos) throws MinutoInvalidoException, SegundoInvalidoException {
        if (minutos < 0 || minutos >= 60) {
            throw new MinutoInvalidoException();
        }
        if (segundos < 0 || segundos >= 60) {
            throw new SegundoInvalidoException();
        }
        double signo = grados < 0 ? -1 : 1;
        return signo * (Math.abs(grados) + minutos / 60.0 + segundos / 3600.0);
    }

    public static GeoCoordenada fromMadrid() {
        return new GeoCoordenada(40.4168, -3.7038);
    }

    public static GeoCoordenada fromBarcelona() {
        return new GeoCoordenada(41.3874, 2.1686);
    }

    public static GeoCoordenada fromBilbao() {
        return new GeoCoordenada(43.2630, -2.9350);
    }

    public static GeoCoordenada fromSevilla() {
        return new GeoCoordenada(37.3891, -5.9845);
    }

    public static double calcularDistancia(GeoCoordenada punto1, GeoCoordenada punto2) {
        final int RADIO_TIERRA = 6371;

        // Convertir latitudes y longitudes de grados a radianes
        double lat1 = Math.toRadians(punto1.getLatitud());
        double lon1 = Math.toRadians(punto1.getLongitud());
        double lat2 = Math.toRadians(punto2.getLatitud());
        double lon2 = Math.toRadians(punto2.getLongitud());

        // Diferencias
        double deltaLat = lat2 - lat1;
        double deltaLon = lon2 - lon1;

        // Fórmula de Haversine
        double a = Math.sin(deltaLat / 2) * Math.sin(deltaLat / 2) +
                Math.cos(lat1) * Math.cos(lat2) *
                        Math.sin(deltaLon / 2) * Math.sin(deltaLon / 2);

        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));

        // Distancia en kilómetros
        double distancia = RADIO_TIERRA * c;

        return distancia;
    }

    @Override
    public String toString() {
        return "GeoCoordenada: " +
                "latitud=" + latitud +
                ", longitud=" + longitud;
    }
}
