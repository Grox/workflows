package com.grox.micontador;

import android.app.Activity;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Insets;
import android.os.Build;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.WindowInsets;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

/** A tiny offline counter whose value survives app restarts. */
public final class MainActivity extends Activity {
    private static final String PREFERENCES = "counter_preferences";
    private static final String COUNT_KEY = "count";

    private int count;
    private TextView countView;
    private SharedPreferences preferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        preferences = getSharedPreferences(PREFERENCES, MODE_PRIVATE);
        count = preferences.getInt(COUNT_KEY, 0);

        getWindow().setStatusBarColor(Color.rgb(245, 247, 250));
        getWindow().setNavigationBarColor(Color.rgb(245, 247, 250));
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            getWindow().getDecorView().setSystemUiVisibility(
                    View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR
                            | View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR);
        }

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER);
        root.setBackgroundColor(Color.rgb(245, 247, 250));
        applySystemBarInsets(root);

        TextView title = new TextView(this);
        title.setText("Mi Contador");
        title.setTextColor(Color.rgb(28, 39, 56));
        title.setTextSize(30);
        title.setGravity(Gravity.CENTER);
        title.setTypeface(null, android.graphics.Typeface.BOLD);
        root.addView(title, matchWrap());

        TextView subtitle = new TextView(this);
        subtitle.setText("Un contador simple que funciona sin Internet");
        subtitle.setTextColor(Color.rgb(93, 105, 122));
        subtitle.setTextSize(15);
        subtitle.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams subtitleParams = matchWrap();
        subtitleParams.topMargin = dp(10);
        root.addView(subtitle, subtitleParams);

        countView = new TextView(this);
        countView.setTextColor(Color.rgb(31, 82, 145));
        countView.setTextSize(76);
        countView.setGravity(Gravity.CENTER);
        countView.setTypeface(null, android.graphics.Typeface.BOLD);
        LinearLayout.LayoutParams countParams = matchWrap();
        countParams.topMargin = dp(44);
        countParams.bottomMargin = dp(36);
        root.addView(countView, countParams);

        LinearLayout actions = new LinearLayout(this);
        actions.setOrientation(LinearLayout.HORIZONTAL);
        actions.setGravity(Gravity.CENTER);
        root.addView(actions, new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, dp(58)));

        Button subtractButton = new Button(this);
        subtractButton.setText("− 1");
        actions.addView(subtractButton, actionParams());
        subtractButton.setOnClickListener(view -> changeCount(false));

        Button addButton = new Button(this);
        addButton.setText("+ 1");
        actions.addView(addButton, actionParams());
        addButton.setOnClickListener(view -> changeCount(true));

        Button resetButton = new Button(this);
        resetButton.setText("Reiniciar");
        LinearLayout.LayoutParams resetParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, dp(52));
        resetParams.topMargin = dp(18);
        root.addView(resetButton, resetParams);
        resetButton.setOnClickListener(view -> {
            count = 0;
            saveAndRender();
        });

        TextView footer = new TextView(this);
        footer.setText("El valor queda guardado en este celular.");
        footer.setTextColor(Color.rgb(110, 120, 136));
        footer.setTextSize(13);
        footer.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams footerParams = matchWrap();
        footerParams.topMargin = dp(28);
        root.addView(footer, footerParams);

        setContentView(root);
        render();
    }

    private void changeCount(boolean add) {
        count = add ? CounterLogic.increment(count) : CounterLogic.decrement(count);
        saveAndRender();
    }

    private void saveAndRender() {
        preferences.edit().putInt(COUNT_KEY, count).apply();
        render();
    }

    private void render() {
        countView.setText(String.valueOf(count));
        countView.setContentDescription("Contador: " + count);
    }

    private void applySystemBarInsets(View view) {
        final int base = dp(24);
        view.setPadding(base, base, base, base);
        view.setOnApplyWindowInsetsListener((target, insets) -> {
            int left = 0;
            int top = 0;
            int right = 0;
            int bottom = 0;
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
                Insets bars = insets.getInsets(WindowInsets.Type.systemBars());
                left = bars.left;
                top = bars.top;
                right = bars.right;
                bottom = bars.bottom;
            } else {
                left = insets.getSystemWindowInsetLeft();
                top = insets.getSystemWindowInsetTop();
                right = insets.getSystemWindowInsetRight();
                bottom = insets.getSystemWindowInsetBottom();
            }
            target.setPadding(base + left, base + top, base + right, base + bottom);
            return insets;
        });
        view.requestApplyInsets();
    }

    private LinearLayout.LayoutParams actionParams() {
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                0, LinearLayout.LayoutParams.MATCH_PARENT, 1f);
        params.setMargins(dp(5), 0, dp(5), 0);
        return params;
    }

    private LinearLayout.LayoutParams matchWrap() {
        return new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT);
    }

    private int dp(int value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }
}
