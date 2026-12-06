package com.bytedance.sdk.component.adexpress.dynamic.Cc;

import android.text.TextUtils;
import com.bytedance.sdk.component.adexpress.MY.hp;
import com.facebook.react.uimanager.ViewProps;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class MY {
    private double Bc;
    private double Cc;
    private hp DmF;
    private String lEW;
    private int vCE;
    public Map<String, EO> IlO = new HashMap();
    public Map<String, EO> MY = new HashMap();
    public Map<String, EO> EO = new HashMap();
    private double tV = Math.random();

    public MY(double d, int i, double d2, String str, hp hpVar) {
        this.Cc = d;
        this.vCE = i;
        this.Bc = d2;
        this.lEW = str;
        this.DmF = hpVar;
    }

    public EO IlO(com.bytedance.sdk.component.adexpress.dynamic.tV.lEW lew, float f, float f2) {
        float f3;
        if (TextUtils.isEmpty(lew.NV().EO()) && lew.NV().Cc().qz() == null) {
            return new EO(0.0f, 0.0f);
        }
        if (TextUtils.equals(lew.NV().MY(), "creative-playable-bait")) {
            return new EO(0.0f, 0.0f);
        }
        float fLEW = lew.lEW();
        float fDmF = lew.DmF();
        com.bytedance.sdk.component.adexpress.dynamic.tV.vCE vceCc = lew.NV().Cc();
        String strWPn = vceCc.wPn();
        String strOOq = vceCc.OOq();
        float fHp = lew.hp();
        float fBWL = lew.bWL();
        float fEa = lew.ea();
        float fZPa = lew.zPa();
        if (TextUtils.equals(strWPn, "fixed")) {
            f = Math.min(fLEW, f);
            if (TextUtils.equals(strOOq, "auto")) {
                f3 = MY(lew, f - fEa, f2 - fZPa).MY;
                fDmF = f3 + fZPa;
            }
        } else if (TextUtils.equals(strWPn, "auto")) {
            EO eoMY = MY(lew, f - fEa, f2 - fZPa);
            f = eoMY.IlO + fEa;
            if (TextUtils.equals(strOOq, "auto")) {
                f3 = eoMY.MY;
                fDmF = f3 + fZPa;
            }
        } else if (!TextUtils.equals(strWPn, ViewProps.FLEX)) {
            f = fLEW;
        } else if (TextUtils.equals(strOOq, "auto")) {
            f3 = MY(lew, f - fEa, f2 - fZPa).MY;
            fDmF = f3 + fZPa;
        }
        if (TextUtils.equals(strOOq, "scale")) {
            float fRound = Math.round((f - fHp) / fDmF) + fBWL;
            if (fRound > f2) {
                f = Math.round((f2 - fBWL) * fDmF) + fHp;
            } else {
                f2 = fRound;
            }
        } else if (TextUtils.equals(strOOq, "fixed")) {
            f2 = Math.min(fDmF + fBWL, f2);
        } else if (!TextUtils.equals(strOOq, ViewProps.FLEX)) {
            f2 = fDmF;
        }
        EO eo = new EO();
        eo.IlO = f;
        eo.MY = f2;
        return eo;
    }

    public EO MY(com.bytedance.sdk.component.adexpress.dynamic.tV.lEW lew, float f, float f2) {
        EO eo = new EO();
        if (lew.NV().Cc() == null) {
            return eo;
        }
        EO eoCc = Cc(lew, f, f2);
        float f3 = eoCc.IlO;
        float f4 = eoCc.MY;
        eo.IlO = Math.min(f3, f);
        eo.MY = Math.min(f4, f2);
        return eo;
    }

    private EO Cc(com.bytedance.sdk.component.adexpress.dynamic.tV.lEW lew, float f, float f2) {
        String str = lew.EO() + "_" + f + "_" + f2;
        if (this.EO.containsKey(str)) {
            return this.EO.get(str);
        }
        EO eoVCE = vCE(lew, f, f2);
        this.EO.put(str, eoVCE);
        return eoVCE;
    }

    private EO vCE(com.bytedance.sdk.component.adexpress.dynamic.tV.lEW lew, float f, float f2) {
        new EO();
        com.bytedance.sdk.component.adexpress.dynamic.tV.vCE vceCc = lew.NV().Cc();
        lew.NV().EO();
        vceCc.hL();
        float fCL = vceCc.cL();
        int iFdM = vceCc.fdM();
        double dDxv = vceCc.Dxv();
        int iJz = vceCc.Jz();
        boolean zHSR = vceCc.HSR();
        boolean zWD = vceCc.wD();
        int iAK = vceCc.AK();
        C0235MY c0235my = new C0235MY();
        c0235my.IlO = fCL;
        c0235my.MY = iFdM;
        c0235my.EO = iJz;
        c0235my.tV = dDxv;
        c0235my.Cc = f;
        return IlO(lew.NV().EO(), c0235my, zHSR, zWD, iAK, lew);
    }

    private EO IlO(String str, C0235MY c0235my, boolean z, boolean z2, int i, com.bytedance.sdk.component.adexpress.dynamic.tV.lEW lew) {
        return EV.IlO(str, lew.NV().MY(), C0235MY.IlO(c0235my).toString(), z, z2, i, lew, this.Cc, this.vCE, this.Bc, this.lEW, this.DmF);
    }

    public EO EO(com.bytedance.sdk.component.adexpress.dynamic.tV.lEW lew, float f, float f2) {
        if (lew == null) {
            return null;
        }
        EO eoIlO = IlO(lew);
        if (eoIlO != null && (eoIlO.IlO != 0.0f || eoIlO.MY != 0.0f)) {
            return eoIlO;
        }
        EO eoTV = tV(lew, f, f2);
        IlO(lew, eoTV);
        return eoTV;
    }

    public EO tV(com.bytedance.sdk.component.adexpress.dynamic.tV.lEW lew, float f, float f2) {
        float fMin;
        float f3;
        float f4;
        EO eo = new EO();
        float f5 = 0.0f;
        if (f2 <= 0.0f || f <= 0.0f) {
            eo.IlO = 0.0f;
            eo.MY = 0.0f;
            return eo;
        }
        if (lew.cL()) {
            return IlO(lew, f, f2);
        }
        float fLEW = lew.lEW();
        float fDmF = lew.DmF();
        float fEa = lew.ea();
        float fZPa = lew.zPa();
        com.bytedance.sdk.component.adexpress.dynamic.tV.vCE vceCc = lew.NV().Cc();
        String strWPn = vceCc.wPn();
        String strOOq = vceCc.OOq();
        float fMin2 = ((TextUtils.equals(strWPn, ViewProps.FLEX) || TextUtils.equals(strWPn, "auto")) ? f : Math.min(fLEW, f)) - fEa;
        if (TextUtils.equals(strOOq, "scale")) {
            fMin = Math.round(fMin2 / fDmF) + fZPa;
            if (fMin > f2) {
                fMin2 = Math.round((f2 - fZPa) * fDmF);
            }
        } else {
            fMin = (TextUtils.equals(strOOq, "auto") || TextUtils.equals(strOOq, ViewProps.FLEX)) ? f2 : Math.min(fDmF, f2);
        }
        float f6 = fMin - fZPa;
        List<List<com.bytedance.sdk.component.adexpress.dynamic.tV.lEW>> listCl = lew.cl();
        float fMax = 0.0f;
        float fMax2 = 0.0f;
        for (List<com.bytedance.sdk.component.adexpress.dynamic.tV.lEW> list : listCl) {
            float f7 = f5;
            float f8 = fEa;
            EO eoMY = MY(list, fMin2, f6);
            if (MY(list)) {
                f4 = f7 + 1.0f;
            } else {
                fMax = Math.max(fMax, eoMY.IlO);
                f4 = f7;
            }
            float f9 = f4;
            float f10 = fMin2;
            if (lew.NV().MY().equals("carousel")) {
                fMax2 = Math.max(lew.DmF(), eoMY.MY);
            } else {
                fMax2 += eoMY.MY;
            }
            fEa = f8;
            f5 = f9;
            fMin2 = f10;
        }
        float f11 = f5;
        float f12 = fMin2;
        float f13 = fEa;
        if (!TextUtils.equals(strWPn, "auto")) {
            f3 = f12;
        } else if (f11 == listCl.size()) {
            f3 = f;
        } else {
            for (List<com.bytedance.sdk.component.adexpress.dynamic.tV.lEW> list2 : listCl) {
                EO(list2);
                MY(list2, fMax, f6);
            }
            f3 = fMax;
        }
        if (TextUtils.equals(strOOq, "auto")) {
            if (fMax2 <= f2) {
                f6 = fMax2;
            } else {
                IlO(listCl, f3, f6);
            }
        } else if ((TextUtils.equals(strOOq, "fixed") || TextUtils.equals(strOOq, ViewProps.FLEX)) && f6 < fMax2) {
            IlO(listCl, f3, f6);
        }
        eo.IlO = Math.min(f3 + f13, f);
        eo.MY = Math.min(f6 + fZPa, f2);
        return eo;
    }

    private void IlO(List<List<com.bytedance.sdk.component.adexpress.dynamic.tV.lEW>> list, float f, float f2) {
        if (list == null || list.size() <= 0) {
            return;
        }
        Iterator<List<com.bytedance.sdk.component.adexpress.dynamic.tV.lEW>> it = list.iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (IlO(it.next(), false)) {
                z = true;
            }
        }
        ArrayList arrayList = new ArrayList();
        for (List<com.bytedance.sdk.component.adexpress.dynamic.tV.lEW> list2 : list) {
            IlO ilO = new IlO();
            boolean zIlO = IlO(list2, !z);
            ilO.IlO = zIlO ? 1.0f : MY(list2, f, f2).MY;
            ilO.MY = !zIlO;
            arrayList.add(ilO);
        }
        List<IlO> listIlO = NV.IlO(f2, arrayList);
        for (int i = 0; i < list.size(); i++) {
            if (((IlO) arrayList.get(i)).IlO != listIlO.get(i).IlO) {
                List<com.bytedance.sdk.component.adexpress.dynamic.tV.lEW> list3 = list.get(i);
                EO(list3);
                MY(list3, f, listIlO.get(i).IlO);
            }
        }
    }

    private boolean MY(List<com.bytedance.sdk.component.adexpress.dynamic.tV.lEW> list) {
        List<List<com.bytedance.sdk.component.adexpress.dynamic.tV.lEW>> listCl;
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.tV.lEW> it = list.iterator();
        while (it.hasNext()) {
            if (TextUtils.equals(it.next().NV().Cc().wPn(), ViewProps.FLEX)) {
                return true;
            }
        }
        while (true) {
            boolean z = false;
            for (com.bytedance.sdk.component.adexpress.dynamic.tV.lEW lew : list) {
                if (TextUtils.equals(lew.NV().Cc().wPn(), "auto") && (listCl = lew.cl()) != null) {
                    int i = 0;
                    for (List<com.bytedance.sdk.component.adexpress.dynamic.tV.lEW> list2 : listCl) {
                        i++;
                        if (!MY(list2)) {
                            break;
                        }
                        if (i == list2.size()) {
                            z = true;
                        }
                    }
                }
            }
            return z;
        }
    }

    private EO MY(List<com.bytedance.sdk.component.adexpress.dynamic.tV.lEW> list, float f, float f2) {
        EO eoIlO = IlO(list);
        if (eoIlO != null && (eoIlO.IlO != 0.0f || eoIlO.MY != 0.0f)) {
            return eoIlO;
        }
        EO EO2 = EO(list, f, f2);
        IlO(list, EO2);
        return EO2;
    }

    private EO EO(List<com.bytedance.sdk.component.adexpress.dynamic.tV.lEW> list, float f, float f2) {
        float fMax;
        tV(list);
        EO eo = new EO();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (com.bytedance.sdk.component.adexpress.dynamic.tV.lEW lew : list) {
            com.bytedance.sdk.component.adexpress.dynamic.tV.vCE vceCc = lew.NV().Cc();
            if (vceCc.nm() == 1 || vceCc.nm() == 2) {
                arrayList.add(lew);
            }
            if (vceCc.nm() != 1 && vceCc.nm() != 2) {
                arrayList2.add(lew);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            EO((com.bytedance.sdk.component.adexpress.dynamic.tV.lEW) it.next(), f, f2);
        }
        if (arrayList2.size() <= 0) {
            return eo;
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.tV.lEW> it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            arrayList3.add(Float.valueOf(EO(it2.next(), f, f2).IlO));
        }
        ArrayList arrayList4 = new ArrayList();
        int i = 0;
        while (true) {
            if (i >= arrayList2.size()) {
                break;
            }
            com.bytedance.sdk.component.adexpress.dynamic.tV.lEW lew2 = arrayList2.get(i);
            String strWPn = lew2.NV().Cc().wPn();
            float fLEW = lew2.lEW();
            boolean zEquals = TextUtils.equals(strWPn, ViewProps.FLEX);
            if (TextUtils.equals(strWPn, "auto")) {
                List<List<com.bytedance.sdk.component.adexpress.dynamic.tV.lEW>> listCl = lew2.cl();
                if (listCl == null || listCl.size() <= 0) {
                    zEquals = false;
                } else {
                    Iterator<List<com.bytedance.sdk.component.adexpress.dynamic.tV.lEW>> it3 = listCl.iterator();
                    while (it3.hasNext()) {
                        if (MY(it3.next())) {
                            zEquals = true;
                            break;
                        }
                    }
                    zEquals = false;
                }
            }
            IlO ilO = new IlO();
            if (!zEquals) {
                fLEW = ((Float) arrayList3.get(i)).floatValue();
            }
            ilO.IlO = fLEW;
            ilO.MY = !zEquals;
            if (zEquals) {
                fMax = ((Float) arrayList3.get(i)).floatValue();
            }
            ilO.EO = fMax;
            arrayList4.add(ilO);
            i++;
        }
        IlO(arrayList4, f, arrayList2);
        List<IlO> listIlO = NV.IlO(f, arrayList4);
        float f3 = 0.0f;
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            f3 += listIlO.get(i2).IlO;
            if (((Float) arrayList3.get(i2)).floatValue() != listIlO.get(i2).IlO) {
                tV(arrayList2.get(i2));
            }
        }
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.tV.lEW> it4 = arrayList2.iterator();
        int i3 = 0;
        boolean z = false;
        while (true) {
            if (!it4.hasNext()) {
                break;
            }
            i3++;
            if (!MY(it4.next())) {
                z = false;
                break;
            }
            if (i3 == arrayList2.size()) {
                z = true;
            }
        }
        fMax = z ? f2 : 0.0f;
        ArrayList arrayList5 = new ArrayList();
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            com.bytedance.sdk.component.adexpress.dynamic.tV.lEW lew3 = arrayList2.get(i4);
            EO EO2 = EO(lew3, listIlO.get(i4).IlO, f2);
            if (!MY(lew3)) {
                fMax = Math.max(fMax, EO2.MY);
            }
            arrayList5.add(EO2);
        }
        ArrayList arrayList6 = new ArrayList();
        Iterator it5 = arrayList5.iterator();
        while (it5.hasNext()) {
            arrayList6.add(Float.valueOf(((EO) it5.next()).MY));
        }
        if (!z) {
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                com.bytedance.sdk.component.adexpress.dynamic.tV.lEW lew4 = arrayList2.get(i5);
                if (MY(lew4) && ((Float) arrayList6.get(i5)).floatValue() != fMax) {
                    tV(lew4);
                    EO(lew4, listIlO.get(i5).IlO, fMax);
                }
            }
        }
        eo.IlO = f3;
        eo.MY = fMax;
        return eo;
    }

    private boolean MY(com.bytedance.sdk.component.adexpress.dynamic.tV.lEW lew) {
        if (lew == null) {
            return false;
        }
        if (TextUtils.equals(lew.NV().Cc().OOq(), ViewProps.FLEX)) {
            return true;
        }
        return EO(lew);
    }

    private boolean EO(com.bytedance.sdk.component.adexpress.dynamic.tV.lEW lew) {
        List<List<com.bytedance.sdk.component.adexpress.dynamic.tV.lEW>> listCl;
        if (!lew.cL() && TextUtils.equals(lew.NV().Cc().OOq(), "auto") && (listCl = lew.cl()) != null && listCl.size() > 0) {
            if (listCl.size() == 1) {
                Iterator<com.bytedance.sdk.component.adexpress.dynamic.tV.lEW> it = listCl.get(0).iterator();
                while (it.hasNext()) {
                    if (!MY(it.next())) {
                        return false;
                    }
                }
                return true;
            }
            Iterator<List<com.bytedance.sdk.component.adexpress.dynamic.tV.lEW>> it2 = listCl.iterator();
            while (it2.hasNext()) {
                if (IlO(it2.next(), true)) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean IlO(List<com.bytedance.sdk.component.adexpress.dynamic.tV.lEW> list, boolean z) {
        for (com.bytedance.sdk.component.adexpress.dynamic.tV.lEW lew : list) {
            com.bytedance.sdk.component.adexpress.dynamic.tV.vCE vceCc = lew.NV().Cc();
            String strOOq = vceCc.OOq();
            if (TextUtils.equals(strOOq, ViewProps.FLEX) || (z && ((TextUtils.equals(vceCc.wPn(), ViewProps.FLEX) && TextUtils.equals(vceCc.OOq(), "scale") && com.bytedance.sdk.component.adexpress.dynamic.tV.Cc.IlO.get(lew.NV().MY()).intValue() == 7) || TextUtils.equals(strOOq, ViewProps.FLEX)))) {
                return true;
            }
        }
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.tV.lEW> it = list.iterator();
        while (it.hasNext()) {
            if (EO(it.next())) {
                return true;
            }
        }
        return false;
    }

    private void IlO(List<IlO> list, float f, List<com.bytedance.sdk.component.adexpress.dynamic.tV.lEW> list2) {
        float f2 = 0.0f;
        for (IlO ilO : list) {
            if (ilO.MY) {
                f2 += ilO.IlO;
            }
        }
        if (f2 > f) {
            int i = 0;
            for (int i2 = 0; i2 < list2.size(); i2++) {
                if (list.get(i2).MY && list2.get(i2).oeT()) {
                    i++;
                }
            }
            if (i > 0) {
                float fCeil = (float) (Math.ceil(((f2 - f) / i) * 1000.0f) / 1000.0d);
                for (int i3 = 0; i3 < list2.size(); i3++) {
                    IlO ilO2 = list.get(i3);
                    if (ilO2.MY && list2.get(i3).oeT()) {
                        ilO2.IlO -= fCeil;
                    }
                }
            }
        }
    }

    public void IlO() {
        this.EO.clear();
        this.IlO.clear();
        this.MY.clear();
    }

    public EO IlO(com.bytedance.sdk.component.adexpress.dynamic.tV.lEW lew) {
        return this.IlO.get(Cc(lew));
    }

    public EO IlO(List<com.bytedance.sdk.component.adexpress.dynamic.tV.lEW> list) {
        return this.MY.get(tV(list));
    }

    private void tV(com.bytedance.sdk.component.adexpress.dynamic.tV.lEW lew) {
        this.IlO.remove(Cc(lew));
        List<List<com.bytedance.sdk.component.adexpress.dynamic.tV.lEW>> listCl = lew.cl();
        if (listCl == null || listCl.size() <= 0) {
            return;
        }
        Iterator<List<com.bytedance.sdk.component.adexpress.dynamic.tV.lEW>> it = listCl.iterator();
        while (it.hasNext()) {
            EO(it.next());
        }
    }

    private void EO(List<com.bytedance.sdk.component.adexpress.dynamic.tV.lEW> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        this.MY.remove(tV(list));
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.tV.lEW> it = list.iterator();
        while (it.hasNext()) {
            tV(it.next());
        }
    }

    private String Cc(com.bytedance.sdk.component.adexpress.dynamic.tV.lEW lew) {
        return lew.EO();
    }

    private String tV(List<com.bytedance.sdk.component.adexpress.dynamic.tV.lEW> list) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < list.size(); i++) {
            String strEO = list.get(i).EO();
            if (i < list.size() - 1) {
                sb.append(strEO).append("-");
            } else {
                sb.append(strEO);
            }
        }
        return sb.toString();
    }

    private void IlO(com.bytedance.sdk.component.adexpress.dynamic.tV.lEW lew, EO eo) {
        this.IlO.put(Cc(lew), eo);
    }

    private void IlO(List<com.bytedance.sdk.component.adexpress.dynamic.tV.lEW> list, EO eo) {
        this.MY.put(tV(list), eo);
    }

    static class EO {
        float IlO;
        float MY;

        public EO() {
        }

        public EO(float f, float f2) {
            this.IlO = f;
            this.MY = f2;
        }

        public String toString() {
            return "UnitSize{width=" + this.IlO + ", height=" + this.MY + AbstractJsonLexerKt.END_OBJ;
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.dynamic.Cc.MY$MY, reason: collision with other inner class name */
    static class C0235MY {
        float Cc;
        int EO;
        float IlO;
        int MY;
        double tV;

        C0235MY() {
        }

        static JSONObject IlO(C0235MY c0235my) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("fontSize", c0235my.IlO);
                jSONObject.put(ViewProps.LETTER_SPACING, c0235my.MY);
                jSONObject.put(ViewProps.LINE_HEIGHT, c0235my.tV);
                jSONObject.put(ViewProps.MAX_WIDTH, c0235my.Cc);
                jSONObject.put("fontWeight", c0235my.EO);
            } catch (JSONException unused) {
            }
            return jSONObject;
        }
    }

    static class IlO implements Cloneable {
        float EO;
        float IlO;
        boolean MY;

        IlO() {
        }

        public Object clone() {
            try {
                return (IlO) super.clone();
            } catch (CloneNotSupportedException unused) {
                return null;
            }
        }
    }
}
