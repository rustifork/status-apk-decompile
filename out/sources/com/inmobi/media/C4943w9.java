package com.inmobi.media;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ObservableProperty;
import kotlin.reflect.KProperty;

/* JADX INFO: renamed from: com.inmobi.media.w9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4943w9 extends ObservableProperty {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C4970x9 f6791a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4943w9(Hg hg, C4970x9 c4970x9) {
        super(hg);
        this.f6791a = c4970x9;
    }

    @Override // kotlin.properties.ObservableProperty
    public final void afterChange(KProperty property, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter(property, "property");
        Hg hg = (Hg) obj2;
        if (Ig.a((Hg) obj) == Ig.a(hg)) {
            return;
        }
        Iterator it = this.f6791a.b.iterator();
        while (it.hasNext()) {
            ((Kg) it.next()).a(hg);
        }
    }
}
