package com.myapp.brakesearch;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

public class DeleteProductActivity extends Activity {

    TextView infoText;
    Button deleteBtn;

    DatabaseHelper dbHelper;
    int productId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_delete_product);

        dbHelper = new DatabaseHelper(this);

        productId = getIntent().getIntExtra("id", -1);

        infoText = findViewById(R.id.infoText);
        deleteBtn = findViewById(R.id.deleteBtn);

        infoText.setText("آیا از حذف این محصول مطمئن هستی؟");

        deleteBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                dbHelper.deleteProduct(productId);

                Toast.makeText(DeleteProductActivity.this, "حذف شد", Toast.LENGTH_SHORT).show();
                finish();
            }
        });
    }
}
