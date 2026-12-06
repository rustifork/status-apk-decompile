package com.inmobi.media;

import android.view.View;
import com.inmobi.media.ads.network.inmobiJson.model.JsonAssetObject;
import com.inmobi.media.ads.network.inmobiJson.model.NativeMedia;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: classes13.dex */
public final class Ae extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Nd f5765a;
    public int b;
    public /* synthetic */ Object c;
    public final /* synthetic */ De d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Ae(De de, Continuation continuation) {
        super(2, continuation);
        this.d = de;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        Ae ae = new Ae(this.d, continuation);
        ae.c = obj;
        return ae;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Ae ae = new Ae(this.d, (Continuation) obj2);
        ae.c = (CoroutineScope) obj;
        return ae.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00fe  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Deferred deferredAsync$default;
        NativeMedia media;
        View view;
        AbstractC4406d7 abstractC4406d7;
        Nd nd;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.b;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.c;
            Y9 y9L = this.d.l();
            if (y9L != null) {
                ((Z9) y9L).a("NativeLoadingState", "loadMediaViews - building experience loader");
            }
            De de = this.d;
            Ed nativeAdUnitComponent = de.b;
            AbstractC4484g1 adSessionManager = de.d;
            Intrinsics.checkNotNullParameter(nativeAdUnitComponent, "nativeAdUnitComponent");
            Intrinsics.checkNotNullParameter(adSessionManager, "adSessionManager");
            JsonAssetObject assetsObject = nativeAdUnitComponent.b.getAssetsObject();
            String type = (assetsObject == null || (media = assetsObject.getMedia()) == null) ? null : media.getType();
            deferredAsync$default = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new C5030ze(Intrinsics.areEqual(type, "static") ? new C4363bl(nativeAdUnitComponent, adSessionManager) : Intrinsics.areEqual(type, "video") ? new C4591jo(nativeAdUnitComponent, adSessionManager) : new Om(nativeAdUnitComponent, adSessionManager), null), 3, null);
            Deferred deferredAsync$default2 = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new C5002ye(this.d, null), 3, null);
            De de2 = this.d;
            this.c = deferredAsync$default;
            this.b = 1;
            obj = de2.a(deferredAsync$default2, this);
            if (obj != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                nd = this.f5765a;
                view = (View) this.c;
                ResultKt.throwOnFailure(obj);
                this.d.a(null, view, nd);
                return Unit.INSTANCE;
            }
            view = (View) this.c;
            ResultKt.throwOnFailure(obj);
            abstractC4406d7 = (AbstractC4406d7) obj;
            if (!(abstractC4406d7 instanceof C4321a7)) {
                Y9 y9L2 = this.d.l();
                if (y9L2 != null) {
                    ((Z9) y9L2).a("NativeLoadingState", "Experience Result Failure - errorCode: " + ((int) ((C4321a7) abstractC4406d7).f6325a));
                }
                this.d.a(((C4321a7) abstractC4406d7).f6325a);
            } else {
                if (!(abstractC4406d7 instanceof C4349b7)) {
                    if (!(abstractC4406d7 instanceof C4378c7)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    Y9 y9L3 = this.d.l();
                    if (y9L3 != null) {
                        ((Z9) y9L3).a("NativeLoadingState", "Experience Result UnAvailable - no media view");
                    }
                    De de3 = this.d;
                    C4957wn c4957wn = ((C4378c7) abstractC4406d7).f6368a;
                    C4399d0 c4399d0 = de3.f6852a.f6827a.d;
                    Ed ed = de3.b;
                    Intrinsics.checkNotNullParameter(ed, "<this>");
                    Nd nd2 = new Nd(c4957wn, c4399d0, new Yj(ed.f5846a.b.g));
                    C4637ld c4637ld = (C4637ld) this.d.b.g.getValue();
                    this.c = view;
                    this.f5765a = nd2;
                    this.b = 3;
                    c4637ld.getClass();
                    Object objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new C4580jd(c4637ld, null), this);
                    if (objWithContext != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        objWithContext = Unit.INSTANCE;
                    }
                    if (objWithContext != coroutine_suspended) {
                        nd = nd2;
                        this.d.a(null, view, nd);
                    }
                    return coroutine_suspended;
                }
                Y9 y9L4 = this.d.l();
                if (y9L4 != null) {
                    ((Z9) y9L4).a("NativeLoadingState", "Experience Result Success - mediaView loaded");
                }
                De de4 = this.d;
                C4349b7 c4349b7 = (C4349b7) abstractC4406d7;
                C4957wn c4957wn2 = c4349b7.b;
                C4399d0 c4399d02 = de4.f6852a.f6827a.d;
                Ed ed2 = de4.b;
                Intrinsics.checkNotNullParameter(ed2, "<this>");
                this.d.a(c4349b7.f6350a, view, new Nd(c4957wn2, c4399d02, new Yj(ed2.f5846a.b.g)));
            }
            return Unit.INSTANCE;
        }
        deferredAsync$default = (Deferred) this.c;
        ResultKt.throwOnFailure(obj);
        View view2 = (View) obj;
        this.c = view2;
        this.b = 2;
        Object objAwait = deferredAsync$default.await(this);
        if (objAwait != coroutine_suspended) {
            view = view2;
            obj = objAwait;
            abstractC4406d7 = (AbstractC4406d7) obj;
            if (!(abstractC4406d7 instanceof C4321a7)) {
            }
            return Unit.INSTANCE;
        }
        return coroutine_suspended;
    }
}
