package com.bytedance.sdk.component.IlO;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.WebView;
import com.bytedance.sdk.component.IlO.EV;
import com.revenuecat.purchases.common.diagnostics.DiagnosticsTracker;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes9.dex */
public class NV {
    boolean Bc;
    Context Cc;
    hp DmF;
    WebView IlO;
    IlO MY;
    bWL NV;
    boolean bWL;
    boolean ea;
    boolean lEW;
    lEW tV;
    boolean vCE;
    EV.IlO zPa;
    String EO = "IESJSBridge";
    String EV = DiagnosticsTracker.HOST_KEY;
    final Set<String> rp = new LinkedHashSet();
    final Set<String> hp = new LinkedHashSet();

    NV(WebView webView) {
        this.IlO = webView;
    }

    NV() {
    }

    public NV IlO(IlO ilO) {
        this.MY = ilO;
        return this;
    }

    public NV IlO(String str) {
        this.EO = str;
        return this;
    }

    public NV IlO(rp rpVar) {
        this.tV = lEW.IlO(rpVar);
        return this;
    }

    public NV IlO(boolean z) {
        this.vCE = z;
        return this;
    }

    public NV MY(boolean z) {
        this.Bc = z;
        return this;
    }

    public NV IlO() {
        this.ea = true;
        return this;
    }

    public cl MY() {
        EO();
        return new cl(this);
    }

    private void EO() {
        if ((this.IlO == null && !this.bWL && this.MY == null) || ((TextUtils.isEmpty(this.EO) && this.IlO != null) || this.tV == null)) {
            throw new IllegalArgumentException("Requested arguments aren't set properly when building JsBridge.");
        }
    }
}
