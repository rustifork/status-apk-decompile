package com.bytedance.sdk.openadsdk.tV;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class Bc {
    private long Cc;
    private long EO;
    private long IlO;
    private long MY;
    private long tV;

    public void IlO(long j) {
        if (this.IlO <= 0) {
            this.IlO = j;
        }
    }

    public void MY(long j) {
        if (this.MY <= 0) {
            this.MY = j;
        }
    }

    public void EO(long j) {
        if (this.EO <= 0) {
            this.EO = j;
        }
    }

    public void tV(long j) {
        if (this.tV <= 0) {
            this.tV = j;
        }
    }

    public void Cc(long j) {
        if (this.Cc <= 0) {
            this.Cc = j;
        }
    }

    public boolean IlO() {
        return this.IlO > 0;
    }

    public void IlO(long j, float f) {
        if (f > 0.0f) {
            IlO(j);
        }
        double d = f;
        if (d >= 0.25d) {
            IlO(j);
            MY(j);
        }
        if (d >= 0.5d) {
            IlO(j);
            MY(j);
            EO(j);
        }
        if (d >= 0.75d) {
            IlO(j);
            MY(j);
            EO(j);
            tV(j);
        }
        if (f >= 1.0f) {
            IlO(j);
            MY(j);
            EO(j);
            tV(j);
            Cc(j);
        }
    }

    public JSONObject MY() {
        return IlO((JSONObject) null);
    }

    public JSONObject IlO(JSONObject jSONObject) {
        if (jSONObject == null) {
            try {
                jSONObject = new JSONObject();
            } catch (Exception unused) {
            }
        }
        long j = this.IlO;
        if (j > 0) {
            jSONObject.put("show_start", j);
            long j2 = this.MY;
            if (j2 > 0) {
                jSONObject.put("show_firstQuartile", j2);
                long j3 = this.EO;
                if (j3 > 0) {
                    jSONObject.put("show_mid", j3);
                    long j4 = this.tV;
                    if (j4 > 0) {
                        jSONObject.put("show_thirdQuartile", j4);
                        long j5 = this.Cc;
                        if (j5 > 0) {
                            jSONObject.put("show_full", j5);
                        }
                    }
                }
            }
        }
        return jSONObject;
    }
}
