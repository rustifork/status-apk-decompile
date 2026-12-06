package com.inmobi.media;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* JADX INFO: renamed from: com.inmobi.media.rj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4814rj implements O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Ej f6690a;

    public C4814rj(Ej ej) {
        this.f6690a = ej;
    }

    public final void a(C4462f7 metrics) {
        Intrinsics.checkNotNullParameter(metrics, "metrics");
        Ej ej = this.f6690a;
        float f = metrics.f6428a;
        C4490g7 c4490g7 = metrics.b;
        Object jSONArray = "null";
        String strA = c4490g7 != null ? AbstractC4518h7.a(c4490g7) : "null";
        ArrayList arrayList = metrics.c;
        if (arrayList != null) {
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(AbstractC4518h7.a((C4490g7) it.next()));
            }
            jSONArray = new JSONArray((Collection) arrayList2);
        }
        ej.h("window.mraidview.broadcastEvent('exposureChange', " + f + ", " + strA + ", " + jSONArray + ");");
    }
}
