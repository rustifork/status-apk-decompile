package com.bytedance.sdk.component.vCE.IlO.IlO.IlO;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.bytedance.sdk.component.vCE.IlO.lEW;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes9.dex */
public class tV extends SQLiteOpenHelper {
    final Context IlO;

    public tV(Context context) {
        super(context, "ttadlog.db", (SQLiteDatabase.CursorFactory) null, 1);
        this.IlO = context;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        try {
            IlO(sQLiteDatabase);
        } catch (Throwable unused) {
        }
    }

    private void IlO(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL(com.bytedance.sdk.component.vCE.IlO.IlO.IlO.IlO.IlO.MY(lEW.Bc().tV().MY()));
        sQLiteDatabase.execSQL(com.bytedance.sdk.component.vCE.IlO.IlO.IlO.IlO.tV.EO(lEW.Bc().tV().IlO()));
        sQLiteDatabase.execSQL(com.bytedance.sdk.component.vCE.IlO.IlO.IlO.IlO.Bc.EO(lEW.Bc().tV().tV()));
        sQLiteDatabase.execSQL(com.bytedance.sdk.component.vCE.IlO.IlO.IlO.IlO.vCE.IlO(lEW.Bc().tV().Cc()));
        sQLiteDatabase.execSQL(com.bytedance.sdk.component.vCE.IlO.vCE.vCE.MY());
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        try {
            if (i > i2) {
                MY(sQLiteDatabase);
                IlO(sQLiteDatabase);
            } else {
                IlO(sQLiteDatabase);
            }
        } catch (Throwable unused) {
        }
    }

    private void MY(SQLiteDatabase sQLiteDatabase) {
        ArrayList<String> arrayListEO = EO(sQLiteDatabase);
        if (arrayListEO == null || arrayListEO.size() <= 0) {
            return;
        }
        Iterator<String> it = arrayListEO.iterator();
        while (it.hasNext()) {
            sQLiteDatabase.execSQL(String.format("DROP TABLE IF EXISTS %s ;", it.next()));
        }
    }

    private ArrayList<String> EO(SQLiteDatabase sQLiteDatabase) {
        ArrayList<String> arrayList = new ArrayList<>();
        try {
            Cursor cursorRawQuery = sQLiteDatabase.rawQuery("select name from sqlite_master where type='table' order by name", null);
            if (cursorRawQuery != null) {
                while (cursorRawQuery.moveToNext()) {
                    String string = cursorRawQuery.getString(0);
                    if (!string.equals("android_metadata") && !string.equals("sqlite_sequence")) {
                        arrayList.add(string);
                    }
                }
                cursorRawQuery.close();
            }
        } catch (Exception unused) {
        }
        return arrayList;
    }
}
