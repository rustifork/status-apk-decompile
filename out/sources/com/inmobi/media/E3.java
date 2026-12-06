package com.inmobi.media;

import android.os.Message;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public final class E3 extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5837a;
    public final /* synthetic */ C4826s3 b;
    public final /* synthetic */ H3 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E3(C4826s3 c4826s3, H3 h3, Continuation continuation) {
        super(2, continuation);
        this.b = c4826s3;
        this.c = h3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new E3(this.b, this.c, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new E3(this.b, this.c, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x006b, code lost:
    
        if (r8 == r0) goto L20;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.f5837a;
        int i2 = 2;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            C4937w3 c4937w3 = (C4937w3) X3.b.getValue();
            int i3 = this.b.f6700a;
            this.f5837a = 1;
            Object objA = c4937w3.f6787a.a(CampaignEx.JSON_NATIVE_VIDEO_CLICK, "id=?", new String[]{String.valueOf(i3)}, this);
            if (objA != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                objA = Unit.INSTANCE;
            }
            if (objA != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (((Boolean) obj).booleanValue()) {
                Message messageObtain = Message.obtain();
                messageObtain.what = 1;
                return Boxing.boxBoolean(this.c.sendMessage(messageObtain));
            }
            X3 x3 = X3.f6258a;
            Intrinsics.checkNotNullExpressionValue("X3", "access$getTAG$p(...)");
            X3.g.set(false);
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        X3.f.remove(this.b);
        if (!X3.f.isEmpty()) {
            H3 h3 = this.c;
            C4826s3 c4826s3 = (C4826s3) X3.f.get(0);
            int i4 = H3.f5907a;
            Message messageObtain2 = Message.obtain();
            if (c4826s3 != null && c4826s3.e) {
                i2 = 3;
            }
            messageObtain2.what = i2;
            messageObtain2.obj = c4826s3;
            h3.sendMessage(messageObtain2);
            return Unit.INSTANCE;
        }
        C4937w3 c4937w32 = (C4937w3) X3.b.getValue();
        this.f5837a = 2;
        obj = c4937w32.a(this);
    }
}
