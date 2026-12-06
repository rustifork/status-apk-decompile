package com.inmobi.media;

import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.IntrinsicsKt;

/* JADX INFO: renamed from: com.inmobi.media.m9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4663m9 implements InterfaceC4331ah {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C4691n9 f6572a;

    public C4663m9(C4691n9 c4691n9) {
        this.f6572a = c4691n9;
    }

    @Override // com.inmobi.media.InterfaceC4331ah
    public final Object a(C4388ch c4388ch, C4500gh c4500gh) {
        WeakReference weakReference = (WeakReference) this.f6572a.b.get(c4388ch.f6375a.h);
        InterfaceC4728oh interfaceC4728oh = weakReference != null ? (InterfaceC4728oh) weakReference.get() : null;
        if (!AbstractC4584jh.a(c4388ch)) {
            Object objA = this.f6572a.a(c4388ch, interfaceC4728oh, c4500gh);
            return objA == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objA : Unit.INSTANCE;
        }
        C4691n9 c4691n9 = this.f6572a;
        c4691n9.getClass();
        AbstractC4840sh.b(c4388ch, interfaceC4728oh);
        Object objA2 = c4691n9.f6711a.f5897a.a("pings", "id=?", new String[]{c4388ch.f6375a.b}, c4500gh);
        if (objA2 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            objA2 = Unit.INSTANCE;
        }
        if (objA2 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            objA2 = Unit.INSTANCE;
        }
        return objA2 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objA2 : Unit.INSTANCE;
    }
}
