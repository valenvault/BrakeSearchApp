package com.myapp.brakesearch;

import android.app.Activity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.view.View;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.FileOutputStream;

public class AddItemActivity extends Activity {

    EditText edtName, edtCode, edtPrice, edtBrand, edtCarton;
    Button btnSave;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.add_item);

        edtName = (EditText) findViewById(R.id.edtName);
        edtCode = (EditText) findViewById(R.id.edtCode);
        edtPrice = (EditText) findViewById(R.id.edtPrice);
        edtBrand = (EditText) findViewById(R.id.edtBrand);
        edtCarton = (EditText) findViewById(R.id.edtCarton);
        btnSave = (Button) findViewById(R.id.btnSave);

        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveItem();
            }
        });
    }

    private void saveItem() {
        try {
            String name = edtName.getText().toString().trim();
            String code = edtCode.getText().toString().trim();
            String priceStr = edtPrice.getText().toString().trim();
            String brand = edtBrand.getText().toString().trim();
            String cartonStr = edtCarton.getText().toString().trim();

            if (name.length() < 1 || code.length() < 1 || priceStr.length() < 1) return;

            int price = Integer.parseInt(priceStr);
            int carton = cartonStr.length() > 0 ? Integer.parseInt(cartonStr) : 0;

            JSONArray arr = MainActivity.dataArray;
            if (arr == null) arr = new JSONArray();

            JSONObject o = new JSONObject();
            o.put("name", name);
            o.put("code", code);
            o.put("price", price);
            o.put("brand", brand);
            o.put("carton", carton);

            arr.put(o);

            FileOutputStream fos = openFileOutput("data.json", MODE_PRIVATE);
            fos.write(arr.toString().getBytes());
            fos.close();

            finish();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
