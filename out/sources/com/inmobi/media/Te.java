package com.inmobi.media;

import android.content.Context;
import android.media.MediaPlayer;
import android.widget.RelativeLayout;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* JADX INFO: loaded from: classes13.dex */
public final class Te implements InterfaceC4439ed {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CoroutineScope f6185a;
    public final C4452ep b;
    public final Z9 c;
    public final ArrayList d;
    public final CoroutineScope e;
    public final AtomicBoolean f;
    public Kh g;
    public final MutableSharedFlow h;
    public final RelativeLayout i;
    public final MediaPlayer j;
    public final C4357bf k;
    public final C4876tp l;
    public final Dp m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Se f6186n;
    public final MutableSharedFlow o;

    public Te(Context context, CoroutineScope coroutineScope, C4452ep config, Z9 z9) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(config, "config");
        this.f6185a = coroutineScope;
        this.b = config;
        this.c = z9;
        this.d = new ArrayList();
        this.e = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO()));
        this.f = new AtomicBoolean(false);
        this.g = Kh.f5987a;
        MutableSharedFlow mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
        this.h = mutableSharedFlowMutableSharedFlow$default;
        RelativeLayout relativeLayout = new RelativeLayout(context);
        this.i = relativeLayout;
        Context context2 = relativeLayout.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        MediaPlayer mediaPlayerA = AbstractC4480fp.a(context2);
        this.j = mediaPlayerA;
        this.k = new C4357bf(relativeLayout, coroutineScope, mediaPlayerA, config, mutableSharedFlowMutableSharedFlow$default);
        this.l = new C4876tp(mediaPlayerA, coroutineScope, config.c.f, mutableSharedFlowMutableSharedFlow$default);
        this.m = new Dp(coroutineScope, mediaPlayerA, relativeLayout, config, z9);
        this.f6186n = new Se(this);
        this.o = mutableSharedFlowMutableSharedFlow$default;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(ArrayList arrayList, ContinuationImpl continuationImpl) {
        Re re;
        if (continuationImpl instanceof Re) {
            re = (Re) continuationImpl;
            int i = re.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                re.c = i - Integer.MIN_VALUE;
            } else {
                re = new Re(this, continuationImpl);
            }
        }
        Object objA = re.f6140a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = re.c;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objA);
            if (this.g != Kh.f5987a) {
                throw new C4412dd();
            }
            this.g = Kh.b;
            AbstractC4772q5.a(this.h, this.f6185a, Po.f6102a);
            Z9 z9 = this.c;
            if (z9 != null) {
                z9.a("NativeMediaPlayer", "Media Player Load started");
            }
            MediaPlayer mediaPlayer = this.j;
            Z9 z92 = this.c;
            re.c = 1;
            objA = AbstractC4339ap.a(mediaPlayer, arrayList, z92, re);
            if (objA == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objA);
        }
        Qo qo = (Qo) objA;
        Z9 z93 = this.c;
        if (z93 != null) {
            z93.a("NativeMediaPlayer", "Media Player Load Status " + qo);
        }
        if (!(qo instanceof Ro)) {
            if (!(qo instanceof No)) {
                throw new NoWhenBranchMatchedException();
            }
            this.g = Kh.g;
            AbstractC4772q5.a(this.h, this.f6185a, new C4395co());
            throw new C4412dd();
        }
        AbstractC4772q5.a(this.h, this.f6185a, new So(((Ro) qo).f6149a));
        this.g = Kh.c;
        MediaPlayer mediaPlayer2 = this.j;
        Intrinsics.checkNotNullParameter(mediaPlayer2, "<this>");
        try {
            mediaPlayer2.seekTo(0);
        } catch (IllegalStateException unused) {
        }
        Dp dp = this.m;
        Se surfaceViewabilityListener = this.f6186n;
        dp.getClass();
        Intrinsics.checkNotNullParameter(surfaceViewabilityListener, "surfaceViewabilityListener");
        AbstractC4772q5.a(dp.f5831a, new C5041zp(dp, surfaceViewabilityListener, null));
        C4357bf c4357bf = this.k;
        AbstractC4772q5.a(c4357bf.b, new Xe(c4357bf, null));
        return this.i;
    }

    public final void a() {
        if (this.f.compareAndSet(false, true)) {
            Z9 z9 = this.c;
            if (z9 != null) {
                z9.a("NativeMediaPlayer", "destroy called");
            }
            this.g = Kh.h;
            AbstractC4772q5.a(this.d);
            this.m.b();
            C4357bf c4357bf = this.k;
            c4357bf.g.removeAllViews();
            c4357bf.f.d();
            this.l.c();
            this.i.removeAllViews();
            BuildersKt__Builders_commonKt.launch$default(this.e, null, null, new Pe(this, null), 3, null);
        }
    }
}
