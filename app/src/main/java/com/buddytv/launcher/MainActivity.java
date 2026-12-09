
package com.buddytv.launcher;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends Activity {

    LinearLayout root;
    int white = Color.WHITE;
    int muted = Color.LTGRAY;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().getDecorView().setSystemUiVisibility(
            View.SYSTEM_UI_FLAG_FULLSCREEN |
            View.SYSTEM_UI_FLAG_HIDE_NAVIGATION |
            View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
        );

        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(35,25,35,20);
        root.setBackgroundColor(Color.rgb(12,16,29));
        setContentView(root);

        TextView brand = new TextView(this);
        brand.setText("BUDDY TV");
        brand.setTextSize(28);
        brand.setTypeface(null,Typeface.BOLD);
        brand.setTextColor(white);
        root.addView(brand);

        TextView subtitle = new TextView(this);
        subtitle.setText("Entertainment for everyone");
        subtitle.setTextColor(muted);
        subtitle.setTextSize(14);
        root.addView(subtitle);

        TextView hero = new TextView(this);
        hero.setText("WELCOME TO BUDDY TV\n\nYour entertainment starts here");
        hero.setTextColor(white);
        hero.setTextSize(25);
        hero.setGravity(Gravity.CENTER_VERTICAL);
        hero.setPadding(25,20,25,20);
        GradientDrawable heroBg = new GradientDrawable(
            GradientDrawable.Orientation.LEFT_RIGHT,
            new int[]{Color.rgb(39,63,112),Color.rgb(35,30,65)}
        );
        heroBg.setCornerRadius(25);
        hero.setBackground(heroBg);
        LinearLayout.LayoutParams hp =
            new LinearLayout.LayoutParams(-1,145);
        hp.setMargins(0,25,0,25);
        root.addView(hero,hp);

        TextView heading = new TextView(this);
        heading.setText("YOUR APPS");
        heading.setTextColor(white);
        heading.setTextSize(19);
        heading.setTypeface(null,Typeface.BOLD);
        root.addView(heading);

        HorizontalScrollView scroll = new HorizontalScrollView(this);
        scroll.setHorizontalScrollBarEnabled(false);
        LinearLayout cards = new LinearLayout(this);
        cards.setOrientation(LinearLayout.HORIZONTAL);
        scroll.addView(cards);
        root.addView(scroll);

        addApp(cards,"YouTube","com.google.android.youtube");
        addApp(cards,"Netflix","com.netflix.mediaclient");
        addApp(cards,"Prime Video","com.amazon.avod.thirdpartyclient");
        addApp(cards,"Settings","com.android.settings");

        TextView footer = new TextView(this);
        footer.setText("BUDDY TV  •  VERSION 2.0");
        footer.setTextColor(muted);
        footer.setTextSize(12);
        footer.setPadding(0,30,0,0);
        root.addView(footer);
    }

    void addApp(LinearLayout parent,String name,String pkg) {
        TextView card = new TextView(this);
        card.setText(name);
        card.setTextColor(white);
        card.setTextSize(17);
        card.setTypeface(null,Typeface.BOLD);
        card.setGravity(Gravity.CENTER);
        card.setFocusable(true);
        card.setClickable(true);
        card.setBackground(makeBg(Color.rgb(37,48,72)));

        LinearLayout.LayoutParams p =
            new LinearLayout.LayoutParams(170,115);
        p.setMargins(7,18,7,15);
        parent.addView(card,p);

        card.setOnFocusChangeListener((v,focused)->{
            card.setScaleX(focused?1.08f:1f);
            card.setScaleY(focused?1.08f:1f);
            card.setBackground(makeBg(focused?
                Color.rgb(55,91,150):Color.rgb(37,48,72)));
        });

        card.setOnClickListener(v->{
            try {
                Intent i = getPackageManager()
                    .getLaunchIntentForPackage(pkg);
                if(i!=null) startActivity(i);
                else Toast.makeText(this,
                    name+" not installed",Toast.LENGTH_SHORT).show();
            } catch(Exception e) {
                Toast.makeText(this,"Cannot open app",
                    Toast.LENGTH_SHORT).show();
            }
        });
    }

    GradientDrawable makeBg(int color) {
        GradientDrawable bg = new GradientDrawable();
        bg.setColor(color);
        bg.setCornerRadius(20);
        return bg;
    }
}
