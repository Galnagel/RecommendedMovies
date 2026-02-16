package src.files;

import java.util.ArrayList;
import java.util.Locale;

public class Movie {

    private String title;
    private ArrayList<Double> vector;

    public Movie(String title, ArrayList<Double> vector) {
        this.title = title;
        this.vector = vector;
    }

    // CSV line with US-locale decimal point + newline
    public String toCsvLine() {
        try {
            return String.format(Locale.US, "%s, %.3f, %.3f, %.3f, %.3f, %.3f, %.3f, %.3f",
                    this.title, this.vector.get(0), this.vector.get(1),this.vector.get(2),
                    this.vector.get(3),this.vector.get(4),this.vector.get(5),this.vector.get(6));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    // Optional: parse from CSV line
    public static Movie fromCsvLine(String line) {

        String[] p = line.split(",");

        ArrayList<Double> vector = new ArrayList<>();

       if (p.length != 8) throw new IllegalArgumentException("Bad CSV line: " + line);

        String title = p[0].trim();

        for (int i = 1; i < p.length; i++){
            vector.add(Double.parseDouble(p[i]));
        }


        if (vector.size() != 7)
            throw new IllegalArgumentException("Vector must contain 7 values");

        return new Movie(title, vector);
    }

    public String getTitle() {
        return title;
    }

    public ArrayList<Double> getVector() {
        return vector;
    }


    @Override
        public String toString() {
            try {
                return String.format(Locale.US, "%s, %.3f, %.3f, %.3f, %.3f, %.3f, %.3f, %.3f",
                        this.title, this.vector.get(0), this.vector.get(1),this.vector.get(2),
                        this.vector.get(3),this.vector.get(4),this.vector.get(5),this.vector.get(6));
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }

}
