package com.myapp.brakesearch;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

public class EditItemActivity extends Activity {

    EditText edtName, edtCode, edtPrice, edtBrand, edtCarton, edtCategory;
    Button btnSave, btnCancel, btnDelete, btnCopy;

    DatabaseHelper dbHelper;
    int productId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_item);

        dbHelper = new DatabaseHelper(this);

        edtName = findViewById(R.id.edtName);
        edtCode = findViewById(R.id.edtCode);
        edtPrice = findViewById(R.id.edtPrice);
        edtBrand = findViewById(R.id.edtBrand);
        edtCarton = findViewById(R.id.edtCarton);
        edtCategory = findViewById(R.id.edtCategory);

        btnSave = findViewById(R.id.btnSave);
        btnCancel = findViewById(R.id.btnCancel);
        btnDelete = findViewById(R.id.btnDelete);
        btnCopy = findViewById(R.id.btnCopy);

        productId = getIntent().getIntExtra("id", -1);

        if (productId == -1) {
            showMessage("خطا: محصول پیدا نشد");
            finish();
            return;
        }

        loadProduct();

        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveProduct();
            }
        });

        btnDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                confirmDelete();
            }
        });

        btnCopy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                copyProduct();
            }
        });

        btnCancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }

    private void loadProduct() {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT * FROM products WHERE id=?", new String[]{String.valueOf(productId)});

        if (c != null && c.moveToFirst()) {
            edtName.setText(c.getString(c.getColumnIndex("name")));
            edtCode.setText(c.getString(c.getColumnIndex("code")));
            edtPrice.setText(String.valueOf(c.getInt(c.getColumnIndex("price"))));
            edtBrand.setText(c.getString(c.getColumnIndex("brand")));
            edtCarton.setText(String.valueOf(c.getInt(c.getColumnIndex("carton"))));
            edtCategory.setText(c.getString(c.getColumnIndex("category")));
        }

        if (c != null) c.close();
    }

    private void saveProduct() {
        String name = edtName.getText().toString().trim();
        String code = edtCode.getText().toString().trim();
        String price = edtPrice.getText().toString().trim();
        String brand = edtBrand.getText().toString().trim();
        String carton = edtCarton.getText().toString().trim();
        String category = edtCategory.getText().toString().trim();

        if (name.equals("") || code.equals("") || price.equals("")) {
            showMessage("نام، کد و قیمت نباید خالی باشند");
            return;
        }

        SQLiteDatabase db = dbHelper.getWritableDatabase();
        db.execSQL(
            "UPDATE products SET name=?, code=?, price=?, brand=?, carton=?, category=? WHERE id=?",
            new Object[]{name, code, price, brand, carton, category, productId}
        );

        showMessage("با موفقیت ذخیره شد");
        finish();
    }

    private void confirmDelete() {
        AlertDialog.Builder b = new AlertDialog.Builder(this);
        b.setTitle("حذف محصول");
        b.setMessage("آیا مطمئنی این محصول حذف شود؟");
        b.setPositiveButton("بله", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                deleteProduct();
            }
        });
        b.setNegativeButton("خیر", null);
        b.show();
    }

    private void deleteProduct() {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        db.execSQL("DELETE FROM products WHERE id=?", new Object[]{productId});
        showMessage("محصول حذف شد");
        finish();
    }

    private void copyProduct() {
        String name = edtName.getText().toString().trim();
        String code = edtCode.getText().toString().trim() + "_copy";
        String price = edtPrice.getText().toString().trim();
        String brand = edtBrand.getText().toString().trim();
        String carton = edtCarton.getText().toString().trim();
        String category = edtCategory.getText().toString().trim();

        SQLiteDatabase db = dbHelper.getWritableDatabase();
        db.execSQL(
            "INSERT INTO products (name, code, price, brand, carton, category) VALUES (?, ?, ?, ?, ?, ?)",
            new Object[]{name, code, price, brand, carton, category}
        );

        showMessage("کپی محصول ساخته شد");
    }

    private void showMessage(String msg) {
        AlertDialog.Builder b = new AlertDialog.Builder(this);
        b.setMessage(msg);
        b.setPositiveButton("باشه", null);
        b.show();
    }
}
