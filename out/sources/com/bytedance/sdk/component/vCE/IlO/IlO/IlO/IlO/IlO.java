package com.bytedance.sdk.component.vCE.IlO.IlO.IlO.IlO;

import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import com.appsflyer.AppsFlyerProperties;
import com.bytedance.sdk.component.vCE.IlO.lEW;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class IlO extends EO {
    private final Context EO;
    protected List<String> IlO;
    private com.bytedance.sdk.component.vCE.IlO.tV.MY.IlO tV;

    public byte EO() {
        return (byte) 2;
    }

    public byte tV() {
        return (byte) 0;
    }

    public IlO(Context context, com.bytedance.sdk.component.vCE.IlO.tV.MY.IlO ilO) {
        super(context);
        this.IlO = new ArrayList();
        this.EO = context;
        this.tV = ilO;
        if (ilO == null) {
            this.tV = com.bytedance.sdk.component.vCE.IlO.tV.MY.IlO.EO();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0025 A[EXC_TOP_SPLITTER, PHI: r0 r1
      0x0025: PHI (r0v3 int) = (r0v0 int), (r0v5 int) binds: [B:13:0x0030, B:6:0x0023] A[DONT_GENERATE, DONT_INLINE]
      0x0025: PHI (r1v3 android.database.Cursor) = (r1v2 android.database.Cursor), (r1v4 android.database.Cursor) binds: [B:13:0x0030, B:6:0x0023] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int IlO() {
        Cursor cursorIlO = null;
        int i = 0;
        try {
            cursorIlO = com.bytedance.sdk.component.vCE.IlO.IlO.IlO.EO.IlO(Cc(), MY(), new String[]{"count(1)"}, null, null, null, null, null);
            if (cursorIlO != null) {
                cursorIlO.moveToFirst();
                i = cursorIlO.getInt(0);
            }
        } catch (Exception unused) {
            if (cursorIlO != null) {
            }
        } catch (Throwable th) {
            if (cursorIlO != null) {
                try {
                    cursorIlO.close();
                } catch (Exception unused2) {
                }
            }
            throw th;
        }
        if (cursorIlO != null) {
            try {
                cursorIlO.close();
            } catch (Exception unused3) {
            }
        }
        return i;
    }

    @Override // com.bytedance.sdk.component.vCE.IlO.IlO.IlO.IlO.EO
    public String MY() {
        com.bytedance.sdk.component.vCE.IlO.IlO.Cc ccTV = lEW.Bc().tV();
        if (ccTV != null) {
            return ccTV.MY();
        }
        return null;
    }

    public List<com.bytedance.sdk.component.vCE.IlO.tV.IlO> IlO(int i, String str) {
        String str2;
        String[] strArr;
        int i2;
        int i3;
        String str3;
        byte b;
        Cursor cursorIlO;
        int i4;
        long jIlO = com.bytedance.sdk.component.vCE.IlO.MY.IlO.IlO(i, Cc());
        MY();
        if (jIlO <= 0) {
            jIlO = 1;
        } else if (jIlO > 100) {
            jIlO = 100;
        }
        String str4 = str + " DESC limit " + jIlO;
        ArrayList arrayList = new ArrayList();
        this.IlO.clear();
        long jCl = lEW.Bc().cl();
        if (jCl > 0) {
            strArr = new String[]{String.valueOf(System.currentTimeMillis() - jCl)};
            str2 = "gen_time>?";
        } else {
            str2 = null;
            strArr = null;
        }
        if (com.bytedance.sdk.component.vCE.IlO.EO.IlO.tV() && tV() == 3) {
            i2 = 0;
            i3 = 1;
            str3 = "id";
            b = 3;
            cursorIlO = com.bytedance.sdk.component.vCE.IlO.IlO.IlO.EO.IlO(Cc(), MY(), new String[]{"id", "value", "encrypt", AppsFlyerProperties.CHANNEL}, str2, strArr, null, null, str4);
        } else {
            i2 = 0;
            i3 = 1;
            str3 = "id";
            b = 3;
            cursorIlO = com.bytedance.sdk.component.vCE.IlO.IlO.IlO.EO.IlO(Cc(), MY(), new String[]{str3, "value", "encrypt"}, str2, strArr, null, null, str4);
        }
        Cursor cursor = cursorIlO;
        if (cursor != null) {
            try {
                com.bytedance.sdk.component.vCE.IlO.Cc ccZPa = lEW.Bc().zPa();
                while (cursor.moveToNext()) {
                    try {
                        String string = cursor.getString(cursor.getColumnIndex(str3));
                        String string2 = cursor.getString(cursor.getColumnIndex("value"));
                        int i5 = cursor.getInt(cursor.getColumnIndex("encrypt"));
                        int i6 = (com.bytedance.sdk.component.vCE.IlO.EO.IlO.tV() && tV() == b) ? cursor.getInt(cursor.getColumnIndex(AppsFlyerProperties.CHANNEL)) : i2;
                        i4 = i3;
                        if (i5 == i4) {
                            try {
                                string2 = ccZPa.IlO(string2);
                            } catch (Throwable th) {
                                th = th;
                                th.getMessage();
                            }
                        }
                        if (TextUtils.isEmpty(string2)) {
                            this.IlO.add(string);
                        } else {
                            if (arrayList.size() > 100) {
                                break;
                            }
                            JSONObject jSONObject = new JSONObject(string2);
                            com.bytedance.sdk.component.vCE.IlO.tV.IlO.IlO ilO = new com.bytedance.sdk.component.vCE.IlO.tV.IlO.IlO(string, jSONObject);
                            ilO.IlO(tV());
                            ilO.MY(EO());
                            if (com.bytedance.sdk.component.vCE.IlO.EO.IlO.tV() && tV() == b) {
                                ilO.IlO(i6);
                            }
                            com.bytedance.sdk.component.vCE.IlO.EO.IlO.IlO(jSONObject, ilO);
                            arrayList.add(ilO);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        i4 = i3;
                    }
                    i3 = i4;
                }
                if (cursor != null) {
                    try {
                        cursor.close();
                        if (!this.IlO.isEmpty()) {
                            IlO(this.IlO);
                            this.IlO.clear();
                        }
                    } catch (Exception unused) {
                    }
                }
            } catch (Throwable th3) {
                if (cursor != null) {
                    try {
                        cursor.close();
                        if (!this.IlO.isEmpty()) {
                            IlO(this.IlO);
                            this.IlO.clear();
                        }
                    } catch (Exception unused2) {
                    }
                }
                throw th3;
            }
        }
        MY();
        arrayList.size();
        return arrayList;
    }

    public List<com.bytedance.sdk.component.vCE.IlO.tV.IlO> IlO(String str) {
        com.bytedance.sdk.component.vCE.IlO.tV.MY.IlO ilO = this.tV;
        if (ilO == null) {
            return new ArrayList();
        }
        return IlO(ilO.MY(), str);
    }

    protected void IlO(List<String> list) {
        MY();
        list.size();
        com.bytedance.sdk.component.vCE.IlO.IlO.IlO.EO.IlO(Cc(), "DELETE FROM " + MY() + " WHERE " + IlO("id", list, 1000, true));
        com.bytedance.sdk.component.vCE.IlO.EO.MY.IlO(com.bytedance.sdk.component.vCE.IlO.MY.tV.tV.wD(), list.size());
        EO(list);
    }

    public void MY(List<com.bytedance.sdk.component.vCE.IlO.tV.IlO> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        LinkedList linkedList = new LinkedList();
        for (com.bytedance.sdk.component.vCE.IlO.tV.IlO ilO : list) {
            linkedList.add(ilO.EO());
            com.bytedance.sdk.component.vCE.IlO.EO.IlO.NV(ilO);
        }
        MY();
        linkedList.size();
        com.bytedance.sdk.component.vCE.IlO.IlO.IlO.EO.IlO(Cc(), "DELETE FROM " + MY() + " WHERE " + IlO("id", linkedList, 1000, true));
        EO(linkedList);
    }

    public void IlO(int i, long j) {
        MY(i, j);
    }

    private void MY(int i, long j) {
        if (j > 0 || i > 0) {
            com.bytedance.sdk.component.vCE.IlO.IlO.IlO.EO.IlO(Cc(), MY(), "gen_time <? OR retry >?", new String[]{String.valueOf(System.currentTimeMillis() - j), String.valueOf(i)});
            MY();
        }
    }

    public boolean IlO(int i) {
        if (this.tV == null) {
            return false;
        }
        int iIlO = IlO();
        int iIlO2 = this.tV.IlO();
        MY();
        return (com.bytedance.sdk.component.vCE.IlO.EO.IlO.EO() && (i == 1 || i == 2)) ? iIlO > 0 : iIlO >= iIlO2;
    }

    public static String MY(String str) {
        return "CREATE TABLE IF NOT EXISTS " + str + " (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,value TEXT ,gen_time TEXT , retry INTEGER default 0 , encrypt INTEGER default 0)";
    }

    private static String IlO(String str, List<?> list, int i, boolean z) {
        int i2;
        String str2 = z ? " IN " : " NOT IN ";
        String str3 = z ? " OR " : " AND ";
        int iMin = Math.min(i, 1000);
        int size = list.size();
        if (size % iMin == 0) {
            i2 = size / iMin;
        } else {
            i2 = (size / iMin) + 1;
        }
        StringBuilder sb = new StringBuilder();
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = i3 * iMin;
            String strIlO = IlO(TextUtils.join("','", list.subList(i4, Math.min(i4 + iMin, size))), "");
            if (i3 != 0) {
                sb.append(str3);
            }
            sb.append(str).append(str2).append("('").append(strIlO).append("')");
        }
        return IlO(sb.toString(), str + str2 + "('')");
    }

    private static String IlO(String str, String str2) {
        return !TextUtils.isEmpty(str) ? str : str2;
    }
}
