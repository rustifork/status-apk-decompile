package com.inmobi.media;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: renamed from: com.inmobi.media.ro, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4819ro implements FlowCollector {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Bo f6693a;

    public C4819ro(CoroutineScope coroutineScope, Bo bo) {
        this.f6693a = bo;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        AbstractC4355bd abstractC4355bd = (AbstractC4355bd) obj;
        Z9 z9 = this.f6693a.e;
        if (z9 != null) {
            z9.a("VideoExperienceManager", "observeCompanionAdEvents - received companion event: " + abstractC4355bd);
        }
        Object objEmit = this.f6693a.d.emit(abstractC4355bd, continuation);
        return objEmit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
    }
}
