package com.inmobi.media;

import com.facebook.login.LoginLogger;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public final class O5 implements InterfaceC4331ah {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Q5 f6069a;

    public O5(Q5 q5) {
        this.f6069a = q5;
    }

    @Override // com.inmobi.media.InterfaceC4331ah
    public final Object a(C4388ch c4388ch, C4500gh c4500gh) {
        Intrinsics.checkNotNullExpressionValue("Q5", "access$getTAG$cp(...)");
        String str = "Ping execution completed for ping ID " + c4388ch.f6375a.b + " with status " + (AbstractC4584jh.a(c4388ch) ? "success" : LoginLogger.EVENT_EXTRAS_FAILURE);
        WeakReference weakReference = (WeakReference) this.f6069a.b.get(c4388ch.f6375a.h);
        InterfaceC4728oh interfaceC4728oh = weakReference != null ? (InterfaceC4728oh) weakReference.get() : null;
        if (!AbstractC4584jh.a(c4388ch)) {
            Object objA = this.f6069a.a(c4388ch, interfaceC4728oh, c4500gh);
            return objA == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objA : Unit.INSTANCE;
        }
        Q5 q5 = this.f6069a;
        q5.getClass();
        AbstractC4840sh.b(c4388ch, interfaceC4728oh);
        Object objA2 = q5.f6711a.f5897a.a("pings", "id=?", new String[]{c4388ch.f6375a.b}, c4500gh);
        if (objA2 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            objA2 = Unit.INSTANCE;
        }
        if (objA2 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            objA2 = Unit.INSTANCE;
        }
        return objA2 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objA2 : Unit.INSTANCE;
    }
}
