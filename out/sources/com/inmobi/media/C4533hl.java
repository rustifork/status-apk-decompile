package com.inmobi.media;

import com.inmobi.media.ads.network.inmobiJson.model.Image;
import com.inmobi.media.ads.network.inmobiJson.model.Link;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* JADX INFO: renamed from: com.inmobi.media.hl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4533hl extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6476a;
    public final /* synthetic */ Image b;
    public final /* synthetic */ C4560il c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4533hl(Image image, C4560il c4560il, Continuation continuation) {
        super(2, continuation);
        this.b = image;
        this.c = c4560il;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new C4533hl(this.b, this.c, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new C4533hl(this.b, this.c, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.f6476a;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ArrayList arrayListA = AbstractC4319a5.a(CampaignEx.JSON_NATIVE_VIDEO_CLICK, this.b.getTrackers());
            MutableSharedFlow mutableSharedFlow = this.c.d;
            Link link2 = this.b.getLink();
            Uk uk = new Uk(link2 != null ? link2.getUrl() : null, arrayListA);
            this.f6476a = 1;
            if (mutableSharedFlow.emit(uk, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
