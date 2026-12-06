package com.inmobi.media;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public final class P1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final B1 f6085a;
    public final LinkedHashMap b;
    public final Set c;
    public volatile Map d;

    public P1(B1 stateStore) {
        Intrinsics.checkNotNullParameter(stateStore, "stateStore");
        this.f6085a = stateStore;
        this.b = new LinkedHashMap();
        Set setNewSetFromMap = Collections.newSetFromMap(new WeakHashMap());
        Intrinsics.checkNotNullExpressionValue(setNewSetFromMap, "newSetFromMap(...)");
        this.c = setNewSetFromMap;
        this.d = MapsKt.emptyMap();
    }
}
