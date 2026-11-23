
package app;

import library.Book;
import library.LibraryDesk;

public class Main {

    public static void main(String[] args) {

        // Создаём четыре книги
        Book hobbit1 = new Book("Хоббит", "Толкин");
        Book hobbit2 = new Book("Хоббит", "Толкин");

        Book treasureIsland = LibraryDesk.prepareBook(
                "Остров сокровищ",
                "Стивенсон",
                "B-003",
                "A2"
        );

        Book demo = Book.createDemo();

        System.out.println("\nВСЕ КНИГИ");

        hobbit1.printInfo();
        hobbit2.printInfo();
        treasureIsland.printInfo();
        demo.printInfo();

        System.out.println("Создано книг: " +
                Book.getCreatedCount());

        System.out.println("\nВЫДАЧА");

        System.out.println("Первая выдача: " +
                hobbit1.borrow());

        System.out.println("Повторная выдача: " +
                hobbit1.borrow());

        hobbit1.printInfo();
        hobbit2.printInfo();

        System.out.println("Выдача второй книги: " +
                hobbit2.borrow());

        System.out.println("\nВОЗВРАТ");

        System.out.println("Первый возврат: " +
                hobbit1.giveBack());

        System.out.println("Повторный возврат: " +
                hobbit1.giveBack());

        hobbit1.printInfo();
        hobbit2.printInfo();

        System.out.println("\nССЫЛКИ");

        Book sameBook = hobbit1;

        System.out.println("Выдача через sameBook: " +
                sameBook.borrow());

        System.out.println("Выдача через hobbit1: " +
                hobbit1.borrow());

        System.out.println("Создано книг: " +
                Book.getCreatedCount());
    }
}
