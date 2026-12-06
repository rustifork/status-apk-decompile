package com.bytedance.sdk.openadsdk.core.EV.EO;

import android.text.TextUtils;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes9.dex */
public class EO {
    private final List<String> IlO;
    private final Map<MY, String> MY;

    public EO(List<String> list) {
        this.IlO = list;
        HashMap map = new HashMap();
        this.MY = map;
        map.put(MY.CACHEBUSTING, MY());
    }

    public List<String> IlO() {
        ArrayList arrayList = new ArrayList();
        for (String strReplaceAll : this.IlO) {
            if (!TextUtils.isEmpty(strReplaceAll)) {
                for (MY my : MY.values()) {
                    String str = this.MY.get(my);
                    if (str == null) {
                        str = "";
                    }
                    strReplaceAll = strReplaceAll.replaceAll("\\[" + my.name() + "\\]", str);
                }
                arrayList.add(strReplaceAll);
            }
        }
        return arrayList;
    }

    public EO IlO(com.bytedance.sdk.openadsdk.core.EV.IlO.IlO ilO) {
        if (ilO != null) {
            this.MY.put(MY.ERRORCODE, ilO.IlO());
        }
        return this;
    }

    public EO IlO(long j) {
        if (j >= 0) {
            String strMY = MY(j);
            if (!TextUtils.isEmpty(strMY)) {
                this.MY.put(MY.CONTENTPLAYHEAD, strMY);
            }
        }
        return this;
    }

    public EO IlO(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                str = URLEncoder.encode(str, "UTF-8");
            } catch (Throwable unused) {
            }
            this.MY.put(MY.ASSETURI, str);
        }
        return this;
    }

    private String MY() {
        return String.format(Locale.US, "%08d", Long.valueOf(Math.round(Math.random() * 1.0E8d)));
    }

    private String MY(long j) {
        return String.format(Locale.getDefault(), "%02d:%02d:%02d.%03d", Long.valueOf(TimeUnit.MILLISECONDS.toHours(j)), Long.valueOf(TimeUnit.MILLISECONDS.toMinutes(j) % TimeUnit.HOURS.toMinutes(1L)), Long.valueOf(TimeUnit.MILLISECONDS.toSeconds(j) % TimeUnit.MINUTES.toSeconds(1L)), Long.valueOf(j % 1000));
    }
}
