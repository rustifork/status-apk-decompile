package com.moloco.sdk.internal.ortb;

import com.moloco.sdk.internal.ortb.model.C5107e;
import com.moloco.sdk.internal.ortb.model.C5109g;
import com.moloco.sdk.internal.ortb.model.E;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: loaded from: classes14.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Regex f8716a = new Regex("\\$\\{AUCTION_PRICE\\}");

    public static final C5109g a(C5109g c5109g) {
        Intrinsics.checkNotNullParameter(c5109g, "<this>");
        List<E> listB = c5109g.b();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listB, 10));
        Iterator<T> it = listB.iterator();
        while (it.hasNext()) {
            List<C5107e> listB2 = ((E) it.next()).b();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listB2, 10));
            for (C5107e c5107e : listB2) {
                float fM = c5107e.getPrice();
                String strG = c5107e.getCrid();
                String strA = a(c5107e.getAdm(), Float.valueOf(fM));
                String strE = c5107e.getBurl();
                arrayList2.add(new C5107e(strA, fM, strE != null ? a(strE, Float.valueOf(fM)) : null, c5107e.getExt(), strG, c5107e.getBundle(), c5107e.getW(), c5107e.getH()));
            }
            arrayList.add(new E(arrayList2));
        }
        return new C5109g(arrayList);
    }

    public static final String a(String str, Float f) {
        String string;
        Intrinsics.checkNotNullParameter(str, "<this>");
        Regex regex = f8716a;
        if (f == null || (string = f.toString()) == null) {
            string = "";
        }
        return regex.replace(str, string);
    }
}
