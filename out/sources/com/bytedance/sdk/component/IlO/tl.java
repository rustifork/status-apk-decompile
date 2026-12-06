package com.bytedance.sdk.component.IlO;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Base64;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;

/* JADX INFO: loaded from: classes9.dex */
public class tl extends IlO {
    static final /* synthetic */ boolean NV = true;
    protected WebView DmF;
    protected String lEW;

    @Override // com.bytedance.sdk.component.IlO.IlO
    protected Context IlO(NV nv) {
        if (nv.Cc != null) {
            return nv.Cc;
        }
        if (nv.IlO != null) {
            return nv.IlO.getContext();
        }
        throw new IllegalStateException("WebView cannot be null!");
    }

    @Override // com.bytedance.sdk.component.IlO.IlO
    protected String IlO() {
        return this.DmF.getUrl();
    }

    @Override // com.bytedance.sdk.component.IlO.IlO
    protected void MY(NV nv) {
        this.DmF = nv.IlO;
        this.lEW = nv.EO;
        if (nv.bWL) {
            return;
        }
        EO();
    }

    protected void EO() {
        if (!NV && this.DmF == null) {
            throw new AssertionError();
        }
        this.DmF.addJavascriptInterface(this, this.lEW);
    }

    @Override // com.bytedance.sdk.component.IlO.IlO
    @JavascriptInterface
    public void invokeMethod(String str) {
        super.invokeMethod(str);
    }

    @Override // com.bytedance.sdk.component.IlO.IlO
    protected void MY() {
        super.MY();
        tV();
    }

    protected void tV() {
        this.DmF.removeJavascriptInterface(this.lEW);
    }

    @Override // com.bytedance.sdk.component.IlO.IlO
    protected void IlO(String str, zPa zpa) {
        if (zpa != null && !TextUtils.isEmpty(zpa.lEW)) {
            String str2 = zpa.lEW;
            IlO(str, String.format("javascript:(function(){   const iframe = document.querySelector(atob('%s'));   if (iframe && iframe.contentWindow) {        iframe.contentWindow.postMessage(%s, atob('%s'));   }})()", Base64.encodeToString(String.format("iframe[src=\"%s\"", str2).getBytes(), 2), str, Base64.encodeToString(str2.getBytes(), 2)));
            return;
        }
        super.IlO(str, zpa);
    }

    @Override // com.bytedance.sdk.component.IlO.IlO
    protected void IlO(String str) {
        IlO(str, "javascript:" + this.lEW + "._handleMessageFromToutiao(" + str + ")");
    }

    private void IlO(String str, final String str2) {
        if (this.vCE || TextUtils.isEmpty(str2)) {
            return;
        }
        Runnable runnable = new Runnable() { // from class: com.bytedance.sdk.component.IlO.tl.1
            @Override // java.lang.Runnable
            public void run() {
                if (tl.this.vCE) {
                    return;
                }
                try {
                    tl.this.DmF.evaluateJavascript(str2, null);
                } catch (Throwable unused) {
                }
            }
        };
        if (Looper.myLooper() != Looper.getMainLooper()) {
            this.tV.post(runnable);
        } else {
            runnable.run();
        }
    }
}
