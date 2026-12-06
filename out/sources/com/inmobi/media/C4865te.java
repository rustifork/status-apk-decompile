package com.inmobi.media;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: renamed from: com.inmobi.media.te, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4865te implements FlowCollector {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ De f6730a;

    public C4865te(CoroutineScope coroutineScope, De de) {
        this.f6730a = de;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        AbstractC4355bd abstractC4355bd = (AbstractC4355bd) obj;
        AbstractC4484g1 abstractC4484g1 = this.f6730a.d;
        Intrinsics.checkNotNull(abstractC4355bd, "null cannot be cast to non-null type com.inmobi.media.ads.common.models.VideoEvent");
        abstractC4484g1.a((AbstractC4451eo) abstractC4355bd);
        return Unit.INSTANCE;
    }
}
