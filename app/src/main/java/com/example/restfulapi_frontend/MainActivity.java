package com.example.restfulapi_frontend;

import android.os.Bundle;
import android.util.Log;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

// Import các lớp Kotlin
import com.example.restfulapi_frontend.Category;
import com.example.restfulapi_frontend.RetrofitClient;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {

    private TextView categoriesTextView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        categoriesTextView = findViewById(R.id.categories_textview);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        fetchCategories();
    }

    private void fetchCategories() {
        // Lấy instance Service đã khởi tạo
        Call<List<Category>> call = RetrofitClient.INSTANCE.getInstance().getCategories();

        // Thực hiện cuộc gọi bất đồng bộ
        call.enqueue(new Callback<List<Category>>() {

            @Override
            public void onResponse(Call<List<Category>> call, Response<List<Category>> response) {
                if (response.isSuccessful()) {
                    List<Category> categories = response.body();
                    if (categories != null) {
                        StringBuilder categoriesText = new StringBuilder();
                        for (Category category : categories) {
                            categoriesText.append("ID: ").append(category.getCategoryId()).append("\n");
                            categoriesText.append("Name: ").append(category.getName()).append("\n\n");
                        }
                        categoriesTextView.setText(categoriesText.toString());
                    }
                } else {
                    Log.e("API_CALL", "Error: " + response.code() + " " + response.message());
                }
            }

            @Override
            public void onFailure(Call<List<Category>> call, Throwable t) {
                Log.e("API_CALL", "Network Error: " + t.getMessage());
            }
        });
    }
}