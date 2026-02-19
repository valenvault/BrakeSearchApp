package com.myapp.brakesearch;

import android.app.Activity;
import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import java.util.ArrayList;

public class ProductListActivity extends Activity {

    EditText edtSearch;
    Button btnAddSingle, btnAddBulk, btnAddQuick, btnEditSelected, btnDeleteSingle, btnDeleteAll;
    ListView listView;

    DatabaseHelper dbHelper;

    ArrayList<String> items = new ArrayList<String>();
    ArrayList<Integer> ids = new ArrayList<Integer>();

    int selectedId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_list);

        dbHelper = new DatabaseHelper(this);

        edtSearch = findViewById(R.id.edtSearch);
        btnAddSingle = findViewById(R.id.btnAddSingle);
        btnAddBulk = findViewById(R.id.btnAddBulk);
        btnAddQuick = findViewById(R.id.btnAddQuick);
        btnEditSelected = findViewById(R.id.btnEditSelected);
        btnDeleteSingle = findViewById(R.id.btnDeleteSingle);
        btnDeleteAll = findViewById(R.id.btnDeleteAll);
        listView = findViewById(R.id.listView);

        loadProducts("");

        // جستجو
        edtSearch.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void afterTextChanged(Editable s) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                loadProducts(s.toString());
            }
        });

        // انتخاب آیتم
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                selectedId = ids.get(position);
            }
        });

        // افزودن تکی
        btnAddSingle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(ProductListActivity.this, AddProductActivity.class));
            }
        });

        // افزودن گروهی
        btnAddBulk.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(ProductListActivity.this, BulkAddActivity.class));
            }
        });

        // افزودن سریع
        btnAddQuick.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(ProductListActivity.this, AddQuickActivity.class));
            }
        });

        // ویرایش
        btnEditSelected.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (selectedId == -1) return;

                Intent i = new Intent(ProductListActivity.this, EditProductActivity.class);
                i.putExtra("id", selectedId);
                startActivity(i);
            }
        });

        // حذف تکی
        btnDeleteSingle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (selectedId == -1) return;

                Intent i = new Intent(ProductListActivity.this, DeleteProductActivity.class);
                i.putExtra("id", selectedId);
                startActivity(i);
            }
        });

        // حذف گروهی
        btnDeleteAll.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dbHelper.clearAll();
                loadProducts("");
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadProducts("");
    }

    private void loadProducts(String search) {
        items.clear();
        ids.clear();

        Cursor c;

        if (search.equals("")) {
            c = dbHelper.getAll();
        } else {
            c = dbHelper.search(search);
        }

        while (c.moveToNext()) {
            ids.add(c.getInt(c.getColumnIndex("id")));
            items.add(
                c.getString(c.getColumnIndex("name")) +
                " | " +
                c.getString(c.getColumnIndex("code"))
            );
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<String>(
                this,
                android.R.layout.simple_list_item_1,
                items
        );

        listView.setAdapter(adapter);
    }
}
