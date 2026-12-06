package com.inmobi.media;

import android.content.ContentValues;
import android.database.DatabaseUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes13.dex */
public final class Gh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final S9 f5897a;

    public Gh(S9 databaseHelper) {
        Intrinsics.checkNotNullParameter(databaseHelper, "databaseHelper");
        this.f5897a = databaseHelper;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Vg vg, int i, ContinuationImpl continuationImpl) {
        Ch ch;
        Ref.BooleanRef booleanRef;
        if (continuationImpl instanceof Ch) {
            ch = (Ch) continuationImpl;
            int i2 = ch.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ch.d = i2 - Integer.MIN_VALUE;
            } else {
                ch = new Ch(this, continuationImpl);
            }
        }
        Object obj = ch.b;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = ch.d;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
            S9 s9 = this.f5897a;
            Dh dh = new Dh(vg, i, booleanRef2, null);
            ch.f5806a = booleanRef2;
            ch.d = 1;
            s9.getClass();
            if (s9.a(new R9(s9, dh, null), ch) == coroutine_suspended) {
                return coroutine_suspended;
            }
            booleanRef = booleanRef2;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            booleanRef = ch.f5806a;
            ResultKt.throwOnFailure(obj);
        }
        return Boxing.boxBoolean(booleanRef.element);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r8v5, types: [T, com.inmobi.media.Za] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Vg vg, int i, ContinuationImpl continuationImpl) {
        Eh eh;
        Ref.ObjectRef objectRef;
        if (continuationImpl instanceof Eh) {
            eh = (Eh) continuationImpl;
            int i2 = eh.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                eh.d = i2 - Integer.MIN_VALUE;
            } else {
                eh = new Eh(this, continuationImpl);
            }
        }
        Object objA = eh.b;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = eh.d;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objA);
            eh.f5849a = vg;
            eh.d = 1;
            objA = a(vg, i, eh);
            if (objA != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i3 != 1) {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef = (Ref.ObjectRef) eh.f5849a;
            ResultKt.throwOnFailure(objA);
            return objectRef.element;
        }
        vg = (Vg) eh.f5849a;
        ResultKt.throwOnFailure(objA);
        if (((Boolean) objA).booleanValue()) {
            return new Xa(vg);
        }
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = new Za(vg);
        S9 s9 = this.f5897a;
        Fh fh = new Fh(this, vg, objectRef2, null);
        eh.f5849a = objectRef2;
        eh.d = 2;
        s9.getClass();
        if (s9.a(new R9(s9, fh, null), eh) != coroutine_suspended) {
            objectRef = objectRef2;
            return objectRef.element;
        }
        return coroutine_suspended;
    }

    public final Object a(String str, ContinuationImpl continuationImpl) {
        String str2 = "SELECT COUNT(*) FROM pings WHERE priority='" + str + "'";
        S9 s9 = this.f5897a;
        s9.getClass();
        return s9.a(new J9(s9, str2, null), continuationImpl);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Integer num, String str, long j, ContinuationImpl continuationImpl) {
        Ah ah;
        if (continuationImpl instanceof Ah) {
            ah = (Ah) continuationImpl;
            int i = ah.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ah.c = i - Integer.MIN_VALUE;
            } else {
                ah = new Ah(this, continuationImpl);
            }
        }
        Object objA = ah.f5767a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = ah.c;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objA);
            if (num != null) {
                String str2 = " LIMIT " + num.intValue();
                if (str2 == null) {
                    str2 = "";
                }
                String str3 = "SELECT * FROM pings WHERE priority='" + str + "' AND retry_count=0 AND time_created<" + j + " AND status=\"idle\" ORDER BY time_created ASC" + str2;
                S9 s9 = this.f5897a;
                ah.c = 1;
                s9.getClass();
                objA = s9.a(new O9(s9, str3, null), ah);
                if (objA == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objA);
        }
        Iterable iterable = (Iterable) objA;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(Hh.a((ContentValues) it.next()));
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(String str, ContinuationImpl continuationImpl) {
        Bh bh;
        if (continuationImpl instanceof Bh) {
            bh = (Bh) continuationImpl;
            int i = bh.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                bh.c = i - Integer.MIN_VALUE;
            } else {
                bh = new Bh(this, continuationImpl);
            }
        }
        Object objA = bh.f5787a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = bh.c;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objA);
            String str2 = "SELECT id FROM pings WHERE id=" + DatabaseUtils.sqlEscapeString(str) + " LIMIT 1";
            S9 s9 = this.f5897a;
            bh.c = 1;
            s9.getClass();
            objA = s9.a(new O9(s9, str2, null), bh);
            if (objA == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objA);
        }
        return Boxing.boxBoolean(!((Collection) objA).isEmpty());
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(String str, Integer num, ContinuationImpl continuationImpl) {
        C5033zh c5033zh;
        if (continuationImpl instanceof C5033zh) {
            c5033zh = (C5033zh) continuationImpl;
            int i = c5033zh.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                c5033zh.c = i - Integer.MIN_VALUE;
            } else {
                c5033zh = new C5033zh(this, continuationImpl);
            }
        }
        Object objA = c5033zh.f6864a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c5033zh.c;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objA);
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (num != null) {
                String str2 = " LIMIT " + num.intValue();
                if (str2 == null) {
                    str2 = "";
                }
                String str3 = "SELECT * FROM pings WHERE priority='" + str + "' AND retry_count>=1 AND retryAfter<=" + jCurrentTimeMillis + " AND status=\"failed\" ORDER BY time_created ASC" + str2;
                S9 s9 = this.f5897a;
                c5033zh.c = 1;
                s9.getClass();
                objA = s9.a(new O9(s9, str3, null), c5033zh);
                if (objA == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objA);
        }
        Iterable iterable = (Iterable) objA;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(Hh.a((ContentValues) it.next()));
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(String str, String str2, Integer num, ContinuationImpl continuationImpl) {
        C5005yh c5005yh;
        if (continuationImpl instanceof C5005yh) {
            c5005yh = (C5005yh) continuationImpl;
            int i = c5005yh.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                c5005yh.c = i - Integer.MIN_VALUE;
            } else {
                c5005yh = new C5005yh(this, continuationImpl);
            }
        }
        Object objA = c5005yh.f6842a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c5005yh.c;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objA);
            if (num != null) {
                String str3 = " LIMIT " + num.intValue();
                if (str3 == null) {
                    str3 = "";
                }
                String str4 = "SELECT * FROM pings WHERE priority='" + str + "' AND status=\"" + str2 + "\" ORDER BY time_created ASC" + str3;
                S9 s9 = this.f5897a;
                c5005yh.c = 1;
                s9.getClass();
                objA = s9.a(new O9(s9, str4, null), c5005yh);
                if (objA == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objA);
        }
        Iterable iterable = (Iterable) objA;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(Hh.a((ContentValues) it.next()));
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(String str, Integer num, ContinuationImpl continuationImpl) {
        C4978xh c4978xh;
        if (continuationImpl instanceof C4978xh) {
            c4978xh = (C4978xh) continuationImpl;
            int i = c4978xh.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4978xh.c = i - Integer.MIN_VALUE;
            } else {
                c4978xh = new C4978xh(this, continuationImpl);
            }
        }
        Object objA = c4978xh.f6818a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c4978xh.c;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objA);
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (num != null) {
                String str2 = " LIMIT " + num.intValue();
                if (str2 == null) {
                    str2 = "";
                }
                String str3 = "SELECT * FROM pings WHERE priority='" + str + "' AND (retryAfter IS NULL OR retryAfter<=" + jCurrentTimeMillis + ")  AND status!=\"in_progress\" ORDER BY time_created ASC" + str2;
                S9 s9 = this.f5897a;
                c4978xh.c = 1;
                s9.getClass();
                objA = s9.a(new O9(s9, str3, null), c4978xh);
                if (objA == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objA);
        }
        Iterable iterable = (Iterable) objA;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(Hh.a((ContentValues) it.next()));
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(long j, long j2, ContinuationImpl continuationImpl) {
        C4924vh c4924vh;
        if (continuationImpl instanceof C4924vh) {
            c4924vh = (C4924vh) continuationImpl;
            int i = c4924vh.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4924vh.d = i - Integer.MIN_VALUE;
            } else {
                c4924vh = new C4924vh(this, continuationImpl);
            }
        }
        Object obj = c4924vh.b;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c4924vh.d;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ArrayList arrayList = c4924vh.f6776a;
            ResultKt.throwOnFailure(obj);
            return arrayList;
        }
        ResultKt.throwOnFailure(obj);
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str = "((priority='normal' AND time_created<" + (jCurrentTimeMillis - j) + ") OR (priority='high' AND time_created<" + (jCurrentTimeMillis - j2) + "))";
        ArrayList arrayList2 = new ArrayList();
        S9 s9 = this.f5897a;
        C4951wh c4951wh = new C4951wh(str, arrayList2, null);
        c4924vh.f6776a = arrayList2;
        c4924vh.d = 1;
        s9.getClass();
        return s9.a(new R9(s9, c4951wh, null), c4924vh) == coroutine_suspended ? coroutine_suspended : arrayList2;
    }
}
