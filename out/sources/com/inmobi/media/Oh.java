package com.inmobi.media;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: loaded from: classes13.dex */
public final class Oh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC4369bq f6077a;
    public final MutableStateFlow b;
    public final CoroutineScope c;
    public final Qh d;
    public Job e;
    public final AtomicBoolean f;

    public Oh(CoroutineScope coroutineScope, Qh pollingVisibilityTrackerConfig, InterfaceC4369bq visibilityTrackedView) {
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(pollingVisibilityTrackerConfig, "pollingVisibilityTrackerConfig");
        Intrinsics.checkNotNullParameter(visibilityTrackedView, "visibilityTrackedView");
        Intrinsics.checkNotNullParameter(visibilityTrackedView, "visibilityTrackedView");
        this.f6077a = visibilityTrackedView;
        this.b = StateFlowKt.MutableStateFlow(EnumC4340aq.f6344a);
        this.c = coroutineScope;
        this.d = pollingVisibilityTrackerConfig;
        this.f = new AtomicBoolean(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0061 -> B:17:0x003b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(Oh oh, ContinuationImpl continuationImpl) {
        Mh mh;
        oh.getClass();
        if (continuationImpl instanceof Mh) {
            mh = (Mh) continuationImpl;
            int i = mh.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                mh.c = i - Integer.MIN_VALUE;
            } else {
                mh = new Mh(oh, continuationImpl);
            }
        }
        Object obj = mh.f6033a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = mh.c;
        if (i2 != 0) {
            if (i2 == 1) {
                ResultKt.throwOnFailure(obj);
                long j = oh.d.f6118a;
                mh.c = 2;
                if (DelayKt.delay(j, mh) != coroutine_suspended) {
                    if (!oh.f.get()) {
                        return Unit.INSTANCE;
                    }
                    MainCoroutineDispatcher main = Dispatchers.getMain();
                    Nh nh = new Nh(oh, null);
                    mh.c = 1;
                    if (BuildersKt.withContext(main, nh, mh) != coroutine_suspended) {
                        long j2 = oh.d.f6118a;
                        mh.c = 2;
                        if (DelayKt.delay(j2, mh) != coroutine_suspended) {
                        }
                    }
                }
                return coroutine_suspended;
            }
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
        ResultKt.throwOnFailure(obj);
        if (!oh.f.get()) {
        }
    }

    public final void a() {
        if (this.f.get() || this.e != null) {
            return;
        }
        this.e = BuildersKt__Builders_commonKt.launch$default(this.c, null, null, new Lh(this, null), 3, null);
    }
}
