package com.inmobi.media;

import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.cj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4390cj extends SuspendLambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C4445ej f6377a;
    public final /* synthetic */ Ac b;
    public final /* synthetic */ JSONObject c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4390cj(C4445ej c4445ej, Ac ac, JSONObject jSONObject, Continuation continuation) {
        super(1, continuation);
        this.f6377a = c4445ej;
        this.b = ac;
        this.c = jSONObject;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new C4390cj(this.f6377a, this.b, this.c, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C4390cj) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0045 A[Catch: Exception -> 0x004f, TRY_LEAVE, TryCatch #0 {Exception -> 0x004f, blocks: (B:3:0x0006, B:11:0x0025, B:14:0x002a, B:15:0x002f, B:16:0x0030, B:18:0x0034, B:21:0x0039, B:23:0x003d, B:25:0x0041, B:27:0x0045), top: B:33:0x0006 }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        try {
            Cc cc = this.f6377a.e;
            Ac eventLogLevel = this.b;
            cc.getClass();
            Intrinsics.checkNotNullParameter(eventLogLevel, "eventLogLevel");
            int iOrdinal = cc.f5804a.ordinal();
            if (iOrdinal == 0) {
                this.f6377a.g.add(this.c);
            } else if (iOrdinal != 1) {
                if (iOrdinal != 2) {
                    if (iOrdinal != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    if (eventLogLevel == Ac.d) {
                        this.f6377a.g.add(this.c);
                    }
                } else if (eventLogLevel == Ac.c || eventLogLevel == Ac.d) {
                }
            } else if (eventLogLevel == Ac.b || eventLogLevel == Ac.c || eventLogLevel == Ac.d) {
            }
        } catch (Exception e) {
            this.f6377a.getClass();
            Lazy lazy = Ba.f5784a;
            U9.a(e);
        }
        return Unit.INSTANCE;
    }
}
