package com.aira.assistant;

import android.accessibilityservice.AccessibilityService;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityServiceInfo;

public class AiraAccessibilityService extends AccessibilityService {

    @Override
    public void onServiceConnected() {
        super.onServiceConnected();

        AccessibilityServiceInfo info = new AccessibilityServiceInfo();
        info.eventTypes =
                AccessibilityEvent.TYPE_WINDOW_STATE_CHANGED;
        info.feedbackType =
                AccessibilityServiceInfo.FEEDBACK_GENERIC;
        info.flags =
                AccessibilityServiceInfo.FLAG_REPORT_VIEW_IDS;
        info.notificationTimeout = 100;

        setServiceInfo(info);
    }

    @Override
    public void onAccessibilityEvent(AccessibilityEvent event) {
        if (event == null) return;

        // AIRA ko screen par hone wale changes ki jaankari milegi.
    }

    @Override
    public void onInterrupt() {
        // Service interrupt hone par koi action nahi.
    }
}
