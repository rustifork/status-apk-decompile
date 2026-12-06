package com.inmobi.media;

import android.view.ViewGroup;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: renamed from: com.inmobi.media.f2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4457f2 implements FlowCollector {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CoroutineScope f6424a;
    public final ViewGroup b;
    public final MutableStateFlow c;
    public final long d;
    public final Y9 e;
    public Job f;

    public C4457f2(long j, ViewGroup observableView, Y9 y9, CoroutineScope coroutineScope, MutableStateFlow visibilityStateFlow) {
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(observableView, "observableView");
        Intrinsics.checkNotNullParameter(visibilityStateFlow, "visibilityStateFlow");
        this.f6424a = coroutineScope;
        this.b = observableView;
        this.c = visibilityStateFlow;
        this.d = j;
        this.e = y9;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x008b, code lost:
    
        if (r12.collect(r13, r0) == r1) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00d5, code lost:
    
        if (r14.collect(r4, r0) == r1) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(C4457f2 c4457f2, ViewGroup viewGroup, CoroutineScope coroutineScope, ContinuationImpl continuationImpl) {
        C4401d2 c4401d2;
        c4457f2.getClass();
        if (continuationImpl instanceof C4401d2) {
            c4401d2 = (C4401d2) continuationImpl;
            int i = c4401d2.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4401d2.c = i - Integer.MIN_VALUE;
            } else {
                c4401d2 = new C4401d2(c4457f2, continuationImpl);
            }
        }
        Object obj = c4401d2.f6387a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c4401d2.c;
        if (i2 != 0) {
            if (i2 == 1) {
                ResultKt.throwOnFailure(obj);
                throw new KotlinNothingValueException();
            }
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            throw new KotlinNothingValueException();
        }
        ResultKt.throwOnFailure(obj);
        Y5.f6284a.getClass();
        if (Y5.B()) {
            Y9 y9 = c4457f2.e;
            if (y9 != null) {
                ((Z9) y9).a("WindowLifecycleHandler", "startObservingVisibility - Using window visibility observer (UDC+)");
            }
            StateFlow stateFlowStateIn = FlowKt.stateIn(FlowKt.flowOn(FlowKt.callbackFlow(new Sq(viewGroup, null)), Dispatchers.getMain()), coroutineScope, SharingStarted.INSTANCE.getEagerly(), Boxing.boxBoolean(viewGroup.getWindowVisibility() == 0));
            C4428e2 c4428e2 = new C4428e2(c4457f2);
            c4401d2.c = 1;
        } else {
            Y9 y92 = c4457f2.e;
            if (y92 != null) {
                ((Z9) y92).a("WindowLifecycleHandler", "startObservingVisibility - Using window focus observer (pre-UDC)");
            }
            StateFlow stateFlowStateIn2 = FlowKt.stateIn(FlowKt.flowOn(FlowKt.callbackFlow(new Qq(viewGroup, null)), Dispatchers.getMain()), coroutineScope, SharingStarted.INSTANCE.getEagerly(), Boxing.boxBoolean(viewGroup.isFocused()));
            C4941w7 c4941w7 = new C4941w7(c4457f2.d, viewGroup, c4457f2.e, coroutineScope, c4457f2.c);
            c4401d2.c = 2;
        }
        return coroutine_suspended;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
        return a(((Boolean) obj).booleanValue());
    }

    public final Unit a(boolean z) {
        Y9 y9 = this.e;
        if (y9 != null) {
            ((Z9) y9).a("WindowLifecycleHandler", "AttachedStateCollector - view attachment state changed: " + z);
        }
        if (z) {
            Y9 y92 = this.e;
            if (y92 != null) {
                ((Z9) y92).a("WindowLifecycleHandler", "AttachedStateCollector - starting visibility observation");
            }
            this.f = BuildersKt__Builders_commonKt.launch$default(this.f6424a, null, null, new C4373c2(this, null), 3, null);
        } else {
            Y9 y93 = this.e;
            if (y93 != null) {
                ((Z9) y93).a("WindowLifecycleHandler", "AttachedStateCollector - view detached, stopping observation");
            }
            this.c.setValue(Boxing.boxBoolean(false));
            AbstractC4547i7.a(this.f);
            this.f = null;
        }
        return Unit.INSTANCE;
    }
}
