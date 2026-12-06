package com.bytedance.sdk.openadsdk.xF.IlO;

import android.text.TextUtils;
import android.webkit.WebResourceResponse;
import com.bytedance.sdk.component.lEW.lEW;
import com.bytedance.sdk.component.utils.es;
import com.bytedance.sdk.component.utils.lMM;
import com.bytedance.sdk.component.utils.oeT;
import com.bytedance.sdk.component.utils.zPa;
import com.bytedance.sdk.openadsdk.cL.Bc;
import com.bytedance.sdk.openadsdk.core.bWL;
import com.bytedance.sdk.openadsdk.core.cl;
import com.bytedance.sdk.openadsdk.core.settings.DmF;
import com.bytedance.sdk.openadsdk.utils.mmj;
import com.bytedance.sdk.openadsdk.xF.MY.IlO;
import com.facebook.cache.disk.DefaultDiskStorage;
import com.facebook.devicerequests.internal.DeviceRequestsHelper;
import java.io.File;
import java.io.FileInputStream;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes9.dex */
public class EO {
    private static volatile EO IlO;
    private final Set<String> Cc = Collections.synchronizedSet(new HashSet());
    private String EO;
    private String MY;
    private String tV;

    public static EO IlO() {
        if (IlO == null) {
            synchronized (EO.class) {
                if (IlO == null) {
                    IlO = new EO();
                }
            }
        }
        return IlO;
    }

    public void IlO(Map<String, String> map) {
        File[] fileArrListFiles;
        if (DmF.IlO() && com.bytedance.sdk.openadsdk.AXM.IlO.IlO("plb_res_enable", 0) == 1) {
            String strVCE = vCE();
            if (!TextUtils.isEmpty(strVCE)) {
                File file = new File(strVCE);
                if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
                    for (File file2 : fileArrListFiles) {
                        if (file2 != null) {
                            try {
                                File fileIlO = com.bytedance.sdk.openadsdk.core.rp.EO.IlO.IlO(file2);
                                if (fileIlO != null && fileIlO.exists()) {
                                    map.put(file2.getName(), fileIlO.getAbsolutePath());
                                }
                            } catch (Throwable unused) {
                            }
                        }
                    }
                }
            }
            int iIlO = com.bytedance.sdk.openadsdk.AXM.IlO.IlO("plb_res_delay_fetch_time", 0);
            if (iIlO <= 0) {
                EO();
            } else {
                bWL.MY().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.xF.IlO.EO.1
                    @Override // java.lang.Runnable
                    public void run() {
                        EO.this.EO();
                    }
                }, iIlO);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EO() {
        mmj.IlO(new lEW("pag_plb_res_check") { // from class: com.bytedance.sdk.openadsdk.xF.IlO.EO.2
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.openadsdk.xF.MY.IlO ilOMY = com.bytedance.sdk.openadsdk.xF.MY.IlO.MY(com.bytedance.sdk.openadsdk.multipro.tV.tV.MY("pag_plb_config", DeviceRequestsHelper.DEVICE_INFO_MODEL, ""));
                if (ilOMY != null) {
                    EO.this.IlO(ilOMY, null, 0);
                }
            }
        });
    }

    public void MY() {
        if (DmF.IlO() && com.bytedance.sdk.openadsdk.AXM.IlO.IlO("plb_res_enable", 0) == 1) {
            long jCurrentTimeMillis = System.currentTimeMillis() - com.bytedance.sdk.openadsdk.multipro.tV.tV.IlO("pag_plb_config", "last_update_time", 0L);
            final String strIlO = com.bytedance.sdk.openadsdk.AXM.IlO.IlO("plb_res", "");
            long jIlO = com.bytedance.sdk.openadsdk.AXM.IlO.IlO("plb_res_fetch_interval", 3600000);
            if (jIlO <= 0 || jIlO > 259200000) {
                jIlO = 3600000;
            }
            if (jCurrentTimeMillis < jIlO || TextUtils.isEmpty(strIlO)) {
                return;
            }
            int iIlO = com.bytedance.sdk.openadsdk.AXM.IlO.IlO("plb_res_delay_fetch_time", 0);
            if (iIlO <= 0) {
                MY(strIlO);
            } else {
                bWL.MY().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.xF.IlO.EO.3
                    @Override // java.lang.Runnable
                    public void run() {
                        EO.this.MY(strIlO);
                    }
                }, iIlO);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void MY(final String str) {
        mmj.IlO(new lEW("pag_plb_update_config") { // from class: com.bytedance.sdk.openadsdk.xF.IlO.EO.4
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.component.Bc.MY.MY myEO = Bc.IlO().MY().EO();
                try {
                    myEO.MY(com.bytedance.sdk.openadsdk.lEW.tV.IlO(myEO, str));
                    com.bytedance.sdk.component.Bc.MY myIlO = myEO.IlO();
                    if (myIlO == null || !myIlO.vCE()) {
                        return;
                    }
                    String strTV = myIlO.tV();
                    com.bytedance.sdk.openadsdk.xF.MY.IlO ilOMY = com.bytedance.sdk.openadsdk.xF.MY.IlO.MY(strTV);
                    com.bytedance.sdk.openadsdk.multipro.tV.tV.IlO("pag_plb_config", "last_update_time", Long.valueOf(System.currentTimeMillis()));
                    if (ilOMY != null) {
                        com.bytedance.sdk.openadsdk.xF.MY.IlO ilOMY2 = com.bytedance.sdk.openadsdk.xF.MY.IlO.MY(com.bytedance.sdk.openadsdk.multipro.tV.tV.MY("pag_plb_config", DeviceRequestsHelper.DEVICE_INFO_MODEL, ""));
                        if (ilOMY2 == null || !ilOMY.IlO().equals(ilOMY2.IlO())) {
                            com.bytedance.sdk.openadsdk.multipro.tV.tV.IlO("pag_plb_config", DeviceRequestsHelper.DEVICE_INFO_MODEL, strTV);
                            EO.this.IlO(ilOMY, ilOMY2, 1);
                        }
                    }
                } catch (Exception e) {
                    oeT.EO("PlayableResManager", e.getMessage());
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void IlO(com.bytedance.sdk.openadsdk.xF.MY.IlO ilO, com.bytedance.sdk.openadsdk.xF.MY.IlO ilO2, int i) {
        List<IlO.C0309IlO> listEO = null;
        IlO(ilO.MY(), ilO2 == null ? null : ilO2.MY(), 1, i);
        List<IlO.C0309IlO> listEO2 = ilO.EO();
        if (ilO2 != null) {
            listEO = ilO2.EO();
        }
        IlO(listEO2, listEO, 2, i);
    }

    private void IlO(List<IlO.C0309IlO> list, List<IlO.C0309IlO> list2, int i, int i2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        String strCc = i == 1 ? Cc() : vCE();
        for (IlO.C0309IlO c0309IlO : list) {
            String strIlO = c0309IlO.IlO();
            String strIlO2 = zPa.IlO(strIlO);
            if (!TextUtils.isEmpty(strIlO2)) {
                if (i == 1) {
                    strIlO2 = strIlO2 + EO(strIlO);
                }
                String str = strIlO2;
                File file = new File(strCc, str);
                boolean zExists = file.exists();
                if (i2 == 1) {
                    if (zExists && list2 != null && list2.contains(c0309IlO)) {
                        new Object[]{"file exists, no need to download: tp= ", Integer.valueOf(i), ", url=", strIlO};
                        com.bytedance.sdk.openadsdk.core.rp.EO.IlO.EO(file);
                    } else {
                        int i3 = i;
                        IlO(strIlO, strCc, str, i3, file, zExists);
                        i = i3;
                    }
                } else if (zExists) {
                    new Object[]{"file exists, no need to download: tp= ", Integer.valueOf(i), ", url=", strIlO};
                } else {
                    int i32 = i;
                    IlO(strIlO, strCc, str, i32, file, zExists);
                    i = i32;
                }
            }
        }
    }

    private void IlO(final String str, final String str2, final String str3, final int i, final File file, final boolean z) {
        String strConcat;
        if (this.Cc.contains(str)) {
            new Object[]{"Downloading, no repeat downloading, url: ", str};
            return;
        }
        if (i == 2) {
            strConcat = str3 + ".zip";
        } else {
            strConcat = z ? "tmp".concat(String.valueOf(str3)) : str3;
        }
        this.Cc.add(str);
        com.bytedance.sdk.component.Bc.MY.IlO ilOTV = Bc.IlO().MY().tV();
        ilOTV.MY(str);
        ilOTV.IlO(str2, strConcat);
        final com.bytedance.sdk.component.Bc.MY myIlO = ilOTV.IlO();
        this.Cc.remove(str);
        if (myIlO == null || !myIlO.vCE() || myIlO.Cc() == null || !myIlO.Cc().exists()) {
            File file2 = new File(str2 + File.separator + str3 + DefaultDiskStorage.FileType.TEMP);
            if (file2.exists()) {
                try {
                    file2.delete();
                    return;
                } catch (Throwable unused) {
                    return;
                }
            }
            return;
        }
        if (i == 2) {
            mmj.MY(new lEW("downloadZip") { // from class: com.bytedance.sdk.openadsdk.xF.IlO.EO.5
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (z) {
                            file.delete();
                        }
                        String str4 = str2 + File.separator + str3;
                        lMM.IlO(myIlO.Cc().getAbsolutePath(), str4);
                        File file3 = new File(str4);
                        File fileIlO = com.bytedance.sdk.openadsdk.core.rp.EO.IlO.IlO(file3);
                        if (fileIlO != null && fileIlO.exists()) {
                            com.bytedance.sdk.openadsdk.core.rp.EO.IlO.IlO().EO().put(file3.getName(), fileIlO.getAbsolutePath());
                        }
                        com.bytedance.sdk.openadsdk.core.rp.EO.IlO.MY(file3);
                    } catch (Throwable th) {
                        oeT.EO("PlayableResManager", "unzip error: ", th, "tp=", Integer.valueOf(i), ", url=", str);
                    }
                    try {
                        myIlO.Cc().delete();
                    } catch (Throwable unused2) {
                    }
                }
            });
        } else if (z) {
            file.delete();
            myIlO.Cc().renameTo(file);
        }
    }

    private static String EO(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        int iIndexOf = str.indexOf("?");
        if (iIndexOf != -1) {
            str = str.substring(0, iIndexOf);
        }
        int iLastIndexOf = str.lastIndexOf(".");
        if (iLastIndexOf == -1) {
            return "";
        }
        return "." + str.substring(iLastIndexOf + 1);
    }

    private String tV() {
        if (TextUtils.isEmpty(this.MY)) {
            try {
                File file = new File(cl.IlO().getCacheDir(), "playable");
                if (!file.exists()) {
                    file.mkdirs();
                }
                this.MY = file.getAbsolutePath();
            } catch (Throwable th) {
                oeT.EO("PlayableResManager", "init root path error: ".concat(String.valueOf(th)));
            }
        }
        return this.MY;
    }

    private String Cc() {
        if (TextUtils.isEmpty(this.EO)) {
            String str = tV() + File.separator + "common";
            File file = new File(str);
            if (!file.exists()) {
                file.mkdirs();
            }
            this.EO = str;
        }
        return this.EO;
    }

    private String vCE() {
        if (TextUtils.isEmpty(this.tV)) {
            String str = tV() + File.separator + "pregames";
            File file = new File(str);
            if (!file.exists()) {
                file.mkdirs();
            }
            this.tV = str;
        }
        return this.tV;
    }

    public WebResourceResponse IlO(String str) {
        if (DmF.IlO() && com.bytedance.sdk.openadsdk.AXM.IlO.IlO("plb_res_enable", 0) == 1) {
            String strIlO = zPa.IlO(str);
            if (TextUtils.isEmpty(strIlO)) {
                return null;
            }
            File file = new File(Cc(), strIlO + EO(str));
            if (file.exists()) {
                try {
                    return new WebResourceResponse(es.IlO(cl.IlO(), str), "UTF-8", new FileInputStream(file));
                } catch (Throwable unused) {
                }
            }
        }
        return null;
    }
}
