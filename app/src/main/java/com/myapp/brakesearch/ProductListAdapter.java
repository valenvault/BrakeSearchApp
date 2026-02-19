package com.myapp.brakesearch;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;

import java.util.List;

public class ProductListAdapter extends BaseAdapter {

    private Context context;
    private List<Product> items;
    private LayoutInflater inflater;

    public ProductListAdapter(Context context, List<Product> items) {
        this.context = context;
        this.items = items;
        this.inflater = LayoutInflater.from(context);
    }

    public void update(List<Product> newItems) {
        this.items = newItems;
        notifyDataSetChanged();
    }

    public List<Product> getItems() {
        return items;
    }

    @Override
    public int getCount() {
        return items == null ? 0 : items.size();
    }

    @Override
    public Product getItem(int position) {
        return items.get(position);
    }

    @Override
    public long getItemId(int position) {
        return items.get(position).id;
    }

    static class ViewHolder {
        TextView txtName, txtCode, txtPrice, txtBrand, txtCarton, txtCategory;
        CheckBox chkSelect;
    }

    @Override
    public View getView(final int position, View convertView, ViewGroup parent) {
        ViewHolder h;

        if (convertView == null) {
            convertView = inflater.inflate(R.layout.item_product, parent, false);
            h = new ViewHolder();
            h.txtName = convertView.findViewById(R.id.txtName);
            h.txtCode = convertView.findViewById(R.id.txtCode);
            h.txtPrice = convertView.findViewById(R.id.txtPrice);
            h.txtBrand = convertView.findViewById(R.id.txtBrand);
            h.txtCarton = convertView.findViewById(R.id.txtCarton);
            h.txtCategory = convertView.findViewById(R.id.txtCategory);
            h.chkSelect = convertView.findViewById(R.id.chkSelect);
            convertView.setTag(h);
        } else {
            h = (ViewHolder) convertView.getTag();
        }

        final Product p = items.get(position);

        h.txtName.setText(p.name);
        h.txtCode.setText(p.code);
        h.txtPrice.setText("قیمت: " + p.price);
        h.txtBrand.setText("برند: " + p.brand);
        h.txtCarton.setText("کارتن: " + p.carton);
        h.txtCategory.setText("دسته: " + p.category);

        h.chkSelect.setOnCheckedChangeListener(null);
        h.chkSelect.setChecked(p.selected);

        h.chkSelect.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                p.selected = isChecked;
            }
        });

        return convertView;
    }
}
