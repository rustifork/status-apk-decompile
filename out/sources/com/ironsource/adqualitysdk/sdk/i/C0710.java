package com.ironsource.adqualitysdk.sdk.i;

import android.content.Context;
import android.os.Handler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ܪ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0710 extends AbstractRunnableC1109 {

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public final /* synthetic */ C0617 f1859;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final /* synthetic */ boolean f1860;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final /* synthetic */ Context f1861;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ boolean f1862;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ LinkedHashMap f1863;

    public C0710(C0617 c0617, LinkedHashMap linkedHashMap, boolean z, Context context, boolean z2) {
        this.f1859 = c0617;
        this.f1863 = linkedHashMap;
        this.f1862 = z;
        this.f1861 = context;
        this.f1860 = z2;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10758() {
        JSONObject jSONObject;
        C0530 c0530 = this.f1859.f1569;
        if (c0530 != null) {
            C0617 c0617 = this.f1859;
            LinkedHashMap linkedHashMap = this.f1863;
            boolean z = this.f1862;
            c0617.getClass();
            ArrayList<String> arrayList = new ArrayList(C0530.m10922(z));
            Iterator it = linkedHashMap.values().iterator();
            while (true) {
                String strMo10755 = null;
                if (!it.hasNext()) {
                    break;
                }
                List list = (List) it.next();
                if (list != null && !list.isEmpty() && list.get(0) != null) {
                    strMo10755 = ((AbstractC0464) list.get(0)).mo10755();
                }
                if (strMo10755 != null) {
                    arrayList.add(strMo10755);
                }
            }
            for (String str : arrayList) {
                c0530.f1255.put(str, new C0595(str));
            }
            Context context = this.f1861;
            if (c0530.f1254 == null) {
                c0530.f1254 = new C1202(new C0562(c0530), new C0543(c0530), new C0532(context.getApplicationContext()));
                AbstractC1094 abstractC1094M11178 = AbstractC1094.m11178();
                C1202 c1202 = c0530.f1254;
                C1095 c1095 = (C1095) abstractC1094M11178;
                long jM11108 = c1095.f3220.m11108();
                C0941 c0941 = c1095.f3220;
                synchronized (c0941) {
                    jSONObject = c0941.f2635;
                }
                int iOptInt = jSONObject.optInt(C0941.f2592, 0);
                boolean zMo11189 = abstractC1094M11178.mo11189();
                int iMo11193 = abstractC1094M11178.mo11193();
                boolean zMo11179 = abstractC1094M11178.mo11179();
                if (!c1202.f3672) {
                    c1202.f3672 = true;
                    c1202.f3669 = jM11108;
                    c1202.f3668 = iOptInt;
                    c1202.f3665 = zMo11189;
                    c1202.f3664 = iMo11193;
                    c1202.f3663 = zMo11179;
                    if (zMo11189) {
                        Handler handler = c1202.f3673;
                        if (handler != null) {
                            handler.removeCallbacksAndMessages(null);
                        }
                        Handler handler2 = c1202.f3673;
                        if (handler2 != null) {
                            handler2.postDelayed(new C1231(c1202), c1202.f3664);
                        }
                    }
                }
            }
            if (this.f1860) {
                c0530.f1251 = new ArrayList(C0530.m10922(this.f1862));
                c0530.f1252 = new C0847(c0530);
            }
        }
    }
}
