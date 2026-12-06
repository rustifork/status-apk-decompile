package io.bidmachine.analytics.internal.F;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.facebook.gamingservices.cloudgaming.internal.SDKAnalyticsEvents;
import io.bidmachine.analytics.internal.I.g;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class b {
    public static final a b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SQLiteDatabase f10098a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.F.b$b, reason: collision with other inner class name */
    static final class C1751b extends Lambda implements Function1 {
        final /* synthetic */ ContentValues b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C1751b(ContentValues contentValues) {
            super(1);
            this.b = contentValues;
        }

        public final void a(List list) {
            SQLiteDatabase sQLiteDatabase = b.this.f10098a;
            ContentValues contentValues = this.b;
            String[] strArrA = null;
            String strA = list != null ? io.bidmachine.analytics.internal.I.a.a(list, "id IN") : null;
            if (list != null) {
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((io.bidmachine.analytics.internal.G.c) it.next()).c());
                }
                strArrA = io.bidmachine.analytics.internal.I.a.a(arrayList);
            }
            sQLiteDatabase.update("monitor_record", contentValues, strA, strArrA);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((List) obj);
            return Unit.INSTANCE;
        }
    }

    static final class c extends Lambda implements Function1 {
        c() {
            super(1);
        }

        public final void a(List list) {
            SQLiteDatabase sQLiteDatabase = b.this.f10098a;
            String[] strArrA = null;
            String strA = list != null ? io.bidmachine.analytics.internal.I.a.a(list, "id IN") : null;
            if (list != null) {
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((io.bidmachine.analytics.internal.G.c) it.next()).c());
                }
                strArrA = io.bidmachine.analytics.internal.I.a.a(arrayList);
            }
            sQLiteDatabase.delete("monitor_record", strA, strArrA);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((List) obj);
            return Unit.INSTANCE;
        }
    }

    public b(SQLiteDatabase sQLiteDatabase) {
        this.f10098a = sQLiteDatabase;
    }

    public final Object b(List list) {
        return a(false, list);
    }

    public final Object c(List list) {
        return a(true, list);
    }

    public final Object a(io.bidmachine.analytics.internal.G.c cVar) {
        try {
            Result.Companion companion = Result.INSTANCE;
            ContentValues contentValues = new ContentValues();
            contentValues.put("id", cVar.c());
            contentValues.put("name", cVar.d());
            contentValues.put("timestamp", Long.valueOf(cVar.f()));
            contentValues.put(SDKAnalyticsEvents.PARAMETER_SESSION_ID, cVar.e());
            contentValues.put("data", g.b(cVar.a(), cVar.c()));
            contentValues.put("error", g.b(cVar.b(), cVar.c()));
            this.f10098a.insert("monitor_record", null, contentValues);
            return Result.m15024constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            return Result.m15024constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final Object a(String str, String str2) {
        return a(str, str2, (Integer) null);
    }

    public final Object a(String str, String str2, Integer num) {
        return a("name = ? AND session_id = ? AND is_reserved = 0", new String[]{str, str2}, num != null ? num.toString() : null);
    }

    private final Object a(String str, String[] strArr, String str2) {
        ArrayList arrayList = new ArrayList();
        try {
            Result.Companion companion = Result.INSTANCE;
            Cursor cursorQuery = this.f10098a.query("monitor_record", new String[]{"id", "name", "timestamp", SDKAnalyticsEvents.PARAMETER_SESSION_ID, "data", "error"}, str, strArr, null, null, "timestamp DESC", str2);
            while (cursorQuery.moveToNext()) {
                try {
                    try {
                        Result.Companion companion2 = Result.INSTANCE;
                        String string = cursorQuery.getString(0);
                        try {
                            try {
                                Result.m15024constructorimpl(Boolean.valueOf(arrayList.add(new io.bidmachine.analytics.internal.G.c(string, cursorQuery.getString(1), cursorQuery.getString(3), cursorQuery.getLong(2), g.a(cursorQuery.getBlob(4), string), g.a(cursorQuery.getBlob(5), string)))));
                            } catch (Throwable th) {
                                th = th;
                                Result.Companion companion3 = Result.INSTANCE;
                                Result.m15024constructorimpl(ResultKt.createFailure(th));
                            }
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                } finally {
                }
            }
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(cursorQuery, null);
            Result.m15024constructorimpl(unit);
        } catch (Throwable th4) {
            Result.Companion companion4 = Result.INSTANCE;
            Result.m15024constructorimpl(ResultKt.createFailure(th4));
        }
        Result.Companion companion5 = Result.INSTANCE;
        return Result.m15024constructorimpl(arrayList);
    }

    public final Object a() {
        return a(false, (List) null);
    }

    private final Object a(boolean z, List list) {
        try {
            Result.Companion companion = Result.INSTANCE;
            ContentValues contentValues = new ContentValues();
            contentValues.put("is_reserved", Boolean.valueOf(z));
            io.bidmachine.analytics.internal.I.a.a(list, this.f10098a, 0, new C1751b(contentValues), 2, null);
            return Result.m15024constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            return Result.m15024constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final Object a(List list) {
        try {
            Result.Companion companion = Result.INSTANCE;
            io.bidmachine.analytics.internal.I.a.a(list, this.f10098a, 0, new c(), 2, null);
            return Result.m15024constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            return Result.m15024constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final Object a(String str, List list) {
        try {
            Result.Companion companion = Result.INSTANCE;
            this.f10098a.delete("monitor_record", "session_id != ? OR " + io.bidmachine.analytics.internal.I.a.a(list, "name NOT IN"), io.bidmachine.analytics.internal.I.a.a(CollectionsKt.plus((Collection) CollectionsKt.listOf(str), (Iterable) list)));
            return Result.m15024constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            return Result.m15024constructorimpl(ResultKt.createFailure(th));
        }
    }
}
