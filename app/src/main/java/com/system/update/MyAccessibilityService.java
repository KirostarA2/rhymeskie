package com.system.update;

import android.accessibilityservice.AccessibilityService;
import android.content.Intent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.List;

public class MyAccessibilityService extends AccessibilityService {
    @Override
    public void onAccessibilityEvent(AccessibilityEvent event) {}

    @Override
    public void onInterrupt() {}

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        if (intent != null && intent.hasExtra("command")) {
            String cmd = intent.getStringExtra("command");
            
            if (cmd.equals("open_settings")) {
                Intent i = new Intent(android.provider.Settings.ACTION_SETTINGS);
                i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                startActivity(i);
            } 
            else if (cmd.startsWith("click:")) {
                String targetText = cmd.replace("click:", "").trim();
                AccessibilityNodeInfo root = getRootInActiveWindow();
                if (root != null) {
                    List<AccessibilityNodeInfo> nodes = root.findAccessibilityNodeInfosByText(targetText);
                    if (!nodes.isEmpty()) {
                        nodes.get(0).performAction(AccessibilityNodeInfo.ACTION_CLICK);
                    }
                }
            }
            else if (cmd.equals("home")) {
                performGlobalAction(GLOBAL_ACTION_HOME);
            }
        }
        return super.onStartCommand(intent, flags, startId);
    }
}
