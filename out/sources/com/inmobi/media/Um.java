package com.inmobi.media;

import com.inmobi.media.core.config.models.SignalsConfig;
import java.nio.charset.Charset;
import java.util.HashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.Charsets;
import kotlinx.coroutines.Deferred;
import okio.ByteString;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
public final class Um extends SuspendLambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6213a;
    public final /* synthetic */ SignalsConfig.UnifiedIdServiceConfig b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Um(SignalsConfig.UnifiedIdServiceConfig unifiedIdServiceConfig, Continuation continuation) {
        super(1, continuation);
        this.b = unifiedIdServiceConfig;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new Um(this.b, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return new Um(this.b, (Continuation) obj).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x00e4, code lost:
    
        if (r2.a(r4, r12) == r0) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00f9, code lost:
    
        if (r1.a(r3, r13, r12) == r0) goto L26;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.f6213a;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            String url = this.b.getUrl();
            Oi oi = Kk.f5990a;
            J4 j4 = AbstractC5020z4.f6856a;
            Intrinsics.checkNotNullParameter(SignalsConfig.class, "clazz");
            Mf mfA = new C4422dn(url, new Nm(((SignalsConfig) AbstractC5020z4.f6856a.a(SignalsConfig.class)).getIncludeIds()), AbstractC4674mk.c, this.b.getMaxRetries(), this.b.getRetryInterval(), this.b.getTimeout()).a();
            HashMap map = new HashMap();
            C4589jm c4589jm = C4589jm.f6516a;
            C4589jm.b("UnifiedIdNetworkCallRequested", map, EnumC4704nm.f6602a);
            Deferred deferredA = ((C4493ga) If.i.getValue()).a(mfA);
            Wm.d = deferredA;
            this.f6213a = 1;
            obj = deferredA.await(this);
            if (obj != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i != 2 && i != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        Of of = (Of) obj;
        String str = "processRequest response = " + of;
        IntRange intRange = Tf.f6187a;
        Intrinsics.checkNotNullParameter(of, "<this>");
        ByteString byteStringD = of.d();
        Charset charset = Charsets.UTF_8;
        String str2 = "processRequest response.getStringResponse = " + byteStringD.string(charset);
        Wm wm = Wm.f6254a;
        Wm.e = new Zm(of, Wm.c);
        if (AbstractC4846sn.a(of)) {
            Zm zm = Wm.e;
            if (zm != null) {
                Intrinsics.checkNotNullParameter(of, "<this>");
                JSONObject jSONObject = new JSONObject(of.d().string(charset));
                this.f6213a = 2;
            }
            return Unit.INSTANCE;
        }
        Zm zm2 = Wm.e;
        if (zm2 != null) {
            int iC = of.c();
            String strE = of.e();
            this.f6213a = 3;
        }
        return Unit.INSTANCE;
    }
}
