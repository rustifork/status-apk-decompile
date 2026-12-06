package com.bytedance.sdk.component.vCE.IlO.IlO.IlO.IlO;

import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import com.bytedance.sdk.component.vCE.IlO.lEW;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class Bc extends EO {
    private com.bytedance.sdk.component.vCE.IlO.tV.MY.IlO EO;
    protected List<String> IlO;

    public byte EO() {
        return (byte) 2;
    }

    public byte IlO() {
        return (byte) 1;
    }

    public Bc(Context context, com.bytedance.sdk.component.vCE.IlO.tV.MY.IlO ilO) {
        super(context);
        this.IlO = new ArrayList();
        this.EO = ilO;
        if (ilO == null) {
            this.EO = com.bytedance.sdk.component.vCE.IlO.tV.MY.IlO.EO();
        }
    }

    @Override // com.bytedance.sdk.component.vCE.IlO.IlO.IlO.IlO.EO
    public String MY() {
        return lEW.Bc().tV().tV();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0024 A[EXC_TOP_SPLITTER, PHI: r0 r1
      0x0024: PHI (r0v2 int) = (r0v0 int), (r0v6 int) binds: [B:10:0x0029, B:6:0x0022] A[DONT_GENERATE, DONT_INLINE]
      0x0024: PHI (r1v2 android.database.Cursor) = (r1v1 android.database.Cursor), (r1v4 android.database.Cursor) binds: [B:10:0x0029, B:6:0x0022] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int tV() {
        Cursor cursorIlO;
        int i = 0;
        try {
            cursorIlO = com.bytedance.sdk.component.vCE.IlO.IlO.IlO.EO.IlO(Cc(), MY(), new String[]{"count(1)"}, null, null, null, null, null);
            if (cursorIlO != null) {
                try {
                    cursorIlO.moveToFirst();
                    i = cursorIlO.getInt(0);
                } catch (Throwable unused) {
                    if (cursorIlO != null) {
                    }
                }
            }
        } catch (Throwable unused2) {
            cursorIlO = null;
        }
        if (cursorIlO != null) {
            try {
                cursorIlO.close();
            } catch (Exception unused3) {
            }
        }
        return i;
    }

    public List<com.bytedance.sdk.component.vCE.IlO.tV.IlO> IlO(int i, String str) {
        long jIlO = com.bytedance.sdk.component.vCE.IlO.MY.IlO.IlO(i, Cc());
        if (jIlO <= 0) {
            jIlO = 1;
        } else if (jIlO > 100) {
            jIlO = 100;
        }
        ArrayList arrayList = new ArrayList();
        this.IlO.clear();
        Cursor cursorIlO = com.bytedance.sdk.component.vCE.IlO.IlO.IlO.EO.IlO(Cc(), MY(), new String[]{"id", "value", "encrypt"}, null, null, null, null, str + " DESC limit " + jIlO);
        if (cursorIlO != null) {
            while (cursorIlO.moveToNext()) {
                try {
                    try {
                        String string = cursorIlO.getString(cursorIlO.getColumnIndex("id"));
                        String string2 = cursorIlO.getString(cursorIlO.getColumnIndex("value"));
                        if (cursorIlO.getInt(cursorIlO.getColumnIndex("encrypt")) == 1) {
                            string2 = lEW.Bc().zPa().IlO(string2);
                        }
                        if (TextUtils.isEmpty(string2)) {
                            this.IlO.add(string);
                        } else {
                            if (arrayList.size() > 100) {
                                break;
                            }
                            com.bytedance.sdk.component.vCE.IlO.tV.IlO.IlO ilO = new com.bytedance.sdk.component.vCE.IlO.tV.IlO.IlO(string, new JSONObject(string2));
                            ilO.MY(EO());
                            ilO.IlO(IlO());
                            arrayList.add(ilO);
                        }
                    } catch (Throwable unused) {
                    }
                } finally {
                }
            }
            if (cursorIlO != null) {
                try {
                    cursorIlO.close();
                    if (!this.IlO.isEmpty()) {
                        IlO(this.IlO);
                        this.IlO.clear();
                    }
                } catch (Exception unused2) {
                }
            }
        }
        return arrayList;
    }

    protected void IlO(List<String> list) {
        MY();
        list.size();
        com.bytedance.sdk.component.vCE.IlO.IlO.IlO.EO.IlO(Cc(), "DELETE FROM " + MY() + " WHERE " + IlO("id", list, 1000, true));
        com.bytedance.sdk.component.vCE.IlO.EO.MY.IlO(com.bytedance.sdk.component.vCE.IlO.MY.tV.tV.wD(), list.size());
        EO(list);
    }

    public List<com.bytedance.sdk.component.vCE.IlO.tV.IlO> MY(String str) {
        com.bytedance.sdk.component.vCE.IlO.tV.MY.IlO ilO = this.EO;
        if (ilO == null) {
            return new ArrayList();
        }
        return IlO(ilO.MY(), str);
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
        com.bytedance.sdk.component.vCE.IlO.IlO.IlO.EO.IlO(Cc(), MY(), "gen_time <? AND retry >?", new String[]{String.valueOf(System.currentTimeMillis() - j), String.valueOf(i)});
    }

    public boolean IlO(int i) {
        return this.EO != null && tV() >= this.EO.IlO();
    }

    public static String EO(String str) {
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
