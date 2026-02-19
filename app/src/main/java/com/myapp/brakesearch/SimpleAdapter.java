package com.myapp.brakesearch;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.TextView;

import java.util.ArrayList;

public class SimpleAdapter extends BaseAdapter {

    Context ctx;
    ArrayList<String> filtered;
    ArrayList<Integer> realIndexes;

    public ArrayList<Integer> selectedIndexes = new ArrayList<Integer>();
    public boolean selectionMode = false;

    public SimpleAdapter(Context c, ArrayList<String> data, ArrayList<Integer> indexes) {
        ctx = c;
        filtered = data;
        realIndexes = indexes;
    }

    public int getRealIndex(int position) {
        return realIndexes.get(position);
    }

    @Override
    public int getCount() {
        return filtered.size();
    }

    @Override
    public Object getItem(int position) {
        return filtered.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(final int position, View convertView, ViewGroup parent) {

        LinearLayout layout;

        if (convertView == null) {
            layout = new LinearLayout(ctx);
            layout.setOrientation(LinearLayout.HORIZONTAL);
            layout.setPadding(16, 16, 16, 16);

            CheckBox cb = new CheckBox(ctx);
            cb.setId(1000);
            layout.addView(cb);

            TextView tv = new TextView(ctx);
            tv.setId(1001);
            tv.setPadding(20, 0, 0, 0);
            layout.addView(tv);

        } else {
            layout = (LinearLayout) convertView;
        }

        CheckBox cb = (CheckBox) layout.findViewById(1000);
        TextView tv = (TextView) layout.findViewById(1001);

        tv.setText(filtered.get(position));

        int realIndex = realIndexes.get(position);

        if (selectionMode) {
            cb.setVisibility(View.VISIBLE);
            cb.setChecked(selectedIndexes.contains(realIndex));
        } else {
            cb.setVisibility(View.GONE);
        }

        return layout;
    }
}
