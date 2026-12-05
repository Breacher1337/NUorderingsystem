package com.breacher.nuorderingsystem;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MenuActivity extends AppCompatActivity {

    public static final String EXTRA_FOOD = "com.breacher.nuorderingsystem.EXTRA_FOOD";
    public static final String EXTRA_PRICE = "com.breacher.nuorderingsystem.EXTRA_PRICE";
    public static final String EXTRA_CUSTOMER = "com.breacher.nuorderingsystem.EXTRA_CUSTOMER";

    private String username;
    private RadioGroup rgFoods;
    private Button btnViewOrder;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);

        username = getIntent().getStringExtra(MainActivity.EXTRA_USERNAME);
        if (username == null || username.isEmpty()) {
            username = getString(R.string.default_customer);
        }

        TextView tvWelcome = findViewById(R.id.tvWelcome);
        rgFoods = findViewById(R.id.rgFoods);
        btnViewOrder = findViewById(R.id.btnViewOrder);

        tvWelcome.setText(getString(R.string.msg_welcome, username));

        btnViewOrder.setOnClickListener(v -> {
            int selectedId = rgFoods.getCheckedRadioButtonId();
            if (selectedId == -1) {
                Toast.makeText(this, R.string.msg_no_food_selected, Toast.LENGTH_SHORT).show();
                return;
            }

            String food;
            double price;
            if (selectedId == R.id.rbBurger) {
                food = getString(R.string.food_burger);
                price = 65.00;
            } else if (selectedId == R.id.rbFries) {
                food = getString(R.string.food_fries);
                price = 45.00;
            } else {
                food = getString(R.string.food_iced_tea);
                price = 35.00;
            }

            Intent intent = new Intent(MenuActivity.this, OrderSummaryActivity.class);
            intent.putExtra(EXTRA_FOOD, food);
            intent.putExtra(EXTRA_PRICE, price);
            intent.putExtra(EXTRA_CUSTOMER, username);
            startActivity(intent);
        });
    }
}
