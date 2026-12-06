package com.mbridge.msdk.foundation.db;

import android.content.ContentValues;
import android.database.Cursor;
import androidx.compose.material3.internal.CalendarModelKt;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.out.Campaign;

/* JADX INFO: compiled from: DailyPlayCapDao.java */
/* JADX INFO: loaded from: classes13.dex */
public class h extends a<Campaign> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f7395a = "com.mbridge.msdk.foundation.db.h";
    private static h b;

    private h(f fVar) {
        super(fVar);
    }

    public static h a(f fVar) {
        if (b == null) {
            synchronized (h.class) {
                if (b == null) {
                    b = new h(fVar);
                }
            }
        }
        return b;
    }

    private synchronized void c(String str) {
        try {
            if (getWritableDatabase() == null) {
                return;
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("first_insert_timestamp", (Integer) 0);
            contentValues.put("play_time", (Integer) 0);
            getWritableDatabase().update("dailyplaycap", contentValues, "unit_id = ?", new String[]{str});
        } catch (Throwable unused) {
            q0.c(f7395a, "resetTimeAndTimestamp error");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00b6 A[EXC_TOP_SPLITTER, PHI: r1
      0x00b6: PHI (r1v1 android.database.Cursor) = (r1v0 android.database.Cursor), (r1v2 android.database.Cursor) binds: [B:30:0x00b4, B:24:0x00ab] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void b(String str) {
        long j;
        long j2;
        long j3;
        Cursor cursorRawQuery = null;
        try {
            try {
            } catch (Exception e) {
                e.printStackTrace();
                if (0 != 0) {
                }
            }
            if (getWritableDatabase() == null) {
                return;
            }
            ContentValues contentValues = new ContentValues();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (a(str)) {
                cursorRawQuery = getReadableDatabase().rawQuery("SELECT * FROM dailyplaycap where unit_id = ?", new String[]{str});
                if (cursorRawQuery == null || cursorRawQuery.getCount() <= 0) {
                    j = 1;
                    j2 = 0;
                    j3 = 0;
                } else {
                    cursorRawQuery.moveToFirst();
                    j3 = cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("first_insert_timestamp"));
                    j = 1;
                    j2 = cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("play_time"));
                    if (jCurrentTimeMillis - CalendarModelKt.MillisecondsIn24Hours > j3) {
                        c(str);
                        j2 = 0;
                    }
                }
                if (j3 == 0) {
                    contentValues.put("first_insert_timestamp", Long.valueOf(jCurrentTimeMillis));
                }
                contentValues.put("play_time", Long.valueOf(j2 + j));
                getWritableDatabase().update("dailyplaycap", contentValues, "unit_id = ?", new String[]{str});
            } else {
                contentValues.put("first_insert_timestamp", Long.valueOf(jCurrentTimeMillis));
                contentValues.put("play_time", (Long) 1L);
                contentValues.put(MBridgeConstans.PROPERTIES_UNIT_ID, str);
                getWritableDatabase().insert("dailyplaycap", null, contentValues);
            }
            if (cursorRawQuery != null) {
                try {
                    cursorRawQuery.close();
                } catch (Throwable unused) {
                }
            }
        } catch (Throwable th) {
            if (0 != 0) {
                try {
                    cursorRawQuery.close();
                } catch (Throwable unused2) {
                }
            }
            throw th;
        }
    }

    public synchronized boolean a(String str) {
        try {
            Cursor cursorRawQuery = getReadableDatabase().rawQuery("SELECT play_time FROM dailyplaycap WHERE unit_id= ?", new String[]{str});
            if (cursorRawQuery != null && cursorRawQuery.getCount() > 0) {
                cursorRawQuery.close();
                return true;
            }
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:0|2|(4:39|3|(2:9|(2:11|(1:13)(1:(1:18))))|(1:21))|33|25|26|(1:(0))) */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean a(String str, int i) {
        Cursor cursorRawQuery = null;
        boolean z = false;
        try {
            cursorRawQuery = getReadableDatabase().rawQuery("SELECT * FROM dailyplaycap where unit_id = ?", new String[]{str});
            if (cursorRawQuery != null && cursorRawQuery.getCount() > 0 && cursorRawQuery.moveToFirst()) {
                long j = cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("first_insert_timestamp"));
                long j2 = cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("play_time"));
                if (j != 0) {
                    if (System.currentTimeMillis() - CalendarModelKt.MillisecondsIn24Hours > j) {
                        c(str);
                    } else if (i > 0 && j2 >= i) {
                        z = true;
                    }
                }
            }
            if (cursorRawQuery == null) {
                return z;
            }
        } catch (Throwable th) {
            try {
                q0.c(f7395a, "isOverCap is error" + th);
                if (cursorRawQuery != null) {
                }
                return z;
            } catch (Throwable th2) {
                if (cursorRawQuery != null) {
                    try {
                        cursorRawQuery.close();
                    } catch (Throwable unused) {
                    }
                }
                throw th2;
            }
        }
        cursorRawQuery.close();
        return z;
    }
}
