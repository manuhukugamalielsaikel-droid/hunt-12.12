
package com.rp12hunter;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Button;
import android.widget.Toast;
import android.content.Intent;
import android.content.pm.PackageManager;

public class MainActivity extends Activity {

    private LinearLayout layout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(32, 48, 32, 32);
        layout.setBackgroundColor(Color.rgb(18, 18, 24));

        TextView title = new TextView(this);
        title.setText("RP12 HUNTER PRO");
        title.setTextSize(27);
        title.setTextColor(Color.WHITE);
        title.setGravity(Gravity.CENTER);
        layout.addView(title);

        TextView status = new TextView(this);
        status.setText(
            "\nSISTEM SIAP\n\nAndroid 14 Compatible\n\nPromo Monitoring Dashboard"
        );
        status.setTextSize(16);
        status.setTextColor(Color.LTGRAY);
        status.setGravity(Gravity.CENTER);
        layout.addView(status);

        addButton("TES KESIAPAN", "Perangkat siap diperiksa.");
        addButton("CEK KONEKSI", "Silakan periksa koneksi internet.");
        addButton("PENGINGAT PROMO", "Pengingat promo siap digunakan.");

        Button shopeeButton = new Button(this);
        shopeeButton.setText("BUKA SHOPEE");
        shopeeButton.setOnClickListener(v -> {
            Intent intent = getPackageManager()
                .getLaunchIntentForPackage("com.shopee.id");

            if (intent != null) {
                startActivity(intent);
            } else {
                Toast.makeText(this,
                    "Aplikasi Shopee belum ditemukan.",
                    Toast.LENGTH_SHORT).show();
            }
        });
        layout.addView(shopeeButton);

        setContentView(layout);
    }

    private void addButton(String name, String message) {
        Button button = new Button(this);
        button.setText(name);
        button.setOnClickListener(v ->
            Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
        );
        layout.addView(button);
    }
}

