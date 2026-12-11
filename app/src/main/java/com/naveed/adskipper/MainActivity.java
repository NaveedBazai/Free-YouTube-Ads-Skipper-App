package com.naveed.adskipper;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {

    private static final int BG = Color.parseColor("#0F172A");
    private static final int ACCENT = Color.parseColor("#22C55E");
    private static final int MUTED = Color.parseColor("#94A3B8");
    private static final int RED = Color.parseColor("#F87171");

    private TextView status;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setStatusBarColor(BG);
        getWindow().setNavigationBarColor(BG);

        setContentView(buildSplash());
        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            setContentView(buildMain());
            updateStatus();
        }, 2000);
    }

    @Override
    protected void onResume() {
        super.onResume();
        updateStatus();
    }

    private int dp(int v) {
        return (int) (v * getResources().getDisplayMetrics().density);
    }

    private LinearLayout.LayoutParams lp(int topDp) {
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT);
        p.topMargin = dp(topDp);
        return p;
    }

    private LinearLayout root() {
        LinearLayout l = new LinearLayout(this);
        l.setOrientation(LinearLayout.VERTICAL);
        l.setGravity(Gravity.CENTER);
        l.setBackgroundColor(BG);
        l.setPadding(dp(24), dp(24), dp(24), dp(24));
        return l;
    }

    private TextView text(String s, int sizeSp, int color, boolean bold) {
        TextView t = new TextView(this);
        t.setText(s);
        t.setTextSize(sizeSp);
        t.setTextColor(color);
        t.setGravity(Gravity.CENTER);
        if (bold) t.setTypeface(Typeface.DEFAULT_BOLD);
        return t;
    }

    private LinearLayout buildSplash() {
        LinearLayout l = root();
        l.addView(text("Ad Skipper", 36, Color.WHITE, true));
        l.addView(text("Developed by Naveed Bazai with \u2764", 15, ACCENT, false), lp(12));
        return l;
    }

    private LinearLayout buildMain() {
        LinearLayout l = root();

        l.addView(text("Ad Skipper", 30, Color.WHITE, true));

        status = text("", 15, MUTED, true);
        l.addView(status, lp(14));

        l.addView(text(
                "1. Tap the button below.\n"
              + "2. Open Installed apps / Downloaded apps and choose Ad Skipper.\n"
              + "3. Turn it ON.\n\n"
              + "Works only inside the YouTube app, only on ads that show a Skip button, "
              + "and only while the screen is on.", 15, MUTED, false), lp(24));

        Button open = new Button(this);
        open.setText("Open Accessibility Settings");
        open.setAllCaps(false);
        open.setTextColor(BG);
        open.setTypeface(Typeface.DEFAULT_BOLD);
        GradientDrawable bg = new GradientDrawable();
        bg.setColor(ACCENT);
        bg.setCornerRadius(dp(14));
        open.setBackground(bg);
        open.setPadding(dp(24), dp(14), dp(24), dp(14));
        open.setOnClickListener(v ->
                startActivity(new Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)));
        l.addView(open, lp(28));

        l.addView(text("Developed by Naveed Bazai with \u2764", 13, ACCENT, false), lp(40));
        return l;
    }

    private void updateStatus() {
        if (status == null) return;
        if (isServiceEnabled()) {
            status.setText("\u25CF Active - skipping ads in YouTube");
            status.setTextColor(ACCENT);
        } else {
            status.setText("\u25CF Not active - turn it on in Accessibility settings");
            status.setTextColor(RED);
        }
    }

    private boolean isServiceEnabled() {
        String enabled = Settings.Secure.getString(
                getContentResolver(), Settings.Secure.ENABLED_ACCESSIBILITY_SERVICES);
        return enabled != null && enabled.contains(getPackageName() + "/");
    }
}
