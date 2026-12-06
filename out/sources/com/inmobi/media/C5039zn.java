package com.inmobi.media;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: com.inmobi.media.zn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C5039zn {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final H f6868a;

    public C5039zn(H adContext) {
        Intrinsics.checkNotNullParameter(adContext, "adContext");
        this.f6868a = adContext;
    }

    public static void a(HashMap macros, List nativeTrackers, Z9 z9) {
        Intrinsics.checkNotNullParameter(macros, "macros");
        Intrinsics.checkNotNullParameter(nativeTrackers, "nativeTrackers");
        ArrayList arrayList = new ArrayList();
        for (Object obj : nativeTrackers) {
            if (Intrinsics.areEqual(((C4949wf) obj).b, "error")) {
                arrayList.add(obj);
            }
        }
        ArrayList<String> arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = ((C4949wf) it.next()).f6797a;
            Intrinsics.checkNotNullParameter(str, "<this>");
            Intrinsics.checkNotNullParameter(macros, "macros");
            String strReplace$default = str;
            for (Map.Entry entry : macros.entrySet()) {
                strReplace$default = StringsKt.replace$default(strReplace$default, (String) entry.getKey(), (String) entry.getValue(), false, 4, (Object) null);
            }
            arrayList2.add(strReplace$default);
        }
        for (String url : arrayList2) {
            X3 x3 = X3.f6258a;
            Sh priority = Sh.b;
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(priority, "priority");
            Vh.a(priority, new O3(url, z9, null));
        }
    }
}
