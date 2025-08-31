package com.example.mylibrary;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.Volley;
import com.example.mylibrary.Adapter.BookAdapter;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class SeeAllBooksActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private BookAdapter bookAdapter;
    private List<Book> bookList = new ArrayList<>();
    private RequestQueue requestQueue;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_see_all_books);

        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        bookAdapter = new BookAdapter(bookList);
        recyclerView.setAdapter(bookAdapter);

        requestQueue = Volley.newRequestQueue(this);
        fetchBooks();
    }

    private void fetchBooks() {
        String url = "https://api.myjson.online/v1/records/0a9ee600-763f-4b0f-b23b-3a787149d973";  // Replace with your actual URL

        JsonArrayRequest jsonArrayRequest = new JsonArrayRequest(Request.Method.GET, url, null,
                new Response.Listener<JSONArray>() {
                    @Override
                    public void onResponse(JSONArray response) {
                        try {
                            for (int i = 0; i < response.length(); i++) {
                                JSONObject bookObject = response.getJSONObject(i);
                                int id = bookObject.getInt("id");
                                String name = bookObject.getString("name");
                                int pages = bookObject.getInt("pages");
                                String author = bookObject.getString("author");
                                String imageUrl = bookObject.getString("imageUrl");
                                String longDesc = bookObject.getString("longDesc");
                                String shortDesc = bookObject.getString("shortDesc");

                                // Create a Book object
                                Book book = new Book(id, name,  author,pages, imageUrl, longDesc, shortDesc);
                                bookList.add(book);
                            }
                            // Notify the adapter that the data has changed
                            bookAdapter.notifyDataSetChanged();
                        } catch (JSONException e) {
                            e.printStackTrace();
                            Toast.makeText(SeeAllBooksActivity.this, "Error parsing JSON: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Toast.makeText(SeeAllBooksActivity.this, "Error: " + error.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                });

        // Add the request to the request queue
        requestQueue.add(jsonArrayRequest);
    }
}
