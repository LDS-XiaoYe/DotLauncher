package dev.dotshortcut.launch;

import android.app.Activity;
import android.app.ActivityOptions;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.widget.Toast;

public final class LaunchActivity extends Activity {
    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        if (Build.VERSION.SDK_INT >= 34) {
            overrideActivityTransition(OVERRIDE_TRANSITION_OPEN, 0, 0);
            overrideActivityTransition(OVERRIDE_TRANSITION_CLOSE, 0, 0);
        } else {
            overridePendingTransition(0, 0);
        }
        try {
            Intent open = new Intent(Intent.ACTION_VIEW, Uri.parse("https://chatgpt.com/dots"));
            open.setPackage("com.openai.chatgpt");
            open.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_NO_ANIMATION);
            startActivity(open, ActivityOptions.makeCustomAnimation(this, 0, 0).toBundle());
        } catch (ActivityNotFoundException | SecurityException e) {
            Toast.makeText(this, "无法打开 Dot，请安装或更新 ChatGPT", Toast.LENGTH_LONG).show();
        } finally {
            finish();
            if (Build.VERSION.SDK_INT < 34) {
                overridePendingTransition(0, 0);
            }
        }
    }
}
