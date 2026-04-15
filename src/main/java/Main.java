public class Main {
    static void main() {
        Movie movie = new Movie("The Shawshank Redemption", 45, "Frank Darabont");
        Book book = new Book("Harry Potter", 20, "J. K. Rowling");
        Book book1 = new Book("A Game of Thrones", 20, "George R. R. Martin");

        MovablePoint movablePoint = new MovablePoint(0, 0, 1, 1);

//      Book Tests:
        System.out.println("Book tests: ");
        System.out.println("Book name is: " + book.getName());
        System.out.println("Book author is: " + book.getAuthor());
        System.out.println("Book price before discount is: " + book.getPrice());
        book.getDiscount();
        System.out.println("Book price after a discount of 15% is: " + book.getPrice());
        System.out.println("------------------------------------------------------------------------");
        System.out.println("Book name is: " + book1.getName());
        System.out.println("Book author is: " + book1.getAuthor());
        System.out.println("Book price before setting another price is: " + book1.getPrice());
        book1.setPrice(30);
        System.out.println("Book price after setting a new price is: " + book1.getPrice());
        book1.getDiscount();
        System.out.println("Book price after a discount of 15% is: " + book1.getPrice());
        System.out.println("------------------------------------------------------------------------");

//      Movie Tests:
        System.out.println("\nMovie tests");
        System.out.println("Movie name is: " + movie.getName());
        System.out.println("Movie author is: " + movie.getDirector());
        System.out.println("Movie price before setting another price is: " + movie.getPrice());
        movie.setPrice(30);
        System.out.println("Movie price after setting a new price is: " + movie.getPrice());
        movie.getDiscount();
        System.out.println("Book price after a discount of 10% is: " + movie.getPrice());
        System.out.println("------------------------------------------------------------------------");
        System.out.println("\nExtra: ");
        System.out.println("Book pricing of 1 book: " + book.pricing(1));
        System.out.println("Book pricing of 3 books: " + book.pricing(3));
        System.out.println("Book pricing of 10 books: " + book.pricing(10));
        System.out.println("Book pricing of 20 books: " + book.pricing(20));
        System.out.println();
        System.out.println("Movie pricing of 1 movie: " + movie.pricing(1));
        System.out.println("Movie pricing of 3 movies: " + movie.pricing(3));
        System.out.println("Movie pricing of 10 Movies: " + movie.pricing(10));
        System.out.println("Movie pricing of 20 Movies: " + movie.pricing(20));
        System.out.println("\n------------------------------------------------------------------------");

//      MovablePoint Tests:
        System.out.println("\nMovablePoint tests");
        System.out.println("Movable point is initial position");
        movablePoint.printPosition();
        System.out.println("Movable point is initial speed");
        movablePoint.printSpeed();
        System.out.println("\nAfter moving left and down with the current speed");
        movablePoint.moveDown();
        movablePoint.moveLeft();
        System.out.println("Movable point is position now: ");
        movablePoint.printPosition();

        System.out.println("Movable point is position after increasing the x and y speed to 4 and move up and right: ");
        movablePoint.setxSpeed(4);
        movablePoint.setySpeed(4);
        movablePoint.moveUp();
        movablePoint.moveRight();
        movablePoint.printSpeed();
        movablePoint.printPosition();
    }
}