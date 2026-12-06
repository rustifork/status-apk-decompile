package io.bidmachine.analytics.internal.F;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteFullException;
import com.facebook.AuthenticationTokenClaims;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public static final C1750a b = new C1750a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SQLiteDatabase f10097a;

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.F.a$a, reason: collision with other inner class name */
    public static final class C1750a {
        public /* synthetic */ C1750a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C1750a() {
        }
    }

    public a(SQLiteDatabase sQLiteDatabase) {
        this.f10097a = sQLiteDatabase;
    }

    private final Object c(String str) {
        try {
            Result.Companion companion = Result.INSTANCE;
            Cursor cursorRawQuery = this.f10097a.rawQuery(str, new String[0]);
            try {
                a(cursorRawQuery);
                int i = cursorRawQuery.getInt(0);
                if (i != 0 && i != 1) {
                    throw new IllegalArgumentException(("Column 't' must be 0 or 1, but was " + i).toString());
                }
                Object objM15024constructorimpl = Result.m15024constructorimpl(Integer.valueOf(i));
                CloseableKt.closeFinally(cursorRawQuery, null);
                return objM15024constructorimpl;
            } finally {
            }
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            return Result.m15024constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final Object a(io.bidmachine.analytics.internal.G.a aVar) {
        Object objM15024constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            ContentValues contentValues = new ContentValues();
            contentValues.put("id", aVar.b());
            contentValues.put("sid", aVar.f());
            contentValues.put("itm", aVar.c());
            contentValues.put(AuthenticationTokenClaims.JSON_KEY_IAT, Integer.valueOf(aVar.a()));
            contentValues.put("irv", Long.valueOf(aVar.d()));
            contentValues.put("itp", Integer.valueOf(aVar.e()));
            this.f10097a.insert("irec", null, contentValues);
            objM15024constructorimpl = Result.m15024constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM15024constructorimpl = Result.m15024constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM15027exceptionOrNullimpl = Result.m15027exceptionOrNullimpl(objM15024constructorimpl);
        if (thM15027exceptionOrNullimpl != null && (thM15027exceptionOrNullimpl instanceof SQLiteFullException)) {
            try {
                Result.Companion companion3 = Result.INSTANCE;
                this.f10097a.execSQL("DELETE FROM irec\nWHERE rowid NOT IN (\n    SELECT rowid FROM irec\n    ORDER BY itm DESC, rowid DESC\n    LIMIT 100\n)");
                Result.m15024constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                Result.m15024constructorimpl(ResultKt.createFailure(th2));
            }
        }
        return objM15024constructorimpl;
    }

    public final Object b(String str) {
        try {
            Result.Companion companion = Result.INSTANCE;
            Object objC = c(str);
            if (Result.m15030isFailureimpl(objC)) {
                Throwable thM15027exceptionOrNullimpl = Result.m15027exceptionOrNullimpl(objC);
                if (thM15027exceptionOrNullimpl == null) {
                    thM15027exceptionOrNullimpl = new Exception("Error while execute " + str);
                }
                return Result.m15024constructorimpl(ResultKt.createFailure(thM15027exceptionOrNullimpl));
            }
            if (Result.m15030isFailureimpl(objC)) {
                objC = null;
            }
            Integer num = (Integer) objC;
            if (num == null) {
                return Result.m15024constructorimpl(ResultKt.createFailure(new Exception("Empty result for " + str)));
            }
            boolean z = true;
            if (num.intValue() != 1) {
                z = false;
            }
            return Result.m15024constructorimpl(Boolean.valueOf(z));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            return Result.m15024constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final Object a(String str) {
        try {
            Result.Companion companion = Result.INSTANCE;
            this.f10097a.delete("irec", "itm < ?", new String[]{str});
            return Result.m15024constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            return Result.m15024constructorimpl(ResultKt.createFailure(th));
        }
    }

    private final void a(Cursor cursor) {
        if (cursor.getColumnCount() == 1) {
            if (StringsKt.equals(cursor.getColumnName(0), "t", false)) {
                if (cursor.moveToFirst()) {
                    if (!cursor.isLast()) {
                        throw new IllegalArgumentException("Query must return exactly one row, but returned more");
                    }
                    return;
                }
                throw new IllegalArgumentException("Query returned no rows");
            }
            throw new IllegalArgumentException(("Single column must be named 't', got '" + cursor.getColumnName(0) + '\'').toString());
        }
        throw new IllegalArgumentException(("Query must return exactly one column, got " + cursor.getColumnCount()).toString());
    }
}
