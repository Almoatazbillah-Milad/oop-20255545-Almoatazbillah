import java.util.Scanner;

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of movies: a    ");
        int n = input.nextInt();
        input.nextLine();

        Movie[] movies = new Movie[n];

        for (int i = 0; i < n; i++) {
            System.out.println("Movie " + (i + 1) + "  ");
            System.out.print("Enter title ");
            String title = input.nextLine();

            System.out.print("Enter director: ");
            String director = input.nextLine();

            System.out.print("Enter rating (0 - 10): ");
            double rating = input.nextDouble();
            input.nextLine();

            movies[i] = new Movie(title, director, rating);
        }

        if (n > 0) {
            System.out.print("\nEnter movie number (1 to " + n + ") to update rating: ");
            int id = input.nextInt() - 1;
            System.out.print("Enter new rating (0 - 10): ");
            double newRating = input.nextDouble();

            if (id >= 0 && id1 < n) {
                movies[id].updateRating(newRating);
            }
        }

        System.out.println(" All Movies ");
        for (Movie m : movies) {
            System.out.println(
                "Title  " + m.getMovieTitle() +
                " Director: " + m.getDirector() +
                "  Rating: " + m.getRating() +
                "  Recommended: " + m.isRecommended()
            );
        }
    }
