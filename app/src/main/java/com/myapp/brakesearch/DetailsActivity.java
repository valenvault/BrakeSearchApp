package com.myapp.brakesearch;

import android.app.Activity;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Button;
import android.content.Intent;
import android.view.View;

public class DetailsActivity extends Activity {

    TextView txtName, txtCode, txtPrice, txtBrand, txtCarton;
    Button btnEdit;
    int index;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.details);

        txtName = (TextView) findViewById(R.id.txtName);
        txtCode = (TextView) findViewById(R.id.txtCode);
        txtPrice = (TextView) findViewById(R.id.txtPrice);
        txtBrand = (TextView) findViewById(R.id.txtBrand);
        txtCarton = (TextView) findViewById(R.id.txtCarton);
        btnEdit = (Button) findViewById(R.id.btnEdit);

        index = getIntent().getIntExtra("index", -1);

        String name = getIntent().getStringExtra("name");
        String code = getIntent().getStringExtra("code");
        int price = getIntent().getIntExtra("price", 0);
        String brand = getIntent().getStringExtra("brand");
        int carton = getIntent().getIntExtra("carton", 0);

        txtName.setText("نام: " + name);
        txtCode.setText("کد: " + code);
        txtPrice.setText("قیمت: " + price);
        txtBrand.setText("برند: " + brand);
        txtCarton.setText("تعداد در کارتن: " + carton);

        btnEdit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(DetailsActivity.this, EditItemActivity.class);
                i.putExtra("index", index);
                startActivity(i);
            }
        });
    }
}
