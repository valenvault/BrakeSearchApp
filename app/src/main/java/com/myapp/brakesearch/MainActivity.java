package com.myapp.brakesearch;

import android.app.Activity;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.ListView;
import android.text.Editable;
import android.text.TextWatcher;
import android.content.Intent;
import android.widget.Button;
import android.view.View;
import android.widget.AdapterView;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.InputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.ArrayList;

public class MainActivity extends Activity {

    public static JSONArray dataArray;

    EditText editSearch;
    ListView listView;
    Button btnAdd, btnBulk, btnDeleteSelected, btnSelectAll;

    ArrayList<String> items = new ArrayList<String>();
    ArrayList<Integer> indexes = new ArrayList<Integer>();

    SimpleAdapter adapter;

    boolean selectionMode = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.main);

        editSearch = (EditText) findViewById(R.id.editSearch);
        listView = (ListView) findViewById(R.id.listView);
        btnAdd = (Button) findViewById(R.id.btnAdd);
        btnBulk = (Button) findViewById(R.id.btnBulk);
        btnDeleteSelected = (Button) findViewById(R.id.btnDeleteSelected);
        btnSelectAll = (Button) findViewById(R.id.btnSelectAll);

        loadData();
        loadNames("");

        adapter = new SimpleAdapter(this, items, indexes);
        listView.setAdapter(adapter);

        editSearch.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {
                loadNames(s.toString());
                adapter = new SimpleAdapter(MainActivity.this, items, indexes);
                adapter.selectionMode = selectionMode;
                listView.setAdapter(adapter);
            }
            @Override public void afterTextChanged(Editable s) {}
        });

        // لمس کوتاه
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {

                int realIndex = adapter.getRealIndex(position);

                if (!selectionMode) return;

                if (adapter.selectedIndexes.contains(realIndex)) {
                    adapter.selectedIndexes.remove(Integer.valueOf(realIndex));
                } else {
                    adapter.selectedIndexes.add(realIndex);
                }

                adapter.notifyDataSetChanged();
            }
        });

        // لمس طولانی
        listView.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id) {

                int realIndex = adapter.getRealIndex(position);

                if (!selectionMode) {
                    selectionMode = true;
                    adapter.selectionMode = true;

                    adapter.selectedIndexes.clear();
                    adapter.selectedIndexes.add(realIndex);

                    adapter.notifyDataSetChanged();
                    return true;
                }

                try {
                    JSONObject o = dataArray.getJSONObject(realIndex);

                    Intent i = new Intent(MainActivity.this, DetailsActivity.class);
                    i.putExtra("index", realIndex);
                    i.putExtra("name", o.getString("name"));
                    i.putExtra("code", o.getString("code"));
                    i.putExtra("price", o.getInt("price"));
                    i.putExtra("brand", o.getString("brand"));
                    i.putExtra("carton", o.getInt("carton"));
                    startActivity(i);

                } catch (Exception e) {}

                return true;
            }
        });

        // انتخاب همه
        btnSelectAll.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                adapter.selectedIndexes.clear();
                for (int i = 0; i < dataArray.length(); i++) {
                    adapter.selectedIndexes.add(i);
                }
                adapter.notifyDataSetChanged();
            }
        });

        // حذف انتخاب‌شده‌ها
        btnDeleteSelected.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                deleteSelected();
            }
        });
    }

    private void loadData() {
        try {
            File file = new File(getFilesDir(), "data.json");

            if (file.exists()) {
                InputStream is = new FileInputStream(file);
                byte[] buffer = new byte[is.available()];
                is.read(buffer);
                is.close();
                dataArray = new JSONArray(new String(buffer, "UTF-8"));
            } else {
                InputStream is = getAssets().open("data.json");
                byte[] buffer = new byte[is.available()];
                is.read(buffer);
                is.close();
                dataArray = new JSONArray(new String(buffer, "UTF-8"));
            }

        } catch (Exception e) {
            e.printStackTrace();
            dataArray = new JSONArray();
        }
    }

    private void loadNames(String q) {
        items.clear();
        indexes.clear();

        q = q.toLowerCase();

        try {
            for (int i = 0; i < dataArray.length(); i++) {
                JSONObject o = dataArray.getJSONObject(i);

                String name = o.getString("name");
                String code = o.getString("code");

                String text = name + " | " + code;

                if (text.toLowerCase().contains(q)) {
                    items.add(text);
                    indexes.add(i);
                }
            }
        } catch (Exception e) {}
    }

    private void deleteSelected() {
        try {
            ArrayList<Integer> selected = adapter.selectedIndexes;

            if (selected.size() == 0) return;

            JSONArray newArr = new JSONArray();

            for (int i = 0; i < dataArray.length(); i++) {
                if (!selected.contains(i)) {
                    newArr.put(dataArray.getJSONObject(i));
                }
            }

            dataArray = newArr;

            FileOutputStream fos = openFileOutput("data.json", MODE_PRIVATE);
            fos.write(newArr.toString().getBytes());
            fos.close();

            selectionMode = false;
            adapter.selectionMode = false;
            adapter.selectedIndexes.clear();

            loadNames("");
            adapter = new SimpleAdapter(this, items, indexes);
            listView.setAdapter(adapter);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
