package com.dual.launcher;
import android.app.Activity;
import android.os.Bundle;
import android.widget.TextView;

public class FakeGalleryActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        TextView tv = new TextView(this);
        tv.setText("\n\n   🖼️ Gallery\n\n   0 Photos, 0 Videos\n   Your gallery is empty.");
        tv.setTextSize(20);
        setContentView(tv);
    }
}
