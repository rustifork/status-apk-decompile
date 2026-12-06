package com.inmobi.media;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import io.ktor.sse.ServerSentEventKt;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.ja, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4577ja extends SQLiteOpenHelper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final L5 f6507a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4577ja(L5 databaseConfig) {
        super(databaseConfig.f6001a, "com.im_11.4.0.db", (SQLiteDatabase.CursorFactory) null, 1);
        Intrinsics.checkNotNullParameter(databaseConfig, "databaseConfig");
        this.f6507a = databaseConfig;
    }

    public static void a(SQLiteDatabase sQLiteDatabase, C4336am c4336am) {
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS " + c4336am.f6341a + ServerSentEventKt.SPACE + c4336am.b);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final String getDatabaseName() {
        this.f6507a.getClass();
        return "com.im_11.4.0.db";
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onConfigure(SQLiteDatabase sQLiteDatabase) {
        super.onConfigure(sQLiteDatabase);
        if (this.f6507a.c != 2 || sQLiteDatabase == null) {
            return;
        }
        sQLiteDatabase.disableWriteAheadLogging();
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        if (sQLiteDatabase != null) {
            Iterator it = this.f6507a.b.iterator();
            while (it.hasNext()) {
                a(sQLiteDatabase, (C4336am) it.next());
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }
}
