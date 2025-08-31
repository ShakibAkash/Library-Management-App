package com.example.mylibrary.Adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.mylibrary.R;
import com.example.mylibrary.ClassStructure.Book;

import java.util.ArrayList;
import java.util.List;

public class BookAdapter extends RecyclerView.Adapter<BookAdapter.BookViewHolder> {

    private List<Book> bookList;



    public BookAdapter(List<com.example.mylibrary.Book> bookList) {
        this.bookList = new ArrayList<>();

    }

    @Override
    public BookViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_book, parent, false);
        return new BookViewHolder(view);
    }

    @Override
    public void onBindViewHolder(BookViewHolder holder, int position) {
        Book book = bookList.get(position);

        holder.bookName.setText(book.getName());
        holder.bookAuthor.setText(book.getAuthor());
        holder.bookPages.setText(String.valueOf(book.getPages()));
        holder.bookShortDesc.setText(book.getShortDesc());

        // Load the book image using Glide
        Glide.with(holder.itemView.getContext())
                .load(book.getImageUrl())
                .into(holder.bookImage);
    }

    @Override
    public int getItemCount() {
        return bookList.size();
    }

    public static class BookViewHolder extends RecyclerView.ViewHolder {

        TextView bookName, bookAuthor, bookPages, bookShortDesc;
        ImageView bookImage;

        public BookViewHolder(View itemView) {
            super(itemView);

            bookName = itemView.findViewById(R.id.bookName);
            bookAuthor = itemView.findViewById(R.id.bookAuthor);
            bookPages = itemView.findViewById(R.id.bookPages);
            bookShortDesc = itemView.findViewById(R.id.bookShortDesc);
            bookImage = itemView.findViewById(R.id.bookImage);
        }
    }
}
