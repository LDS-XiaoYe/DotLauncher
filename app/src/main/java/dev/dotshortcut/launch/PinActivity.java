package dev.dotshortcut.launch;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Intent;
import android.content.DialogInterface;
import android.content.pm.ShortcutInfo;
import android.content.pm.ShortcutManager;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.widget.Toast;

public final class PinActivity extends Activity {
    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        new AlertDialog.Builder(this)
            .setTitle("添加 Dot 直达图标")
            .setMessage("由系统桌面直接启动 ChatGPT 的 Dot 链接，跳过中间 Activity。添加后请使用新的桌面图标。")
            .setPositiveButton("添加", new DialogInterface.OnClickListener() { public void onClick(DialogInterface dialog, int which) { pin(); } })
            .setNegativeButton("取消", new DialogInterface.OnClickListener() { public void onClick(DialogInterface dialog, int which) { finish(); } })
            .setOnCancelListener(new DialogInterface.OnCancelListener() { public void onCancel(DialogInterface dialog) { finish(); } })
            .show();
    }

    private void pin() {
        if (Build.VERSION.SDK_INT < 26) {
            Toast.makeText(this, "系统暂不支持固定快捷方式", Toast.LENGTH_LONG).show();
            finish();
            return;
        }
        try {
            ShortcutManager manager = getSystemService(ShortcutManager.class);
            Intent direct = new Intent(Intent.ACTION_VIEW, Uri.parse("https://chatgpt.com/dots"));
            direct.setPackage("com.openai.chatgpt");
            direct.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_NO_ANIMATION);
            ShortcutInfo info = new ShortcutInfo.Builder(this, "dot_direct_v1")
                .setShortLabel("Dot")
                .setLongLabel("Dot 直达")
                .setIcon(Icon.createWithResource(this, R.mipmap.ic_launcher))
                .setIntent(direct)
                .build();
            if (manager != null && manager.isRequestPinShortcutSupported()) {
                if (!manager.requestPinShortcut(info, null)) {
                    Toast.makeText(this, "桌面未接受添加请求", Toast.LENGTH_LONG).show();
                }
            } else if (manager != null) {
                manager.addDynamicShortcuts(java.util.Collections.singletonList(info));
                Toast.makeText(this, "请长按 Dot 应用，拖动新的 Dot 直达快捷方式到桌面", Toast.LENGTH_LONG).show();
            } else {
                Toast.makeText(this, "当前桌面不支持快捷方式", Toast.LENGTH_LONG).show();
            }
        } catch (RuntimeException e) {
            Toast.makeText(this, "当前桌面无法添加直达图标", Toast.LENGTH_LONG).show();
        } finally {
            finish();
        }
    }
}
