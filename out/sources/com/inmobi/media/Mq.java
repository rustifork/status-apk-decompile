package com.inmobi.media;

import android.view.ViewGroup;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: loaded from: classes13.dex */
public final class Mq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Job f6041a;
    public final MutableStateFlow b;

    public Mq(long j, CoroutineScope scope, ViewGroup observableView, Y9 y9) {
        Intrinsics.checkNotNullParameter(scope, "coroutineScope");
        Intrinsics.checkNotNullParameter(observableView, "observableView");
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(Boolean.FALSE);
        this.b = MutableStateFlow;
        if (y9 != null) {
            ((Z9) y9).a("WindowLifecycleHandler", "WindowLifecycleHandler init - observableView: " + observableView + ", isAttachedToWindow: " + observableView.isAttachedToWindow());
        }
        StateFlow stateFlowStateIn = FlowKt.stateIn(FlowKt.flowOn(FlowKt.callbackFlow(new Oq(observableView, null)), Dispatchers.getMain()), scope, SharingStarted.INSTANCE.getEagerly(), Boolean.valueOf(observableView.isAttachedToWindow()));
        C4457f2 collector = new C4457f2(j, observableView, y9, scope, MutableStateFlow);
        Intrinsics.checkNotNullParameter(stateFlowStateIn, "<this>");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(collector, "collector");
        this.f6041a = BuildersKt__Builders_commonKt.launch$default(scope, null, null, new C4715o5(stateFlowStateIn, collector, null), 3, null);
    }
}
