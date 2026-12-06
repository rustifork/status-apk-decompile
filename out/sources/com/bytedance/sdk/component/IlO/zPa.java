package com.bytedance.sdk.component.IlO;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes9.dex */
public class zPa {
    public final String Bc;
    public final String Cc;
    public final String EO;
    public final int IlO;
    public final String MY;
    public final String lEW;
    public final String tV;
    public final String vCE;

    public static IlO IlO() {
        return new IlO();
    }

    public static zPa IlO(String str, int i) {
        return new zPa(str, i);
    }

    private zPa(String str, int i) {
        this.MY = null;
        this.EO = null;
        this.tV = null;
        this.Cc = null;
        this.vCE = str;
        this.Bc = null;
        this.IlO = i;
        this.lEW = null;
    }

    private zPa(IlO ilO) {
        this.MY = ilO.IlO;
        this.EO = ilO.MY;
        this.tV = ilO.EO;
        this.Cc = ilO.tV;
        this.vCE = ilO.Cc;
        this.Bc = ilO.vCE;
        this.IlO = 1;
        this.lEW = ilO.Bc;
    }

    public static boolean IlO(zPa zpa) {
        return zpa == null || zpa.IlO != 1 || TextUtils.isEmpty(zpa.tV) || TextUtils.isEmpty(zpa.Cc);
    }

    public String toString() {
        return "methodName: " + this.tV + ", params: " + this.Cc + ", callbackId: " + this.vCE + ", type: " + this.EO + ", version: " + this.MY + ", ";
    }

    public static final class IlO {
        private String Bc;
        private String Cc;
        private String EO;
        private String IlO;
        private String MY;
        private String tV;
        private String vCE;

        private IlO() {
        }

        public IlO IlO(String str) {
            this.IlO = str;
            return this;
        }

        public IlO MY(String str) {
            this.MY = str;
            return this;
        }

        public IlO EO(String str) {
            this.EO = str;
            return this;
        }

        public IlO tV(String str) {
            this.tV = str;
            return this;
        }

        public IlO Cc(String str) {
            this.Cc = str;
            return this;
        }

        public IlO vCE(String str) {
            this.vCE = str;
            return this;
        }

        public IlO Bc(String str) {
            this.Bc = str;
            return this;
        }

        public zPa IlO() {
            return new zPa(this);
        }
    }
}
