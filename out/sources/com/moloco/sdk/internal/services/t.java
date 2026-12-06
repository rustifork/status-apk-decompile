package com.moloco.sdk.internal.services;

import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableSharedFlow;
import org.bouncycastle.asn1.eac.EACTags;

/* JADX INFO: loaded from: classes14.dex */
public final class t implements s {
    public static final a c = new a(null);
    public static final int d = 0;
    public static final String e = "ClickthroughService";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.r f9039a;
    public final com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a b;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    @DebugMetadata(c = "com.moloco.sdk.internal.services.ClickthroughServiceImpl", f = "ClickthroughService.kt", i = {0, 0}, l = {73, EACTags.INTEGRATED_CIRCUIT_MANUFACTURER_ID}, m = "runClickThrough", n = {"this", "clickthroughEvent"}, s = {"L$0", "L$1"})
    public static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f9040a;
        public Object b;
        public /* synthetic */ Object c;
        public int e;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.c = obj;
            this.e |= Integer.MIN_VALUE;
            return t.this.a(null, null, null, null, this);
        }
    }

    public t(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.r externalLinkHandler, com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a customUserEventBuilderService) {
        Intrinsics.checkNotNullParameter(externalLinkHandler, "externalLinkHandler");
        Intrinsics.checkNotNullParameter(customUserEventBuilderService, "customUserEventBuilderService");
        this.f9039a = externalLinkHandler;
        this.b = customUserEventBuilderService;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x00e8, code lost:
    
        if (r1.emit(r3, r8) == r2) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // com.moloco.sdk.internal.services.s
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(String str, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer.model.a aVar, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.h hVar, MutableSharedFlow<Unit> mutableSharedFlow, Continuation<? super Unit> continuation) {
        b bVar;
        MutableSharedFlow mutableSharedFlow2;
        Object objA;
        t tVar;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i = bVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                bVar.e = i - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        }
        b bVar2 = bVar;
        Object obj = bVar2.c;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = bVar2.e;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            long jCurrentTimeMillis = System.currentTimeMillis();
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.utils.c cVar = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.utils.c.f9424a;
            a.AbstractC1650a.d dVar = new a.AbstractC1650a.d(new a.AbstractC1650a.f(cVar.a(aVar.g()), cVar.a(aVar.h())), new a.AbstractC1650a.f(cVar.a(aVar.i()), cVar.a(aVar.j())), new a.AbstractC1650a.g(cVar.a(aVar.l()), cVar.a(aVar.k())), hVar.q());
            com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a aVar2 = this.b;
            bVar2.f9040a = this;
            mutableSharedFlow2 = mutableSharedFlow;
            bVar2.b = mutableSharedFlow2;
            bVar2.e = 1;
            objA = aVar2.a(jCurrentTimeMillis, dVar, str, bVar2);
            if (objA != coroutine_suspended) {
                tVar = this;
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
        MutableSharedFlow mutableSharedFlow3 = (MutableSharedFlow) bVar2.b;
        tVar = (t) bVar2.f9040a;
        ResultKt.throwOnFailure(obj);
        objA = obj;
        mutableSharedFlow2 = mutableSharedFlow3;
        String str2 = (String) objA;
        MolocoLogger.debug$default(MolocoLogger.INSTANCE, e, "Launching url: " + str2, false, 4, null);
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.r rVar = tVar.f9039a;
        if (str2 == null) {
            str2 = "";
        }
        if (!rVar.a(str2) || mutableSharedFlow2 == null) {
            return Unit.INSTANCE;
        }
        Unit unit = Unit.INSTANCE;
        bVar2.f9040a = null;
        bVar2.b = null;
        bVar2.e = 2;
    }

    @Override // com.moloco.sdk.internal.services.s
    public Object a(String str, MutableSharedFlow<Unit> mutableSharedFlow, Continuation<? super Unit> continuation) {
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.r rVar = this.f9039a;
        if (str == null) {
            str = "";
        }
        if (rVar.a(str) && mutableSharedFlow != null) {
            Unit unit = Unit.INSTANCE;
            Object objEmit = mutableSharedFlow.emit(unit, continuation);
            return objEmit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : unit;
        }
        return Unit.INSTANCE;
    }
}
