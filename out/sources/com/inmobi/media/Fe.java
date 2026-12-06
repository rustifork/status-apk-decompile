package com.inmobi.media;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: loaded from: classes13.dex */
public final class Fe implements InterfaceC4435e9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC4435e9 f5869a;

    public Fe(CoroutineScope scope, Vc mrC50Model, MutableStateFlow lifecycleObserver) {
        InterfaceC4435e9 je;
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(mrC50Model, "mrC50Model");
        Intrinsics.checkNotNullParameter(lifecycleObserver, "lifecycleObserver");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(mrC50Model, "mrC50Model");
        Intrinsics.checkNotNullParameter(lifecycleObserver, "lifecycleObserver");
        if (mrC50Model instanceof C4630l6) {
            je = new Ee(scope, (C4630l6) mrC50Model, lifecycleObserver);
        } else {
            if (!(mrC50Model instanceof C4368bp)) {
                throw new NoWhenBranchMatchedException();
            }
            je = new Je((C4368bp) mrC50Model);
        }
        this.f5869a = je;
    }

    @Override // com.inmobi.media.InterfaceC4435e9
    public final void a() {
        this.f5869a.a();
    }

    @Override // com.inmobi.media.InterfaceC4435e9
    public final Flow b() {
        return this.f5869a.b();
    }
}
