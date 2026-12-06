package com.inmobi.media;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.datetime.internal.DateCalculationsKt;

/* JADX INFO: loaded from: classes13.dex */
public abstract class Vn {
    public static final int a(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        try {
            List listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{":", "."}, false, 4, 2, (Object) null);
            int i = Integer.parseInt((String) listSplit$default.get(0));
            int i2 = Integer.parseInt((String) listSplit$default.get(1));
            return (((i2 * 60) + (i * DateCalculationsKt.SECONDS_PER_HOUR) + Integer.parseInt((String) listSplit$default.get(2))) * 1000) + (listSplit$default.size() == 4 ? Integer.parseInt((String) listSplit$default.get(3)) : 0);
        } catch (Exception unused) {
            return -1;
        }
    }

    public static final List a(String trackerType, ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(trackerType, "trackerType");
        if (arrayList == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (Intrinsics.areEqual(((C4949wf) obj).b, trackerType)) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(((C4949wf) it.next()).f6797a);
        }
        return arrayList3;
    }
}
