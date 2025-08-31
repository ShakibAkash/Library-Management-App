package com.example.mylibrary;

import android.util.Log;

import androidx.annotation.NonNull;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.List;

import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

public class ApiClient {

    private static final String BASE_URL = "https://api.myjson.online/v1/records/0a9ee600-763f-4b0f-b23b-3a787149d973";

    public interface ApiCallback {
        void onSuccess(List<Book> books);
        void onFailure(String errorMessage);
    }

    // Method to fetch data from the API
    public static void getBooksFromApi(final ApiCallback callback) {
        // Create an OkHttpClient instance for making the network request
        OkHttpClient client = new OkHttpClient();

        // Create a request object with the API URL
        Request request = new Request.Builder()
                .url(BASE_URL)
                .build();

        // Execute the request in a separate thread (to avoid blocking the UI)
        new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    Response response = client.newCall(request).execute();

                    // Check if the request was successful
                    if (response.isSuccessful()) {
                        // Get the response body as a string
                        String responseBody = response.body().string();

                        // Parse the JSON response into a List of Book objects
                        Gson gson = new Gson();
                        Type listType = new TypeToken<List<Book>>(){}.getType();
                        List<Book> books = gson.fromJson(responseBody, listType);

                        // Callback on success with the parsed books data
                        callback.onSuccess(books);
                    } else {
                        // If request failed, call onFailure with the error message
                        callback.onFailure("Request failed: " + response.message());
                    }
                } catch (Exception e) {
                    Log.e("ApiClient", "Error fetching data", e);
                    callback.onFailure("Error fetching data");
                }
            }
        }).start();
    }
}
