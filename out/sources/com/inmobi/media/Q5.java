package com.inmobi.media;

import java.lang.ref.WeakReference;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public final class Q5 extends AbstractC4840sh {
    public static final /* synthetic */ int e = 0;
    public final C4442eg d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q5(Gh dao) {
        super(dao);
        Intrinsics.checkNotNullParameter(dao, "dao");
        this.d = new C4442eg(dao, new O5(this), this.c);
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x00c3, code lost:
    
        if (r0.a(r4) == r5) goto L49;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Vg vg, ContinuationImpl continuationImpl) {
        P5 p5;
        Vg vg2 = vg;
        if (continuationImpl instanceof P5) {
            p5 = (P5) continuationImpl;
            int i = p5.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                p5.d = i - Integer.MIN_VALUE;
            } else {
                p5 = new P5(this, continuationImpl);
            }
        }
        Object objA = p5.b;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = p5.d;
        try {
            try {
            } catch (Exception e2) {
                e = e2;
            }
            if (i2 == 0) {
                ResultKt.throwOnFailure(objA);
                Intrinsics.checkNotNullExpressionValue("Q5", "TAG");
                String str = "DeferredResolutionStrategy: Adding ping with ID " + vg2.b + " to the database";
                p5.f6089a = vg2;
                p5.d = 1;
                objA = a(vg2, p5);
                if (objA == coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Vg vg3 = p5.f6089a;
                ResultKt.throwOnFailure(objA);
                return Unit.INSTANCE;
            }
            vg2 = p5.f6089a;
            ResultKt.throwOnFailure(objA);
            int iOrdinal = ((EnumC4756ph) objA).ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal != 1) {
                    if (iOrdinal == 2) {
                        return Unit.INSTANCE;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                WeakReference weakReference = (WeakReference) this.b.get(vg2.h);
                Vg vg4 = vg2;
                try {
                    AbstractC4840sh.a(0, "Database capacity exceeded for pings", (short) 2248, vg4, System.currentTimeMillis(), weakReference != null ? (InterfaceC4728oh) weakReference.get() : null);
                    return Unit.INSTANCE;
                } catch (Exception e3) {
                    e = e3;
                    vg2 = vg4;
                    Vg vg5 = vg2;
                    Intrinsics.checkNotNullExpressionValue("Q5", "TAG");
                    String str2 = "Error while adding ping to database: " + e.getMessage();
                    WeakReference weakReference2 = (WeakReference) this.b.get(vg5.h);
                    InterfaceC4728oh interfaceC4728oh = weakReference2 != null ? (InterfaceC4728oh) weakReference2.get() : null;
                    String message = e.getMessage();
                    if (message == null) {
                        message = "Unknown error";
                    }
                    AbstractC4840sh.a(0, message, (short) 2244, vg5, System.currentTimeMillis(), interfaceC4728oh);
                    return Unit.INSTANCE;
                }
            }
            C4442eg c4442eg = this.d;
            p5.f6089a = vg2;
            p5.d = 2;
        } catch (Error e4) {
            Intrinsics.checkNotNullExpressionValue("Q5", "TAG");
            String str3 = "Error while adding ping to database: " + e4.getMessage();
            throw e4;
        }
    }
}
