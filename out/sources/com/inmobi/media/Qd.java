package com.inmobi.media;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public abstract class Qd {
    public static final List a(Rd rd) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(rd, "<this>");
        C4984xn c4984xn = rd.f6139a;
        if (c4984xn != null) {
            ArrayList arrayList2 = c4984xn.b;
            ArrayList arrayList3 = new ArrayList();
            for (Object obj : arrayList2) {
                if (Intrinsics.areEqual(((C4949wf) obj).b, CampaignEx.JSON_NATIVE_VIDEO_CLICK)) {
                    arrayList3.add(obj);
                }
            }
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
            Iterator it = arrayList3.iterator();
            while (it.hasNext()) {
                arrayList.add(((C4949wf) it.next()).f6797a);
            }
        } else {
            arrayList = null;
        }
        return arrayList == null ? CollectionsKt.emptyList() : arrayList;
    }
}
