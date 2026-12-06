package com.ironsource.adqualitysdk.sdk.i;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebView;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.n0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C5074n0 extends AbstractC1162 {

    /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
    public static final String f501 = StringFog.decrypt("JISSnGejTagTg5OHQ7U=\n", "cu336ybHPuA=\n");

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    public C5072m0 f503;

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    public Class f504;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    public final C5064i0 f507;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public C0632 f509;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final WeakHashMap f510 = new WeakHashMap();

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    public final WeakHashMap f506 = new WeakHashMap();

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    public final WeakHashMap f505 = new WeakHashMap();

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    public final ArrayList f502 = new ArrayList();

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public final ViewOnLayoutChangeListenerC5062h0 f508 = new ViewOnLayoutChangeListenerC5062h0(this);

    public C5074n0(JSONObject jSONObject, C0632 c0632) {
        this.f503 = new C5072m0();
        this.f503 = new C5072m0(jSONObject);
        this.f509 = c0632;
        C5064i0 c5064i0 = new C5064i0(this);
        this.f507 = c5064i0;
        C0896.m11050().m11052(c5064i0);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0158 A[SYNTHETIC] */
    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m10821(C5074n0 c5074n0, ArrayList arrayList) {
        C1143 c1143;
        C1212 c1212;
        C0903 c0903;
        c5074n0.getClass();
        for (int i = 0; i < arrayList.size(); i++) {
            View view = (View) arrayList.get(i);
            C5072m0 c5072m0 = c5074n0.f503;
            if (c5074n0.f509 != null) {
                List<String> list = c5072m0.f479;
                if (list == null || list.isEmpty()) {
                    C0632 c0632 = c5074n0.f509;
                    c1143 = c0632.f1612;
                    c1212 = c0632.f1611;
                    c0903 = c1212.f3720;
                    if (!c1143.m11251(c0903, c0903.f2477, c1212, Collections.singletonList(view)).m11168()) {
                        if (!c5072m0.f488) {
                            ArrayList<WebView> arrayList2 = new ArrayList();
                            AbstractC5076o0.m10833(view, WebView.class, null, false, c5072m0.f486, c5072m0.f482, c5072m0.f480, arrayList2);
                            if (view instanceof WebView) {
                                arrayList2.add((WebView) view);
                            }
                            for (WebView webView : arrayList2) {
                                if (c5074n0.f506.get(webView) == null && webView.getClass().getName().startsWith(c5072m0.f492)) {
                                    N0 n0 = new N0();
                                    c5074n0.f510.put(webView, n0);
                                    String str = c5072m0.f491;
                                    List listAsList = TextUtils.isEmpty(c5072m0.f489) ? null : Arrays.asList(c5072m0.f489.split(StringFog.decrypt("Ug==\n", "fou8/vpvCnE=\n")));
                                    boolean z = c5072m0.f485;
                                    boolean z2 = c5072m0.f490;
                                    boolean z3 = c5072m0.f484;
                                    n0.f276 = z;
                                    n0.f272 = new V0(str, z3);
                                    n0.f275 = z2;
                                    n0.f278 = listAsList;
                                    n0.f3423 = new C5070l0(c5074n0);
                                    n0.m10769(webView);
                                    n0.f277 = Integer.toHexString(webView.hashCode());
                                    c5074n0.f506.put(webView, c5074n0);
                                }
                            }
                        } else if (((C5074n0) c5074n0.f506.get(view)) == null) {
                            c5074n0.f506.put(view, c5074n0);
                            c5074n0.mo10766(new JSONObject(), view, null);
                        } else if (c5072m0.f487) {
                            c5074n0.mo10766(new JSONObject(), view, null);
                        }
                    }
                } else {
                    String name = view.getClass().getPackage().getName();
                    for (String strJoin : list) {
                        if (TextUtils.isEmpty(strJoin)) {
                            strJoin = null;
                        } else {
                            List listAsList2 = Arrays.asList(strJoin.split(StringFog.decrypt("dbVA\n", "LpsdX+I7s6E=\n")));
                            if (listAsList2.size() > 3) {
                                strJoin = TextUtils.join(StringFog.decrypt("hw==\n", "qUWrUNn/Np0=\n"), listAsList2.subList(0, 3));
                            }
                        }
                        if (!TextUtils.isEmpty(strJoin) && name.startsWith(strJoin)) {
                            C0632 c06322 = c5074n0.f509;
                            c1143 = c06322.f1612;
                            c1212 = c06322.f1611;
                            c0903 = c1212.f3720;
                            if (!c1143.m11251(c0903, c0903.f2477, c1212, Collections.singletonList(view)).m11168()) {
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final void m10822(View view) {
        Activity activityM10834;
        try {
            if (this.f504 == null) {
                this.f504 = Class.forName(this.f503.f493);
            }
            Activity activityMo11301 = AbstractC1240.m11298().mo11301();
            if (activityMo11301 == null) {
                return;
            }
            if (this.f503.f481.isEmpty() || (activityM10834 = AbstractC5076o0.m10834(view)) == null || !this.f503.f481.contains(activityM10834.getClass().getName())) {
                AbstractC5073n.m10819(new C5068k0(this, activityMo11301, view));
            }
        } catch (Throwable th) {
            AbstractC0522.m10901(f501, StringFog.decrypt("wWpoJfzCIUPwbHMk6cIlSuVraWo=\n", "hBgaSo7iRiY=\n") + this.f503.f493 + StringFog.decrypt("O+37\n", "G8DbWNuyrzk=\n") + th.getLocalizedMessage());
            m10823();
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC1162
    /* JADX INFO: renamed from: ﾒ */
    public final /* bridge */ /* synthetic */ String mo10768(Object obj) {
        return null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final void m10823() {
        this.f3423 = null;
        C0896.m11050().m11051(this.f507);
        HashSet hashSet = new HashSet(this.f505.keySet());
        this.f505.clear();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((View) it.next()).removeOnLayoutChangeListener(this.f508);
        }
    }
}
