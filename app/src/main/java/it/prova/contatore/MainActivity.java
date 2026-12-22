package it.prova.contatore;

import android.app.Activity;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {
    private static final int BG = Color.rgb(16, 25, 38);
    private static final int WHITE = Color.rgb(236, 243, 250);
    private static final int MINT = Color.rgb(130, 220, 196);
    private static final int MUTED = Color.rgb(163, 183, 199);
    private long count;
    private SharedPreferences prefs;
    private TextView value;
    
    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        prefs = getSharedPreferences("counter", MODE_PRIVATE);
        count = prefs.getLong("value", 0);
        getWindow().setStatusBarColor(BG);
        getWindow().setNavigationBarColor(BG);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER);
        root.setPadding(dp(24), dp(24), dp(24), dp(24));
        root.setBackgroundColor(BG);

        TextView title = label("Contatore", 24, WHITE);
        title.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        root.addView(title);

        value = label(Long.toString(count), 64, MINT);
        value.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        value.setGravity(Gravity.CENTER);
        value.setMaxLines(1);
        value.setAutoSizeTextTypeUniformWithConfiguration(18, 64, 1, android.util.TypedValue.COMPLEX_UNIT_SP);
        LinearLayout.LayoutParams countParams = new LinearLayout.LayoutParams(-1, dp(135));
        root.addView(value, countParams);

        LinearLayout controls = new LinearLayout(this);
        controls.setGravity(Gravity.CENTER);
        Button minus = button("−", WHITE, Color.rgb(43, 62, 81));
        Button plus = button("+", BG, MINT);
        minus.setContentDescription("Diminuisci");
        plus.setContentDescription("Aumenta");
        minus.setOnClickListener(v -> { if (count > Long.MIN_VALUE) save(count - 1); });
        plus.setOnClickListener(v -> { if (count < Long.MAX_VALUE) save(count + 1); });
        LinearLayout.LayoutParams left = new LinearLayout.LayoutParams(0, dp(64), 1f);
        left.setMarginEnd(dp(8));
        controls.addView(minus, left);
        LinearLayout.LayoutParams right = new LinearLayout.LayoutParams(0, dp(64), 1f);
        right.setMarginStart(dp(8));
        controls.addView(plus, right);
        root.addView(controls, new LinearLayout.LayoutParams(-1, -2));

        Button reset = button("Azzera", WHITE, Color.rgb(43, 62, 81));
        reset.setTextSize(17);
        reset.setOnClickListener(v -> save(0));
        LinearLayout.LayoutParams resetParams = new LinearLayout.LayoutParams(-1, dp(54));
        resetParams.topMargin = dp(12);
        root.addView(reset, resetParams);

        TextView caption = label("Salvataggio automatico · Offline", 13, MUTED);
        LinearLayout.LayoutParams captionParams = new LinearLayout.LayoutParams(-2, -2);
        captionParams.topMargin = dp(24);
        root.addView(caption, captionParams);
        setContentView(root);
    }

    private int dp(int n) { return Math.round(n * getResources().getDisplayMetrics().density); }
    private TextView label(String s, int sp, int color) {
        TextView t = new TextView(this);
        t.setText(s); t.setTextColor(color); t.setTextSize(sp);
        t.setGravity(Gravity.CENTER);
        return t;
    }
    private Button button(String text, int color, int bg) {
        Button b = new Button(this);
        b.setText(text); b.setTextColor(color); b.setTextSize(28);
        b.setAllCaps(false);
        GradientDrawable shape = new GradientDrawable();
        shape.setColor(bg); shape.setCornerRadius(dp(14));
        b.setBackground(shape);
        return b;
    }
    private void save(long next) {
        count = next;
        prefs.edit().putLong("value", count).apply();
        value.setText(Long.toString(count));
    }
}
