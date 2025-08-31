package com.example.mylibrary;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class ApiDataActivity extends AppCompatActivity {

    private RecyclerView apiBooksRecyclerView;
    private ApiBooksAdapter apiBooksAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_api_data);

        apiBooksRecyclerView = findViewById(R.id.apiBooksRecyclerView);
        apiBooksAdapter = new ApiBooksAdapter(this);
        apiBooksRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        apiBooksRecyclerView.setAdapter(apiBooksAdapter);

        fetchBooksData();
    }

    private void fetchBooksData() {
        ApiClient.getBooksFromApi(new ApiClient.ApiCallback() {
            @Override
            public void onSuccess(List<Book> books) {
                apiBooksAdapter.setBooks(books);
            }

            @Override
            public void onFailure(String errorMessage) {
                Toast.makeText(ApiDataActivity.this, errorMessage, Toast.LENGTH_SHORT).show();
            }
        });
    }
}
