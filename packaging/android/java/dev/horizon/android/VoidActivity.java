package dev.horizon.android;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.*;
import java.io.*;

public class VoidActivity extends Activity {
    static final String SETUP = "", GAME = "dev.horizon.android.HorizonActivity";
    static final String WIKI = "https://github.com/rayzzz6/Horizon-Android/wiki";

    int dp(int v) { return Math.round(v * getResources().getDisplayMetrics().density); }

    Button button(String text, int color, int radius, View.OnClickListener l) {
        Button b = new Button(this);
        b.setText(text);
        b.setTextColor(Color.WHITE);
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(dp(radius));
        d.setStroke(dp(1), 0xFF6E6A75);
        b.setBackground(d);
        b.setOnClickListener(l);
        return b;
    }

    LinearLayout.LayoutParams row(int h) {
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(-1, dp(h));
        p.setMargins(dp(14), dp(5), dp(14), dp(5));
        return p;
    }

    void open(String cls) {
        try { startActivity(new Intent().setClassName(this, cls)); }
        catch (Exception e) { toast("Could not open: " + e.getMessage()); }
    }

    void toast(String s) { Toast.makeText(this, s, Toast.LENGTH_LONG).show(); }

    void shareLog() {
        try {
            Process p = Runtime.getRuntime().exec(new String[]{"logcat", "-d", "-t", "600"});
            BufferedReader r = new BufferedReader(new InputStreamReader(p.getInputStream()));
            StringBuilder s = new StringBuilder();
            for (String line; (line = r.readLine()) != null; ) s.append(line).append('\n');
            String log = s.substring(Math.max(0, s.length() - 60000));
            startActivity(Intent.createChooser(new Intent(Intent.ACTION_SEND)
                .setType("text/plain").putExtra(Intent.EXTRA_TEXT, log), "Share log"));
        } catch (Exception e) { toast("No log: " + e.getMessage()); }
    }

    @Override protected void onCreate(Bundle state) {
        super.onCreate(state);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(0xFF0E0819);
        root.setFitsSystemWindows(true);

        TextView title = new TextView(this);
        title.setText("Void Potato");
        title.setTextColor(0xFFCFCBD6);
        title.setTextSize(22);
        title.setPadding(dp(24), dp(18), dp(24), dp(18));
        root.addView(title);
        View line = new View(this);
        line.setBackgroundColor(0xFF7C3AED);
        root.addView(line, new LinearLayout.LayoutParams(-1, dp(3)));

        LinearLayout menu = new LinearLayout(this);
        menu.setOrientation(LinearLayout.VERTICAL);
        int pill = 0xFF29252F;
        menu.addView(button("Wiki", pill, 30, v ->
            startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(WIKI)))), row(56));
        menu.addView(button("Share log", pill, 30, v -> shareLog()), row(56));
        ScrollView scroll = new ScrollView(this);
        scroll.addView(menu);
        root.addView(scroll, new LinearLayout.LayoutParams(-1, 0, 1));

        TextView version = new TextView(this);
        version.setText("Minecraft 26.3");
        version.setTextColor(0xFFCFCBD6);
        version.setGravity(Gravity.CENTER);
        version.setPadding(0, dp(12), 0, dp(6));
        root.addView(version);
        root.addView(button("PLAY", 0xFF2FA0BC, 2, v -> open(GAME)), row(72));
        setContentView(root);
    }
}
