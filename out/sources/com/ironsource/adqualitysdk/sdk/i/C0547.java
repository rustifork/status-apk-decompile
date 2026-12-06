package com.ironsource.adqualitysdk.sdk.i;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.ironsource.adqualitysdk.sdk.StringFog;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ϟ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0547 extends SQLiteOpenHelper {
    public C0547(Context context, String str) {
        super(context, str, (SQLiteDatabase.CursorFactory) null, 1);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        if (!sQLiteDatabase.isReadOnly()) {
            sQLiteDatabase.execSQL(StringFog.decrypt("nr3tP11eB+6hnckRd3F446uWkTde\n", "zu+seBAfJ4g=\n"));
        }
        sQLiteDatabase.execSQL(StringFog.decrypt("7iQ6bFm0vEbsNDNoLbjaMuM5Kw1IqdVB+SVfRnuu72bCBBoFZpTlMvkzJ3ktoc5b4DctdC262UuB\nVglMYdHIV/UiVg==\n", "rXZ/LQ3xnBI=\n"));
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }
}
