package com.capgemini.training.programmingelement;

/**
 * Computes the volume of Earth in cubic kilometers and cubic miles.
 *
 * @author Siddharth Biswas
 * @since 23-12-2026
 */
public class EarthVolumeCalculator {
    public static void main(String[] args) {
        double radiusKm = 6378.0;
        double kmToMilesFactor = 0.621371;
        double volumeKm3 = (4.0 / 3.0) * Math.PI * Math.pow(radiusKm, 3);
        double radiusMiles = radiusKm * kmToMilesFactor;
        double volumeMiles3 = (4.0 / 3.0) * Math.PI * Math.pow(radiusMiles, 3);

        System.out.println(
            "The volume of earth in cubic kilometers is " + volumeKm3 +
            " and cubic miles is " + volumeMiles3
        );
    }
}
