package com.bytedance.sdk.openadsdk.vCE;

import com.amazon.a.a.o.b.f;
import com.bytedance.sdk.openadsdk.core.EO;
import com.bytedance.sdk.openadsdk.core.bWL;

/* JADX INFO: loaded from: classes9.dex */
public class IlO {
    private static volatile IlO IlO;
    private int[] Bc;
    private int[] Cc;
    private int[] DmF;
    private boolean EO;
    private boolean EV;
    private boolean MY;
    private boolean NV;
    private boolean bWL;

    /* JADX INFO: renamed from: cl, reason: collision with root package name */
    private boolean f5415cl;
    private int ea;
    private boolean hp;
    private int[] lEW;
    private int[] rp;
    private boolean tV;
    private int[] vCE;
    private boolean zPa;

    private IlO() {
        MY();
    }

    public static IlO IlO() {
        if (IlO == null) {
            synchronized (EO.class) {
                if (IlO == null) {
                    IlO = new IlO();
                }
            }
        }
        return IlO;
    }

    public void MY() {
        bWL.MY().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.vCE.IlO.1
            @Override // java.lang.Runnable
            public void run() {
                IlO.this.bWL = com.bytedance.sdk.openadsdk.AXM.IlO.IlO("feature_switch", false);
                if (IlO.this.bWL) {
                    try {
                        IlO.this.f5415cl = com.bytedance.sdk.openadsdk.AXM.IlO.IlO("exclude_banner_native", false);
                        IlO.this.ea = com.bytedance.sdk.openadsdk.AXM.IlO.IlO("feature_timer_interval", 10000);
                        IlO.this.zPa = com.bytedance.sdk.openadsdk.AXM.IlO.IlO("enable_feature_cids", true);
                        String[] strArrSplit = com.bytedance.sdk.openadsdk.AXM.IlO.IlO("pag_ad_show_cnt", "1,3,5&session").split("&");
                        String[] strArrSplit2 = com.bytedance.sdk.openadsdk.AXM.IlO.IlO("pag_ad_click_cnt", "1,3,5&session").split("&");
                        String[] strArrSplit3 = com.bytedance.sdk.openadsdk.AXM.IlO.IlO("pag_video_play_cnt", "1,3,5&session").split("&");
                        String[] strArrSplit4 = com.bytedance.sdk.openadsdk.AXM.IlO.IlO("pag_dislike_cnt", "1,3,5session").split(f.f4369a);
                        IlO ilO = IlO.this;
                        ilO.MY = ilO.IlO(strArrSplit);
                        IlO ilO2 = IlO.this;
                        ilO2.EO = ilO2.IlO(strArrSplit2);
                        IlO ilO3 = IlO.this;
                        ilO3.tV = ilO3.IlO(strArrSplit3);
                        IlO ilO4 = IlO.this;
                        ilO4.Cc = ilO4.MY(strArrSplit);
                        IlO ilO5 = IlO.this;
                        ilO5.vCE = ilO5.MY(strArrSplit2);
                        IlO ilO6 = IlO.this;
                        ilO6.Bc = ilO6.MY(strArrSplit3);
                        IlO ilO7 = IlO.this;
                        ilO7.rp = ilO7.EO(strArrSplit4);
                        String[] strArrSplit5 = com.bytedance.sdk.openadsdk.AXM.IlO.IlO("pag_landingPage_stay_time", "1,3,5&session").split("&");
                        String[] strArrSplit6 = com.bytedance.sdk.openadsdk.AXM.IlO.IlO("pag_video_stay_time", "1,3,5&session").split("&");
                        IlO ilO8 = IlO.this;
                        ilO8.NV = ilO8.IlO(strArrSplit5);
                        IlO ilO9 = IlO.this;
                        ilO9.EV = ilO9.IlO(strArrSplit6);
                        IlO ilO10 = IlO.this;
                        ilO10.lEW = ilO10.MY(strArrSplit5);
                        IlO ilO11 = IlO.this;
                        ilO11.DmF = ilO11.MY(strArrSplit6);
                        IlO.this.hp = com.bytedance.sdk.openadsdk.AXM.IlO.IlO("pag_video_30p_session", true);
                    } catch (Throwable unused) {
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean IlO(String[] strArr) {
        if (strArr.length == 2) {
            return "session".equals(strArr[1]);
        }
        if (strArr.length == 1) {
            return "session".equals(strArr[0]);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int[] MY(String[] strArr) {
        if (strArr.length > 0) {
            return EO(strArr[0].split(f.f4369a));
        }
        return new int[0];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int[] EO(String[] strArr) {
        int length = strArr.length;
        int[] iArr = new int[length];
        int i = 0;
        for (String str : strArr) {
            try {
                int i2 = Integer.parseInt(str);
                iArr[i] = i2;
                if (i2 > 0) {
                    i++;
                }
            } catch (NumberFormatException unused) {
            }
        }
        if (i == length) {
            return iArr;
        }
        int[] iArr2 = new int[i];
        System.arraycopy(iArr, 0, iArr2, 0, i);
        return iArr2;
    }

    public boolean EO() {
        return this.bWL;
    }

    public int tV() {
        return this.ea;
    }

    public boolean Cc() {
        return this.zPa;
    }

    public boolean vCE() {
        return this.MY;
    }

    public boolean Bc() {
        return this.EO;
    }

    public boolean lEW() {
        return this.tV;
    }

    public int[] DmF() {
        return this.Cc;
    }

    public int[] NV() {
        return this.vCE;
    }

    public int[] EV() {
        return this.Bc;
    }

    public int[] rp() {
        return this.lEW;
    }

    public int[] hp() {
        return this.DmF;
    }

    public boolean bWL() {
        return this.NV;
    }

    public boolean ea() {
        return this.EV;
    }

    public int[] zPa() {
        return this.rp;
    }

    public boolean cl() {
        return this.hp;
    }

    public boolean cL() {
        return this.f5415cl;
    }
}
