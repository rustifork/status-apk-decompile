package com.moloco.sdk.internal.publisher;

import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.ortb.a;
import com.moloco.sdk.internal.ortb.model.C5107e;
import com.moloco.sdk.internal.ortb.model.C5109g;
import com.moloco.sdk.internal.x;
import com.moloco.sdk.publisher.MolocoAdError;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes14.dex */
public final class p {
    public static final a c = new a(null);
    public static final int d = 0;
    public static final String e = "BidLoader";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.moloco.sdk.internal.ortb.b f8889a;
    public final q b;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    @DebugMetadata(c = "com.moloco.sdk.internal.publisher.BidLoader", f = "BidLoader.kt", i = {0, 0}, l = {34, 47}, m = "parse", n = {"this", HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID}, s = {"L$0", "L$1"})
    public static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f8890a;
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
            return p.this.a(null, null, this);
        }
    }

    @DebugMetadata(c = "com.moloco.sdk.internal.publisher.BidLoader", f = "BidLoader.kt", i = {0, 0}, l = {73}, m = "parseBidResponse", n = {"this", HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID}, s = {"L$0", "L$1"})
    public static final class c extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f8891a;
        public Object b;
        public /* synthetic */ Object c;
        public int e;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.c = obj;
            this.e |= Integer.MIN_VALUE;
            return p.this.b(null, null, this);
        }
    }

    @DebugMetadata(c = "com.moloco.sdk.internal.publisher.BidLoader", f = "BidLoader.kt", i = {0}, l = {59}, m = "processBidResponse$moloco_sdk_release", n = {"bidResponseJson"}, s = {"L$0"})
    public static final class d extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f8892a;
        public /* synthetic */ Object b;
        public int d;

        public d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.b = obj;
            this.d |= Integer.MIN_VALUE;
            return p.this.a(null, this);
        }
    }

    public p(com.moloco.sdk.internal.ortb.b bidResponseParser, q bidProcessor) {
        Intrinsics.checkNotNullParameter(bidResponseParser, "bidResponseParser");
        Intrinsics.checkNotNullParameter(bidProcessor, "bidProcessor");
        this.f8889a = bidResponseParser;
        this.b = bidProcessor;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(String str, String str2, Continuation<? super com.moloco.sdk.internal.x<C5107e, com.moloco.sdk.internal.t>> continuation) {
        c cVar;
        p pVar;
        String str3;
        String strJoinToString$default;
        Map mapEmptyMap;
        String strJoinToString$default2;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i = cVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                cVar.e = i - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        }
        Object objA = cVar.c;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = cVar.e;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objA);
            com.moloco.sdk.internal.ortb.b bVar = this.f8889a;
            cVar.f8891a = this;
            cVar.b = str2;
            cVar.e = 1;
            objA = bVar.a(str, cVar);
            if (objA == coroutine_suspended) {
                return coroutine_suspended;
            }
            pVar = this;
            str3 = str2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str3 = (String) cVar.b;
            pVar = (p) cVar.f8891a;
            ResultKt.throwOnFailure(objA);
        }
        com.moloco.sdk.internal.x xVar = (com.moloco.sdk.internal.x) objA;
        if (!(xVar instanceof x.a)) {
            if (xVar instanceof x.b) {
                return new x.b(((C5109g) ((x.b) xVar).a()).b().get(0).b().get(0));
            }
            throw new NoWhenBranchMatchedException();
        }
        x.a aVar = (x.a) xVar;
        com.moloco.sdk.internal.o oVarA = pVar.a((com.moloco.sdk.internal.ortb.a) aVar.a());
        Object objA2 = aVar.a();
        a.C1507a c1507a = objA2 instanceof a.C1507a ? (a.C1507a) objA2 : null;
        Exception excB = c1507a != null ? c1507a.b() : null;
        Object objA3 = aVar.a();
        a.b bVar2 = objA3 instanceof a.b ? (a.b) objA3 : null;
        List<String> listB = bVar2 != null ? bVar2.b() : null;
        if (listB == null) {
            strJoinToString$default = "";
        } else {
            List<String> list = !listB.isEmpty() ? listB : null;
            if (list == null || (strJoinToString$default = CollectionsKt.joinToString$default(list, com.amazon.a.a.o.b.f.f4369a, " missingFields=", null, 0, null, null, 60, null)) == null) {
            }
        }
        MolocoLogger.error$default(MolocoLogger.INSTANCE, e, "parseBidResponse failed to parse BID json string. subType=" + oVarA + strJoinToString$default, excB, false, 8, null);
        MolocoAdError.ErrorType errorType = MolocoAdError.ErrorType.AD_BID_PARSE_ERROR;
        if (listB == null) {
            mapEmptyMap = MapsKt.emptyMap();
        } else {
            List<String> list2 = !listB.isEmpty() ? listB : null;
            if (list2 == null || (strJoinToString$default2 = CollectionsKt.joinToString$default(list2, com.amazon.a.a.o.b.f.f4369a, null, null, 0, null, null, 62, null)) == null || (mapEmptyMap = MapsKt.mapOf(TuplesKt.to("missing_fields", strJoinToString$default2))) == null) {
            }
        }
        return new x.a(com.moloco.sdk.internal.u.a(str3, errorType, oVarA, mapEmptyMap));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(String str, String str2, Continuation<? super com.moloco.sdk.internal.x<C5107e, com.moloco.sdk.internal.t>> continuation) {
        b bVar;
        p pVar;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i = bVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                bVar.e = i - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        }
        Object objA = bVar.c;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = bVar.e;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objA);
            MolocoLogger.debug$default(MolocoLogger.INSTANCE, e, "parse() called with bidResponseJson: " + str2, false, 4, null);
            bVar.f8890a = this;
            bVar.b = str;
            bVar.e = 1;
            objA = a(str2, bVar);
            if (objA != coroutine_suspended) {
                pVar = this;
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objA);
            return objA;
        }
        str = (String) bVar.b;
        pVar = (p) bVar.f8890a;
        ResultKt.throwOnFailure(objA);
        String str3 = str;
        String str4 = (String) objA;
        if (str4 == null) {
            return new x.a(com.moloco.sdk.internal.u.a(str3, MolocoAdError.ErrorType.AD_BID_PARSE_ERROR, com.moloco.sdk.internal.o.b, null, 8, null));
        }
        MolocoLogger.info$default(MolocoLogger.INSTANCE, e, "Processed the bidResponse, proceeding with parsing it.", null, false, 12, null);
        bVar.f8890a = null;
        bVar.b = null;
        bVar.e = 2;
        Object objB = pVar.b(str4, str3, bVar);
        return objB == coroutine_suspended ? coroutine_suspended : objB;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(String str, Continuation<? super String> continuation) {
        d dVar;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i = dVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                dVar.d = i - Integer.MIN_VALUE;
            } else {
                dVar = new d(continuation);
            }
        }
        Object objA = dVar.b;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = dVar.d;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objA);
            q qVar = this.b;
            dVar.f8892a = str;
            dVar.d = 1;
            objA = qVar.a(str, dVar);
            if (objA == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) dVar.f8892a;
            ResultKt.throwOnFailure(objA);
        }
        String str2 = (String) objA;
        if (str2 == null) {
            return str;
        }
        MolocoLogger.warn$default(MolocoLogger.INSTANCE, e, "Found no pre-preprocessor for the current mediation. Returning the original bid response.", null, false, 12, null);
        return str2;
    }

    public final com.moloco.sdk.internal.o a(com.moloco.sdk.internal.ortb.a aVar) {
        if (aVar instanceof a.C1507a) {
            return com.moloco.sdk.internal.o.c;
        }
        if (aVar instanceof a.b) {
            return com.moloco.sdk.internal.o.d;
        }
        throw new NoWhenBranchMatchedException();
    }
}
