package com.bytedance.sdk.component.adexpress.Cc;

import android.webkit.JavascriptInterface;
import com.bytedance.sdk.component.IlO.tl;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes9.dex */
public class tV {
    private WeakReference<tl> IlO;

    public tV(tl tlVar) {
        this.IlO = new WeakReference<>(tlVar);
    }

    public void IlO(tl tlVar) {
        this.IlO = new WeakReference<>(tlVar);
    }

    @JavascriptInterface
    public void invokeMethod(String str) {
        WeakReference<tl> weakReference = this.IlO;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.IlO.get().invokeMethod(str);
    }
}
