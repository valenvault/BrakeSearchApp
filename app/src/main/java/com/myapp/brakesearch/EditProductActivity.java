package com.myapp.brakesearch;

import android.app.Activity;
import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

public class EditProductActivity extends Activity {

    EditText nameInput, codeInput, priceInput, cartonInput, brandInput;
    Spinner categorySpinner;
    Button updateBtn;

    DatabaseHelper dbHelper;
    int productId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_product);

        dbHelper = new DatabaseHelper(this);

        productId = getIntent().getIntExtra("id", -1);

        nameInput = findViewById(R.id.nameInput);
        codeInput = findViewById(R.id.codeInput);
        priceInput = findViewById(R.id.priceInput);
        cartonInput = findViewById(R.id.cartonInput);
        brandInput = findViewById(R.id.brandInput);
        categorySpinner = findViewById(R.id.categorySpinner);
        updateBtn = findViewById(R.id.updateBtn);

        loadProduct();

        updateBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String name = nameInput.getText().toString().trim();
                String code = codeInput.getText().toString().trim();
                String price = priceInput.getText().toString().trim();
                String carton = cartonInput.getText().toString().trim();
                String brand = brandInput.getText().toString().trim();
                String category = categorySpinner.getSelectedItem().toString();

                dbHelper.updateProduct(
                        productId,
                        name,
                        code,
                        Integer.parseInt(price),
                        brand,
                        carton,
                        category
                );

                Toast.makeText(EditProductActivity.this, "ویرایش شد", Toast.LENGTH_SHORT).show();
                finish();
            }
        });
    }

    private void loadProduct() {
        Cursor c = dbHelper.getById(productId);
        if (c.moveToFirst()) {
            nameInput.setText(c.getString(c.getColumnIndex("name")));
            codeInput.setText(c.getString(c.getColumnIndex("code")));
            priceInput.setText(String.valueOf(c.getInt(c.getColumnIndex("price"))));
            cartonInput.setText(c.getString(c.getColumnIndex("carton")));
            brandInput.setText(c.getString(c.getColumnIndex("brand")));
        }
    }
}
