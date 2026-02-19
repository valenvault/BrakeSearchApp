package com.myapp.brakesearch;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DB_NAME = "iranlent.db";
    private static final int DB_VERSION = 5;

    public DatabaseHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

	public Cursor search(String search)
	{
		// TODO: Implement this method
		return null;
	}

    @Override
    public void onCreate(SQLiteDatabase db) {

        db.execSQL(
            "CREATE TABLE products (" +
            "id INTEGER PRIMARY KEY AUTOINCREMENT," +
            "name TEXT," +
            "code TEXT," +
            "price INTEGER," +
            "brand TEXT," +
            "carton TEXT," +
            "category TEXT)"
        );

        insertInitialData(db);
    }

    // -------------------------------
    //  درج اولیه
    // -------------------------------
    private void insertInitialData(SQLiteDatabase db) {
        insertLightProducts(db);
        insertMediumProducts(db);
        insertHeavyPart1(db);
        insertHeavyPart2(db);
        insertHeavyPart3(db);
    }

    // -------------------------------
    //  درج تکی
    // -------------------------------
    public void insertSingleProduct(String name, String code, int price, String brand, String carton, String category) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.execSQL(
            "INSERT INTO products (name, code, price, brand, carton, category) VALUES (?, ?, ?, ?, ?, ?)",
            new Object[]{name, code, price, brand, carton, category}
        );
    }

    // -------------------------------
    //  درج گروهی
    // -------------------------------
    public void insertBatch() {
        SQLiteDatabase db = this.getWritableDatabase();
        db.beginTransaction();
        try {
            insertHeavyPart1(db);
            insertHeavyPart2(db);
            insertHeavyPart3(db);
            db.setTransactionSuccessful();
        } finally {
            db.endTransaction();
        }
    }

    // -------------------------------
    //  حذف محصول
    // -------------------------------
    public void deleteProduct(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.execSQL("DELETE FROM products WHERE id=?", new Object[]{id});
    }

    // -------------------------------
    //  ویرایش محصول
    // -------------------------------
    public void updateProduct(int id, String name, String code, int price, String brand, String carton, String category) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.execSQL(
            "UPDATE products SET name=?, code=?, price=?, brand=?, carton=?, category=? WHERE id=?",
            new Object[]{name, code, price, brand, carton, category, id}
        );
    }

    // -------------------------------
    //  گرفتن محصول با id
    // -------------------------------
    public Cursor getById(int id) {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM products WHERE id=?", new String[]{String.valueOf(id)});
    }

    // -------------------------------
    //  گرفتن محصول با code
    // -------------------------------
    public Cursor getByCode(String code) {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM products WHERE code=?", new String[]{code});
    }

    // -------------------------------
    //  گرفتن محصول با نام
    // -------------------------------
    public Cursor getByName(String name) {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM products WHERE name LIKE ?", new String[]{"%" + name + "%"});
    }

    // -------------------------------
    //  گرفتن همه
    // -------------------------------
    public Cursor getAll() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM products", null);
    }

    // -------------------------------
    //  شمارش محصولات
    // -------------------------------
    public int countProducts() {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT COUNT(*) FROM products", null);
        if (c.moveToFirst()) {
            return c.getInt(0);
        }
        return 0;
    }

    // -------------------------------
    //  پاک کردن کل دیتابیس
    // -------------------------------
    public void clearAll() {
        SQLiteDatabase db = this.getWritableDatabase();
        db.execSQL("DELETE FROM products");
    }

    // -------------------------------
    //  داده‌های اولیه LIGHT
    // -------------------------------
    private void insertLightProducts(SQLiteDatabase db) {
        db.execSQL(
            "INSERT INTO products (name,code,price,brand,carton,category) VALUES" +
            "('پیکان جلو','1101',12833000,'ایران لنت','20','light')," +
            "('پیکان عقب','1102',12833000,'ایران لنت','20','light');"
        );
    }

    // -------------------------------
    //  داده‌های اولیه MEDIUM
    // -------------------------------
    private void insertMediumProducts(SQLiteDatabase db) {
        db.execSQL(
            "INSERT INTO products (name,code,price,brand,carton,category) VALUES" +
            "('وانت زامیاد جلو','2201',16513000,'ایران لنت','20','medium');"
        );
    }

    // -------------------------------
    //  HEAVY PART 1
    // -------------------------------
    private void insertHeavyPart1(SQLiteDatabase db) {
        db.execSQL(
            "INSERT INTO products (name,code,price,brand,carton,category) VALUES" +
            "('جلو سایپا دیزل','2130',26634000,'ایران لنت','8','heavy');"
        );
    }

    // -------------------------------
    //  HEAVY PART 2
    // -------------------------------
    private void insertHeavyPart2(SQLiteDatabase db) {
        db.execSQL(
            "INSERT INTO products (name,code,price,brand,carton,category) VALUES" +
            "('عقب سایپا دیزل','2131',38970000,'ایران لنت','8','heavy');"
        );
    }

    // -------------------------------
    //  HEAVY PART 3
    // -------------------------------
    private void insertHeavyPart3(SQLiteDatabase db) {
        db.execSQL(
            "INSERT INTO products (name,code,price,brand,carton,category) VALUES" +
            "('جلو ولوو F12','2152',31270000,'ایران لنت','8','heavy');"
        );
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS products");
        onCreate(db);
    }
}
