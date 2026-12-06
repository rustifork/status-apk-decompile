package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.i;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes14.dex */
public final class C5160n implements InterfaceC5159m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.i f9278a;
    public final com.moloco.sdk.internal.error.b b;

    /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.n$a */
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.DECLoaderImpl", f = "DECLoader.kt", i = {0, 0, 0, 0}, l = {31}, m = "load", n = {"this", "decToLoad", "mtid", "appIconUri"}, s = {"L$0", "L$1", "L$2", "L$3"})
    public static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f9279a;
        public Object b;
        public Object c;
        public Object d;
        public /* synthetic */ Object e;
        public int g;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.e = obj;
            this.g |= Integer.MIN_VALUE;
            return C5160n.this.a(null, null, this);
        }
    }

    public C5160n(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.i mediaCacheRepository, com.moloco.sdk.internal.error.b errorReportingService) {
        Intrinsics.checkNotNullParameter(mediaCacheRepository, "mediaCacheRepository");
        Intrinsics.checkNotNullParameter(errorReportingService, "errorReportingService");
        this.f9278a = mediaCacheRepository;
        this.b = errorReportingService;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.InterfaceC5159m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(C5155i c5155i, String str, Continuation<? super C5155i> continuation) {
        a aVar;
        String strD;
        C5155i c5155i2;
        String str2;
        C5160n c5160n;
        C5155i c5155iA;
        String str3 = str;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i = aVar.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                aVar.g = i - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        }
        Object obj = aVar.e;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = aVar.g;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            C5156j c5156jN = c5155i.n();
            if (c5156jN == null || (strD = c5156jN.d()) == null) {
                this.b.a(C5161o.b, str3 != null ? new com.moloco.sdk.internal.error.a(str3) : new com.moloco.sdk.internal.error.a("UNKNOWN_MTID"));
                C5161o.b("can't precache DEC: appIconUri is null");
                return c5155i;
            }
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.i iVar = this.f9278a;
            aVar.f9279a = this;
            aVar.b = c5155i;
            aVar.c = str3;
            aVar.d = strD;
            aVar.g = 1;
            Object objA = iVar.a(strD, aVar);
            if (objA == coroutine_suspended) {
                return coroutine_suspended;
            }
            c5155i2 = c5155i;
            str2 = strD;
            obj = objA;
            c5160n = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = (String) aVar.d;
            str3 = (String) aVar.c;
            C5155i c5155i3 = (C5155i) aVar.b;
            c5160n = (C5160n) aVar.f9279a;
            ResultKt.throwOnFailure(obj);
            c5155i2 = c5155i3;
        }
        i.a aVar2 = (i.a) obj;
        if (aVar2 instanceof i.a.b) {
            c5155iA = C5155i.a(c5155i2, null, null, null, null, null, null, null, new C5156j(c5155i2.n().f(), ((i.a.b) aVar2).a().getAbsolutePath(), c5155i2.n().e()), null, 383, null);
        } else {
            c5160n.b.a(C5161o.f9280a, str3 != null ? new com.moloco.sdk.internal.error.a(str3) : new com.moloco.sdk.internal.error.a("UNKNOWN_MTID"));
            C5161o.b("dec loading error: " + aVar2 + ": `Not found` for " + str2);
            c5155iA = null;
        }
        return c5155iA == null ? c5155i2 : c5155iA;
    }
}
