package com.naveed.adskipper;

import android.accessibilityservice.AccessibilityService;
import android.os.SystemClock;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

public class SkipService extends AccessibilityService {

    private static final String SKIP_BUTTON_ID = "com.google.android.youtube:id/skip_ad_button";

    private static final Set<String> SKIP_LABELS = new HashSet<>(Arrays.asList(
            "skip", "skip ad", "skip ads", "skip ad >", "skip ads >"
    ));

    private long lastClickTime = 0;

    @Override
    public void onAccessibilityEvent(AccessibilityEvent event) {
        if (event == null) return;

        long now = SystemClock.uptimeMillis();
        if (now - lastClickTime < 800) return;

        AccessibilityNodeInfo root = getRootInActiveWindow();
        if (root == null) return;

        AccessibilityNodeInfo target = findSkipButton(root);
        if (target != null && clickNode(target)) {
            lastClickTime = now;
        }
    }

    private AccessibilityNodeInfo findSkipButton(AccessibilityNodeInfo root) {
        List<AccessibilityNodeInfo> byId = root.findAccessibilityNodeInfosByViewId(SKIP_BUTTON_ID);
        if (byId != null) {
            for (AccessibilityNodeInfo n : byId) {
                if (n.isVisibleToUser()) return n;
            }
        }

        List<AccessibilityNodeInfo> byText = root.findAccessibilityNodeInfosByText("Skip");
        if (byText != null) {
            for (AccessibilityNodeInfo n : byText) {
                if (n.isVisibleToUser() && matchesSkipLabel(n)) return n;
            }
        }
        return null;
    }

    private boolean matchesSkipLabel(AccessibilityNodeInfo n) {
        return isSkipLabel(n.getText()) || isSkipLabel(n.getContentDescription());
    }

    private boolean isSkipLabel(CharSequence cs) {
        if (cs == null) return false;
        String s = cs.toString().trim().toLowerCase(Locale.ROOT);
        return SKIP_LABELS.contains(s);
    }

    private boolean clickNode(AccessibilityNodeInfo node) {
        AccessibilityNodeInfo current = node;
        for (int i = 0; i < 5 && current != null; i++) {
            if (current.isClickable()) {
                return current.performAction(AccessibilityNodeInfo.ACTION_CLICK);
            }
            current = current.getParent();
        }
        return false;
    }

    @Override
    public void onInterrupt() {
    }
}
