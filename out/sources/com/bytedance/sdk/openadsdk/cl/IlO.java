package com.bytedance.sdk.openadsdk.cl;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import com.amazon.a.a.o.b.f;
import com.bytedance.sdk.openadsdk.BusMonitorDependWrapper;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class IlO {
    private static final long Cc = System.currentTimeMillis();
    private static Context tV;
    private Boolean EO;
    private MY IlO;
    private com.bytedance.sdk.openadsdk.cl.EO.IlO MY;
    private int vCE = 0;
    private final ArrayList<tV> Bc = new ArrayList<>();
    private Runnable lEW = new Runnable() { // from class: com.bytedance.sdk.openadsdk.cl.IlO.2
        @Override // java.lang.Runnable
        public void run() {
            IlO ilO = IlO.this;
            ilO.EO = Boolean.valueOf(ilO.IlO.isMonitorOpen());
            if (IlO.this.EO.booleanValue()) {
                IlO ilO2 = IlO.this;
                ilO2.IlO(ilO2.Bc);
                IlO.this.Bc.clear();
            }
        }
    };
    private Runnable DmF = new Runnable() { // from class: com.bytedance.sdk.openadsdk.cl.IlO.4
        @Override // java.lang.Runnable
        public void run() {
            String str;
            String str2;
            String str3;
            ArrayList arrayList;
            AnonymousClass4 anonymousClass4 = this;
            String str4 = "is_init";
            String str5 = "mediation";
            try {
                SQLiteDatabase sQLiteDatabaseMY = com.bytedance.sdk.openadsdk.cl.IlO.IlO.MY();
                if (sQLiteDatabaseMY != null) {
                    String[] strArr = new String[13];
                    try {
                        strArr[0] = "_id";
                        strArr[1] = "sdk_version";
                        strArr[2] = "scene";
                        strArr[3] = "start_count";
                        strArr[4] = "success_count";
                        strArr[5] = "fail_count";
                        strArr[6] = "rit";
                        strArr[7] = "tag";
                        strArr[8] = "label";
                        strArr[9] = "timestamp";
                        strArr[10] = "mediation";
                        strArr[11] = "is_init";
                        strArr[12] = "extra";
                        String[] strArr2 = {String.valueOf(IlO.Cc)};
                        int iMax = Math.max(10, IlO.this.IlO.getOnceLogCount());
                        if (iMax > 100) {
                            iMax = 10;
                        }
                        Cursor cursorQuery = sQLiteDatabaseMY.query("monitor_table", strArr, "timestamp <= ?", strArr2, null, null, null, String.valueOf(iMax));
                        if (cursorQuery != null) {
                            ArrayList arrayList2 = new ArrayList();
                            int i = iMax;
                            ArrayList arrayList3 = new ArrayList();
                            while (cursorQuery.moveToNext()) {
                                try {
                                    com.bytedance.sdk.openadsdk.cl.MY.IlO ilO = new com.bytedance.sdk.openadsdk.cl.MY.IlO();
                                    if (cursorQuery.getColumnIndex("_id") >= 0) {
                                        arrayList = arrayList2;
                                        str2 = str4;
                                        str3 = str5;
                                        long j = cursorQuery.getLong(cursorQuery.getColumnIndex("_id"));
                                        ilO.IlO(j);
                                        arrayList3.add(String.valueOf(j));
                                    } else {
                                        str2 = str4;
                                        str3 = str5;
                                        arrayList = arrayList2;
                                    }
                                    if (cursorQuery.getColumnIndex("sdk_version") >= 0) {
                                        ilO.IlO(cursorQuery.getString(cursorQuery.getColumnIndex("sdk_version")));
                                    }
                                    if (cursorQuery.getColumnIndex("scene") >= 0) {
                                        ilO.MY(cursorQuery.getString(cursorQuery.getColumnIndex("scene")));
                                    }
                                    if (cursorQuery.getColumnIndex("start_count") >= 0) {
                                        ilO.IlO(cursorQuery.getInt(cursorQuery.getColumnIndex("start_count")));
                                    }
                                    if (cursorQuery.getColumnIndex("success_count") >= 0) {
                                        ilO.MY(cursorQuery.getInt(cursorQuery.getColumnIndex("success_count")));
                                    }
                                    if (cursorQuery.getColumnIndex("fail_count") >= 0) {
                                        ilO.EO(cursorQuery.getInt(cursorQuery.getColumnIndex("fail_count")));
                                    }
                                    if (cursorQuery.getColumnIndex("rit") >= 0) {
                                        ilO.EO(cursorQuery.getString(cursorQuery.getColumnIndex("rit")));
                                    }
                                    if (cursorQuery.getColumnIndex("tag") >= 0) {
                                        ilO.tV(cursorQuery.getString(cursorQuery.getColumnIndex("tag")));
                                    }
                                    if (cursorQuery.getColumnIndex("label") >= 0) {
                                        ilO.Cc(cursorQuery.getString(cursorQuery.getColumnIndex("label")));
                                    }
                                    String str6 = str3;
                                    if (cursorQuery.getColumnIndex(str6) >= 0) {
                                        ilO.vCE(cursorQuery.getString(cursorQuery.getColumnIndex(str6)));
                                    }
                                    String str7 = str2;
                                    if (cursorQuery.getColumnIndex(str7) >= 0) {
                                        ilO.tV(cursorQuery.getInt(cursorQuery.getColumnIndex(str7)));
                                    }
                                    if (cursorQuery.getColumnIndex("extra") >= 0) {
                                        ilO.Bc(cursorQuery.getString(cursorQuery.getColumnIndex("extra")));
                                    }
                                    arrayList2 = arrayList;
                                    arrayList2.add(ilO);
                                    str5 = str6;
                                    str4 = str7;
                                    anonymousClass4 = this;
                                } catch (Throwable th) {
                                    th = th;
                                    str = "BusMonitorCenter";
                                    Log.e(str, th.getMessage());
                                }
                            }
                            cursorQuery.close();
                            str = "BusMonitorCenter";
                            try {
                                Log.i(str, "exec upload ...");
                                if (arrayList2.isEmpty()) {
                                    return;
                                }
                                try {
                                    IlO.this.IlO.onMonitorUpload(arrayList2);
                                    SQLiteDatabase sQLiteDatabaseIlO = com.bytedance.sdk.openadsdk.cl.IlO.IlO.IlO();
                                    if (sQLiteDatabaseIlO != null && sQLiteDatabaseIlO.isOpen()) {
                                        StringBuilder sb = new StringBuilder();
                                        sb.append("_id IN (");
                                        for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                                            sb.append("?");
                                            if (i2 < arrayList3.size() - 1) {
                                                sb.append(f.f4369a);
                                            }
                                        }
                                        sb.append(")");
                                        sQLiteDatabaseIlO.delete("monitor_table", sb.toString(), (String[]) arrayList3.toArray(new String[0]));
                                        if (IlO.this.MY != null) {
                                            IlO.this.MY.IlO(IlO.Cc);
                                        }
                                    }
                                    if (arrayList2.size() < i || IlO.this.vCE > 1000) {
                                        return;
                                    }
                                    IlO.this.IlO(false);
                                } catch (Throwable th2) {
                                    th = th2;
                                    Log.e(str, th.getMessage());
                                }
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                    }
                }
            } catch (Throwable th5) {
                th = th5;
                str = "BusMonitorCenter";
            }
        }
    };

    static /* synthetic */ int tV(IlO ilO) {
        int i = ilO.vCE;
        ilO.vCE = i + 1;
        return i;
    }

    private IlO(MY my) {
        try {
            this.IlO = new BusMonitorDependWrapper(my);
            this.MY = new com.bytedance.sdk.openadsdk.cl.EO.IlO(my.getContext());
            tV = my.getContext();
        } catch (Throwable th) {
            Log.e("BusMonitorCenter", th.getMessage());
        }
    }

    public static IlO IlO(MY my) {
        return new IlO(my);
    }

    public static Context IlO() {
        Context context = tV;
        return context != null ? context : BusMonitorDependWrapper.getReflectContext();
    }

    public void IlO(final tV tVVar) {
        if (tVVar == null || !EO()) {
            return;
        }
        this.IlO.getHandler().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.cl.IlO.1
            @Override // java.lang.Runnable
            public void run() {
                IlO ilO = IlO.this;
                ilO.EO = Boolean.valueOf(ilO.IlO.isMonitorOpen());
                if (IlO.this.EO.booleanValue()) {
                    IlO.this.Bc.add(tVVar);
                    if (IlO.this.Bc.size() >= 10) {
                        IlO ilO2 = IlO.this;
                        ilO2.IlO(ilO2.Bc);
                        IlO.this.Bc.clear();
                    }
                }
            }
        });
        this.IlO.getHandler().removeCallbacks(this.lEW);
        this.IlO.getHandler().postDelayed(this.lEW, 5000L);
    }

    private boolean EO() {
        if (this.EO == null) {
            MY my = this.IlO;
            return (my == null || my.getContext() == null || this.IlO.getHandler() == null) ? false : true;
        }
        MY my2 = this.IlO;
        return (my2 == null || my2.getContext() == null || !this.IlO.isMonitorOpen() || this.IlO.getHandler() == null) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0230 A[Catch: all -> 0x0234, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x0234, blocks: (B:66:0x0230, B:81:0x0252), top: B:88:0x001a }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x024e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void IlO(List<tV> list) {
        SQLiteDatabase sQLiteDatabase;
        String str;
        int i;
        String str2;
        com.bytedance.sdk.openadsdk.cl.MY.IlO ilOGeneratorModel;
        SQLiteDatabase sQLiteDatabase2;
        Cursor cursor;
        String str3;
        SQLiteDatabase sQLiteDatabase3;
        List<tV> list2 = list;
        String str4 = "mediation";
        String str5 = "label";
        try {
            if (list2 != null) {
                try {
                    if (list2.isEmpty()) {
                        sQLiteDatabase3 = null;
                    } else {
                        SQLiteDatabase sQLiteDatabaseIlO = com.bytedance.sdk.openadsdk.cl.IlO.IlO.IlO();
                        if (sQLiteDatabaseIlO != null) {
                            try {
                                sQLiteDatabaseIlO.beginTransaction();
                                int i2 = 0;
                                while (i2 < list2.size()) {
                                    tV tVVar = list2.get(i2);
                                    if (tVVar == null || (ilOGeneratorModel = tVVar.generatorModel()) == null) {
                                        str = str5;
                                        i = i2;
                                        str2 = str4;
                                    } else {
                                        i = i2;
                                        Cursor cursorQuery = sQLiteDatabaseIlO.query("monitor_table", new String[]{"_id", "sdk_version", "scene", "start_count", "success_count", "fail_count", "rit", "tag", str5, "timestamp", str4, "is_init", "extra"}, new StringBuilder("sdk_version = ? AND scene = ? AND rit = ? AND tag = ? AND label = ? AND mediation = ? AND is_init = ? AND extra = ?").toString(), new String[]{ilOGeneratorModel.MY(), ilOGeneratorModel.EO(), ilOGeneratorModel.Bc(), ilOGeneratorModel.lEW(), ilOGeneratorModel.DmF(), ilOGeneratorModel.EV(), String.valueOf(ilOGeneratorModel.rp()), ilOGeneratorModel.hp()}, null, null, null);
                                        if (cursorQuery != null) {
                                            try {
                                                if (cursorQuery.moveToNext()) {
                                                    int columnIndex = cursorQuery.getColumnIndex("_id");
                                                    if (columnIndex >= 0) {
                                                        sQLiteDatabase2 = sQLiteDatabaseIlO;
                                                        try {
                                                            ilOGeneratorModel.IlO(cursorQuery.getLong(columnIndex));
                                                        } catch (Throwable th) {
                                                            th = th;
                                                            sQLiteDatabase = sQLiteDatabase2;
                                                            try {
                                                                Log.e("BusMonitorCenter", th.getMessage());
                                                                if (sQLiteDatabase == null) {
                                                                }
                                                            } finally {
                                                            }
                                                        }
                                                    } else {
                                                        sQLiteDatabase2 = sQLiteDatabaseIlO;
                                                    }
                                                    int columnIndex2 = cursorQuery.getColumnIndex("start_count");
                                                    if (columnIndex2 >= 0) {
                                                        ilOGeneratorModel.IlO(cursorQuery.getInt(columnIndex2) + ilOGeneratorModel.tV());
                                                    }
                                                    int columnIndex3 = cursorQuery.getColumnIndex("success_count");
                                                    if (columnIndex3 >= 0) {
                                                        ilOGeneratorModel.MY(cursorQuery.getInt(columnIndex3) + ilOGeneratorModel.Cc());
                                                    }
                                                    int columnIndex4 = cursorQuery.getColumnIndex("fail_count");
                                                    if (columnIndex4 >= 0) {
                                                        ilOGeneratorModel.EO(cursorQuery.getInt(columnIndex4) + ilOGeneratorModel.vCE());
                                                    }
                                                    int columnIndex5 = cursorQuery.getColumnIndex("timestamp");
                                                    if (columnIndex5 >= 0) {
                                                        cursor = cursorQuery;
                                                        str3 = str4;
                                                        ilOGeneratorModel.MY(Math.min(cursorQuery.getLong(columnIndex5), ilOGeneratorModel.NV()));
                                                    } else {
                                                        cursor = cursorQuery;
                                                        str3 = str4;
                                                    }
                                                } else {
                                                    cursor = cursorQuery;
                                                    str3 = str4;
                                                    sQLiteDatabase2 = sQLiteDatabaseIlO;
                                                }
                                                cursor.close();
                                            } catch (Throwable th2) {
                                                th = th2;
                                                sQLiteDatabase2 = sQLiteDatabaseIlO;
                                            }
                                        } else {
                                            str3 = str4;
                                            sQLiteDatabase2 = sQLiteDatabaseIlO;
                                        }
                                        try {
                                            ContentValues contentValues = new ContentValues();
                                            if (ilOGeneratorModel.IlO() > 0) {
                                                contentValues.put("_id", Long.valueOf(ilOGeneratorModel.IlO()));
                                            }
                                            contentValues.put("sdk_version", ilOGeneratorModel.MY());
                                            contentValues.put("scene", ilOGeneratorModel.EO());
                                            contentValues.put("start_count", Integer.valueOf(ilOGeneratorModel.tV()));
                                            contentValues.put("success_count", Integer.valueOf(ilOGeneratorModel.Cc()));
                                            contentValues.put("fail_count", Integer.valueOf(ilOGeneratorModel.vCE()));
                                            contentValues.put("rit", ilOGeneratorModel.Bc());
                                            contentValues.put("tag", ilOGeneratorModel.lEW());
                                            contentValues.put(str5, ilOGeneratorModel.DmF());
                                            contentValues.put("timestamp", Long.valueOf(ilOGeneratorModel.NV()));
                                            str2 = str3;
                                            contentValues.put(str2, ilOGeneratorModel.EV());
                                            contentValues.put("is_init", Integer.valueOf(ilOGeneratorModel.rp()));
                                            contentValues.put("extra", ilOGeneratorModel.hp());
                                            sQLiteDatabaseIlO = sQLiteDatabase2;
                                            str = str5;
                                            sQLiteDatabaseIlO.insertWithOnConflict("monitor_table", null, contentValues, 5);
                                        } catch (Throwable th3) {
                                            th = th3;
                                            sQLiteDatabaseIlO = sQLiteDatabase2;
                                            sQLiteDatabase = sQLiteDatabaseIlO;
                                            Log.e("BusMonitorCenter", th.getMessage());
                                            if (sQLiteDatabase == null) {
                                                sQLiteDatabase.endTransaction();
                                            }
                                            return;
                                        }
                                    }
                                    str4 = str2;
                                    str5 = str;
                                    i2 = i + 1;
                                    list2 = list;
                                }
                                Log.i("BusMonitorCenter", "exec save size = " + list.size());
                                sQLiteDatabaseIlO.setTransactionSuccessful();
                            } catch (Throwable th4) {
                                th = th4;
                            }
                        }
                        sQLiteDatabase3 = sQLiteDatabaseIlO;
                    }
                    if (sQLiteDatabase3 == null) {
                    } else {
                        sQLiteDatabase3.endTransaction();
                    }
                } catch (Throwable th5) {
                    th = th5;
                    sQLiteDatabase = null;
                }
            }
        } catch (Throwable th6) {
            Log.e("BusMonitorCenter", th6.getMessage());
        }
    }

    public void IlO(final boolean z) {
        MY my = this.IlO;
        if (my == null || my.getHandler() == null || this.IlO.getContext() == null || this.MY == null || !this.IlO.isMonitorOpen()) {
            return;
        }
        this.IlO.getHandler().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.cl.IlO.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    IlO.tV(IlO.this);
                    if (z) {
                        long jIlO = IlO.this.MY.IlO();
                        if (jIlO == 0) {
                            IlO.this.MY.IlO(System.currentTimeMillis());
                            return;
                        } else if (IlO.Cc - jIlO < IlO.this.IlO.getUploadIntervalTime()) {
                            return;
                        }
                    }
                    if (IlO.this.IlO.getHandler() != null) {
                        IlO.this.IlO.getHandler().post(IlO.this.DmF);
                    }
                } catch (Throwable th) {
                    Log.e("BusMonitorCenter", th.getMessage());
                }
            }
        }, Math.max(this.IlO.getOnceLogInterval(), 10000));
    }
}
