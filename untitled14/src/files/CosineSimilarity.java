package src.files;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class CosineSimilarity {
    private static final String FILE_PATH = "C:\\Users\\Gal Nagal\\Downloads\\movies.csv";
    private static final int n = 3;

    public static void CosineSimilarityStart() throws FileNotFoundException {

        // get movie List
        ArrayList<Movie> movies =  start(FILE_PATH);
        ArrayList<Double> Weights = movies.get(0).getVector();
        movies.remove(0);


        System.out.println("enter case");
        Scanner input = new Scanner(System.in);
        int Case = input.nextInt();

        while (Case != 3){

            if(Case == 1) case1(movies,Weights);

            if (Case == 2) case2(movies,Weights);

            System.out.println("enter case");
            Case = input.nextInt();
        }
        System.out.println("GoodBy");

    }


    public static  ArrayList<Movie> start(String FILE_PATH) throws FileNotFoundException {
        Locale.setDefault(Locale.US);
        ArrayList<Movie> movies = new ArrayList<>();

        Scanner scanner = new Scanner(new File(FILE_PATH));

        if(scanner.hasNextLine()) scanner.nextLine();

        while (scanner.hasNextLine()){
            String line = scanner.nextLine();
            movies.add(Movie.fromCsvLine(line));
        }
        return  movies;
    }

    public static Double calculateSimilarity (ArrayList<Double> movieVector,ArrayList<Double> vector,
                                              ArrayList<Double> weights ) throws  IllegalArgumentException {

        double Bi = 0.0;
        double Ai = 0.0;
        double mul = 0.0;

        if(movieVector.size() != vector.size() || movieVector.isEmpty() || vector.isEmpty() )
            throw  new IllegalArgumentException();

        for (int i = 0; i < movieVector.size(); i++) {

            Bi += Math.pow(movieVector.get(i), 2) * weights.get(i);
            Ai += Math.pow(vector.get(i), 2) *  weights.get(i);
            mul += movieVector.get(i) * vector.get(i) *  weights.get(i);
        }


        return mul / (Math.sqrt(Ai) * Math.sqrt(Bi));
    }

    public static ArrayList<Movie> getRecommendations(ArrayList<Movie> movies, ArrayList<Double> vector,
                                                      ArrayList<Double> weights, int n){
        ArrayList<Movie> recommend = new ArrayList<>();

        for (int i = 0; i < n; i++) {

            double max = 0;
            Movie maxMovie = null;

            for(Movie movie : movies){

                ArrayList<Double> movieVector = movie.getVector();

                if (!recommend.contains(movie)){
                    double currentSimilarity = calculateSimilarity(movieVector,vector, weights);
                    if (max < currentSimilarity){
                        max = currentSimilarity;
                        maxMovie = movie;
                    }
                }
            }
            recommend.add(maxMovie);
        }
        return  recommend;
    }

    public static void case1(ArrayList<Movie> movies, ArrayList<Double> Weights){
        Scanner input = new Scanner(System.in);
        for (int i = 0; i < movies.size(); i++){
            System.out.println( (i+1) + " " +  movies.get(i).getTitle());
        }
        System.out.println("Enter movie number");
        int movieNum = input.nextInt() - 1;
        int N = n + 1;
        ArrayList<Movie> Recommendations =
                getRecommendations(movies,movies.get(movieNum).getVector(),Weights, N);
        Recommendations.remove(movies.get(movieNum));
        for (Movie movie : Recommendations) System.out.println(movie.getTitle());
    }

    public static void case2(ArrayList<Movie> movies, ArrayList<Double> Weights){
        Scanner input = new Scanner(System.in);
        double tempInput;
        ArrayList<Double> vector = new ArrayList<>();

        ArrayList<String> features = new ArrayList<>(List.of("Action", "Comedy","Emotion",
                "Thriller","Horror","CognitiveLoad","MovieLength"));

        for (int i = 0; i < features.size(); i++){
            System.out.println("Enter " + features.get(i) + "in range of 1 - 5");
            tempInput = input.nextInt() / 5.0;
            vector.add(tempInput);
        }

        ArrayList<Movie> Recommendations =
                getRecommendations(movies,vector,Weights, n);

        for (Movie movie : Recommendations) System.out.println(movie.getTitle());
    }
}
