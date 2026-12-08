package com.dual.launcher;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.*;
import java.util.List;

public class MainActivity extends Activity {
    // பாஸ்வேர்டுகள்: சாதாரண மோடு = 1234, ரகசிய புதிய போன் மோடு = 0000
    private final String NORMAL_PASS = "1234";
    private final String SECRET_PASS = "0000";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        showLockScreen();
    }

    private void showLockScreen() {
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(60, 200, 60, 60);
        layout.setBackgroundColor(Color.parseColor("#121212"));

        TextView title = new TextView(this);
        title.setText("Enter Password\n(Normal: 1234 | Secret: 0000)");
        title.setTextColor(Color.WHITE);
        title.setTextSize(20);
        layout.addView(title);

        EditText input = new EditText(this);
        input.setHint("Password");
        input.setTextColor(Color.WHITE);
        input.setHintTextColor(Color.GRAY);
        layout.addView(input);

        Button btn = new Button(this);
        btn.setText("Unlock");
        layout.addView(btn);

        btn.setOnClickListener(v -> {
            String pass = input.getText().toString();
            if (pass.equals(NORMAL_PASS)) {
                showNormalHome();
            } else if (pass.equals(SECRET_PASS)) {
                showFakeNewPhoneHome();
            } else {
                Toast.makeText(this, "Wrong Password!", Toast.LENGTH_SHORT).show();
            }
        });
        setContentView(layout);
    }

    // 1. சாதாரண போன் மோடு (அனைத்து உண்மையான ஆப்களும் தெரியும்)
    private void showNormalHome() {
        ScrollView scroll = new ScrollView(this);
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(40, 40, 40, 40);

        Button lockBtn = new Button(this);
        lockBtn.setText("🔒 Lock Phone");
        lockBtn.setOnClickListener(v -> showLockScreen());
        layout.addView(lockBtn);

        PackageManager pm = getPackageManager();
        Intent mainIntent = new Intent(Intent.ACTION_MAIN, null);
        mainIntent.addCategory(Intent.CATEGORY_LAUNCHER);
        List<ResolveInfo> apps = pm.queryIntentActivities(mainIntent, 0);

        for (ResolveInfo app : apps) {
            String pkg = app.activityInfo.packageName;
            if (!pkg.equals(getPackageName())) {
                Button appBtn = new Button(this);
                appBtn.setText(app.loadLabel(pm));
                appBtn.setOnClickListener(v -> {
                    Intent launch = pm.getLaunchIntentForPackage(pkg);
                    if (launch != null) startActivity(launch);
                });
                layout.addView(appBtn);
            }
        }
        scroll.addView(layout);
        setContentView(scroll);
    }

    // 2. ரகசிய மோடு (புதிய போன் போல காலியான Call List & Gallery)
    private void showFakeNewPhoneHome() {
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(50, 100, 50, 50);
        layout.setBackgroundColor(Color.parseColor("#E8F0FE"));

        TextView header = new TextView(this);
        header.setText("Welcome to Android (New Setup)");
        header.setTextSize(22);
        header.setPadding(0, 0, 0, 50);
        layout.addView(header);

        Button phoneBtn = new Button(this);
        phoneBtn.setText("📞 Phone (Call List)");
        phoneBtn.setOnClickListener(v -> startActivity(new Intent(this, FakeDialerActivity.class)));
        layout.addView(phoneBtn);

        Button galleryBtn = new Button(this);
        galleryBtn.setText("🖼️ Gallery (Photos)");
        galleryBtn.setOnClickListener(v -> startActivity(new Intent(this, FakeGalleryActivity.class)));
        layout.addView(galleryBtn);

        Button lockBtn = new Button(this);
        lockBtn.setText("🔒 Lock Screen");
        lockBtn.setOnClickListener(v -> showLockScreen());
        layout.addView(lockBtn);

        setContentView(layout);
    }

    @Override
    public void onBackPressed() {
        // Back பட்டன் அழுத்தினால் வெளியே செல்லாமல் தடுக்கும்
    }
}
