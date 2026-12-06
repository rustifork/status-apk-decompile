package com.mbridge.msdk.foundation.db;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.o;
import com.mbridge.msdk.foundation.tools.a1;
import com.mbridge.msdk.foundation.tools.q0;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: VideoReportDataDao.java */
/* JADX INFO: loaded from: classes13.dex */
public class n extends a<com.mbridge.msdk.foundation.entity.n> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f7405a = "com.mbridge.msdk.foundation.db.n";
    private static n b;

    private n(f fVar) {
        super(fVar);
    }

    public static n a(f fVar) {
        if (b == null) {
            synchronized (n.class) {
                if (b == null) {
                    b = new n(fVar);
                }
            }
        }
        return b;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0024 A[EXC_TOP_SPLITTER, PHI: r0 r1
      0x0024: PHI (r0v4 int) = (r0v0 int), (r0v6 int) binds: [B:15:0x0022, B:9:0x0019] A[DONT_GENERATE, DONT_INLINE]
      0x0024: PHI (r1v3 android.database.Cursor) = (r1v2 android.database.Cursor), (r1v4 android.database.Cursor) binds: [B:15:0x0022, B:9:0x0019] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized int d() {
        int i;
        i = 0;
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = getReadableDatabase().rawQuery("select count(*) from reward_report", null);
                if (cursorRawQuery != null && cursorRawQuery.moveToFirst()) {
                    i = cursorRawQuery.getInt(0);
                }
            } catch (Exception e) {
                e.printStackTrace();
                if (cursorRawQuery != null) {
                }
            }
            if (cursorRawQuery != null) {
                try {
                    cursorRawQuery.close();
                } catch (Exception unused) {
                }
            }
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                try {
                    cursorRawQuery.close();
                } catch (Exception unused2) {
                }
            }
            throw th;
        }
        return i;
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x0332 A[EXC_TOP_SPLITTER, PHI: r10 r17
      0x0332: PHI (r10v3 android.database.Cursor) = (r10v2 android.database.Cursor), (r10v14 android.database.Cursor) binds: [B:100:0x0330, B:94:0x0317] A[DONT_GENERATE, DONT_INLINE]
      0x0332: PHI (r17v3 java.util.List<com.mbridge.msdk.foundation.entity.n>) = 
      (r17v2 java.util.List<com.mbridge.msdk.foundation.entity.n>)
      (r17v7 java.util.List<com.mbridge.msdk.foundation.entity.n>)
     binds: [B:100:0x0330, B:94:0x0317] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x033a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x02b8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x02be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized List<com.mbridge.msdk.foundation.entity.n> a(String str) {
        Cursor cursor;
        List<com.mbridge.msdk.foundation.entity.n> list;
        Cursor cursorQuery;
        Cursor cursor2;
        com.mbridge.msdk.foundation.entity.n nVar;
        ArrayList arrayList;
        ArrayList arrayList2;
        Cursor cursor3;
        if (TextUtils.isEmpty(str)) {
            list = null;
        } else {
            try {
                cursorQuery = getReadableDatabase().query("reward_report", null, "key=?", new String[]{str}, null, null, null);
                if (cursorQuery != null) {
                    try {
                        try {
                            if (cursorQuery.getCount() > 0) {
                                ArrayList arrayList3 = new ArrayList();
                                while (cursorQuery.moveToNext()) {
                                    String string = cursorQuery.getString(cursorQuery.getColumnIndex("key"));
                                    int i = cursorQuery.getInt(cursorQuery.getColumnIndex("networkType"));
                                    String string2 = cursorQuery.getString(cursorQuery.getColumnIndex("network_str"));
                                    cursorQuery.getInt(cursorQuery.getColumnIndex("isCompleteView"));
                                    cursorQuery.getInt(cursorQuery.getColumnIndex("watchedMillis"));
                                    int i2 = cursorQuery.getInt(cursorQuery.getColumnIndex(HandleInvocationsFromAdViewer.KEY_VIDEO_LENGTH));
                                    String string3 = cursorQuery.getString(cursorQuery.getColumnIndex("offerUrl"));
                                    String string4 = cursorQuery.getString(cursorQuery.getColumnIndex("reason"));
                                    int i3 = cursorQuery.getInt(cursorQuery.getColumnIndex("result"));
                                    String string5 = cursorQuery.getString(cursorQuery.getColumnIndex(TypedValues.TransitionType.S_DURATION));
                                    int i4 = cursorQuery.getInt(cursorQuery.getColumnIndex("videoSize"));
                                    String string6 = cursorQuery.getString(cursorQuery.getColumnIndex("campaignId"));
                                    String string7 = cursorQuery.getString(cursorQuery.getColumnIndex(CampaignEx.JSON_KEY_VIDEO_URL));
                                    String string8 = cursorQuery.getString(cursorQuery.getColumnIndex("unitId"));
                                    String string9 = cursorQuery.getString(cursorQuery.getColumnIndex("rid"));
                                    String string10 = cursorQuery.getString(cursorQuery.getColumnIndex("rid_n"));
                                    String string11 = cursorQuery.getString(cursorQuery.getColumnIndex("ad_type"));
                                    String string12 = cursorQuery.getString(cursorQuery.getColumnIndex("resource_type"));
                                    list = null;
                                    try {
                                        String string13 = cursorQuery.getString(cursorQuery.getColumnIndex("device_id"));
                                        String string14 = cursorQuery.getString(cursorQuery.getColumnIndex("creative"));
                                        int i5 = cursorQuery.getInt(cursorQuery.getColumnIndex(CampaignEx.JSON_KEY_NEW_INTERSTITIAL_AD_SPACE_T));
                                        if (str.equals("2000021")) {
                                            try {
                                                try {
                                                    nVar = new com.mbridge.msdk.foundation.entity.n(string, i, string3, string4, string2);
                                                    nVar.b(string6);
                                                    nVar.v(string7);
                                                    nVar.n(string9);
                                                    nVar.o(string10);
                                                    nVar.u(string8);
                                                    cursor2 = cursorQuery;
                                                    arrayList = arrayList3;
                                                    if (nVar != null) {
                                                        try {
                                                            arrayList2 = arrayList;
                                                            arrayList2.add(nVar);
                                                        } catch (Exception e) {
                                                            e = e;
                                                            cursorQuery = cursor2;
                                                            e.printStackTrace();
                                                            q0.b(f7405a, e.getMessage());
                                                            if (cursorQuery != null) {
                                                            }
                                                            return list;
                                                        } catch (Throwable th) {
                                                            th = th;
                                                            cursor = cursor2;
                                                            if (cursor != null) {
                                                            }
                                                            throw th;
                                                        }
                                                    } else {
                                                        arrayList2 = arrayList;
                                                    }
                                                    getWritableDatabase().delete("reward_report", "id = ?", new String[]{cursor2.getInt(cursor2.getColumnIndex("id")) + ""});
                                                    arrayList3 = arrayList2;
                                                    cursorQuery = cursor2;
                                                } catch (Exception e2) {
                                                    e = e2;
                                                    e.printStackTrace();
                                                    q0.b(f7405a, e.getMessage());
                                                    if (cursorQuery != null) {
                                                        try {
                                                            cursorQuery.close();
                                                        } catch (Exception unused) {
                                                        }
                                                    }
                                                    return list;
                                                }
                                            } catch (Throwable th2) {
                                                th = th2;
                                                cursor = cursorQuery;
                                                if (cursor != null) {
                                                    try {
                                                        cursor.close();
                                                    } catch (Exception unused2) {
                                                    }
                                                }
                                                throw th;
                                            }
                                        } else {
                                            if (str.equals("2000022")) {
                                                com.mbridge.msdk.foundation.entity.n nVar2 = new com.mbridge.msdk.foundation.entity.n(string, i, i2, string3, i3, string5, i4, string2);
                                                nVar2.b(string6);
                                                nVar2.v(string7);
                                                nVar2.n(string9);
                                                nVar2.u(string8);
                                                nVar2.m(string4);
                                                nVar2.o(string10);
                                                nVar2.a(string11);
                                                nVar = nVar2;
                                            } else {
                                                if (str.equals("2000025")) {
                                                    com.mbridge.msdk.foundation.entity.n nVar3 = new com.mbridge.msdk.foundation.entity.n(string, i, i2, string3, i3, string5, i4, string2);
                                                    cursor2 = cursorQuery;
                                                    arrayList = arrayList3;
                                                    nVar = nVar3;
                                                } else if (str.equals("2000024")) {
                                                    nVar = new com.mbridge.msdk.foundation.entity.n(string, i, string3, string4, string2);
                                                } else if ("2000039".equals(str)) {
                                                    nVar = new com.mbridge.msdk.foundation.entity.n(cursorQuery.getString(cursorQuery.getColumnIndex("h5_click_data")));
                                                } else if ("2000043".equals(str)) {
                                                    try {
                                                        arrayList = arrayList3;
                                                        cursor3 = cursorQuery;
                                                        try {
                                                            com.mbridge.msdk.foundation.entity.n nVar4 = new com.mbridge.msdk.foundation.entity.n(str, i3, string5, cursorQuery.getString(cursorQuery.getColumnIndex(CampaignEx.ENDCARD_URL)), string6, string8, string4, cursorQuery.getString(cursorQuery.getColumnIndex("type")));
                                                            nVar4.n(string9);
                                                            nVar4.o(string10);
                                                            if (!TextUtils.isEmpty(string6)) {
                                                                nVar4.b(string6);
                                                            }
                                                            nVar4.a(i5);
                                                            nVar4.a(string11);
                                                            nVar4.p(string12);
                                                            nVar4.d(string13);
                                                            nVar4.c(string14);
                                                            nVar = nVar4;
                                                            cursor2 = cursor3;
                                                        } catch (Exception e3) {
                                                            e = e3;
                                                            cursorQuery = cursor3;
                                                            e.printStackTrace();
                                                            q0.b(f7405a, e.getMessage());
                                                            if (cursorQuery != null) {
                                                            }
                                                            return list;
                                                        } catch (Throwable th3) {
                                                            th = th3;
                                                            cursor = cursor3;
                                                            if (cursor != null) {
                                                            }
                                                            throw th;
                                                        }
                                                    } catch (Exception e4) {
                                                        e = e4;
                                                    } catch (Throwable th4) {
                                                        th = th4;
                                                        cursor3 = cursorQuery;
                                                    }
                                                } else {
                                                    arrayList = arrayList3;
                                                    Cursor cursor4 = cursorQuery;
                                                    try {
                                                        if ("2000045".equals(str)) {
                                                            nVar = new com.mbridge.msdk.foundation.entity.n();
                                                            nVar.j(str);
                                                            nVar.c(i);
                                                            nVar.d(i3);
                                                            nVar.b(string6);
                                                            cursor2 = cursor4;
                                                            nVar.t(cursor2.getString(cursor2.getColumnIndex("template_url")));
                                                            nVar.m(string4);
                                                            nVar.n(string9);
                                                            nVar.o(string10);
                                                            nVar.u(string8);
                                                        } else {
                                                            cursor2 = cursor4;
                                                            if ("2000044".equals(str)) {
                                                                nVar = new com.mbridge.msdk.foundation.entity.n();
                                                                nVar.j(str);
                                                                nVar.c(i);
                                                                nVar.b(string6);
                                                                nVar.i(cursor2.getString(cursor2.getColumnIndex(CampaignEx.JSON_KEY_IMAGE_URL)));
                                                                nVar.m(string4);
                                                                nVar.n(string9);
                                                                nVar.o(string10);
                                                                nVar.u(string8);
                                                            } else if ("2000054".equals(str)) {
                                                                nVar = new com.mbridge.msdk.foundation.entity.n();
                                                                nVar.j(str);
                                                                nVar.p(string12);
                                                                nVar.u(string8);
                                                                nVar.d(string13);
                                                                nVar.a(string11);
                                                                nVar.b(string6);
                                                                nVar.n(string9);
                                                                nVar.o(string10);
                                                                nVar.d(i3);
                                                                nVar.m(string4);
                                                                nVar.c(i);
                                                                nVar.c(string14);
                                                                nVar.a(i5);
                                                            } else {
                                                                nVar = null;
                                                            }
                                                        }
                                                    } catch (Exception e5) {
                                                        e = e5;
                                                        cursor2 = cursor4;
                                                        cursorQuery = cursor2;
                                                        e.printStackTrace();
                                                        q0.b(f7405a, e.getMessage());
                                                        if (cursorQuery != null) {
                                                        }
                                                        return list;
                                                    } catch (Throwable th5) {
                                                        th = th5;
                                                        cursor2 = cursor4;
                                                        cursor = cursor2;
                                                        if (cursor != null) {
                                                        }
                                                        throw th;
                                                    }
                                                }
                                                if (nVar != null) {
                                                }
                                                getWritableDatabase().delete("reward_report", "id = ?", new String[]{cursor2.getInt(cursor2.getColumnIndex("id")) + ""});
                                                arrayList3 = arrayList2;
                                                cursorQuery = cursor2;
                                            }
                                            cursor2 = cursorQuery;
                                            arrayList = arrayList3;
                                            if (nVar != null) {
                                            }
                                            getWritableDatabase().delete("reward_report", "id = ?", new String[]{cursor2.getInt(cursor2.getColumnIndex("id")) + ""});
                                            arrayList3 = arrayList2;
                                            cursorQuery = cursor2;
                                        }
                                    } catch (Exception e6) {
                                        e = e6;
                                    }
                                }
                                ArrayList arrayList4 = arrayList3;
                                try {
                                    cursorQuery.close();
                                } catch (Exception unused3) {
                                }
                                return arrayList4;
                            }
                        } catch (Exception e7) {
                            e = e7;
                            list = null;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        cursor2 = cursorQuery;
                    }
                }
                list = null;
            } catch (Exception e8) {
                e = e8;
                list = null;
                cursorQuery = null;
            } catch (Throwable th7) {
                th = th7;
                cursor = null;
            }
            if (cursorQuery != null) {
                cursorQuery = cursorQuery;
                cursorQuery.close();
            }
        }
        return list;
    }

    public synchronized long a(com.mbridge.msdk.foundation.entity.n nVar) {
        if (nVar != null) {
            try {
                ContentValues contentValues = new ContentValues();
                contentValues.put("key", nVar.n());
                contentValues.put("networkType", Integer.valueOf(nVar.q()));
                contentValues.put("network_str", nVar.r());
                contentValues.put("isCompleteView", Integer.valueOf(nVar.m()));
                contentValues.put("watchedMillis", Integer.valueOf(nVar.F()));
                contentValues.put(HandleInvocationsFromAdViewer.KEY_VIDEO_LENGTH, Integer.valueOf(nVar.C()));
                if (!TextUtils.isEmpty(nVar.s())) {
                    contentValues.put("offerUrl", nVar.s());
                }
                if (!TextUtils.isEmpty(nVar.t())) {
                    contentValues.put("reason", URLEncoder.encode(nVar.t(), "utf-8"));
                }
                contentValues.put("result", Integer.valueOf(nVar.x()));
                contentValues.put(TypedValues.TransitionType.S_DURATION, nVar.g());
                contentValues.put("videoSize", Long.valueOf(nVar.D()));
                contentValues.put("type", nVar.h());
                String strI = nVar.i();
                if (!TextUtils.isEmpty(strI)) {
                    contentValues.put(CampaignEx.ENDCARD_URL, strI);
                }
                String strE = nVar.E();
                if (!TextUtils.isEmpty(strE)) {
                    contentValues.put(CampaignEx.JSON_KEY_VIDEO_URL, strE);
                }
                String strU = nVar.u();
                if (!TextUtils.isEmpty(strU)) {
                    contentValues.put("rid", strU);
                }
                String strV = nVar.v();
                if (!TextUtils.isEmpty(strV)) {
                    contentValues.put("rid_n", strV);
                }
                String strZ = nVar.z();
                if (!TextUtils.isEmpty(strZ)) {
                    contentValues.put("template_url", strZ);
                }
                String strL = nVar.l();
                if (!TextUtils.isEmpty(strL)) {
                    contentValues.put(CampaignEx.JSON_KEY_IMAGE_URL, strL);
                }
                String strA = nVar.a();
                if (!TextUtils.isEmpty(strA)) {
                    contentValues.put("ad_type", URLEncoder.encode(strA, "utf-8"));
                }
                contentValues.put("unitId", nVar.B());
                contentValues.put("campaignId", nVar.d());
                if ("2000039".equals(nVar.n())) {
                    String strB = o.b(nVar);
                    if (a1.b(strB)) {
                        contentValues.put("h5_click_data", strB);
                    }
                }
                String strW = nVar.w();
                if (!TextUtils.isEmpty(strW)) {
                    contentValues.put("resource_type", URLEncoder.encode(strW, "utf-8"));
                }
                String strF = nVar.f();
                if (!TextUtils.isEmpty(strF)) {
                    contentValues.put("device_id", URLEncoder.encode(strF, "utf-8"));
                }
                String strE2 = nVar.e();
                if (!TextUtils.isEmpty(strE2)) {
                    contentValues.put("creative", URLEncoder.encode(strE2, "utf-8"));
                }
                contentValues.put(CampaignEx.JSON_KEY_NEW_INTERSTITIAL_AD_SPACE_T, Integer.valueOf(nVar.b()));
                return getWritableDatabase().insert("reward_report", null, contentValues);
            } catch (Exception e) {
                q0.b(f7405a, e.getMessage());
                return -1L;
            }
        }
        return -1L;
    }
}
