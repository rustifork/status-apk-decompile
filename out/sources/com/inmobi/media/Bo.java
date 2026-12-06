package com.inmobi.media;

import android.content.Context;
import android.view.ViewGroup;
import android.webkit.URLUtil;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: loaded from: classes13.dex */
public final class Bo extends G2 {
    public final CoroutineScope b;
    public final Co c;
    public final MutableSharedFlow d;
    public final Z9 e;
    public final ArrayList f;
    public final ArrayList g;
    public InterfaceC4439ed h;
    public C4628l4 i;
    public ViewGroup j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Bo(Context context, CoroutineScope coroutineScope, Co videoExperienceModel, MutableSharedFlow mediaEventFlow, Z9 z9) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(videoExperienceModel, "videoExperienceModel");
        Intrinsics.checkNotNullParameter(mediaEventFlow, "mediaEventFlow");
        this.b = coroutineScope;
        this.c = videoExperienceModel;
        this.d = mediaEventFlow;
        this.e = z9;
        this.f = new ArrayList();
        this.g = new ArrayList();
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x007f, code lost:
    
        if (b(r0) == r1) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.inmobi.media.G2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(ContinuationImpl continuationImpl) {
        C4735oo c4735oo;
        Bo bo;
        if (continuationImpl instanceof C4735oo) {
            c4735oo = (C4735oo) continuationImpl;
            int i = c4735oo.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4735oo.d = i - Integer.MIN_VALUE;
            } else {
                c4735oo = new C4735oo(this, continuationImpl);
            }
        }
        Object objWithContext = c4735oo.b;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c4735oo.d;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objWithContext);
            Z9 z9 = this.e;
            if (z9 != null) {
                z9.a("VideoExperienceManager", "load Called - mediaFiles count: " + this.c.c.size());
            }
            MainCoroutineDispatcher main = Dispatchers.getMain();
            C4763po c4763po = new C4763po(this, null);
            c4735oo.f6625a = this;
            c4735oo.d = 1;
            objWithContext = BuildersKt.withContext(main, c4763po, c4735oo);
            if (objWithContext != coroutine_suspended) {
                bo = this;
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objWithContext);
            return Unit.INSTANCE;
        }
        bo = c4735oo.f6625a;
        ResultKt.throwOnFailure(objWithContext);
        bo.h = (InterfaceC4439ed) objWithContext;
        c4735oo.f6625a = null;
        c4735oo.d = 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(ContinuationImpl continuationImpl) {
        C4791qo c4791qo;
        Bo bo;
        Z9 z9;
        if (continuationImpl instanceof C4791qo) {
            c4791qo = (C4791qo) continuationImpl;
            int i = c4791qo.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4791qo.d = i - Integer.MIN_VALUE;
            } else {
                c4791qo = new C4791qo(this, continuationImpl);
            }
        }
        Object objCoroutineScope = c4791qo.b;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c4791qo.d;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objCoroutineScope);
            Z9 z92 = this.e;
            if (z92 != null) {
                z92.a("VideoExperienceManager", "loadVideoExperience - getting sorted media files");
            }
            c4791qo.d = 1;
            ArrayList mediaFiles = this.c.c;
            Intrinsics.checkNotNullParameter(mediaFiles, "mediaFiles");
            ArrayList arrayList = new ArrayList();
            for (Object obj : mediaFiles) {
                Bn bn = (Bn) obj;
                if (URLUtil.isHttpUrl(bn.c) || URLUtil.isHttpsUrl(bn.c)) {
                    arrayList.add(obj);
                }
            }
            objCoroutineScope = CoroutineScopeKt.coroutineScope(new Io(arrayList, ((double) Vn.a(this.c.f5812a)) / ((double) 1000), this.c.d, null), c4791qo);
            if (objCoroutineScope != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bo = c4791qo.f6667a;
            ResultKt.throwOnFailure(objCoroutineScope);
            bo.j = (ViewGroup) objCoroutineScope;
            z9 = this.e;
            if (z9 != null) {
                z9.a("VideoExperienceManager", "Video Experience Load Success");
            }
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(objCoroutineScope);
        List list = (List) objCoroutineScope;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList2.add(((Bn) it.next()).c);
        }
        InterfaceC4439ed interfaceC4439ed = this.h;
        if (interfaceC4439ed == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaPlayer");
            interfaceC4439ed = null;
        }
        c4791qo.f6667a = this;
        c4791qo.d = 2;
        objCoroutineScope = ((Te) interfaceC4439ed).a(arrayList2, c4791qo);
        if (objCoroutineScope != coroutine_suspended) {
            bo = this;
            bo.j = (ViewGroup) objCoroutineScope;
            z9 = this.e;
            if (z9 != null) {
            }
            return Unit.INSTANCE;
        }
        return coroutine_suspended;
    }

    public final void c() {
        MutableSharedFlow mutableSharedFlow;
        Job jobLaunch$default;
        Z9 z9 = this.e;
        if (z9 != null) {
            z9.a("VideoExperienceManager", "observeCompanionAdEvents - setting up companion ad event observers");
        }
        if (this.c.b.isEmpty()) {
            return;
        }
        Z9 z92 = this.e;
        if (z92 != null) {
            z92.a("VideoExperienceManager", "observeCompanionAdEvents - collecting companion ad events");
        }
        C4628l4 c4628l4 = this.i;
        if (c4628l4 != null && (mutableSharedFlow = c4628l4.d) != null && (jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(this.b, null, null, new C4847so(mutableSharedFlow, null, this), 3, null)) != null) {
            ArrayList activeJobs = this.f;
            Intrinsics.checkNotNullParameter(jobLaunch$default, "<this>");
            Intrinsics.checkNotNullParameter(activeJobs, "activeJobs");
            activeJobs.add(jobLaunch$default);
        }
        Z9 z93 = this.e;
        if (z93 != null) {
            z93.a("VideoExperienceManager", "observeCompanionAdEvents - companion ad event observer setup complete");
        }
    }

    @Override // com.inmobi.media.G2
    public final Object a(FrameLayout frameLayout, C4609kd c4609kd) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new C4706no(this, frameLayout, null), c4609kd);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    @Override // com.inmobi.media.G2
    public final void a(MutableStateFlow windowFlow) {
        Intrinsics.checkNotNullParameter(windowFlow, "windowFlow");
        Job jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(this.b, null, null, new C4650lo(windowFlow, null, this), 3, null);
        ArrayList activeJobs = this.g;
        Intrinsics.checkNotNullParameter(jobLaunch$default, "<this>");
        Intrinsics.checkNotNullParameter(activeJobs, "activeJobs");
        activeJobs.add(jobLaunch$default);
    }

    @Override // com.inmobi.media.G2
    public final void a() {
        Z9 z9 = this.e;
        if (z9 != null) {
            z9.a("VideoExperienceManager", "destroy");
        }
        b();
        InterfaceC4439ed interfaceC4439ed = this.h;
        if (interfaceC4439ed != null) {
            ((Te) interfaceC4439ed).a();
        }
        AbstractC4772q5.a(this.g);
        C4628l4 c4628l4 = this.i;
        if (c4628l4 != null) {
            c4628l4.a();
        }
    }

    @Override // com.inmobi.media.G2
    public final void b() {
        AbstractC4772q5.a(this.b, new C4678mo(this, null));
        InterfaceC4439ed interfaceC4439ed = this.h;
        if (interfaceC4439ed == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaPlayer");
            interfaceC4439ed = null;
        }
        Te te = (Te) interfaceC4439ed;
        te.l.c();
        Dp dp = te.m;
        InterfaceC4901ul interfaceC4901ul = dp.h;
        if (interfaceC4901ul != null) {
            interfaceC4901ul.b();
        }
        dp.d.set(false);
        Oh oh = (Oh) dp.i.d.getValue();
        oh.f.set(true);
        AbstractC4547i7.a(oh.e);
        oh.e = null;
        AbstractC4772q5.a(dp.e);
        AbstractC4772q5.a(te.d);
        AbstractC4772q5.a(this.f);
    }
}
