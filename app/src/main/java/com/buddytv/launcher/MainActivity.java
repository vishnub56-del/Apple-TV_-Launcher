package com.buddytv.launcher;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.content.Intent;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import android.view.Gravity;
import android.view.View;

public class MainActivity extends Activity {

    LinearLayout root;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(45, 35, 45, 25);
        root.setBackgroundColor(Color.rgb(9, 12, 24));

        setContentView(root);

        TextView title = new TextView(this);
        title.setText("BUDDY TV");
        title.setTextSize(32);
        title.setTextColor(Color.WHITE);
        title.setTypeface(null, Typeface.BOLD);
        root.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("Your entertainment starts here");
        subtitle.setTextSize(16);
        subtitle.setTextColor(Color.LTGRAY);
        subtitle.setPadding(0, 8, 0, 35);
        root.addView(subtitle);

        TextView featured = new TextView(this);
        featured.setText("WELCOME HOME");
        featured.setTextSize(27);
        featured.setTextColor(Color.WHITE);
        featured.setTypeface(null, Typeface.BOLD);
        featured.setPadding(0, 15, 0, 25);
        root.addView(featured);

        TextView apps = new TextView(this);
        apps.setText("YOUR APPS");
        apps.setTextSize(19);
        apps.setTextColor(Color.LTGRAY);
        apps.setPadding(0, 10, 0, 15);
        root.addView(apps);

        LinearLayout row = new LinearLayout(this);
        row.setOrientation(LinearLayout.HORIZONTAL);
        root.addView(row);

        addApp(row, "YouTube", "com.google.android.youtube");
        addApp(row, "Netflix", "com.netflix.mediaclient");
        addApp(row, "Prime Video", "com.amazon.avod.thirdpartyclient");
        addApp(row, "Settings", "com.android.settings");

        TextView footer = new TextView(this);
        footer.setText("BUDDY TV  •  MADE FOR YOUR HOME");
        footer.setTextColor(Color.GRAY);
        footer.setTextSize(12);
        footer.setPadding(0, 45, 0, 0);
        root.addView(footer);
    }

    private void addApp(LinearLayout row, String name, String pkg) {

        TextView card = new TextView(this);
        card.setText(name);
        card.setTextColor(Color.WHITE);
        card.setTextSize(17);
        card.setTypeface(null, Typeface.BOLD);
        card.setGravity(Gravity.CENTER);
        card.setFocusable(true);
        card.setClickable(true);
        card.setPadding(15, 35, 15, 35);

        GradientDrawable bg = new GradientDrawable();
        bg.setColor(Color.rgb(35, 43, 65));
        bg.setCornerRadius(22);
        card.setBackground(bg);

        LinearLayout.LayoutParams params =
            new LinearLayout.LayoutParams(0, 140, 1);
        params.setMargins(7, 5, 7, 5);
        row.addView(card, params);

        card.setOnClickListener(v -> {
            try {
                Intent intent = getPackageManager()
                    .getLaunchIntentForPackage(pkg);

                if (intent != null) {
                    startActivity(intent);
                } else {
                    Toast.makeText(this,
                        name + " is not installed",
                        Toast.LENGTH_SHORT).show();
                }
            } catch (Exception e) {
                Toast.makeText(this,
                    "Unable to open " + name,
                    Toast.LENGTH_SHORT).show();
            }
        });

        card.setOnFocusChangeListener((v, focused) -> {
            card.setScaleX(focused ? 1.08f : 1f);
            card.setScaleY(focused ? 1.08f : 1f);
        });
    }
}
