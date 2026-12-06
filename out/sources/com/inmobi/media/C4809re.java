package com.inmobi.media;

import com.inmobi.media.ads.network.inmobiJson.model.JsonAssetObject;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.SupervisorKt;

/* JADX INFO: renamed from: com.inmobi.media.re, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4809re extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6685a;
    public final /* synthetic */ De b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4809re(De de, Continuation continuation) {
        super(2, continuation);
        this.b = de;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new C4809re(this.b, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new C4809re(this.b, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x00d2, code lost:
    
        if (r14 != r0) goto L39;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00d0  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        JsonAssetObject assetsObject;
        Object objSupervisorScope;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.f6685a;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            De de = this.b;
            Y9 y9L = de.l();
            if (y9L != null) {
                ((Z9) y9L).a("NativeLoadingState", "fireAdLoadCalledBeacons - firing ad load called beacons");
            }
            ((Nk) de.g.getValue()).a(Uf.f6207a);
            De de2 = this.b;
            this.f6685a = 1;
            de2.getClass();
            if (BuildersKt.withContext(Dispatchers.getMain(), new C4837se(de2, null), this) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            if (i != 2) {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            De de3 = this.b;
            assetsObject = de3.b.b.getAssetsObject();
            if ((assetsObject == null ? assetsObject.getMedia() : null) != null) {
                Y9 y9L2 = de3.l();
                if (y9L2 != null) {
                    ((Z9) y9L2).a("NativeLoadingState", "listenToVideoLoadAndErrorEvents - no media assets, skipping");
                }
            } else {
                Y9 y9L3 = de3.l();
                if (y9L3 != null) {
                    ((Z9) y9L3).a("NativeLoadingState", "listenToVideoLoadAndErrorEvents - media assets found, setting up listener");
                }
                BuildersKt__Builders_commonKt.launch$default(de3.e, null, null, new C4894ue(new C4975xe(((C4637ld) de3.b.g.getValue()).e), null, de3), 3, null);
            }
            De de4 = this.b;
            this.f6685a = 3;
            de4.getClass();
            objSupervisorScope = SupervisorKt.supervisorScope(new Ae(de4, null), this);
            if (objSupervisorScope != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                objSupervisorScope = Unit.INSTANCE;
            }
        }
        C4811rg c4811rg = C4811rg.f6687a;
        this.f6685a = 2;
        if (c4811rg.a(this) != coroutine_suspended) {
            De de32 = this.b;
            assetsObject = de32.b.b.getAssetsObject();
            if ((assetsObject == null ? assetsObject.getMedia() : null) != null) {
            }
            De de42 = this.b;
            this.f6685a = 3;
            de42.getClass();
            objSupervisorScope = SupervisorKt.supervisorScope(new Ae(de42, null), this);
            if (objSupervisorScope != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            }
        }
        return coroutine_suspended;
    }
}
