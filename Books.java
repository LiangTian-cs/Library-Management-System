package bookdb;

import java.util.ArrayList;
import java.util.Arrays;

public class Books {

    static ArrayList<Book> myBooks = new ArrayList<Book>(Arrays.asList(

            new PhysicalBook         ("Crime and Punishment",
                    "Fyodor Dostoevsky",
                    new ArrayList<String>(Arrays.asList("russian","historical", "fiction")),
                    452)

            , new EBook                ("Pride and Prejudice",
                    "Jane Austen",
                    new ArrayList<String>(Arrays.asList("historical","fiction","romance")),
                    "epub")

            , new AudioBook            ("Thus Spoke Zarathustra",
                    "Friedrich Nietzsche",
                    new ArrayList<String>(Arrays.asList("philosophy","german")),
                    "mp3",
                    192)

            , new PhysicalGraphicNovel ("Logicomix",
                    "Christos Papadimitriou",
                    new ArrayList<String>(Arrays.asList("history","philosophy","math")),
                    352,
                    true)

            , new DigitalGraphicNovel  ("Sin City: Vol. 1",
                    "Frank Miller",
                    new ArrayList<String>(Arrays.asList("crime","thriller","fiction")),
                    208,
                    false,
                    "pdf")

            , new DigitalGraphicNovel  ("Sin City: Vol. 2",
                    "Frank Miller",
                    new ArrayList<String>(Arrays.asList("crime","thriller","fiction")),
                    216,
                    false,
                    "pdf")

            , new EBook                ("The Communist Manifesto",
                    "Karl Marx",
                    new ArrayList<String>(Arrays.asList("history","economics","philosophy")),
                    "epub")

            , new PhysicalBook         ("Frankenstein",
                    "Mary Shelley",
                    new ArrayList<String>(Arrays.asList("fantasy","horror","fiction")),
                    452))
    );
}


