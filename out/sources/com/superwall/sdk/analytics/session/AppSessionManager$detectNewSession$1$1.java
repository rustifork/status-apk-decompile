package com.superwall.sdk.analytics.session;

import com.superwall.sdk.Superwall;
import com.superwall.sdk.analytics.internal.TrackingKt;
import com.superwall.sdk.analytics.internal.trackable.InternalSuperwallEvent;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AppSessionManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "com.superwall.sdk.analytics.session.AppSessionManager$detectNewSession$1$1", f = "AppSessionManager.kt", i = {1, 1, 2}, l = {113, 116, 122, 128}, m = "invokeSuspend", n = {"deviceAttributes", "userAttributes", "userAttributes"}, s = {"L$0", "L$1", "L$0"})
final class AppSessionManager$detectNewSession$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ AppSessionManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AppSessionManager$detectNewSession$1$1(AppSessionManager appSessionManager, Continuation<? super AppSessionManager$detectNewSession$1$1> continuation) {
        super(2, continuation);
        this.this$0 = appSessionManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AppSessionManager$detectNewSession$1$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AppSessionManager$detectNewSession$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x00c3, code lost:
    
        if (com.superwall.sdk.analytics.internal.TrackingKt.track(com.superwall.sdk.Superwall.INSTANCE.getInstance(), r1, r9) == r0) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0091  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        InternalSuperwallEvent.Attributes attributesMakeUserAttributesEvent;
        HashMap map;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = this.this$0.delegate.makeSessionDeviceAttributes(this);
            if (obj != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else if (i == 2) {
            attributesMakeUserAttributesEvent = (InternalSuperwallEvent.Attributes) this.L$1;
            map = (HashMap) this.L$0;
            ResultKt.throwOnFailure(obj);
            ((Result) obj).getValue();
            if (this.this$0.didTrackAppLaunch) {
                this.L$0 = attributesMakeUserAttributesEvent;
                this.L$1 = null;
                this.label = 3;
                if (TrackingKt.track(Superwall.INSTANCE.getInstance(), new InternalSuperwallEvent.DeviceAttributes(map, null, 2, null), this) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            this.L$0 = null;
            this.L$1 = null;
            this.label = 4;
        } else {
            if (i != 3) {
                if (i != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                ((Result) obj).getValue();
                return Unit.INSTANCE;
            }
            attributesMakeUserAttributesEvent = (InternalSuperwallEvent.Attributes) this.L$0;
            ResultKt.throwOnFailure(obj);
            ((Result) obj).getValue();
            this.L$0 = null;
            this.L$1 = null;
            this.label = 4;
        }
        HashMap map2 = (HashMap) obj;
        attributesMakeUserAttributesEvent = this.this$0.delegate.makeUserAttributesEvent();
        this.L$0 = map2;
        this.L$1 = attributesMakeUserAttributesEvent;
        this.label = 2;
        if (TrackingKt.track(Superwall.INSTANCE.getInstance(), new InternalSuperwallEvent.SessionStart(null, 1, null), this) != coroutine_suspended) {
            map = map2;
            if (this.this$0.didTrackAppLaunch) {
            }
            this.L$0 = null;
            this.L$1 = null;
            this.label = 4;
        }
        return coroutine_suspended;
    }
}
