package com.example.masterb2app;

import android.app.Activity;
import android.content.SharedPreferences;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import org.json.JSONObject;

public class ProductDetailActivity extends AppCompatActivity  {
    ImageView productImage, wishlist, cart_icon, cart_minus, cart_add;
    LinearLayout cart_layout;
    TextView productName, productDesc, productOriginalPrice, productDiscountPrice, cart_qty;
    Button BuyNow;


    SharedPreferences sp;

    SQLiteDatabase db;

    Boolean isWishlist = false;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_detail);

        sp = getSharedPreferences(ConstantSp.PREF, MODE_PRIVATE);


        db = openOrCreateDatabase("masterapp.db", MODE_PRIVATE, null);
        String userTable = "CREATE TABLE IF NOT EXISTS user(userid INTEGER PRIMARY KEY AUTOINCREMENT, name VARCHAR(50), email VARCHAR(30), contact VARCHAR(10), password VARCHAR(20))";
        db.execSQL(userTable);

        String categoryTable = "CREATE TABLE IF NOT EXISTS category(categoryid INTEGER PRIMARY KEY AUTOINCREMENT, name VARCHAR(50), image VARCHAR)";
        db.execSQL(categoryTable);

        String subcategoryTable = "CREATE TABLE IF NOT EXISTS subcategory(subcategoryid INTEGER PRIMARY KEY AUTOINCREMENT, categoryid INTEGER, name VARCHAR(100), image VARCHAR)";
        db.execSQL(subcategoryTable);

        String productTable = "CREATE TABLE IF NOT EXISTS product(productid INTEGER PRIMARY KEY AUTOINCREMENT, subcategoryid INTEGER, name VARCHAR(100), image VARCHAR, productDesc VARCHAR, originalprice INTEGER, discountprice INTEGER)";
        db.execSQL(productTable);


        productImage = findViewById(R.id.product_detail_image);
        productName = findViewById(R.id.product_detail_name);
        productDesc = findViewById(R.id.product_detail_desc);
        productOriginalPrice = findViewById(R.id.product_detail_original_price);
        productDiscountPrice = findViewById(R.id.product_detail_after_discount_price);

        wishlist = findViewById(R.id.product_detail_wishlist);

        cart_icon = findViewById(R.id.product_detail_cart);
        cart_layout = findViewById(R.id.product_detail_cart_layout);
        cart_minus = findViewById(R.id.product_detail_cart_minus);
        cart_add = findViewById(R.id.product_detail_cart_add);
        cart_qty = findViewById(R.id.product_detail_cart_qty);

        BuyNow = findViewById(R.id.buy_now);


        productImage.setImageResource(sp.getInt(ConstantSp.PRODUCT_IMAGE, 0));
        productName.setText(sp.getString(ConstantSp.PRODUCT_NAME, ""));
        productDesc.setText(sp.getString(ConstantSp.PRODUCT_DESC, ""));
        productOriginalPrice.setText(String.valueOf(sp.getInt(ConstantSp.PRODUCT_ORIGINAL_PRICE, 0)));
        productDiscountPrice.setText(String.valueOf(sp.getInt(ConstantSp.PRODUCT_DISCOUNT_PRICE, 0)));




        wishlist.setOnClickListener(new View.OnClickListener() {

            // added (isWhislist = true) -> click -> remove
            // not added(Default) (isWihslist = false) -> click -> add
            @Override
            public void onClick(View view) {

                // true hai -> added hai
                if(isWishlist){
                    Toast.makeText(ProductDetailActivity.this, "Removed From Wishlist", Toast.LENGTH_SHORT).show();
                    isWishlist = false;

                    wishlist.setImageResource(R.drawable.wishlist_empty);
                }

                // False hai -> added nai hai
                else{
                    Toast.makeText(ProductDetailActivity.this, "Added To Wishlist!", Toast.LENGTH_SHORT).show();
                    isWishlist = true;

                    wishlist.setImageResource(R.drawable.wishlist_fill);
                }
            }
        });
    }
}



// create wishlist table (wishlistId, userId, productId)
// check from database (if already added -> wishlist_fill(isWishist = true) icon,......... else vice versa)
// if being added -> insert into database........ if being removed -> delete from database