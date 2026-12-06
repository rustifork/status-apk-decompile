package com.moloco.sdk.acm.db;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes14.dex */
public interface d {

    public static final class a {

        /* JADX INFO: renamed from: com.moloco.sdk.acm.db.d$a$a, reason: collision with other inner class name */
        @DebugMetadata(c = "com.moloco.sdk.acm.db.MetricsDAO$DefaultImpls", f = "MetricsDAO.kt", i = {0, 0, 0, 1}, l = {58, 62}, m = "deleteAndReturnDeletedEvents", n = {"$this", "deletedEvents", "eventsToDeleteChunk", "deletedEvents"}, s = {"L$0", "L$1", "L$2", "L$0"})
        public static final class C1495a extends ContinuationImpl {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public Object f8577a;
            public Object b;
            public Object c;
            public /* synthetic */ Object d;
            public int e;

            public C1495a(Continuation<? super C1495a> continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.d = obj;
                this.e |= Integer.MIN_VALUE;
                return a.a(null, this);
            }
        }

        @DebugMetadata(c = "com.moloco.sdk.acm.db.MetricsDAO$DefaultImpls", f = "MetricsDAO.kt", i = {0}, l = {69, 70}, m = "resetDatabase", n = {"$this"}, s = {"L$0"})
        public static final class b extends ContinuationImpl {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public Object f8578a;
            public /* synthetic */ Object b;
            public int c;

            public b(Continuation<? super b> continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.b = obj;
                this.c |= Integer.MIN_VALUE;
                return a.b(null, this);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:20:0x005b  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x006c  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x00a2 -> B:32:0x00a4). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static Object a(d dVar, Continuation<? super List<com.moloco.sdk.acm.db.b>> continuation) {
            C1495a c1495a;
            List arrayList;
            List<com.moloco.sdk.acm.db.b> listB;
            if (continuation instanceof C1495a) {
                c1495a = (C1495a) continuation;
                int i = c1495a.e;
                if ((i & Integer.MIN_VALUE) != 0) {
                    c1495a.e = i - Integer.MIN_VALUE;
                } else {
                    c1495a = new C1495a(continuation);
                }
            }
            Object obj = c1495a.d;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = c1495a.e;
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                arrayList = new ArrayList();
                listB = dVar.b();
                if (listB.isEmpty()) {
                }
                return coroutine_suspended;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                List list = (List) c1495a.f8577a;
                ResultKt.throwOnFailure(obj);
                return list;
            }
            List<com.moloco.sdk.acm.db.b> list2 = (List) c1495a.c;
            arrayList = (List) c1495a.b;
            d dVar2 = (d) c1495a.f8577a;
            ResultKt.throwOnFailure(obj);
            arrayList.addAll(list2);
            dVar = dVar2;
            listB = dVar.b();
            if (listB.isEmpty()) {
                c1495a.f8577a = arrayList;
                c1495a.b = null;
                c1495a.c = null;
                c1495a.e = 2;
                if (dVar.d(c1495a) != coroutine_suspended) {
                    return arrayList;
                }
            } else {
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listB, 10));
                Iterator<T> it = listB.iterator();
                while (it.hasNext()) {
                    arrayList2.add(Boxing.boxLong(((com.moloco.sdk.acm.db.b) it.next()).i()));
                }
                c1495a.f8577a = dVar;
                c1495a.b = arrayList;
                c1495a.c = listB;
                c1495a.e = 1;
                if (dVar.a(arrayList2, c1495a) != coroutine_suspended) {
                    dVar2 = dVar;
                    list2 = listB;
                    arrayList.addAll(list2);
                    dVar = dVar2;
                    listB = dVar.b();
                    if (listB.isEmpty()) {
                    }
                }
            }
            return coroutine_suspended;
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x0053, code lost:
        
            if (r5.d(r0) == r1) goto L21;
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static Object b(d dVar, Continuation<? super Unit> continuation) {
            b bVar;
            if (continuation instanceof b) {
                bVar = (b) continuation;
                int i = bVar.c;
                if ((i & Integer.MIN_VALUE) != 0) {
                    bVar.c = i - Integer.MIN_VALUE;
                } else {
                    bVar = new b(continuation);
                }
            }
            Object obj = bVar.b;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = bVar.c;
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                bVar.f8578a = dVar;
                bVar.c = 1;
                if (dVar.b(bVar) != coroutine_suspended) {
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
            dVar = (d) bVar.f8578a;
            ResultKt.throwOnFailure(obj);
            bVar.f8578a = null;
            bVar.c = 2;
        }
    }

    long a(b bVar);

    b a(long j);

    Object a(List<Long> list, Continuation<? super Unit> continuation);

    Object a(Continuation<? super List<b>> continuation);

    List<b> a();

    List<Long> a(List<b> list);

    Object b(Continuation<? super Unit> continuation);

    List<b> b();

    List<Long> b(List<b> list);

    Object c(Continuation<? super Unit> continuation);

    Object d(Continuation<? super Unit> continuation);
}
