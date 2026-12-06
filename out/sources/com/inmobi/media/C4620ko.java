package com.inmobi.media;

import java.util.ArrayList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: renamed from: com.inmobi.media.ko, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4620ko implements FlowCollector {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Bo f6537a;

    public C4620ko(CoroutineScope coroutineScope, Bo bo) {
        this.f6537a = bo;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        Z9 z9 = this.f6537a.e;
        if (z9 != null) {
            z9.a("VideoExperienceManager", "attachWindowLifecycleObserver - window visibility changed: " + zBooleanValue);
        }
        if (zBooleanValue) {
            Bo bo = this.f6537a;
            Z9 z92 = bo.e;
            if (z92 != null) {
                z92.a("VideoExperienceManager", "handleOnWindowVisible called - starting media player and setting up observers");
            }
            InterfaceC4439ed interfaceC4439ed = bo.h;
            if (interfaceC4439ed == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mediaPlayer");
                interfaceC4439ed = null;
            }
            Te te = (Te) interfaceC4439ed;
            Dp dp = te.m;
            dp.d.set(true);
            Oh oh = (Oh) dp.i.d.getValue();
            oh.b.setValue(EnumC4340aq.f6344a);
            oh.f.set(true);
            AbstractC4547i7.a(oh.e);
            oh.e = null;
            Oh oh2 = (Oh) dp.i.d.getValue();
            oh2.a();
            Job jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(dp.f5831a, Dispatchers.getMain(), null, new Bp(new C4592jp(oh2.b), null, dp), 2, null);
            ArrayList activeJobs = dp.e;
            Intrinsics.checkNotNullParameter(jobLaunch$default, "<this>");
            Intrinsics.checkNotNullParameter(activeJobs, "activeJobs");
            activeJobs.add(jobLaunch$default);
            dp.a();
            Job jobLaunch$default2 = BuildersKt__Builders_commonKt.launch$default(te.f6185a, null, null, new Le(new Oe(te.o), null, te), 3, null);
            ArrayList activeJobs2 = te.d;
            Intrinsics.checkNotNullParameter(jobLaunch$default2, "<this>");
            Intrinsics.checkNotNullParameter(activeJobs2, "activeJobs");
            activeJobs2.add(jobLaunch$default2);
            te.l.b();
            Z9 z93 = bo.e;
            if (z93 != null) {
                z93.a("VideoExperienceManager", "observeMediaEvents - setting up media event observers");
            }
            InterfaceC4439ed interfaceC4439ed2 = bo.h;
            if (interfaceC4439ed2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mediaPlayer");
                interfaceC4439ed2 = null;
            }
            Job jobLaunchIn = FlowKt.launchIn(FlowKt.onEach(new C4931vo(FlowKt.onEach(((Te) interfaceC4439ed2).o, new C4958wo(bo, null))), new C4985xo(bo, null)), bo.b);
            ArrayList activeJobs3 = bo.f;
            Intrinsics.checkNotNullParameter(jobLaunchIn, "<this>");
            Intrinsics.checkNotNullParameter(activeJobs3, "activeJobs");
            activeJobs3.add(jobLaunchIn);
            AbstractC4772q5.a(bo.b, new Ao(bo, null));
            bo.c();
        } else {
            this.f6537a.b();
        }
        return Unit.INSTANCE;
    }
}
