package src.files.test;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static src.files.CosineSimilarity.calculateSimilarity;
import static org.junit.jupiter.api.Assertions.assertEquals;


import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;


public class CosineSimilarityTest {


    @Test
    void testIdenticalVectors() {

        System.out.println("testIdenticalVectors()");

        ArrayList<Double>Weights = new ArrayList<>(List.of(1.1,1.1,1.1,1.1));
        ArrayList<Double>vector1 = new ArrayList<>(List.of(3.0,0.2,0.1,0.0));
        ArrayList<Double>vector2 = new ArrayList<>(List.of(3.0,0.2,0.1,0.0));

        double result =  calculateSimilarity(vector1,vector2,Weights);

        assertEquals(1.0, result, 1e-6, "should return 1.0");
    }

    @Test
    void testOrthogonalVectors(){
        System.out.println("testOrthogonalVectors()");

        ArrayList<Double>Weights = new ArrayList<>(List.of(1.1, 1.1));
        ArrayList<Double>vector1 = new ArrayList<>(List.of(1.0, 0.0));
        ArrayList<Double>vector2 = new ArrayList<>(List.of(0.0, 1.0));

        double result =  calculateSimilarity(vector1,vector2,Weights);

        assertEquals(0.0, result, 1e-6, "should return 0.0");

    }

    @Test
    void testWeightedSimilarity(){
        System.out.println("testWeightedSimilarity()");

        ArrayList<Double>Weights = new ArrayList<>(List.of(1.0, 1.0));
        ArrayList<Double>vector1 = new ArrayList<>(List.of(1.0, 0.0));
        ArrayList<Double>vector2 = new ArrayList<>(List.of(0.5, 0.5));


        double result =  calculateSimilarity(vector1,vector2,Weights);

        assertEquals(0.7071, result, 1e-3, "should return 0.7071");
    }

    @Test
    void testLengthMismatch() {
        System.out.println("testLengthMismatch");

        ArrayList<Double> weights = new ArrayList<>(List.of(1.0, 2.0));
        ArrayList<Double> vector1 = new ArrayList<>(List.of(1.0, 2.0, 3.0));
        ArrayList<Double> vector2 = new ArrayList<>(List.of(0.5, 0.5));

        assertThrows(IllegalArgumentException.class, () -> {calculateSimilarity(vector1, vector2, weights);
        });
    }

}
