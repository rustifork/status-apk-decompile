package com.bytedance.sdk.component.adexpress.dynamic.Cc;

import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface;
import com.bytedance.sdk.component.adexpress.MY.hp;
import com.bytedance.sdk.component.adexpress.dynamic.Cc.MY;
import com.facebook.react.uimanager.ViewProps;
import expo.modules.updates.codesigning.CodeSigningAlgorithmKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class Cc {
    private com.bytedance.sdk.component.adexpress.dynamic.tV.lEW EO;
    public com.bytedance.sdk.component.adexpress.dynamic.tV.MY IlO;
    protected MY MY;
    private IlO tV;

    static class IlO {
        float EO;
        float IlO;
        float MY;

        IlO() {
        }
    }

    public Cc(double d, int i, double d2, String str, hp hpVar) {
        this.MY = new MY(d, i, d2, str, hpVar);
    }

    public void IlO(IlO ilO) {
        this.tV = ilO;
    }

    public void IlO() {
        this.MY.IlO();
    }

    public void IlO(com.bytedance.sdk.component.adexpress.dynamic.tV.lEW lew, float f, float f2) {
        if (lew != null) {
            this.EO = lew;
        }
        com.bytedance.sdk.component.adexpress.dynamic.tV.lEW lew2 = this.EO;
        float fLEW = lew2.lEW();
        float fDmF = lew2.DmF();
        float f3 = TextUtils.equals(lew2.NV().Cc().OOq(), "fixed") ? fDmF : 65536.0f;
        this.MY.IlO();
        this.MY.EO(lew2, fLEW, f3);
        MY.EO eoIlO = this.MY.IlO(lew2);
        com.bytedance.sdk.component.adexpress.dynamic.tV.MY my = new com.bytedance.sdk.component.adexpress.dynamic.tV.MY();
        my.IlO = f;
        my.MY = f2;
        if (eoIlO != null) {
            fLEW = eoIlO.IlO;
        }
        my.EO = fLEW;
        if (eoIlO != null) {
            fDmF = eoIlO.MY;
        }
        my.tV = fDmF;
        my.Cc = CodeSigningAlgorithmKt.CODE_SIGNING_METADATA_DEFAULT_KEY_ID;
        my.DmF = 1280.0f;
        my.vCE = lew2;
        my.vCE.EO(my.IlO);
        my.vCE.tV(my.MY);
        my.vCE.Cc(my.EO);
        my.vCE.vCE(my.tV);
        com.bytedance.sdk.component.adexpress.dynamic.tV.MY myIlO = IlO(my, 0.0f);
        this.IlO = myIlO;
        IlO(myIlO);
    }

    public void IlO(com.bytedance.sdk.component.adexpress.dynamic.tV.MY my) {
        if (my == null) {
            return;
        }
        my.vCE.NV().MY();
        float f = my.EO;
        float f2 = my.tV;
        float f3 = my.IlO;
        float f4 = my.MY;
        List<List<com.bytedance.sdk.component.adexpress.dynamic.tV.MY>> list = my.Bc;
        if (list == null || list.size() <= 0) {
            return;
        }
        for (List<com.bytedance.sdk.component.adexpress.dynamic.tV.MY> list2 : list) {
            if (list2 != null && list2.size() > 0) {
                Iterator<com.bytedance.sdk.component.adexpress.dynamic.tV.MY> it = list2.iterator();
                while (it.hasNext()) {
                    IlO(it.next());
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:144:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public com.bytedance.sdk.component.adexpress.dynamic.tV.MY IlO(com.bytedance.sdk.component.adexpress.dynamic.tV.MY my, float f) {
        float fIlO;
        float fIlO2;
        int i;
        List<List<com.bytedance.sdk.component.adexpress.dynamic.tV.lEW>> list;
        float fIlO3;
        float fIlO4;
        float f2;
        String str;
        com.bytedance.sdk.component.adexpress.dynamic.tV.DmF dmFIlO;
        float f3;
        com.bytedance.sdk.component.adexpress.dynamic.tV.lEW lew = my.vCE;
        if (lew != null) {
            lew.AXM();
            List<List<com.bytedance.sdk.component.adexpress.dynamic.tV.lEW>> listCl = lew.cl();
            if (listCl != null && listCl.size() > 0) {
                com.bytedance.sdk.component.adexpress.dynamic.tV.vCE vceCc = lew.NV().Cc();
                float fCl = vceCc.cl();
                float fZPa = vceCc.zPa();
                float fBWL = vceCc.bWL();
                float fEa = vceCc.ea();
                float fRp = vceCc.rp();
                String strSsS = vceCc.ssS();
                String strGQ = vceCc.gQ();
                float f4 = my.IlO + fEa;
                float f5 = my.MY + fCl;
                float f6 = (my.EO - fEa) - fZPa;
                float f7 = 2.0f;
                float f8 = fRp * 2.0f;
                float f9 = f6 - f8;
                float f10 = ((my.tV - fCl) - fBWL) - f8;
                com.bytedance.sdk.component.adexpress.dynamic.tV.DmF dmF = new com.bytedance.sdk.component.adexpress.dynamic.tV.DmF(f4, f5);
                if (my.Bc == null) {
                    my.Bc = new ArrayList();
                }
                Iterator<List<com.bytedance.sdk.component.adexpress.dynamic.tV.lEW>> it = listCl.iterator();
                float f11 = 0.0f;
                while (it.hasNext()) {
                    float f12 = f7;
                    MY.EO eoIlO = this.MY.IlO(it.next());
                    if (eoIlO != null) {
                        f11 += eoIlO.MY;
                    }
                    f7 = f12;
                }
                float f13 = f7;
                String str2 = "space-between";
                String str3 = "space-around";
                int i2 = 1;
                if (f11 < f10) {
                    if (TextUtils.equals(strGQ, "center")) {
                        fIlO2 = (f10 - f11) / f13;
                    } else if (TextUtils.equals(strGQ, "flex-end")) {
                        fIlO2 = f10 - f11;
                    } else if (TextUtils.equals(strGQ, "space-around")) {
                        fIlO2 = NV.IlO((f10 - f11) / (listCl.size() + 1));
                        fIlO = fIlO2;
                        dmF.MY += fIlO2;
                        float f14 = f;
                        i = 0;
                        while (i < listCl.size()) {
                        }
                    } else {
                        if (TextUtils.equals(strGQ, "space-between") && listCl.size() > 1) {
                            fIlO = NV.IlO((f10 - f11) / (listCl.size() - 1));
                        }
                        fIlO2 = 0.0f;
                        dmF.MY += fIlO2;
                        float f142 = f;
                        i = 0;
                        while (i < listCl.size()) {
                        }
                    }
                    fIlO = 0.0f;
                    dmF.MY += fIlO2;
                    float f1422 = f;
                    i = 0;
                    while (i < listCl.size()) {
                    }
                } else {
                    fIlO = 0.0f;
                    fIlO2 = 0.0f;
                    dmF.MY += fIlO2;
                    float f14222 = f;
                    i = 0;
                    while (i < listCl.size()) {
                        List<com.bytedance.sdk.component.adexpress.dynamic.tV.lEW> list2 = listCl.get(i);
                        i++;
                        int i3 = i2;
                        if (i >= my.Bc.size()) {
                            list = listCl;
                            int i4 = 0;
                            for (int size = (i - my.Bc.size()) + 1; i4 < size; size = size) {
                                my.Bc.add(new ArrayList());
                                i4++;
                            }
                        } else {
                            list = listCl;
                        }
                        Iterator<com.bytedance.sdk.component.adexpress.dynamic.tV.lEW> it2 = list2.iterator();
                        float f15 = 0.0f;
                        while (true) {
                            Iterator<com.bytedance.sdk.component.adexpress.dynamic.tV.lEW> it3 = it2;
                            if (!it2.hasNext()) {
                                break;
                            }
                            com.bytedance.sdk.component.adexpress.dynamic.tV.lEW next = it3.next();
                            com.bytedance.sdk.component.adexpress.dynamic.tV.vCE vceCc2 = next.NV().Cc();
                            float f16 = f15;
                            String strWPn = vceCc2.wPn();
                            float f17 = fIlO;
                            int iNm = vceCc2.nm();
                            float f18 = f14222;
                            if (TextUtils.equals(strWPn, ViewProps.FLEX) || iNm == i3 || iNm == 2) {
                                it2 = it3;
                                f14222 = f18;
                                f15 = f16;
                            } else {
                                MY.EO eoIlO2 = this.MY.IlO(next);
                                f15 = eoIlO2 != null ? f16 + eoIlO2.IlO : f16;
                                it2 = it3;
                                f14222 = f18;
                            }
                            fIlO = f17;
                            i3 = 1;
                        }
                        float f19 = fIlO;
                        float f20 = f14222;
                        float fMax = Math.max(f9 - f15, 0.0f);
                        Iterator<com.bytedance.sdk.component.adexpress.dynamic.tV.lEW> it4 = list2.iterator();
                        float f21 = 0.0f;
                        while (it4.hasNext()) {
                            com.bytedance.sdk.component.adexpress.dynamic.tV.lEW next2 = it4.next();
                            com.bytedance.sdk.component.adexpress.dynamic.tV.vCE vceCc3 = next2.NV().Cc();
                            Iterator<com.bytedance.sdk.component.adexpress.dynamic.tV.lEW> it5 = it4;
                            float f22 = f21;
                            if (vceCc3.nm() == 1 || vceCc3.nm() == 2) {
                                it4 = it5;
                                f21 = f22;
                            } else {
                                MY.EO eoIlO3 = this.MY.IlO(next2);
                                f21 = eoIlO3 != null ? f22 + eoIlO3.IlO : f22;
                                it4 = it5;
                            }
                        }
                        float f23 = f21;
                        if (f23 >= f9) {
                            fIlO3 = 0.0f;
                            fIlO4 = 0.0f;
                        } else {
                            if (TextUtils.equals(strSsS, "center")) {
                                fIlO3 = (f9 - f23) / f13;
                            } else if (TextUtils.equals(strSsS, "flex-end")) {
                                fIlO3 = f9 - f23;
                            } else if (TextUtils.equals(strSsS, str3)) {
                                fIlO3 = NV.IlO((f9 - f23) / (list2.size() + 1));
                                fIlO4 = fIlO3;
                            } else {
                                if (TextUtils.equals(strSsS, str2) && list2.size() > 1) {
                                    fIlO4 = NV.IlO((f9 - f23) / (list2.size() - 1.0f));
                                    fIlO3 = 0.0f;
                                }
                                fIlO3 = 0.0f;
                            }
                            fIlO4 = 0.0f;
                        }
                        dmF.IlO += fIlO3;
                        Iterator<com.bytedance.sdk.component.adexpress.dynamic.tV.lEW> it6 = list2.iterator();
                        float fMax2 = 0.0f;
                        while (it6.hasNext()) {
                            Iterator<com.bytedance.sdk.component.adexpress.dynamic.tV.lEW> it7 = it6;
                            com.bytedance.sdk.component.adexpress.dynamic.tV.lEW next3 = it6.next();
                            float f24 = fIlO4;
                            float f25 = this.MY.IlO(next3) != null ? this.MY.IlO(next3).MY : 0.0f;
                            com.bytedance.sdk.component.adexpress.dynamic.tV.vCE vceCc4 = next3.NV().Cc();
                            fMax2 = Math.max(fMax2, (vceCc4.nm() == 1 || vceCc4.nm() == 2) ? 0.0f : f25);
                            it6 = it7;
                            fIlO4 = f24;
                        }
                        float f26 = fIlO4;
                        Iterator<com.bytedance.sdk.component.adexpress.dynamic.tV.lEW> it8 = list2.iterator();
                        while (it8.hasNext()) {
                            com.bytedance.sdk.component.adexpress.dynamic.tV.lEW next4 = it8.next();
                            Iterator<com.bytedance.sdk.component.adexpress.dynamic.tV.lEW> it9 = it8;
                            MY.EO eoIlO4 = this.MY.IlO(next4);
                            String str4 = str2;
                            com.bytedance.sdk.component.adexpress.dynamic.tV.vCE vceCc5 = next4.NV().Cc();
                            String str5 = strSsS;
                            float fQuf = vceCc5.quf();
                            float fEa2 = vceCc5.Ea();
                            float fUvo = vceCc5.uvo();
                            float fKC = vceCc5.KC();
                            float f27 = eoIlO4 == null ? 0.0f : eoIlO4.IlO;
                            float f28 = eoIlO4 == null ? 0.0f : eoIlO4.MY;
                            float f29 = f27;
                            float f30 = TextUtils.equals(lew.EO(), CodeSigningAlgorithmKt.CODE_SIGNING_METADATA_DEFAULT_KEY_ID) ? i : f20;
                            float f31 = fMax2;
                            com.bytedance.sdk.component.adexpress.dynamic.tV.DmF dmFIlO2 = vceCc5.nm() == 1 ? IlO(my, vceCc5, (f29 - fEa2) - fKC, (f28 - fQuf) - fUvo) : dmF;
                            if (vceCc5.nm() == 2) {
                                f2 = f9;
                                str = str3;
                                dmFIlO = IlO(vceCc5, this.MY.IlO(this.EO), new MY.EO((f29 - fEa2) - fKC, (f28 - fQuf) - fUvo));
                            } else {
                                f2 = f9;
                                str = str3;
                                dmFIlO = dmFIlO2;
                            }
                            String strZTS = vceCc.zTS();
                            if (f31 <= f28 || TextUtils.equals(strZTS, "flex-start")) {
                                f3 = 0.0f;
                            } else {
                                strZTS.hashCode();
                                if (strZTS.equals("center")) {
                                    f3 = (f31 - f28) / f13;
                                } else if (strZTS.equals("flex-end")) {
                                    f3 = f31 - f28;
                                }
                            }
                            com.bytedance.sdk.component.adexpress.dynamic.tV.MY my2 = new com.bytedance.sdk.component.adexpress.dynamic.tV.MY();
                            my2.IlO = dmFIlO.IlO + fKC;
                            my2.MY = dmFIlO.MY + fQuf + f3;
                            my2.EO = (f29 - fEa2) - fKC;
                            my2.tV = (f28 - fQuf) - fUvo;
                            my2.Cc = my.Cc + "." + next4.EO();
                            my2.lEW = my;
                            my2.vCE = next4;
                            my2.DmF = fMax;
                            my2.NV = list2;
                            my2.vCE.EO(my2.IlO);
                            my2.vCE.tV(my2.MY);
                            my2.vCE.Cc(my2.EO);
                            my2.vCE.vCE(my2.tV);
                            my.Bc.get(i).add(IlO(my2, f30));
                            if (vceCc5.nm() != 1 && vceCc5.nm() != 2) {
                                dmF.IlO += f29 + f26;
                            }
                            f20 = f30;
                            strSsS = str5;
                            str2 = str4;
                            fMax2 = f31;
                            f9 = f2;
                            str3 = str;
                            it8 = it9;
                        }
                        dmF.IlO = f4;
                        dmF.MY += fMax2 + f19;
                        i2 = 1;
                        listCl = list;
                        f14222 = f20;
                        fIlO = f19;
                    }
                }
            }
        }
        return my;
    }

    private com.bytedance.sdk.component.adexpress.dynamic.tV.DmF IlO(com.bytedance.sdk.component.adexpress.dynamic.tV.vCE vce, MY.EO eo, MY.EO eo2) {
        float fAa = vce.aa();
        float fPTq = vce.PTq();
        float fED = vce.ED();
        float fVH = vce.VH();
        boolean zHTA = vce.HTA();
        boolean zTx = vce.Tx();
        boolean zPFe = vce.pFe();
        boolean zHg = vce.Hg();
        if (!zHTA) {
            if (zTx) {
                fAa = ((this.tV.IlO != 0.0f ? Math.min(this.tV.IlO, eo.IlO) : eo.IlO) - fED) - eo2.IlO;
            } else {
                fAa = 0.0f;
            }
        }
        if (!zPFe) {
            if (zHg) {
                fPTq = ((this.tV.MY != 0.0f ? this.tV.MY : eo.MY) - fVH) - eo2.MY;
            } else {
                fPTq = 0.0f;
            }
        }
        return new com.bytedance.sdk.component.adexpress.dynamic.tV.DmF(fAa, fPTq);
    }

    private com.bytedance.sdk.component.adexpress.dynamic.tV.DmF IlO(com.bytedance.sdk.component.adexpress.dynamic.tV.MY my, com.bytedance.sdk.component.adexpress.dynamic.tV.vCE vce, float f, float f2) {
        float f3;
        float f4;
        float f5 = my.IlO;
        float f6 = my.MY;
        float fAa = vce.aa();
        float fPTq = vce.PTq();
        float fED = vce.ED();
        float fVH = vce.VH();
        boolean zHTA = vce.HTA();
        boolean zTx = vce.Tx();
        boolean zPFe = vce.pFe();
        boolean zHg = vce.Hg();
        String strIi = vce.ii();
        float f7 = my.EO;
        float f8 = my.tV;
        if (TextUtils.equals(strIi, "0")) {
            if (zHTA) {
                f5 = my.IlO + fAa;
            } else if (zTx) {
                f5 = ((my.IlO + f7) - fED) - f;
            }
            if (zPFe) {
                f4 = my.MY;
                f6 = f4 + fPTq;
            } else if (zHg) {
                f3 = my.MY;
                f6 = ((f3 + f8) - fVH) - f2;
            }
        } else if (TextUtils.equals(strIi, "1")) {
            f5 = my.IlO + ((f7 - f) / 2.0f);
            if (zPFe) {
                f4 = my.MY;
                f6 = f4 + fPTq;
            } else if (zHg) {
                f3 = my.MY;
                f6 = ((f3 + f8) - fVH) - f2;
            }
        } else if (TextUtils.equals(strIi, "2")) {
            f6 = my.MY + ((f8 - f2) / 2.0f);
            if (zHTA) {
                f5 = my.IlO + fAa;
            } else if (zTx) {
                f5 = ((my.IlO + f7) - fED) - f;
            }
        } else if (TextUtils.equals(strIi, ExifInterface.GPS_MEASUREMENT_3D)) {
            f5 = my.IlO + ((f7 - f) / 2.0f);
            f6 = my.MY + ((f8 - f2) / 2.0f);
        }
        return new com.bytedance.sdk.component.adexpress.dynamic.tV.DmF(f5, f6);
    }
}
