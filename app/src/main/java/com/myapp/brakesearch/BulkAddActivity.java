package com.myapp.brakesearch;

import android.app.Activity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.view.View;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.FileOutputStream;

public class BulkAddActivity extends Activity {

    EditText edtBulk;
    Button btnImport;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.bulk_add);

        edtBulk = (EditText) findViewById(R.id.edtBulk);
        btnImport = (Button) findViewById(R.id.btnImport);

        btnImport.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                importData();
            }
        });
    }

    private void importData() {
        try {
            String text = edtBulk.getText().toString().trim();
            String[] lines = text.split("\n");

            JSONArray arr = MainActivity.dataArray;
            if (arr == null) arr = new JSONArray();

            for (int i = 0; i < lines.length; i++) {
                String line = lines[i].trim();
                if (line.length() < 3) continue;

                String[] parts = line.split("\\|");
                if (parts.length < 5) continue;

                JSONObject o = new JSONObject();
                o.put("name", parts[0].trim());
                o.put("code", parts[1].trim());
                o.put("price", Integer.parseInt(parts[2].trim()));
                o.put("brand", parts[3].trim());
                o.put("carton", Integer.parseInt(parts[4].trim()));

                arr.put(o);
            }

            FileOutputStream fos = openFileOutput("data.json", MODE_PRIVATE);
            fos.write(arr.toString().getBytes());
            fos.close();

            finish();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
