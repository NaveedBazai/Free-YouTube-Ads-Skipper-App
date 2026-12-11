package com.naveed.adskipper;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.provider.Settings;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        int pad = (int) (24 * getResources().getDisplayMetrics().density);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setPadding(pad, pad, pad, pad);

        TextView info = new TextView(this);
        info.setTextSize(16);
        info.setText(
                "Ad Skipper\n\n"
              + "1. Tap the button below.\n"
              + "2. Open Installed apps / Downloaded apps and choose Ad Skipper.\n"
              + "3. Turn it ON.\n\n"
              + "It only works inside the YouTube app, only on ads that show a Skip button, "
              + "and only while the screen is on.");
        info.setPadding(0, 0, 0, pad);

        Button open = new Button(this);
        open.setText("Open Accessibility Settings");
        open.setOnClickListener(v ->
                startActivity(new Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)));

        layout.addView(info);
        layout.addView(open);
        setContentView(layout);
    }
}
