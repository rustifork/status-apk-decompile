package com.ironsource.adqualitysdk.sdk.i;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.ironsource.adqualitysdk.sdk.StringFog;
import io.ktor.util.date.GMTDateParser;
import java.util.HashMap;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.Υ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0525 {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static final String[] f1243;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final SQLiteDatabase f1247;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static final String f1246 = StringFog.decrypt("3HWVw/SaIrc=\n", "twPKsID1UNI=\n");

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static final String f1245 = StringFog.decrypt("pjyq\n", "zVnTbXi4B9k=\n");

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static final String f1244 = StringFog.decrypt("6Doj\n", "nltPc7Sa3XQ=\n");

    static {
        StringFog.decrypt("kDbWlNcTK9mwEe7QzzUB0LwT9rTnEivXuBby\n", "2WWX8IZmSrU=\n");
        f1243 = new String[]{StringFog.decrypt("LESX\n", "RyHu7VIqrMw=\n"), StringFog.decrypt("j0XT\n", "+SS/SrDVor0=\n")};
    }

    public C0525(Context context, String str) {
        this.f1247 = new C0547(context, str).getWritableDatabase();
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final synchronized int m10918(String str) {
        Cursor cursorQuery = null;
        try {
            cursorQuery = this.f1247.query(f1246, new String[]{StringFog.decrypt("cO+SPxeEwEZfiQ==\n", "M6DHcUOstic=\n")}, StringFog.decrypt("Ot8BiYB9PcFxhQ==\n", "Ubp4qcw0doQ=\n"), new String[]{str.replace(GMTDateParser.ANY, '%')}, null, null, null);
            if (cursorQuery == null || !cursorQuery.moveToFirst()) {
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return 0;
            }
            int i = cursorQuery.getInt(0);
            cursorQuery.close();
            return i;
        } finally {
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final synchronized void m10921(String str, String str2) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(f1244, str2);
        String strDecrypt = StringFog.decrypt("LQRwk8d+Kg==\n", "RmEJs/peFeA=\n");
        String[] strArr = {str};
        SQLiteDatabase sQLiteDatabase = this.f1247;
        String str3 = f1246;
        if (sQLiteDatabase.update(str3, contentValues, strDecrypt, strArr) == 0) {
            contentValues.put(f1245, str);
            this.f1247.replace(str3, null, contentValues);
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final synchronized String m10919(String str) {
        Cursor cursor = null;
        try {
            Cursor cursorQuery = this.f1247.query(f1246, f1243, StringFog.decrypt("qNnBrchvZQ==\n", "w7y4jfVPWuc=\n"), new String[]{str}, null, null, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToNext()) {
                        String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow(f1244));
                        cursorQuery.close();
                        return string;
                    }
                } catch (Throwable th) {
                    th = th;
                    cursor = cursorQuery;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final synchronized HashMap m10920(String str, int i) {
        HashMap map;
        Cursor cursorQuery = null;
        try {
            cursorQuery = this.f1247.query(f1246, f1243, StringFog.decrypt("7QM4d3P84PGmWQ==\n", "hmZBVz+1q7Q=\n"), new String[]{str.replace(GMTDateParser.ANY, '%')}, null, null, null, i <= 0 ? null : Integer.toString(i));
            map = new HashMap();
            while (cursorQuery != null) {
                if (!cursorQuery.moveToNext()) {
                    break;
                }
                try {
                    map.put(cursorQuery.getString(cursorQuery.getColumnIndexOrThrow(f1245)), cursorQuery.getString(cursorQuery.getColumnIndexOrThrow(f1244)));
                } catch (IllegalArgumentException unused) {
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        } finally {
        }
        return map;
    }
}
