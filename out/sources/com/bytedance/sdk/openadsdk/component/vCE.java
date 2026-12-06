package com.bytedance.sdk.openadsdk.component;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.text.TextUtils;
import androidx.credentials.exceptions.publickeycredential.DomExceptionUtils;
import com.bykv.vk.openvk.IlO.IlO.IlO.Cc.IlO;
import com.bytedance.sdk.component.Cc.EV;
import com.bytedance.sdk.component.Cc.NV;
import com.bytedance.sdk.component.Cc.lEW;
import com.bytedance.sdk.component.Cc.zPa;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.common.IlO;
import com.bytedance.sdk.openadsdk.core.cl;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.core.model.pP;
import com.bytedance.sdk.openadsdk.core.model.vSq;
import com.bytedance.sdk.openadsdk.core.xF;
import com.bytedance.sdk.openadsdk.utils.BS;
import com.bytedance.sdk.openadsdk.utils.DM;
import com.bytedance.sdk.openadsdk.utils.cl;
import com.bytedance.sdk.openadsdk.utils.mmj;
import java.io.File;
import java.io.FileFilter;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class vCE {
    private static volatile vCE EO = null;
    private static String IlO = "/openad_image_cache";
    private static String MY = "openad_image_cache";
    private final Map<String, AtomicInteger> Bc = new ConcurrentHashMap();
    private final xF<com.bytedance.sdk.openadsdk.tV.IlO> Cc;
    private final com.bytedance.sdk.openadsdk.MY.MY tV;
    private final Context vCE;

    interface EO {
        void IlO();

        void IlO(int i, String str);
    }

    public interface MY {
        void IlO();

        void IlO(com.bytedance.sdk.openadsdk.cL.IlO.EO eo);
    }

    public interface tV {
        void IlO(Object obj);
    }

    private vCE(Context context) {
        if (context != null) {
            this.vCE = context.getApplicationContext();
        } else {
            this.vCE = cl.IlO();
        }
        this.tV = new com.bytedance.sdk.openadsdk.MY.MY(10, 8, true);
        this.Cc = cl.EO();
        if (com.bytedance.sdk.openadsdk.DmF.tV.MY()) {
            IlO += "_p";
            MY += "_p";
        }
        com.bytedance.sdk.openadsdk.common.IlO.IlO("tt_openad_materialMeta", new IlO.C0259IlO("tt_openad_materialMeta") { // from class: com.bytedance.sdk.openadsdk.component.vCE.1
            @Override // com.bytedance.sdk.openadsdk.common.IlO.C0259IlO
            protected String IlO(String str) {
                return "tt_openad_materialMeta";
            }

            @Override // com.bytedance.sdk.openadsdk.common.IlO.C0259IlO
            public String MY(String str) {
                return com.bytedance.sdk.openadsdk.multipro.tV.tV.MY("tt_openad_materialMeta", "material".concat(String.valueOf(str)), null);
            }

            @Override // com.bytedance.sdk.openadsdk.common.IlO.C0259IlO
            public String tV(String str) {
                return com.bytedance.sdk.openadsdk.multipro.tV.tV.MY("tt_openad_materialMeta", "ad_slot".concat(String.valueOf(str)), null);
            }

            @Override // com.bytedance.sdk.openadsdk.common.IlO.C0259IlO
            public void IlO(AdSlot adSlot, String str, String str2) {
                String codeId = adSlot.getCodeId();
                com.bytedance.sdk.openadsdk.multipro.tV.tV.IlO("tt_openad_materialMeta", "material".concat(String.valueOf(codeId)), str);
                com.bytedance.sdk.openadsdk.multipro.tV.tV.IlO("tt_openad_materialMeta", "ad_slot".concat(String.valueOf(codeId)), adSlot.toJsonObj().toString());
            }
        });
    }

    public static vCE IlO(Context context) {
        if (EO == null) {
            synchronized (vCE.class) {
                if (EO == null) {
                    EO = new vCE(context);
                }
            }
        }
        return EO;
    }

    public static void IlO(oeT oet, tV tVVar) {
        IlO(oet, tVVar, 0);
    }

    public static void IlO(oeT oet, final tV tVVar, final int i) {
        String strNV = oet.fdM().NV();
        if (TextUtils.isEmpty(strNV)) {
            return;
        }
        NV nvTV = com.bytedance.sdk.openadsdk.DmF.tV.IlO(strNV).IlO(oet.fdM().EO()).MY(oet.fdM().MY()).Cc(BS.Cc(cl.IlO())).tV(BS.EO(cl.IlO()));
        if (i > 0 && Build.VERSION.SDK_INT >= 26) {
            nvTV.EO(2).IlO(new lEW() { // from class: com.bytedance.sdk.openadsdk.component.vCE.2
                @Override // com.bytedance.sdk.component.Cc.lEW
                public Bitmap IlO(Bitmap bitmap) {
                    return com.bytedance.sdk.component.adexpress.tV.IlO.IlO(cl.IlO(), bitmap, i);
                }
            });
        } else {
            nvTV.EO(1);
        }
        nvTV.IlO(new com.bytedance.sdk.openadsdk.DmF.MY(oet, strNV, new zPa() { // from class: com.bytedance.sdk.openadsdk.component.vCE.3
            @Override // com.bytedance.sdk.component.Cc.zPa
            public void IlO(int i2, String str, Throwable th) {
            }

            @Override // com.bytedance.sdk.component.Cc.zPa
            public void IlO(EV ev) {
                tV tVVar2;
                if (ev == null || ev.MY() == null || ev.EO() == null || (tVVar2 = tVVar) == null) {
                    return;
                }
                tVVar2.IlO(ev.MY());
            }
        }));
    }

    public void IlO(final AdSlot adSlot) {
        if (adSlot == null || !TextUtils.isEmpty(adSlot.getBidAdm())) {
            return;
        }
        AtomicInteger atomicInteger = this.Bc.get(adSlot.getCodeId());
        if (atomicInteger == null) {
            atomicInteger = new AtomicInteger(0);
        }
        new Object[]{"local Requesting:", atomicInteger};
        int iEO = atomicInteger.get() + EO(adSlot);
        if (iEO > 0) {
            new Object[]{Integer.valueOf(iEO), ",The number of preloads exceeds the limit ", 1};
            return;
        }
        atomicInteger.incrementAndGet();
        this.Bc.put(adSlot.getCodeId(), atomicInteger);
        final vSq vsq = new vSq();
        vsq.IlO(DM.MY());
        pP pPVar = new pP();
        pPVar.NV = vsq;
        pPVar.tV = 2;
        pPVar.lEW = 2;
        this.Cc.IlO(adSlot, pPVar, 3, new xF.IlO() { // from class: com.bytedance.sdk.openadsdk.component.vCE.4
            @Override // com.bytedance.sdk.openadsdk.core.xF.IlO
            public void IlO(int i, String str) {
                vCE.this.MY(adSlot);
            }

            @Override // com.bytedance.sdk.openadsdk.core.xF.IlO
            public void IlO(com.bytedance.sdk.openadsdk.core.model.IlO ilO, com.bytedance.sdk.openadsdk.core.model.EO eo) {
                if (ilO == null || ilO.tV() == null || ilO.tV().size() == 0) {
                    eo.IlO(-3);
                    com.bytedance.sdk.openadsdk.core.model.EO.IlO(eo);
                    return;
                }
                oeT oet = ilO.tV().get(0);
                if (oet != null && oet.mV()) {
                    com.bytedance.sdk.openadsdk.component.Cc.IlO ilO2 = new com.bytedance.sdk.openadsdk.component.Cc.IlO(oet.hFV(), oet, ilO);
                    vCE.this.IlO(ilO2);
                    com.bytedance.sdk.openadsdk.component.tV.IlO.IlO(ilO2.MY(), 1, vsq);
                    vCE.this.MY(adSlot);
                    return;
                }
                if (oeT.Cc(oet)) {
                    vCE.this.IlO(oet, adSlot, vsq, ilO);
                } else {
                    vCE.this.MY(oet, adSlot, vsq, ilO);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void MY(AdSlot adSlot) {
        AtomicInteger atomicInteger = this.Bc.get(adSlot.getCodeId());
        if (atomicInteger == null) {
            atomicInteger = new AtomicInteger(0);
        } else {
            atomicInteger.decrementAndGet();
        }
        this.Bc.put(adSlot.getCodeId(), atomicInteger);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void IlO(final oeT oet, final AdSlot adSlot, final vSq vsq, final com.bytedance.sdk.openadsdk.core.model.IlO ilO) {
        final int iHFV = oet.hFV();
        IlO(oet, adSlot, vsq, new EO() { // from class: com.bytedance.sdk.openadsdk.component.vCE.5
            @Override // com.bytedance.sdk.openadsdk.component.vCE.EO
            public void IlO() {
                com.bytedance.sdk.openadsdk.component.Cc.IlO ilO2 = new com.bytedance.sdk.openadsdk.component.Cc.IlO(iHFV, oet, ilO);
                vCE.this.IlO(ilO2);
                com.bytedance.sdk.openadsdk.component.tV.IlO.IlO(ilO2.MY(), 1, vsq);
                vCE.this.MY(adSlot);
            }

            @Override // com.bytedance.sdk.openadsdk.component.vCE.EO
            public void IlO(int i, String str) {
                vCE.this.MY(adSlot);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void MY(final oeT oet, final AdSlot adSlot, final vSq vsq, final com.bytedance.sdk.openadsdk.core.model.IlO ilO) {
        final int iHFV = oet.hFV();
        IlO(oet, vsq, new MY() { // from class: com.bytedance.sdk.openadsdk.component.vCE.6
            @Override // com.bytedance.sdk.openadsdk.component.vCE.MY
            public void IlO(com.bytedance.sdk.openadsdk.cL.IlO.EO eo) {
                com.bytedance.sdk.openadsdk.component.Cc.IlO ilO2 = new com.bytedance.sdk.openadsdk.component.Cc.IlO(iHFV, oet, ilO);
                vCE.this.IlO(ilO2);
                com.bytedance.sdk.openadsdk.component.tV.IlO.IlO(ilO2.MY(), 1, vsq);
                vCE.this.MY(adSlot);
            }

            @Override // com.bytedance.sdk.openadsdk.component.vCE.MY
            public void IlO() {
                vCE.this.MY(adSlot);
            }
        });
    }

    public void IlO(final oeT oet, AdSlot adSlot, final vSq vsq, final EO eo) {
        final DM dmMY = DM.MY();
        final int iHFV = oet.hFV();
        com.bykv.vk.openvk.IlO.IlO.IlO.EO.MY myFdM = oet.fdM();
        String strEV = myFdM.EV();
        String strBWL = myFdM.bWL();
        if (TextUtils.isEmpty(strBWL)) {
            strBWL = com.bytedance.sdk.component.utils.Cc.IlO(strEV);
        }
        final File fileIlO = com.bytedance.sdk.openadsdk.component.Bc.IlO.IlO(strBWL);
        if (fileIlO.exists()) {
            com.bytedance.sdk.openadsdk.component.Bc.IlO.IlO(fileIlO);
            IlO(iHFV);
            long jTV = dmMY.tV();
            if (vsq != null) {
                vsq.IlO(jTV);
                vsq.IlO(1);
            }
            eo.IlO();
            IlO(oet, (tV) null);
            return;
        }
        if (cl.tV().pP(String.valueOf(iHFV)) && !com.bytedance.sdk.component.utils.xF.tV(cl.IlO())) {
            eo.IlO(100, "OnlyWifi");
            return;
        }
        com.bytedance.sdk.openadsdk.core.rp.IlO.MY myIlO = oeT.IlO(fileIlO.getParent(), oet);
        myIlO.IlO("material_meta", oet);
        myIlO.IlO("ad_slot", adSlot);
        com.bytedance.sdk.openadsdk.core.rp.Cc.IlO.IlO(myIlO, new IlO.InterfaceC0202IlO() { // from class: com.bytedance.sdk.openadsdk.component.vCE.7
            @Override // com.bykv.vk.openvk.IlO.IlO.IlO.Cc.IlO.InterfaceC0202IlO
            public void MY(com.bykv.vk.openvk.IlO.IlO.IlO.EO.EO eo2, int i) {
            }

            @Override // com.bykv.vk.openvk.IlO.IlO.IlO.Cc.IlO.InterfaceC0202IlO
            public void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.EO.EO eo2, int i) {
                vCE.this.IlO(iHFV);
                long jTV2 = dmMY.tV();
                com.bytedance.sdk.openadsdk.component.tV.IlO.MY(oet, jTV2, true);
                vSq vsq2 = vsq;
                if (vsq2 != null) {
                    vsq2.IlO(jTV2);
                    vsq.IlO(2);
                }
                eo.IlO();
                vCE.IlO(oet, (tV) null);
            }

            @Override // com.bykv.vk.openvk.IlO.IlO.IlO.Cc.IlO.InterfaceC0202IlO
            public void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.EO.EO eo2, int i, String str) {
                long jTV2 = dmMY.tV();
                com.bytedance.sdk.openadsdk.component.tV.IlO.MY(oet, jTV2, false);
                vSq vsq2 = vsq;
                if (vsq2 != null) {
                    vsq2.IlO(jTV2);
                }
                eo.IlO(i, str);
                try {
                    if (fileIlO.exists() && fileIlO.isFile()) {
                        com.bytedance.sdk.component.utils.Bc.EO(fileIlO);
                    }
                } catch (Throwable unused) {
                }
            }
        });
    }

    public void IlO(final oeT oet, final vSq vsq, final MY my) {
        final DM dmMY = DM.MY();
        final int iHFV = oet.hFV();
        com.bytedance.sdk.openadsdk.core.model.zPa zpa = oet.Hg().get(0);
        String strBc = zpa.Bc();
        String strIlO = zpa.IlO();
        int iMY = zpa.MY();
        int iEO = zpa.EO();
        String strIlO2 = TextUtils.isEmpty(strBc) ? com.bytedance.sdk.component.utils.Cc.IlO(strIlO) : strBc;
        if (TextUtils.isEmpty(strIlO2)) {
            if (my != null) {
                my.IlO();
                return;
            }
            return;
        }
        File fileMY = com.bytedance.sdk.openadsdk.component.Bc.IlO.MY(strIlO2);
        if (IlO(strIlO, strBc)) {
            EO(iHFV);
            long jTV = dmMY.tV();
            if (vsq != null) {
                vsq.IlO(jTV);
                vsq.IlO(1);
            }
            my.IlO(null);
            return;
        }
        com.bytedance.sdk.openadsdk.utils.cl.IlO(new com.bytedance.sdk.openadsdk.cL.vCE(strIlO, zpa.Bc()), iMY, iEO, new cl.IlO() { // from class: com.bytedance.sdk.openadsdk.component.vCE.8
            @Override // com.bytedance.sdk.openadsdk.utils.cl.IlO
            public void IlO(com.bytedance.sdk.openadsdk.cL.IlO.EO eo) {
                if (eo.Cc()) {
                    vCE.this.EO(iHFV);
                    long jTV2 = dmMY.tV();
                    com.bytedance.sdk.openadsdk.component.tV.IlO.IlO(oet, jTV2, true);
                    vSq vsq2 = vsq;
                    if (vsq2 != null) {
                        vsq2.IlO(jTV2);
                        vsq.IlO(2);
                    }
                    my.IlO(eo);
                    return;
                }
                com.bytedance.sdk.openadsdk.component.tV.IlO.IlO(oet, dmMY.tV(), false);
                my.IlO();
            }

            @Override // com.bytedance.sdk.openadsdk.utils.cl.IlO
            public void IlO() {
                com.bytedance.sdk.openadsdk.component.tV.IlO.IlO(oet, dmMY.tV(), false);
                my.IlO();
            }
        }, fileMY.getParent());
    }

    public void IlO(int i) {
        com.bytedance.sdk.openadsdk.multipro.tV.tV.IlO("tt_openad", "video_has_cached".concat(String.valueOf(i)), Boolean.TRUE);
    }

    public boolean MY(int i) {
        return com.bytedance.sdk.openadsdk.multipro.tV.tV.IlO("tt_openad", "video_has_cached".concat(String.valueOf(i)), false);
    }

    public void EO(int i) {
        com.bytedance.sdk.openadsdk.multipro.tV.tV.IlO("tt_openad", "image_has_cached".concat(String.valueOf(i)), Boolean.TRUE);
    }

    public boolean tV(int i) {
        return com.bytedance.sdk.openadsdk.multipro.tV.tV.IlO("tt_openad", "image_has_cached".concat(String.valueOf(i)), false);
    }

    public void IlO(com.bytedance.sdk.openadsdk.component.Cc.IlO ilO) {
        if (ilO.MY() == null || oeT.Bc(ilO.MY()) || ilO.MY().uAj()) {
            return;
        }
        com.bytedance.sdk.openadsdk.multipro.tV.tV.IlO("tt_openad", "material_expiration_time" + ilO.IlO(), Long.valueOf(ilO.MY().OW()));
        MY(ilO);
    }

    public oeT Cc(int i) {
        oeT oetVCE;
        if (com.bytedance.sdk.openadsdk.common.IlO.IlO()) {
            com.bytedance.sdk.openadsdk.core.model.IlO IlO2 = com.bytedance.sdk.openadsdk.common.IlO.IlO("tt_openad_materialMeta").IlO(String.valueOf(i), false);
            oetVCE = IlO2 != null ? IlO2.vCE() : null;
        } else {
            oetVCE = vCE(i);
        }
        long jIlO = com.bytedance.sdk.openadsdk.multipro.tV.tV.IlO("tt_openad", "material_expiration_time".concat(String.valueOf(i)), -1L);
        if (System.currentTimeMillis() / 1000 < jIlO && oetVCE != null) {
            return oetVCE;
        }
        if (oetVCE != null || jIlO != -1) {
            Bc(i);
            if (oetVCE != null) {
                com.bytedance.sdk.openadsdk.component.tV.IlO.IlO(oetVCE);
            }
        }
        return null;
    }

    public oeT vCE(int i) {
        String strMY = com.bytedance.sdk.openadsdk.multipro.tV.tV.MY("tt_openad_materialMeta", "material".concat(String.valueOf(i)), null);
        if (!TextUtils.isEmpty(strMY)) {
            try {
                JSONObject jSONObjectIlO = com.bytedance.sdk.openadsdk.core.cl.EO().IlO(new JSONObject(strMY));
                if (jSONObjectIlO.has("creatives")) {
                    return com.bytedance.sdk.openadsdk.core.model.IlO.EO(jSONObjectIlO).vCE();
                }
                return com.bytedance.sdk.openadsdk.core.MY.IlO(jSONObjectIlO);
            } catch (Exception e) {
                com.bytedance.sdk.component.utils.oeT.EO("TTAppOpenAdCacheManager", e.getMessage());
            }
        }
        return null;
    }

    private void MY(com.bytedance.sdk.openadsdk.component.Cc.IlO ilO) {
        mmj.IlO(new IlO(ilO), 5);
    }

    public String IlO(oeT oet) {
        if (oet != null && oet.fdM() != null && !TextUtils.isEmpty(oet.fdM().EV())) {
            String strEV = oet.fdM().EV();
            String strBWL = oet.fdM().bWL();
            if (TextUtils.isEmpty(strBWL)) {
                strBWL = com.bytedance.sdk.component.utils.Cc.IlO(strEV);
            }
            File fileIlO = com.bytedance.sdk.openadsdk.component.Bc.IlO.IlO(strBWL);
            if (fileIlO.exists() && fileIlO.isFile()) {
                return fileIlO.getAbsolutePath();
            }
        }
        return null;
    }

    public boolean MY(oeT oet) {
        if (oet == null || oet.Hg() == null || oet.Hg().size() == 0 || TextUtils.isEmpty(oet.Hg().get(0).IlO())) {
            return false;
        }
        com.bytedance.sdk.openadsdk.core.model.zPa zpa = oet.Hg().get(0);
        return IlO(zpa.IlO(), zpa.Bc());
    }

    public boolean IlO(String str, String str2) {
        boolean z;
        File file;
        try {
            if (TextUtils.isEmpty(str2)) {
                str2 = com.bytedance.sdk.component.utils.Cc.IlO(str);
            }
            File fileMY = com.bytedance.sdk.openadsdk.component.Bc.IlO.MY(str2);
            InputStream inputStreamIlO = com.bytedance.sdk.openadsdk.DmF.tV.IlO(str, str2);
            if (inputStreamIlO != null) {
                try {
                    inputStreamIlO.close();
                } catch (IOException e) {
                    com.bytedance.sdk.component.utils.oeT.EO("TTAppOpenAdCacheManager", e.getMessage());
                }
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                if (com.bytedance.sdk.openadsdk.DmF.tV.IlO(str, str2, fileMY.getParent())) {
                    return true;
                }
                if (com.bytedance.sdk.openadsdk.DmF.tV.MY()) {
                    file = new File(fileMY.getPath());
                } else {
                    file = new File(fileMY.getPath() + ".0");
                }
                if (file.exists()) {
                    return true;
                }
            }
            return z;
        } catch (Exception e2) {
            com.bytedance.sdk.component.utils.oeT.EO("TTAppOpenAdCacheManager", e2.getMessage());
            return false;
        }
    }

    public void Bc(int i) {
        com.bytedance.sdk.openadsdk.multipro.tV.tV.IlO("tt_openad_materialMeta", "material".concat(String.valueOf(i)));
        com.bytedance.sdk.openadsdk.multipro.tV.tV.IlO("tt_openad", "material_expiration_time".concat(String.valueOf(i)));
        com.bytedance.sdk.openadsdk.multipro.tV.tV.IlO("tt_openad", "video_has_cached".concat(String.valueOf(i)));
        com.bytedance.sdk.openadsdk.multipro.tV.tV.IlO("tt_openad", "image_has_cached".concat(String.valueOf(i)));
    }

    public void IlO() {
        File[] fileArrListFiles;
        try {
            com.bytedance.sdk.openadsdk.multipro.tV.tV.IlO("tt_openad_materialMeta");
            com.bytedance.sdk.openadsdk.multipro.tV.tV.IlO("tt_openad");
        } catch (Throwable unused) {
        }
        try {
            File cacheDir = this.vCE.getCacheDir();
            if (cacheDir == null || !cacheDir.exists() || !cacheDir.isDirectory() || (fileArrListFiles = cacheDir.listFiles(new FileFilter() { // from class: com.bytedance.sdk.openadsdk.component.vCE.9
                @Override // java.io.FileFilter
                public boolean accept(File file) {
                    if (file == null) {
                        return false;
                    }
                    String name = file.getName();
                    return name.contains(vCE.MY) || name.contains("openad_video_cache");
                }
            })) == null) {
                return;
            }
            for (File file : fileArrListFiles) {
                try {
                    com.bytedance.sdk.component.utils.Bc.EO(file);
                } catch (Throwable unused2) {
                }
            }
        } catch (Throwable unused3) {
        }
    }

    public String MY() {
        String name = new File(CacheDirFactory.getRootDir()).getName();
        if (com.bytedance.sdk.openadsdk.multipro.MY.EO()) {
            return name + DomExceptionUtils.SEPARATOR + MY + DomExceptionUtils.SEPARATOR;
        }
        return name + DomExceptionUtils.SEPARATOR + IlO + DomExceptionUtils.SEPARATOR;
    }

    private int EO(AdSlot adSlot) {
        long jIlO = com.bytedance.sdk.openadsdk.multipro.tV.tV.IlO("tt_openad", "material_expiration_time" + adSlot.getCodeId(), -1L);
        new Object[]{"local cache number : ", Integer.valueOf(jIlO == -1 ? 0 : 1)};
        return jIlO == -1 ? 0 : 1;
    }

    private class IlO extends com.bytedance.sdk.component.lEW.lEW {
        private final com.bytedance.sdk.openadsdk.component.Cc.IlO MY;

        public IlO(com.bytedance.sdk.openadsdk.component.Cc.IlO ilO) {
            super("App Open Ad Write Cache");
            this.MY = ilO;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (com.bytedance.sdk.openadsdk.common.IlO.IlO()) {
                    com.bytedance.sdk.openadsdk.common.IlO.IlO("tt_openad_materialMeta").IlO(this.MY.MY().ssS(), this.MY.EO());
                } else {
                    com.bytedance.sdk.openadsdk.multipro.tV.tV.IlO("tt_openad_materialMeta", "material" + this.MY.IlO(), com.bytedance.sdk.component.utils.IlO.IlO(this.MY.MY().eDn()).toString());
                }
            } catch (Throwable unused) {
            }
        }
    }
}
