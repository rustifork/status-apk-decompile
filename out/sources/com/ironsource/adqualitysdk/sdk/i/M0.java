package com.ironsource.adqualitysdk.sdk.i;

import android.text.TextUtils;
import android.view.View;
import android.webkit.WebView;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
public abstract class M0 extends AbstractC1162 implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    public static final String f270 = StringFog.decrypt("fDctuE0tTPBPGi6AQCReww==\n", "K1JP7iRIO7E=\n");

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    public V0 f272;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    public Y0 f274;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    public boolean f275;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public boolean f276;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public String f277;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public List f278;

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    public final WeakHashMap f273 = new WeakHashMap();

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    public final ArrayList f271 = new ArrayList();

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static JSONObject m10763(M0 m0, String str) {
        m0.getClass();
        try {
            String strDecode = URLDecoder.decode(str, StringFog.decrypt("PwTACvM=\n", "alCGJ8scv+U=\n"));
            if (!TextUtils.isEmpty(strDecode)) {
                return new JSONObject(strDecode);
            }
        } catch (Exception e) {
            String str2 = f270;
            AbstractC0522.m10910(str2, str2, StringFog.decrypt("rWlSXUhsmV2cb0lcXWyaWZx6\n", "6BsgMjpM/jg=\n"), e, null, false);
        }
        return new JSONObject();
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        try {
            if (view instanceof WebView) {
                WebView webView = (WebView) view;
                if (this.f273.containsKey(webView)) {
                    m10765(webView);
                }
            }
        } catch (Throwable th) {
            AbstractC1303.m11318(f270, StringFog.decrypt("2A+CjRTGmKi9Ep6uB5+es+k+mIMIgZQ=\n", "nX3w4mbm8cY=\n"), th, false);
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC1162, com.ironsource.adqualitysdk.sdk.i.InterfaceC0709
    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final void mo10764(JSONObject jSONObject, View view, Object obj) {
        jSONObject.remove(AbstractC1232.f3801);
        super.mo10764(jSONObject, (WebView) view, obj);
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public abstract Object mo10767(WebView webView);

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final void m10765(WebView webView) {
        Y0 y0 = (Y0) this.f273.get(webView);
        if (this.f276 && y0.f389.f289) {
            if (!(i1.m10797(webView) instanceof P0)) {
                y0.m10774();
            }
            V0 v0 = this.f272;
            v0.getClass();
            try {
                AbstractC5073n.m10816(new U0(v0, webView));
            } catch (Exception e) {
                AbstractC0522.m10901(V0.f306, StringFog.decrypt("RS4nOiVfpaRqOTYhPhGr6movdSE4X7uvYgo8MCBF7A==\n", "AFxVVVd/zMo=\n") + e.getLocalizedMessage());
            }
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final void m10769(WebView webView) {
        if (webView == null || this.f273.containsKey(webView)) {
            return;
        }
        String strDecrypt = StringFog.decrypt("/nEZbjY3HEKw\n", "nxV6AlRcJm0=\n");
        WeakHashMap weakHashMap = Y0.f387;
        Y0 y0 = (Y0) weakHashMap.get(webView);
        if (y0 == null) {
            y0 = new Y0(webView, strDecrypt);
            weakHashMap.put(webView, y0);
        }
        if (this.f274 == null) {
            this.f274 = y0;
        }
        this.f273.put(webView, y0);
        L0 l0 = new L0(this);
        this.f271.add(l0);
        y0.f388.add(l0);
        m10765(webView);
        webView.addOnLayoutChangeListener(this);
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC1162
    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final String mo10768(Object obj) {
        return this.f277;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC1162, com.ironsource.adqualitysdk.sdk.i.InterfaceC0709
    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final void mo10766(JSONObject jSONObject, WebView webView, Object obj) {
        if (webView != null) {
            try {
                jSONObject.put(AbstractC1232.f3758, webView.getWindowToken() != null);
            } catch (JSONException unused) {
            }
        }
        super.mo10766(jSONObject, webView, obj);
    }
}
