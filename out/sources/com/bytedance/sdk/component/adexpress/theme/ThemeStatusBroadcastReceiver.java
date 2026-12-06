package com.bytedance.sdk.component.adexpress.theme;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes9.dex */
public class ThemeStatusBroadcastReceiver extends BroadcastReceiver {
    private WeakReference<IlO> IlO;

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        int intExtra = intent.getIntExtra("theme_status_change", 0);
        WeakReference<IlO> weakReference = this.IlO;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.IlO.get().onThemeChanged(intExtra);
    }

    public void IlO(IlO ilO) {
        this.IlO = new WeakReference<>(ilO);
    }
}
