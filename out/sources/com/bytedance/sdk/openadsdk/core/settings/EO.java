package com.bytedance.sdk.openadsdk.core.settings;

import android.text.TextUtils;
import android.util.Log;
import com.bytedance.sdk.openadsdk.core.cl;
import com.bytedance.sdk.openadsdk.utils.nvX;
import com.facebook.cache.disk.DefaultDiskStorage;
import java.io.File;
import java.io.FileWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class EO {
    private static final ConcurrentHashMap<String, MY> IlO = new ConcurrentHashMap<>();

    public static void IlO(boolean z) {
        String strIlO;
        File fileMY = MY();
        try {
            if (!fileMY.exists()) {
                if (com.bytedance.sdk.openadsdk.multipro.MY.EO()) {
                    strIlO = com.bytedance.sdk.openadsdk.multipro.tV.IlO.MY("tt_sdk_settings", "ad_slot_conf", null);
                } else {
                    strIlO = nvX.IlO("tt_sdk_settings", cl.IlO()).IlO("ad_slot_conf", (String) null);
                }
                if (TextUtils.isEmpty(strIlO)) {
                    return;
                }
                HashMap<String, MY> mapMY = MY(new JSONArray(strIlO));
                if (mapMY.isEmpty()) {
                    return;
                }
                ConcurrentHashMap<String, MY> concurrentHashMap = IlO;
                concurrentHashMap.clear();
                concurrentHashMap.putAll(mapMY);
                return;
            }
            HashMap<String, MY> mapMY2 = MY(new JSONArray(new String(com.bytedance.sdk.component.utils.Bc.tV(fileMY))));
            if (mapMY2.isEmpty()) {
                return;
            }
            for (Map.Entry<String, MY> entry : mapMY2.entrySet()) {
                IlO.put(entry.getKey(), entry.getValue());
            }
        } catch (Exception unused) {
        }
    }

    private static HashMap<String, MY> MY(JSONArray jSONArray) {
        HashMap<String, MY> map = new HashMap<>();
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                MY myIlO = IlO(jSONArray.getJSONObject(i));
                if (myIlO != null) {
                    map.put(myIlO.IlO, myIlO);
                }
            } catch (Exception unused) {
            }
        }
        return map;
    }

    private static File MY() {
        return new File(cl.IlO().getFilesDir(), "tt_ads_conf_sr");
    }

    private static MY IlO(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        return new MY(jSONObject);
    }

    public static MY IlO(String str) {
        MY my = IlO.get(str);
        return my == null ? MY(str) : my;
    }

    private static MY MY(String str) {
        return new MY(str, 1);
    }

    public static void IlO(JSONArray jSONArray) throws Throwable {
        FileWriter fileWriter;
        if (jSONArray == null) {
            return;
        }
        File fileMY = MY();
        File file = new File(fileMY.getParent(), fileMY.getName() + DefaultDiskStorage.FileType.TEMP);
        FileWriter fileWriter2 = null;
        try {
            try {
                if (file.exists()) {
                    file.delete();
                }
                fileWriter = new FileWriter(file);
            } catch (Throwable th) {
                th = th;
            }
        } catch (Exception e) {
            e = e;
        }
        try {
            fileWriter.write(jSONArray.toString());
            file.renameTo(fileMY);
            nvX.IlO("tt_sdk_settings", cl.IlO()).IlO("ad_slot_conf");
            if (file.exists()) {
                file.delete();
            }
            com.bytedance.sdk.openadsdk.utils.hp.IlO(fileWriter);
        } catch (Exception e2) {
            e = e2;
            fileWriter2 = fileWriter;
            Log.e("SdkSettings.AdSlot", "saveAdSlotToLocal: ", e);
            if (file.exists()) {
                file.delete();
            }
            com.bytedance.sdk.openadsdk.utils.hp.IlO(fileWriter2);
        } catch (Throwable th2) {
            th = th2;
            fileWriter2 = fileWriter;
            if (file.exists()) {
                file.delete();
            }
            com.bytedance.sdk.openadsdk.utils.hp.IlO(fileWriter2);
            throw th;
        }
        HashMap<String, MY> mapMY = MY(jSONArray);
        if (mapMY.isEmpty()) {
            return;
        }
        for (Map.Entry<String, MY> entry : mapMY.entrySet()) {
            IlO.put(entry.getKey(), entry.getValue());
        }
    }

    public static void IlO() {
        File fileMY = MY();
        if (fileMY.exists()) {
            fileMY.delete();
        }
    }
}
