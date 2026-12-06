package com.inmobi.media;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: com.inmobi.media.yc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC5000yc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Lazy f6838a = LazyKt.lazy(new Function0() { // from class: com.inmobi.media.yc$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AbstractC5000yc.a();
        }
    });

    public static final C4973xc a() {
        return new C4973xc(T9.b());
    }
}
