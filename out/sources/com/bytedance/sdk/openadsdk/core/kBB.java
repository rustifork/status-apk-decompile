package com.bytedance.sdk.openadsdk.core;

import android.text.TextUtils;
import androidx.credentials.exceptions.publickeycredential.DomExceptionUtils;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes9.dex */
public class kBB {
    public static ConcurrentHashMap<Integer, kBB> IlO = new ConcurrentHashMap<>();
    private int Cc;
    private int tV;
    private String vCE;
    private String MY = "";
    private String EO = "";

    public String IlO() {
        return this.vCE;
    }

    public String MY() {
        return this.MY;
    }

    public String EO() {
        return this.EO;
    }

    public int tV() {
        return this.tV;
    }

    public void IlO(int i) {
        this.tV = i;
    }

    public int Cc() {
        return this.Cc;
    }

    public void MY(int i) {
        this.Cc = i;
    }

    private void vCE() {
        this.MY = "";
        this.EO = "";
        this.tV = 0;
        this.Cc = 0;
    }

    public void IlO(com.bytedance.sdk.openadsdk.core.model.oeT oet) {
        if (oet != null) {
            String strJAC = oet.JAC();
            if (!TextUtils.isEmpty(strJAC)) {
                this.vCE = strJAC;
            }
            String strPFe = oet.pFe();
            if (TextUtils.isEmpty(strPFe) && oet.xJ()) {
                strPFe = oet.QfH().DmF();
            }
            if (!TextUtils.isEmpty(strPFe)) {
                String[] strArrSplit = strPFe.split(DomExceptionUtils.SEPARATOR);
                if (strArrSplit.length >= 3) {
                    this.MY = strArrSplit[2];
                }
            }
            if (oet.VH() == null || TextUtils.isEmpty(oet.VH().EO())) {
                return;
            }
            this.EO = oet.VH().EO();
        }
    }

    public static void MY(com.bytedance.sdk.openadsdk.core.model.oeT oet) {
        if (oet == null || TextUtils.isEmpty(oet.KT())) {
            return;
        }
        Integer numValueOf = Integer.valueOf(oet.hFV());
        if (numValueOf.intValue() == 0) {
            return;
        }
        if (IlO == null) {
            IlO = new ConcurrentHashMap<>();
        }
        kBB kbb = IlO.containsKey(numValueOf) ? IlO.get(numValueOf) : null;
        if (kbb == null) {
            kbb = new kBB();
        }
        String strJAC = oet.JAC();
        if (TextUtils.isEmpty(strJAC) || !strJAC.equals(kbb.IlO())) {
            kbb.vCE();
            kbb.IlO(oet);
            IlO.put(numValueOf, kbb);
        }
    }

    public static void EO(int i) {
        kBB kbb;
        if (i == 0) {
            return;
        }
        if (IlO == null) {
            IlO = new ConcurrentHashMap<>();
        }
        if (!IlO.containsKey(Integer.valueOf(i)) || (kbb = IlO.get(Integer.valueOf(i))) == null) {
            return;
        }
        kbb.MY(1);
    }

    public static void EO(com.bytedance.sdk.openadsdk.core.model.oeT oet) {
        kBB kbb;
        if (oet == null) {
            return;
        }
        Integer numValueOf = Integer.valueOf(oet.hFV());
        if (numValueOf.intValue() == 0) {
            return;
        }
        if (IlO == null) {
            IlO = new ConcurrentHashMap<>();
        }
        if (!IlO.containsKey(numValueOf) || (kbb = IlO.get(numValueOf)) == null) {
            return;
        }
        kbb.IlO(1);
    }
}
