package com.mbridge.msdk.config.component.database;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.tools.q0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: ComponentDatabase.java */
/* JADX INFO: loaded from: classes13.dex */
public class a {
    private static a b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f7055a;

    private a(Context context) {
        this.f7055a = new b(context);
    }

    public static synchronized a a() {
        if (b == null) {
            b = new a(com.mbridge.msdk.foundation.controller.c.n().d());
        }
        return b;
    }

    public Map<String, Object> b(String str) {
        HashMap map = new HashMap();
        if (TextUtils.isEmpty(str)) {
            map.put(com.mbridge.msdk.config.component.common.util.c.c("code"), 2);
            map.put(com.mbridge.msdk.config.component.common.util.c.c("reason"), "SQL is null");
            return map;
        }
        try {
            a(true).execSQL(str);
            map.put(com.mbridge.msdk.config.component.common.util.c.c("code"), 1);
            return map;
        } catch (Throwable th) {
            q0.b("ComponentDatabase", th.getMessage());
            map.put(com.mbridge.msdk.config.component.common.util.c.c("code"), 2);
            map.put(com.mbridge.msdk.config.component.common.util.c.c("reason"), th.getMessage());
            return map;
        }
    }

    public Map<String, Object> c(String str) {
        HashMap map = new HashMap();
        if (TextUtils.isEmpty(str)) {
            map.put(com.mbridge.msdk.config.component.common.util.c.c("code"), 2);
            map.put(com.mbridge.msdk.config.component.common.util.c.c("reason"), "SQL is null");
            return map;
        }
        try {
            return b(str);
        } catch (Throwable th) {
            q0.b("ComponentDatabase", th.getMessage());
            map.put(com.mbridge.msdk.config.component.common.util.c.c("code"), 2);
            map.put(com.mbridge.msdk.config.component.common.util.c.c("reason"), th.getMessage());
            return map;
        }
    }

    public Map<String, Object> d(String str) {
        Object obj;
        HashMap map = new HashMap();
        int i = 2;
        if (TextUtils.isEmpty(str)) {
            map.put(com.mbridge.msdk.config.component.common.util.c.c("code"), 2);
            map.put(com.mbridge.msdk.config.component.common.util.c.c("reason"), "SQL is null");
            return map;
        }
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        try {
            Object obj2 = null;
            Cursor cursorRawQuery = a(false).rawQuery(str, null);
            if (cursorRawQuery != null) {
                try {
                    if (cursorRawQuery.getCount() > 0) {
                        String[] columnNames = cursorRawQuery.getColumnNames();
                        while (cursorRawQuery.moveToNext()) {
                            HashMap map2 = new HashMap();
                            int length = columnNames.length;
                            int i3 = i2;
                            while (i3 < length) {
                                String str2 = columnNames[i3];
                                int columnIndex = cursorRawQuery.getColumnIndex(str2);
                                if (columnIndex != -1) {
                                    int type = cursorRawQuery.getType(columnIndex);
                                    if (type != 0) {
                                        if (type == 1) {
                                            map2.put(str2, String.valueOf(cursorRawQuery.getLong(columnIndex)));
                                        } else if (type == i) {
                                            map2.put(str2, String.valueOf(cursorRawQuery.getFloat(columnIndex)));
                                        } else if (type == 3) {
                                            map2.put(str2, cursorRawQuery.getString(columnIndex));
                                        } else if (type == 4) {
                                            map2.put(str2, new String(cursorRawQuery.getBlob(columnIndex)));
                                        }
                                        obj = null;
                                    } else {
                                        obj = null;
                                        map2.put(str2, null);
                                    }
                                } else {
                                    obj = null;
                                }
                                i3++;
                                obj2 = obj;
                                i = 2;
                            }
                            arrayList.add(map2);
                            obj2 = obj2;
                            i = 2;
                            i2 = 0;
                        }
                    }
                } finally {
                }
            }
            map.put(com.mbridge.msdk.config.component.common.util.c.c("code"), 1);
            map.put(com.mbridge.msdk.config.component.common.util.c.c("data"), arrayList);
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            return map;
        } catch (Throwable th) {
            q0.b("ComponentDatabase", th.getMessage());
            map.put(com.mbridge.msdk.config.component.common.util.c.c("code"), 2);
            map.put(com.mbridge.msdk.config.component.common.util.c.c("reason"), th.getMessage());
            return map;
        }
    }

    public SQLiteDatabase a(boolean z) {
        try {
            return z ? this.f7055a.getWritableDatabase() : this.f7055a.getReadableDatabase();
        } catch (Throwable th) {
            q0.b("ComponentDatabase", th.getMessage());
            return null;
        }
    }

    public Map<String, Object> a(String str) {
        HashMap map = new HashMap();
        if (TextUtils.isEmpty(str)) {
            map.put(com.mbridge.msdk.config.component.common.util.c.c("code"), 2);
            map.put(com.mbridge.msdk.config.component.common.util.c.c("reason"), "SQL is null");
            return map;
        }
        try {
            b(str);
            if (str.contains(c.TABLE_FILE_DB)) {
                new com.mbridge.msdk.config.component.database.file.a().a(str);
            }
            map.put(com.mbridge.msdk.config.component.common.util.c.c("code"), 1);
            return map;
        } catch (Throwable th) {
            q0.b("ComponentDatabase", th.getMessage());
            map.put(com.mbridge.msdk.config.component.common.util.c.c("code"), 2);
            map.put(com.mbridge.msdk.config.component.common.util.c.c("reason"), th.getMessage());
            return map;
        }
    }
}
