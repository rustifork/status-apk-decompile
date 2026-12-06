package com.inmobi.media;

import android.content.ContentValues;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.xc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4973xc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final S9 f6814a;
    public WeakReference b;

    public C4973xc(S9 databaseHelper) {
        Intrinsics.checkNotNullParameter(databaseHelper, "databaseHelper");
        this.f6814a = databaseHelper;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(C4779qc c4779qc, ContinuationImpl continuationImpl) {
        C4919vc c4919vc;
        if (continuationImpl instanceof C4919vc) {
            c4919vc = (C4919vc) continuationImpl;
            int i = c4919vc.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4919vc.c = i - Integer.MIN_VALUE;
            } else {
                c4919vc = new C4919vc(this, continuationImpl);
            }
        }
        Object obj = c4919vc.f6771a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c4919vc.c;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            S9 s9 = this.f6814a;
            ContentValues contentValuesA = AbstractC5028zc.a(c4779qc);
            c4919vc.c = 1;
            if (s9.a("logs_v2", contentValuesA, 4, c4919vc) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        WeakReference weakReference = this.b;
        if (weakReference != null && ((C4324aa) weakReference.get()) != null) {
            C4324aa.a();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(C4779qc c4779qc, ContinuationImpl continuationImpl) {
        C4946wc c4946wc;
        if (continuationImpl instanceof C4946wc) {
            c4946wc = (C4946wc) continuationImpl;
            int i = c4946wc.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4946wc.c = i - Integer.MIN_VALUE;
            } else {
                c4946wc = new C4946wc(this, continuationImpl);
            }
        }
        C4946wc c4946wc2 = c4946wc;
        Object obj = c4946wc2.f6794a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c4946wc2.c;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            S9 s9 = this.f6814a;
            ContentValues contentValuesA = AbstractC5028zc.a(c4779qc);
            String[] strArr = {c4779qc.f6657a};
            c4946wc2.c = 1;
            if (S9.a(s9, "logs_v2", contentValuesA, "filename=?", strArr, c4946wc2, 16) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        WeakReference weakReference = this.b;
        if (weakReference != null && ((C4324aa) weakReference.get()) != null) {
            C4324aa.a();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(ContinuationImpl continuationImpl) {
        C4835sc c4835sc;
        if (continuationImpl instanceof C4835sc) {
            c4835sc = (C4835sc) continuationImpl;
            int i = c4835sc.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4835sc.c = i - Integer.MIN_VALUE;
            } else {
                c4835sc = new C4835sc(this, continuationImpl);
            }
        }
        Object objA = c4835sc.f6706a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c4835sc.c;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objA);
            S9 s9 = this.f6814a;
            c4835sc.c = 1;
            s9.getClass();
            objA = s9.a(new O9(s9, "SELECT * FROM logs_v2 WHERE hasLoggerFinished=1", null), c4835sc);
            if (objA == coroutine_suspended) {
                return coroutine_suspended;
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
            arrayList.add(AbstractC5028zc.a((ContentValues) it.next()));
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(String str, ContinuationImpl continuationImpl) {
        C4892uc c4892uc;
        if (continuationImpl instanceof C4892uc) {
            c4892uc = (C4892uc) continuationImpl;
            int i = c4892uc.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4892uc.c = i - Integer.MIN_VALUE;
            } else {
                c4892uc = new C4892uc(this, continuationImpl);
            }
        }
        Object objA = c4892uc.f6749a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c4892uc.c;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objA);
            S9 s9 = this.f6814a;
            c4892uc.c = 1;
            s9.getClass();
            objA = s9.a(new J9(s9, "SELECT COUNT(*) FROM logs_v2 WHERE filename='" + str + "'", null), c4892uc);
            if (objA == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objA);
        }
        return Boxing.boxBoolean(((Number) objA).intValue() != 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(ContinuationImpl continuationImpl) {
        C4863tc c4863tc;
        if (continuationImpl instanceof C4863tc) {
            c4863tc = (C4863tc) continuationImpl;
            int i = c4863tc.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4863tc.c = i - Integer.MIN_VALUE;
            } else {
                c4863tc = new C4863tc(this, continuationImpl);
            }
        }
        Object objA = c4863tc.f6728a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c4863tc.c;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objA);
            S9 s9 = this.f6814a;
            c4863tc.c = 1;
            s9.getClass();
            objA = s9.a(new O9(s9, "SELECT * FROM logs_v2 WHERE hasLoggerFinished=0", null), c4863tc);
            if (objA == coroutine_suspended) {
                return coroutine_suspended;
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
            arrayList.add(AbstractC5028zc.a((ContentValues) it.next()));
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(long j, int i, ContinuationImpl continuationImpl) {
        C4807rc c4807rc;
        if (continuationImpl instanceof C4807rc) {
            c4807rc = (C4807rc) continuationImpl;
            int i2 = c4807rc.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c4807rc.c = i2 - Integer.MIN_VALUE;
            } else {
                c4807rc = new C4807rc(this, continuationImpl);
            }
        }
        Object objA = c4807rc.f6683a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c4807rc.c;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objA);
            S9 s9 = this.f6814a;
            c4807rc.c = 1;
            s9.getClass();
            objA = s9.a(new O9(s9, "SELECT * FROM logs_v2 WHERE id NOT IN (SELECT id FROM ( SELECT id FROM logs_v2 WHERE saveTimestamp > " + j + " ORDER BY saveTimestamp DESC LIMIT " + i + ") AS recent_logs);", null), c4807rc);
            if (objA == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objA);
        }
        Iterable iterable = (Iterable) objA;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(AbstractC5028zc.a((ContentValues) it.next()));
        }
        return arrayList;
    }

    public final Object a(String str, ContinuationImpl continuationImpl) {
        Object objA = S9.a(this.f6814a, "logs_v2", "filename='" + str + "'", continuationImpl, 4);
        return objA == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objA : Unit.INSTANCE;
    }
}
