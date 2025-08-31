package com.example.mylibrary;

import android.content.Context;
import android.content.SharedPreferences;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.ArrayList;

public class Utils {

    private static final String ALL_BOOKS_KEY = "all_books";
    private static final String ALREADY_READ_BOOKS = "already_read_books";
    private static final String WANT_TO_READ_BOOKS = "want_to_read_books";
    private static final String CURRENTLY_READING_BOOKS = "currently_reading_books";
    private static final String FAVOURITE_BOOKS = "favourite_books";


    private static Utils instance;
    private SharedPreferences sharedPreferences;

    private static ArrayList<Book> allBooks;
    private static ArrayList<Book> alreadyReadBooks;
    private static ArrayList<Book> wantToReadBooks;
    private static ArrayList<Book> currentlyReadingBooks;
    private static ArrayList<Book> favouriteBooks;

    public Utils(Context context) {

        sharedPreferences = context.getSharedPreferences("alternate_db", Context.MODE_PRIVATE);

        if(null == getAllBooks()){
            initData();
        }

        SharedPreferences.Editor editor = sharedPreferences.edit();
        Gson gson = new Gson();

        if(null == getAlreadyReadBooks()){
            editor.putString(ALREADY_READ_BOOKS, gson.toJson(new ArrayList<Book>()));
            editor.commit();
        }

        if(null == getWantToReadBooks()){
            editor.putString(WANT_TO_READ_BOOKS, gson.toJson(new ArrayList<Book>()));
            editor.commit();
        }

        if(null == getCurrentlyReadingBooks()){
            editor.putString(CURRENTLY_READING_BOOKS, gson.toJson(new ArrayList<Book>()));
            editor.commit();
        }

        if(null == getFavouriteBooks()){
            editor.putString(FAVOURITE_BOOKS, gson.toJson((new ArrayList<Book>())));
            editor.commit();
        }
    }

    private void initData() {
        //TODO: add initial data

        ArrayList<Book> books = new ArrayList<>();
        books.add(new Book(1, "Harry Potter and the Philosopher's Stone", "J.k.Rowling", 223,
                "https://upload.wikimedia.org/wikipedia/en/thumb/6/6b/Harry_Potter_and_the_Philosopher%27s_Stone_Book_Cover.jpg/220px-Harry_Potter_and_the_Philosopher%27s_Stone_Book_Cover.jpg",
                "Harry potter Enters Hogwarts school of magic", "After the misery of life with his ghastly aunt and uncle, Harry Potter is delighted to have the chance to embark on an exciting new life at the Hogwart's School of Wizardry and Witchcraft."));
        books.add(new Book(2, "Harry Potter and the Chamber of Secrets", "J.K.Rowling",  256,
                "https://m.media-amazon.com/images/I/818umIdoruL._SY342_.jpg", "Harry Potter’s summer has included the worst birthday ever, doomy warnings from a house-elf called Dobby and rescue from the Dursleys by his friend Ron Weasley in a magical flying car! Back at Hogwarts School of Witchcraft and Wizardry for his second year, Harry hears strange whispers echo through empty corridors – and then the attacks start. Students are found as though turned to stone … Dobby’s sinister predictions seem to be coming true.",
                "Harry Potter’s summer has included the worst birthday ever, doomy warnings from a house-elf called Dobby and rescue from the Dursleys by his friend Ron Weasley in a magical flying car! Back at Hogwarts School of Witchcraft and Wizardry for his second year, Harry hears strange whispers echo through empty corridors – and then the attacks start. Students are found as though turned to stone … Dobby’s sinister predictions seem to be coming true."));
        books.add(new Book(3, "Harry Potter and the Prisoner of Azkaban", "J.K.Rowling", 244,
                "https://m.media-amazon.com/images/I/81NQA1BDlnL._SY342_.jpg", "When the Knight Bus crashes through the darkness and screeches to a halt in front of him, it's the start of another far from ordinary year at Hogwarts for Harry Potter. Sirius Black, escaped mass-murderer and follower of Lord Voldemort, is on the run - and they say he is coming after Harry. In his first ever Divination class, Professor Trelawney sees an omen of death in Harry's tea leaves . But perhaps most terrifying of all are the Dementors patrolling the school grounds, with their soul-sucking Kiss ",
                "When the Knight Bus crashes through the darkness and screeches to a halt in front of him, it's the start of another far from ordinary year at Hogwarts for Harry Potter. Sirius Black, escaped mass-murderer and follower of Lord Voldemort, is on the run - and they say he is coming after Harry. In his first ever Divination class, Professor Trelawney sees an omen of death in Harry's tea leaves . But perhaps most terrifying of all are the Dementors patrolling the school grounds, with their soul-sucking Kiss "));

        books.add(new Book(4, "The People of the Mist", "H. Rider Haggard", 378,
                "https://books.google.com.bd/books/publisher/content?id=tgPDDwAAQBAJ&printsec=frontcover&img=1&zoom=1&imgtk=AFLRE72uZYWWfU9Eh1vF4ksWcyAuO7pUFz328S5JiqYyaFn852RiazACAQwHJ5SnCSwv-etF3-kql821KYjuDfdUqrfeay4IF3o29E90GINAan3YdqGunwvXkSPbaHE0pIrGFX2LAKW2",
                "It's about the tale of a British adventurer seeking wealth in the wilds of Africa, finding romance, and discovering a lost race and its monstrous god.",
                "The penniless Leonard Outram attempts to redress the undeserved loss of his family estates by seeking his fortune in Africa. In the course of his adventures, he and his Zulu companion Otter save a young English woman, Juanna Rodd, together with her nursemaid Soa, from slavery. Leonard and Juanna are plainly attracted to each other, but prone to bickering, and their romance is impeded by the watchful and jealous Soa."));

        books.add(new Book(5, "The Canterville Ghost", "Oscar Wilde", 526,
                "https://5.imimg.com/data5/SELLER/Default/2023/3/292394088/IO/MN/GC/184341243/thecanfront-500x500.jpg",
                "The book follows fairy tale conventions introducing Virginia Otis, a fairy-tale type heroine. Otis believes that there is a soul worth saving in the murderous and grisly Sir Simon. However her actions lead to unexpected ending.",
                "This story takes place in Canterville Chase, which is described as an old mansion with secret rooms and passageways, long corridors stained glass windows, and oak paneling. Pictures of long-dead Canterville ancestors, ancient tapestries, and a suit of armor add to the medieval-like setting. Overall, it seems to fit the stereotype of a haunted house."));

        books.add(new Book(6, "Revenge of the Ghost", "Sunil Kapadia", 345,
                "https://mbassets.b-cdn.net/cdni/book-cover/1592205709_085434300.jpg?w=250&q=50",
                "A mystery thriller with a hint of romance and is about a girl, Minami, who was an exact copy of her twin sister, Ambria Khaylle, who went missing for over a year.",
                "This is a story about a nice small city named Vikramnagar. This city is named after the king who had ruled the city centuries ago. The name is Vikramnagar.\n\nThe city is situated at the foothills of the Himalayas. It is an extremely beautiful and picturesque city. The beauty of nature is scattered almost in each and every atom of sand, water and air over here. This city has many temples and has an impressive mythological background. It is a saying in this city that Lord Shiva is the guardian of this city. It was around 11 pm. The..."));




        SharedPreferences.Editor editor = sharedPreferences.edit();
        //.....

        Gson gson = new Gson();
        String text = gson.toJson(books);
        editor.putString(ALL_BOOKS_KEY, gson.toJson(books));
        editor.commit();

    }


    /**
     * Create a singlton pattern so that there is only 1 instance of this class
     * @return
     */
    public static Utils getInstance(Context context) {
        if (null != instance){
            return instance;
        }else{
            instance = new Utils(context);
            return instance;
        }
    }

    public ArrayList<Book> getAllBooks() {
        Gson gson = new Gson();
        Type type = new TypeToken<ArrayList<Book>>(){}.getType();
        ArrayList<Book> books = gson.fromJson(sharedPreferences.getString(ALL_BOOKS_KEY, null), type);
        return books;
    }

    public  ArrayList<Book> getAlreadyReadBooks() {
        Gson gson = new Gson();
        Type type = new TypeToken<ArrayList<Book>>(){}.getType();
        ArrayList<Book> books = gson.fromJson(sharedPreferences.getString(ALREADY_READ_BOOKS, null), type);
        return books;
    }

    public  ArrayList<Book> getWantToReadBooks() {
        Gson gson = new Gson();
        Type type = new TypeToken<ArrayList<Book>>(){}.getType();
        ArrayList<Book> books = gson.fromJson(sharedPreferences.getString(WANT_TO_READ_BOOKS, null), type);
        return books;
    }

    public  ArrayList<Book> getCurrentlyReadingBooks() {
        Gson gson = new Gson();
        Type type = new TypeToken<ArrayList<Book>>(){}.getType();
        ArrayList<Book> books = gson.fromJson(sharedPreferences.getString(CURRENTLY_READING_BOOKS, null), type);
        return books;
    }

    public  ArrayList<Book> getFavouriteBooks() {
        Gson gson = new Gson();
        Type type = new TypeToken<ArrayList<Book>>(){}.getType();
        ArrayList<Book> books = gson.fromJson(sharedPreferences.getString(FAVOURITE_BOOKS, null), type);
        return books;
    }

    public Book getBookById(int id){
        ArrayList<Book> books = getAllBooks();
        if(null != books) {
            for(Book b: books) {
                if (b.getId() == id) {
                    return b;
                }
            }
        }
        return null;
    }

    public boolean addToAlreadyRead(Book book){
        ArrayList<Book> books = getAllBooks();
        if(null != books){
            if(books.add(book)){
                Gson gson = new Gson();
                SharedPreferences.Editor editor = sharedPreferences.edit();
                editor.remove(ALREADY_READ_BOOKS);
                editor.putString(ALREADY_READ_BOOKS, gson.toJson(books));
                editor.commit();
                return true;
            }
        }
        return false;
    }

    public boolean addToWantToRead(Book book){
        ArrayList<Book> books = getWantToReadBooks();
        if(null != books){
            if(books.add(book)){
                Gson gson = new Gson();
                SharedPreferences.Editor editor = sharedPreferences.edit();
                editor.remove(WANT_TO_READ_BOOKS);
                editor.putString(WANT_TO_READ_BOOKS, gson.toJson(books));
                editor.commit();
                return true;
            }
        }
        return false;
    }

    public boolean addToCurrentlyReading(Book book){
        ArrayList<Book> books = getCurrentlyReadingBooks();
        if(null != books){
            if(books.add(book)){
                Gson gson = new Gson();
                SharedPreferences.Editor editor = sharedPreferences.edit();
                editor.remove(CURRENTLY_READING_BOOKS);
                editor.putString(CURRENTLY_READING_BOOKS, gson.toJson(books));
                editor.commit();
                return true;
            }
        }
        return false;
    }

    public boolean addToFavourite(Book book){
        ArrayList<Book> books = getFavouriteBooks();
        if(null != books){
            if(books.add(book)){
                Gson gson = new Gson();
                SharedPreferences.Editor editor = sharedPreferences.edit();
                editor.remove(FAVOURITE_BOOKS);
                editor.putString(FAVOURITE_BOOKS, gson.toJson(books));
                editor.commit();
                return true;
            }
        }
        return false;
    }

    public boolean removeFromAlreadyRead(Book book){
        ArrayList<Book> books = getAlreadyReadBooks();
        if(null != books){
            for(Book b : books){
                if(book.getId() == book.getId()){
                    if(books.remove(b)){
                        Gson gson = new Gson();
                        SharedPreferences.Editor editor = sharedPreferences.edit();
                        editor.remove(ALREADY_READ_BOOKS);
                        editor.putString(ALREADY_READ_BOOKS, gson.toJson(books));
                        editor.commit();
                        return true;
                    }
                }
            }
        }

        return false;
    }
    public boolean removeFromWantToRead(Book book){
        ArrayList<Book> books = getWantToReadBooks();
        if(null != books){
            for(Book b : books){
                if(book.getId() == book.getId()){
                    if(books.remove(b)){
                        Gson gson = new Gson();
                        SharedPreferences.Editor editor = sharedPreferences.edit();
                        editor.remove(WANT_TO_READ_BOOKS);
                        editor.putString(WANT_TO_READ_BOOKS, gson.toJson(books));
                        editor.commit();
                        return true;
                    }
                }
            }
        }

        return false;
    }
    public boolean removeFromCurrentlyReading(Book book){
        ArrayList<Book> books = getCurrentlyReadingBooks();
        if(null != books){
            for(Book b : books){
                if(book.getId() == book.getId()){
                    if(books.remove(b)){
                        Gson gson = new Gson();
                        SharedPreferences.Editor editor = sharedPreferences.edit();
                        editor.remove(CURRENTLY_READING_BOOKS);
                        editor.putString(CURRENTLY_READING_BOOKS, gson.toJson(books));
                        editor.commit();
                        return true;
                    }
                }
            }
        }

        return false;
    }
    public boolean removeFromFavouriteRead(Book book){
        ArrayList<Book> books = getFavouriteBooks();
        if(null != books){
            for(Book b : books){
                if(book.getId() == book.getId()){
                    if(books.remove(b)){
                        Gson gson = new Gson();
                        SharedPreferences.Editor editor = sharedPreferences.edit();
                        editor.remove(FAVOURITE_BOOKS);
                        editor.putString(FAVOURITE_BOOKS, gson.toJson(books));
                        editor.commit();
                        return true;
                    }
                }
            }
        }

        return false;
    }
}

