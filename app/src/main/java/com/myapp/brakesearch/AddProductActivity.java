package com.myapp.brakesearch;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

public class AddProductActivity extends Activity {

    EditText nameInput, codeInput, priceInput, cartonInput, brandInput;
    Spinner categorySpinner;
    Button saveBtn;

    DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_product);

        dbHelper = new DatabaseHelper(this);

        nameInput = findViewById(R.id.nameInput);
        codeInput = findViewById(R.id.codeInput);
        priceInput = findViewById(R.id.priceInput);
        cartonInput = findViewById(R.id.cartonInput);
        brandInput = findViewById(R.id.brandInput);
        categorySpinner = findViewById(R.id.categorySpinner);
        saveBtn = findViewById(R.id.saveBtn);

        saveBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String name = nameInput.getText().toString().trim();
                String code = codeInput.getText().toString().trim();
                String price = priceInput.getText().toString().trim();
                String carton = cartonInput.getText().toString().trim();
                String brand = brandInput.getText().toString().trim();
                String category = categorySpinner.getSelectedItem().toString();

                if (name.equals("") || code.equals("") || price.equals("")) {
                    Toast.makeText(AddProductActivity.this, "فیلدهای ضروری را پر کن", Toast.LENGTH_SHORT).show();
                    return;
                }

                dbHelper.insertSingleProduct(
                        name,
                        code,
                        Integer.parseInt(price),
                        brand,
                        carton,
                        category
                );

                Toast.makeText(AddProductActivity.this, "با موفقیت اضافه شد", Toast.LENGTH_SHORT).show();

                nameInput.setText("");
                codeInput.setText("");
                priceInput.setText("");
                cartonInput.setText("");
                brandInput.setText("");
            }
        });
    }
}
