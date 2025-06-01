package br.com.NoctisTI.Invecta.utils;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class GeoUtils {

    private static final double EARTH_RADIUS_KM = 6371.0;

    /**
     * Calculates the geodesic distance in kilometers between two points
     * using the Haversine formula.
     *
     * @param lat1 Latitude of the first point
     * @param lon1 Longitude of the first point
     * @param lat2 Latitude of the second point
     * @param lon2 Longitude of the second point
     * @return Distance in kilometers
     */
    public double calculateDistance(double lat1, double lon1, double lat2, double lon2) {
        double dLat = Math.toRadians(lat2 - lat1);
        double dLon = Math.toRadians(lon2 - lon1);

        double originLatRad = Math.toRadians(lat1);
        double destLatRad = Math.toRadians(lat2);

        double a = Math.sin(dLat / 2) * Math.sin(dLat / 2)
                 + Math.sin(dLon / 2) * Math.sin(dLon / 2) * Math.cos(originLatRad) * Math.cos(destLatRad);

        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
        return EARTH_RADIUS_KM * c;
    }

    /**
     * Rounds a decimal value to 4 decimal places.
     *
     * @param value Value to be rounded
     * @return Rounded value
     */
    public double roundTo4Decimals(double value) {
        return new BigDecimal(value).setScale(4, BigDecimal.ROUND_HALF_UP).doubleValue();
    }
}
