package com.mbridge.msdk.foundation.db;

import android.content.ContentValues;
import android.database.Cursor;
import androidx.compose.material3.internal.CalendarModelKt;

/* JADX INFO: compiled from: FqInfoDao.java */
/* JADX INFO: loaded from: classes13.dex */
public class i extends a<com.mbridge.msdk.foundation.entity.f> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static i f7396a;

    private i(f fVar) {
        super(fVar);
    }

    public static synchronized i a(f fVar) {
        if (f7396a == null) {
            f7396a = new i(fVar);
        }
        return f7396a;
    }

    public synchronized void a(String str) {
        try {
            String[] strArr = {String.valueOf(System.currentTimeMillis() - CalendarModelKt.MillisecondsIn24Hours), str};
            if (getWritableDatabase() != null) {
                getWritableDatabase().delete("fq_info", "time< ? and unitId=?", strArr);
            }
        } catch (Exception unused) {
        }
    }

    public synchronized void a(com.mbridge.msdk.foundation.entity.f fVar) {
        try {
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (getWritableDatabase() == null) {
            return;
        }
        if (fVar != null) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("id", fVar.a());
            contentValues.put(com.amazon.a.a.h.a.b, Long.valueOf(fVar.b()));
            contentValues.put("unitId", fVar.d());
            contentValues.put("type", Integer.valueOf(fVar.c()));
            if (a(fVar.d(), fVar.a())) {
                getWritableDatabase().update("fq_info", contentValues, "id = ? AND unitId = ? ", new String[]{fVar.a(), fVar.d()});
            } else {
                getWritableDatabase().insert("fq_info", null, contentValues);
            }
        }
    }

    private synchronized boolean a(String str, String str2) {
        try {
            Cursor cursorRawQuery = getReadableDatabase().rawQuery("select id from fq_info where unitId= ?  and id= ? ", new String[]{str, str2});
            if (cursorRawQuery != null && cursorRawQuery.getCount() > 0) {
                cursorRawQuery.close();
                return true;
            }
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
