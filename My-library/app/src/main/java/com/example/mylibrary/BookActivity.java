package com.example.mylibrary;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.bumptech.glide.Glide;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.ArrayList;

public class BookActivity extends AppCompatActivity {
    private FirebaseAuth mAuth;
    private DatabaseReference mDatabase;

    public static final String BOOK_ID_KEY = "bookId";

    private ImageView bookImage;
    private Button btnCurrentlyReading, btnWantToRead, btnAlreadyRead, btnAddFavourites;

    private TextView bookName, authorName, numPages, description;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_book);

        // Enable back button in action bar
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setHomeButtonEnabled(true);  // Make sure home button works

        initViews();
        btnAddFavourites=findViewById(R.id.btnAddFavourites);


        String longDescription = "After the misery of life with his ghastly aunt and uncle, Harry Potter is delighted to have the chance to embark on an exciting new life at the Hogwart's School of Wizardry and Witchcraft.";

        // Get the book data passed to this activity
        Intent intent = getIntent();
        if (intent != null) {
            int bookId = intent.getIntExtra(BOOK_ID_KEY, -1);
            if (bookId != -1) {
                Book incomingBook = Utils.getInstance(this).getBookById(bookId);
                if (incomingBook != null) {
                    setData(incomingBook);
                    handleAlreadyRead(incomingBook);
                    handleWantToReadBooks(incomingBook);
                    handleCurrentlyReadingBooks(incomingBook);
                    handleFavouriteBooks(incomingBook);
                }
            }
        }
        mAuth = FirebaseAuth.getInstance();
        mDatabase = FirebaseDatabase.getInstance().getReference("Books");
        /*
        btnAddFavourites.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveBookToDatabase("hello");

            }
        });

         */

    }

    // Set data of the book
    private void setData(Book book) {
        bookName.setText(book.getName());
        authorName.setText(book.getAuthor());
        numPages.setText(String.valueOf(book.getPages()));
        description.setText(book.getLongDesc());
        Glide.with(this).asBitmap().load(book.getImageUrl()).into(bookImage);
    }

    private void handleAlreadyRead(Book book) {
        ArrayList<Book> alreadyReadBooks = Utils.getInstance(this).getAlreadyReadBooks();

        boolean existInAlreadyReadBooks = false;
        for (Book b : alreadyReadBooks) {
            if (b.getId() == book.getId()) {
                existInAlreadyReadBooks = true;
            }
        }

        if (existInAlreadyReadBooks) {
            btnAlreadyRead.setEnabled(false);
        } else {
            btnAlreadyRead.setOnClickListener(v -> {
                if (Utils.getInstance(BookActivity.this).addToAlreadyRead(book)) {
                    Toast.makeText(BookActivity.this, "Book Added", Toast.LENGTH_SHORT).show();
                    startActivity(new Intent(BookActivity.this, AlreadyReadBooksActivity.class));
                } else {
                    Toast.makeText(BookActivity.this, "Something went wrong, try again", Toast.LENGTH_SHORT).show();
                }
            });
        }
    }

    private void handleWantToReadBooks(Book book) {
        ArrayList<Book> wantToReadBooks = Utils.getInstance(this).getWantToReadBooks();

        boolean existInWantToReadBooks = false;
        for (Book b : wantToReadBooks) {
            if (b.getId() == book.getId()) {
                existInWantToReadBooks = true;
            }
        }

        if (existInWantToReadBooks) {
            btnWantToRead.setEnabled(false);
        } else {
            btnWantToRead.setOnClickListener(v -> {
                if (Utils.getInstance(BookActivity.this).addToWantToRead(book)) {
                    Toast.makeText(BookActivity.this, "Book Added To WR", Toast.LENGTH_SHORT).show();




                    startActivity(new Intent(BookActivity.this, WantToReadActivity.class));
                } else {
                    Toast.makeText(BookActivity.this, "Something went wrong, try again", Toast.LENGTH_SHORT).show();
                }
            });
        }
    }

    private void handleCurrentlyReadingBooks(Book book) {
        ArrayList<Book> currentlyReadingBooks = Utils.getInstance(this).getCurrentlyReadingBooks();

        boolean existsInCurrentlyReading = false;
        for (Book b : currentlyReadingBooks) {
            if (b.getId() == book.getId()) {
                existsInCurrentlyReading = true;
            }
        }

        if (existsInCurrentlyReading) {
            btnCurrentlyReading.setEnabled(false);
        } else {
            btnCurrentlyReading.setOnClickListener(v -> {
                if (Utils.getInstance(BookActivity.this).addToCurrentlyReading(book)) {
                    Toast.makeText(BookActivity.this, "Book Added CR", Toast.LENGTH_SHORT).show();
                    startActivity(new Intent(BookActivity.this, CurrentlyReadingBooksActivity.class));
                } else {
                    Toast.makeText(BookActivity.this, "Something went wrong, try again", Toast.LENGTH_SHORT).show();
                }
            });
        }
    }

    private void handleFavouriteBooks(Book book) {
        ArrayList<Book> favouriteBooks = Utils.getInstance(this).getFavouriteBooks();

        boolean existsInFavourite = false;
        for (Book b : favouriteBooks) {
            if (b.getId() == book.getId()) {
                existsInFavourite = true;
            }
        }


        if (existsInFavourite) {
            btnAddFavourites.setEnabled(false);
        } else {
            btnAddFavourites.setOnClickListener(v -> {


                if (Utils.getInstance(BookActivity.this).addToFavourite(book)) {
                    Toast.makeText(BookActivity.this, "Book Added to Favourites", Toast.LENGTH_SHORT).show();
                    startActivity(new Intent(BookActivity.this, FavouriteBooksActivity.class));
                } else {
                    Toast.makeText(BookActivity.this, "Something went wrong, try again", Toast.LENGTH_SHORT).show();
                }
            });
        }





    }

    // Initialize all views
    private void initViews() {
        bookImage = findViewById(R.id.bookImage);
        btnCurrentlyReading = findViewById(R.id.btnReadingCurrently);
        btnWantToRead = findViewById(R.id.btnWantToRead);
        btnAlreadyRead = findViewById(R.id.btnAlreadyRead);
        btnAddFavourites = findViewById(R.id.btnAddFavourites);
        bookName = findViewById(R.id.txtNameOfBook);
        authorName = findViewById(R.id.txtAuthorOfBook);
        numPages = findViewById(R.id.txtNumPages);
        description = findViewById(R.id.txtDescription);
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            onBackPressed();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void saveBookToDatabase(String bookName) {
        String userId = mAuth.getCurrentUser() != null ? mAuth.getCurrentUser().getUid() : null;

        if (userId != null) {
            DatabaseReference userBooksRef = mDatabase.child("Books").child(userId).push();
            userBooksRef.setValue(bookName).addOnCompleteListener(task -> {
                if (task.isSuccessful()) {
                    Toast.makeText(BookActivity.this, "Book added successfully!", Toast.LENGTH_SHORT).show();
                } else {
                    Log.e("FirebaseError", "Error: " + task.getException().getMessage());
                    Toast.makeText(BookActivity.this, "Failed to add book. Try again.", Toast.LENGTH_SHORT).show();
                }
            });
        } else {
            Log.e("FirebaseError", "User not authenticated");
            Toast.makeText(this, "User not authenticated", Toast.LENGTH_SHORT).show();
        }
    }

}
