package com.bytedance.sdk.openadsdk.utils;

import android.content.Context;
import android.os.Build;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class es {
    public static void IlO() {
        Context contextIlO = com.bytedance.sdk.openadsdk.core.cl.IlO();
        if (contextIlO != null && com.bytedance.sdk.component.utils.ea.tV()) {
            String packageName = contextIlO.getPackageName();
            int i = contextIlO.getApplicationInfo().targetSdkVersion;
            try {
                String[] strArr = contextIlO.getPackageManager().getPackageInfo(packageName, 4096).requestedPermissions;
                if (strArr != null && strArr.length > 0) {
                    List<String> listMY = MY();
                    for (String str : strArr) {
                        if (str != null) {
                            listMY.remove(str);
                        }
                    }
                    if (!listMY.isEmpty()) {
                        Iterator<String> it = listMY.iterator();
                        while (it.hasNext()) {
                            new StringBuilder("    May be missing permissions：").append(it.next());
                        }
                    }
                }
            } catch (Throwable unused) {
            }
            if (i < 23) {
                try {
                    new StringBuilder("No adaptation required for dynamic permissions：target=").append(i).append("&phone=").append(Build.VERSION.SDK_INT);
                } catch (Throwable unused2) {
                }
            }
        }
    }

    private static List<String> MY() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("android.permission.INTERNET");
        arrayList.add("android.permission.ACCESS_NETWORK_STATE");
        arrayList.add("android.permission.WAKE_LOCK");
        return arrayList;
    }
}
