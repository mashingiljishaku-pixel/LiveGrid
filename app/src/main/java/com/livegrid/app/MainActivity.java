package com.livegrid.ngapp;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.*;

public class MainActivity extends Activity {
    void open(Class<?> c, String url) {
        Intent i = new Intent(this, c);
        i.putExtra("url", url);
        startActivity(i);
    }
    void addBtn(LinearLayout l, String t, Class<?> c, String url) {
        Button b = new Button(this);
        b.setText(t);
        b.setOnClickListener(v -> open(c, url));
        l.addView(b);
    }
    protected void onCreate(Bundle s) {
        super.onCreate(s);
        LinearLayout l = new LinearLayout(this);
        l.setOrientation(LinearLayout.VERTICAL);
        l.setPadding(40,40,40,40);
        TextView title = new TextView(this);
        title.setText("LiveGrid Accounts");
        title.setTextSize(28);
        l.addView(title);
        addBtn(l, "TikTok Account 1", Account1Activity.class, "https://www.tiktok.com/");
        addBtn(l, "TikTok Account 2", Account2Activity.class, "https://www.tiktok.com/");
        addBtn(l, "Facebook Account 1", Account1Activity.class, "https://m.facebook.com/");
        addBtn(l, "Facebook Account 2", Account2Activity.class, "https://m.facebook.com/");
        addBtn(l, "Instagram Account 1", Account1Activity.class, "https://www.instagram.com/");
        addBtn(l, "Instagram Account 2", Account2Activity.class, "https://www.instagram.com/");
        setContentView(l);
    }
}
