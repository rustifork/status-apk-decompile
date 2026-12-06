package com.inmobi.media;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: classes13.dex */
public final class S9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C4577ja f6160a;
    public final L5 b;
    public SQLiteDatabase c;
    public SQLiteDatabase d;
    public CoroutineDispatcher e;

    public S9(C4577ja sqLiteOpenHelper, L5 databaseConfig) {
        Intrinsics.checkNotNullParameter(sqLiteOpenHelper, "sqLiteOpenHelper");
        Intrinsics.checkNotNullParameter(databaseConfig, "databaseConfig");
        this.f6160a = sqLiteOpenHelper;
        this.b = databaseConfig;
    }

    public final Object a(String str, ContentValues contentValues, int i, ContinuationImpl continuationImpl) {
        Object objA = a(new R9(this, new P9(str, contentValues, i, null), null), continuationImpl);
        return objA == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objA : Unit.INSTANCE;
    }

    public static Object a(S9 s9, String str, ContentValues contentValues, String str2, String[] strArr, ContinuationImpl continuationImpl, int i) {
        String str3 = (i & 4) != 0 ? null : str2;
        String[] strArr2 = (i & 8) != 0 ? null : strArr;
        s9.getClass();
        Object objA = s9.a(new R9(s9, new Q9(str, contentValues, str3, strArr2, null), null), continuationImpl);
        return objA == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objA : Unit.INSTANCE;
    }

    public static /* synthetic */ Object a(S9 s9, String str, String str2, ContinuationImpl continuationImpl, int i) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        return s9.a(str, str2, (String[]) null, continuationImpl);
    }

    public final Object a(String str, String str2, String[] strArr, ContinuationImpl continuationImpl) {
        Object objA = a(new R9(this, new K9(str, str2, strArr, null), null), continuationImpl);
        return objA == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objA : Unit.INSTANCE;
    }

    public final Object a(String str, ContinuationImpl continuationImpl) {
        Object objA = a(new R9(this, new L9(str, null), null), continuationImpl);
        return objA == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objA : Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x004f, code lost:
    
        if (r8 == r1) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0061 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Function1 function1, Continuation continuation) {
        M9 m9;
        Object objInvoke;
        if (continuation instanceof M9) {
            m9 = (M9) continuation;
            int i = m9.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                m9.d = i - Integer.MIN_VALUE;
            } else {
                m9 = new M9(this, continuation);
            }
        }
        Object objWithContext = m9.b;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = m9.d;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objWithContext);
            CoroutineDispatcher coroutineDispatcher = this.e;
            if (coroutineDispatcher != null) {
                N9 n9 = new N9(function1, null);
                m9.f6025a = function1;
                m9.d = 1;
                objWithContext = BuildersKt.withContext(coroutineDispatcher, n9, m9);
            } else {
                m9.f6025a = null;
                m9.d = 2;
                objInvoke = function1.invoke(m9);
                if (objInvoke != coroutine_suspended) {
                    return objInvoke;
                }
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objWithContext);
            return objWithContext;
        }
        function1 = m9.f6025a;
        ResultKt.throwOnFailure(objWithContext);
        if (objWithContext != null) {
            return objWithContext;
        }
        m9.f6025a = null;
        m9.d = 2;
        objInvoke = function1.invoke(m9);
        if (objInvoke != coroutine_suspended) {
            return coroutine_suspended;
        }
    }
}
