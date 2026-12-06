package com.bytedance.sdk.openadsdk.core.model;

import android.util.SparseArray;
import com.bytedance.sdk.openadsdk.core.MY.EO;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class bWL implements com.bytedance.sdk.component.adexpress.EO {
    public final int Bc;
    public final long Cc;
    public final int DmF;
    public final float EO;
    public final String EV;
    public final float IlO;
    public final float MY;
    public final int NV;
    public SparseArray<EO.IlO> bWL;
    public boolean cL;

    /* JADX INFO: renamed from: cl, reason: collision with root package name */
    public JSONObject f5397cl;
    public final boolean ea;
    public int es;
    public JSONObject hp;
    public final int lEW;
    public int rp;
    public final float tV;
    public final long vCE;
    public int zPa;

    private bWL(IlO ilO) {
        this.cL = false;
        this.IlO = ilO.Bc;
        this.MY = ilO.vCE;
        this.EO = ilO.Cc;
        this.tV = ilO.tV;
        this.Cc = ilO.EO;
        this.vCE = ilO.MY;
        this.Bc = ilO.lEW;
        this.lEW = ilO.DmF;
        this.DmF = ilO.NV;
        this.NV = ilO.EV;
        this.EV = ilO.hp;
        this.bWL = ilO.IlO;
        this.ea = ilO.es;
        this.rp = ilO.bWL;
        this.hp = ilO.ea;
        this.zPa = ilO.zPa;
        this.f5397cl = ilO.f5398cl;
        this.cL = ilO.cL;
        this.es = ilO.rp;
    }

    public static class IlO {
        private float Bc;
        private float Cc;
        private int DmF;
        private long EO;
        private int EV;
        private long MY;
        private int NV;
        private int bWL;

        /* JADX INFO: renamed from: cl, reason: collision with root package name */
        private JSONObject f5398cl;
        private JSONObject ea;
        private boolean es;
        private String hp;
        private int lEW;
        private int rp;
        private float tV;
        private float vCE;
        private int zPa;
        private boolean cL = false;
        protected SparseArray<EO.IlO> IlO = new SparseArray<>();

        public IlO IlO(int i) {
            this.zPa = i;
            return this;
        }

        public IlO MY(int i) {
            this.bWL = i;
            return this;
        }

        public IlO IlO(JSONObject jSONObject) {
            this.ea = jSONObject;
            return this;
        }

        public IlO IlO(boolean z) {
            this.es = z;
            return this;
        }

        public IlO EO(int i) {
            this.rp = i;
            return this;
        }

        public IlO IlO(long j) {
            this.MY = j;
            return this;
        }

        public IlO MY(long j) {
            this.EO = j;
            return this;
        }

        public IlO IlO(float f) {
            this.tV = f;
            return this;
        }

        public IlO MY(float f) {
            this.Cc = f;
            return this;
        }

        public IlO EO(float f) {
            this.vCE = f;
            return this;
        }

        public IlO tV(float f) {
            this.Bc = f;
            return this;
        }

        public IlO tV(int i) {
            this.lEW = i;
            return this;
        }

        public IlO Cc(int i) {
            this.DmF = i;
            return this;
        }

        public IlO vCE(int i) {
            this.NV = i;
            return this;
        }

        public IlO Bc(int i) {
            this.EV = i;
            return this;
        }

        public IlO IlO(String str) {
            this.hp = str;
            return this;
        }

        public IlO IlO(SparseArray<EO.IlO> sparseArray) {
            this.IlO = sparseArray;
            return this;
        }

        public IlO MY(JSONObject jSONObject) {
            this.f5398cl = jSONObject;
            return this;
        }

        public IlO MY(boolean z) {
            this.cL = z;
            return this;
        }

        public bWL IlO() {
            return new bWL(this);
        }
    }
}
