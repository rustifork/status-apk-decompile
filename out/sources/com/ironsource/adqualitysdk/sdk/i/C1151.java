package com.ironsource.adqualitysdk.sdk.i;

import android.text.TextUtils;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.PriorityQueue;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ぃ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1151 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C0962 f3412;

    public C1151(C0962 c0962) {
        this.f3412 = c0962;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final void m11255(ArrayList arrayList) {
        JSONObject jSONObject;
        C0852 c0852;
        try {
            if (arrayList.isEmpty()) {
                C0962.m11126(this.f3412);
                return;
            }
            PriorityQueue priorityQueue = new PriorityQueue();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                priorityQueue.add(new C0959((C1340) it.next()));
            }
            ArrayList arrayList2 = new ArrayList();
            for (C0959 c0959 = (C0959) priorityQueue.poll(); c0959 != null; c0959 = (C0959) priorityQueue.poll()) {
                C0962 c0962 = this.f3412;
                c0962.getClass();
                AbstractC1094 abstractC1094M11178 = AbstractC1094.m11178();
                synchronized (c0959) {
                    jSONObject = c0959.f2636.f4036;
                }
                String strOptString = jSONObject.optString(StringFog.decrypt("twBIHA==\n", "x2wvcsWGGxI=\n"));
                String str = c0962.f2645;
                C1095 c1095 = (C1095) abstractC1094M11178;
                if (strOptString != null) {
                    c0852 = (C0852) c1095.mo11194().get(strOptString);
                } else {
                    c1095.getClass();
                    c0852 = null;
                }
                if (c0852 == null || !c0852.m11039(str)) {
                    if (TextUtils.isEmpty(c0959.m11120())) {
                        c0959.m11125(this.f3412.f2656.f1231.m10776());
                    }
                    arrayList2.add(c0959);
                } else {
                    C1271 c1271 = this.f3412.f2657;
                    C1340 c1340 = c0959.f2636;
                    c1271.getClass();
                    C0982.m11152().post(new C1275(c1271, c1340));
                }
            }
            if (arrayList2.isEmpty()) {
                return;
            }
            C0962.m11128(this.f3412, arrayList2, new C1157(this));
        } catch (Exception unused) {
            C0962.m11126(this.f3412);
        }
    }
}
