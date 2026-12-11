
package com.rp12hunter;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Button;

public class MainActivity extends Activity {

    LinearLayout layout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(32, 48, 32, 32);
        layout.setBackgroundColor(Color.rgb(18, 18, 24));

        TextView title = new TextView(this);
        title.setText("RP12 HUNTER PRO");
        title.setTextSize(28);
        title.setTextColor(Color.WHITE);
        title.setGravity(Gravity.CENTER);
        layout.addView(title);

        TextView status = new TextView(this);
        status.setText("\nSistem siap digunakan\n\nAndroid 14 Compatible");
        status.setTextSize(16);
        status.setTextColor(Color.LTGRAY);
        status.setGravity(Gravity.CENTER);
        layout.addView(status);

        addButton("TES KESIAPAN", "Perangkat siap diperiksa.");
        addButton("CEK KONEKSI", "Periksa koneksi internet kamu.");
        addButton("PENGINGAT PROMO", "Fitur pengingat promo siap.");
        addButton("BUKA SHOPEE", "Shopee dibuka secara manual.");

        setContentView(layout);
    }

    private void addButton(String name, String message) {
        Button button = new Button(this);
        button.setText(name);

        button.setOnClickListener(v ->
            new android.app.AlertDialog.Builder(this)
                .setMessage(message)
                .setPositiveButton("OK", null)
                .show()
        );

        layout.addView(button);
    }
}
