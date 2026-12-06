package com.inmobi.media;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__BuildersKt;

/* JADX INFO: loaded from: classes13.dex */
public final class Ja extends SuspendLambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Ka f5960a;
    public final /* synthetic */ long b;
    public final /* synthetic */ String c;
    public final /* synthetic */ int d;
    public final /* synthetic */ String e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Ja(Ka ka, long j, String str, int i, String str2, Continuation continuation) {
        super(1, continuation);
        this.f5960a = ka;
        this.b = j;
        this.c = str;
        this.d = i;
        this.e = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new Ja(this.f5960a, this.b, this.c, this.d, this.e, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((Ja) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Type inference failed for: r0v15, types: [T, com.inmobi.media.j3] */
    /* JADX WARN: Type inference failed for: r3v1, types: [T, com.inmobi.media.j3] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws InterruptedException {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        ArrayList arrayList = new ArrayList();
        CopyOnWriteArrayList copyOnWriteArrayList = AbstractC4381ca.f6370a;
        ArrayList arrayList2 = new ArrayList();
        Ha ha = new Ha();
        ArrayList arrayList3 = new ArrayList();
        BuildersKt__BuildersKt.runBlocking$default(null, new Ga(ha, arrayList3, null), 1, null);
        Iterator it = arrayList3.iterator();
        while (it.hasNext()) {
            arrayList2.add(new Oa((Ia) it.next()));
        }
        arrayList.addAll(arrayList2);
        Iterator it2 = arrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            Object next = it2.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            Ka ka = this.f5960a;
            long j = this.b;
            Oa oa = (Oa) ((La) next);
            long j2 = oa.f6073a.c.b;
            if (j >= j2 && j - j2 <= ka.f5981a) {
                String str = this.c;
                int i = this.d;
                oa.a("Message - " + str + ", Reason - " + i + ", Timestamp - " + j + ", Data - " + this.e);
                oa.b(String.valueOf(i));
                Throwable thM15027exceptionOrNullimpl = Result.m15027exceptionOrNullimpl(oa.b());
                if (thM15027exceptionOrNullimpl != null) {
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        Ref.ObjectRef objectRef = new Ref.ObjectRef();
                        ?? c4570j3 = new C4570j3(thM15027exceptionOrNullimpl);
                        objectRef.element = c4570j3;
                        Ba.a(c4570j3);
                        Object objA = oa.a();
                        Throwable thM15027exceptionOrNullimpl2 = Result.m15027exceptionOrNullimpl(objA);
                        if (thM15027exceptionOrNullimpl2 != null) {
                            try {
                                ?? c4570j32 = new C4570j3(thM15027exceptionOrNullimpl2);
                                objectRef.element = c4570j32;
                                Ba.a(c4570j32);
                                objA = Result.m15024constructorimpl(Unit.INSTANCE);
                            } catch (Throwable th) {
                                Result.Companion companion2 = Result.INSTANCE;
                                objA = Result.m15024constructorimpl(ResultKt.createFailure(th));
                            }
                        }
                        Result.m15024constructorimpl(Result.m15023boximpl(objA));
                    } catch (Throwable th2) {
                        Result.Companion companion3 = Result.INSTANCE;
                        Result.m15024constructorimpl(ResultKt.createFailure(th2));
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }
}
