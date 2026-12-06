package com.ironsource.adqualitysdk.sdk.i;

import android.text.TextUtils;
import android.view.View;
import android.webkit.WebView;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.Τ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC0524 extends AbstractC1162 {

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public C0633 f1240;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public M0 f1241;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final WeakHashMap f1242 = new WeakHashMap();

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    public C0535 f1239 = new C0535();

    static {
        StringFog.decrypt("ZU2/UDVXDQxGVpJYDlURDU9doQ==\n", "IzjTPEY0f2k=\n");
    }

    public AbstractC0524(C0633 c0633) {
        this.f1240 = c0633;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final void m10914(Object obj) {
        JSONObject jSONObject = new JSONObject();
        Y0 y0 = m10915(obj).f274;
        mo10788(jSONObject, y0 != null ? (WebView) y0.f389.f291.get() : null, obj);
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC1162, com.ironsource.adqualitysdk.sdk.i.InterfaceC0709
    /* JADX INFO: renamed from: ｋ */
    public final void mo10766(JSONObject jSONObject, View view, Object obj) {
        mo10764(jSONObject, (WebView) view, obj);
    }

    /* JADX INFO: renamed from: ﾇ */
    public abstract View mo10810(Object obj);

    /* JADX INFO: renamed from: ﾇ */
    public abstract M0 mo10811();

    /* JADX INFO: renamed from: ﾇ */
    public abstract void mo10812(Object obj, ArrayList arrayList);

    /* JADX INFO: renamed from: ﾒ */
    public abstract InterfaceC0709 mo10813();

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final void m10917(JSONObject jSONObject, Object obj, String str) {
        C0535 c0535 = this.f1239;
        boolean z = c0535.f1356 && !TextUtils.isEmpty(c0535.f1359);
        M0 m0M10915 = m10915(obj);
        if (m0M10915 == null) {
            m0M10915 = mo10811();
            if (this.f1239.f1351) {
                this.f1242.put(obj, m0M10915);
            } else {
                this.f1241 = m0M10915;
            }
            m0M10915.f3423 = mo10813();
        }
        for (WebView webView : m0M10915.f273.keySet()) {
            webView.removeOnLayoutChangeListener(m0M10915);
            Y0 y0 = (Y0) m0M10915.f273.get(webView);
            Iterator it = m0M10915.f271.iterator();
            while (it.hasNext()) {
                y0.f388.remove((InterfaceC0451) it.next());
            }
        }
        m0M10915.f271.clear();
        m0M10915.f274 = null;
        m0M10915.f273.clear();
        C0535 c05352 = this.f1239;
        String str2 = c05352.f1359;
        List list = c05352.f1358;
        boolean z2 = c05352.f1353;
        boolean z3 = c05352.f1352;
        m0M10915.f276 = z;
        m0M10915.f272 = new V0(str2, z3);
        m0M10915.f275 = z2;
        m0M10915.f278 = list;
        m0M10915.f277 = str;
        if (!this.f1239.f1354) {
            super.mo10766(jSONObject, null, obj);
            return;
        }
        ArrayList arrayList = new ArrayList();
        mo10812(obj, arrayList);
        List arrayList2 = new ArrayList();
        C0633 c0633 = this.f1240;
        if (c0633 != null) {
            try {
                C1143 c1143 = c0633.f1615;
                C1212 c1212 = c0633.f1613;
                C0903 c0903 = c1212.f3720;
                arrayList2 = (List) c1143.m11251(c0903, c0903.f2477, c1212, Collections.singletonList(obj)).f3103;
            } catch (Exception unused) {
                AbstractC0522.m10901(StringFog.decrypt("JZqXE8pN/HI7lokI20bYZA==\n", "d//6fL4ovRY=\n"), StringFog.decrypt("5dARRIBEzQHU1gpFlUTdAcL0Ck6FF4oC0s0OCw==\n", "oKJjK/JkqmQ=\n") + c0633.f1614);
                arrayList2 = null;
            }
        }
        String str3 = AbstractC0401.f905;
        HashSet hashSet = new HashSet(arrayList);
        if (arrayList2 != null) {
            hashSet.addAll(arrayList2);
        }
        ArrayList arrayList3 = new ArrayList(hashSet);
        if (arrayList3.isEmpty() || this.f1239.f1355) {
            View viewMo10810 = mo10810(obj);
            if (viewMo10810 != null) {
                viewMo10810.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC0560(this, obj));
            }
            if (arrayList3.isEmpty()) {
                super.mo10766(jSONObject, null, obj);
                return;
            }
        }
        if (this.f1239.f1350) {
            AbstractC5073n.f500.post(new RunnableC0538(this, obj, arrayList3, jSONObject));
        } else {
            m10916(obj, arrayList3);
            super.mo10766(jSONObject, (WebView) arrayList3.get(0), obj);
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final M0 m10915(Object obj) {
        if (this.f1239.f1351) {
            return (M0) this.f1242.get(obj);
        }
        return this.f1241;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static void m10913(AbstractC0524 abstractC0524, JSONObject jSONObject, WebView webView, Object obj) {
        super.mo10766(jSONObject, webView, obj);
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final void m10916(Object obj, ArrayList arrayList) {
        M0 m0M10915 = m10915(obj);
        m0M10915.getClass();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            m0M10915.m10769((WebView) it.next());
        }
        if (this.f1239.f1357) {
            m10915(obj).f277 = Integer.toHexString(((WebView) arrayList.get(0)).hashCode());
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC1162
    /* JADX INFO: renamed from: ﾒ */
    public final String mo10768(Object obj) {
        return m10915(obj).f277;
    }
}
