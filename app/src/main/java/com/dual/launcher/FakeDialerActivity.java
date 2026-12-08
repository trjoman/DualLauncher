package com.dual.launcher;
import android.app.Activity;
import android.os.Bundle;
import android.widget.TextView;

public class FakeDialerActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        TextView tv = new TextView(this);
        tv.setText("\n\n   📞 Recent Calls\n\n   No call history found.\n   (New Phone)");
        tv.setTextSize(20);
        setContentView(tv);
    }
}
