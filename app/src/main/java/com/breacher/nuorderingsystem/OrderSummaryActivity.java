package com.breacher.nuorderingsystem;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

public class OrderSummaryActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_summary);

        String food = getIntent().getStringExtra(MenuActivity.EXTRA_FOOD);
        double price = getIntent().getDoubleExtra(MenuActivity.EXTRA_PRICE, 0.00);
        String customer = getIntent().getStringExtra(MenuActivity.EXTRA_CUSTOMER);

        TextView tvFood = findViewById(R.id.tvFood);
        TextView tvPrice = findViewById(R.id.tvPrice);
        TextView tvCustomer = findViewById(R.id.tvCustomer);

        tvFood.setText(food != null ? food : "");
        tvPrice.setText(getString(R.string.order_price,
                String.format(Locale.US, "%.2f", price)));
        tvCustomer.setText(getString(R.string.order_customer,
                customer != null ? customer : ""));
    }
}
