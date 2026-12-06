package com.inmobi.media;

import android.R;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: classes13.dex */
public final class Xe extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C4357bf f6266a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Xe(C4357bf c4357bf, Continuation continuation) {
        super(2, continuation);
        this.f6266a = c4357bf;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new Xe(this.f6266a, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new Xe(this.f6266a, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        C4357bf c4357bf = this.f6266a;
        c4357bf.getClass();
        c4357bf.f6354a.addView(c4357bf.g, new RelativeLayout.LayoutParams(-1, -1));
        C4357bf c4357bf2 = this.f6266a;
        boolean z = c4357bf2.d.d.f6460a;
        c4357bf2.i = z;
        if (z) {
            c4357bf2.a(c4357bf2.j, c4357bf2.k);
        } else {
            c4357bf2.a(c4357bf2.k, c4357bf2.j);
        }
        C4764pp c4764pp = this.f6266a.l;
        if (c4764pp.c.f6269a) {
            float fB = AbstractC4601k6.b();
            ProgressBar progressBar = new ProgressBar(c4764pp.b.getContext(), null, R.attr.progressBarStyleHorizontal);
            c4764pp.e = progressBar;
            AbstractC4433e7.a(progressBar, c4764pp.c, fB);
            c4764pp.b.addView(c4764pp.e);
            BuildersKt__Builders_commonKt.launch$default(c4764pp.f6646a, Dispatchers.getMain(), null, new C4707np(c4764pp.d, null, c4764pp), 2, null);
        }
        return Unit.INSTANCE;
    }
}
