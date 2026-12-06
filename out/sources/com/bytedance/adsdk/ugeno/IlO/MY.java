package com.bytedance.adsdk.ugeno.IlO;

import java.util.Map;
import java.util.TreeMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class MY {
    private String Bc;
    private long Cc;
    private int EO;
    private Map<String, TreeMap<Float, String>> IlO;
    private long MY;
    private JSONObject lEW;
    private String tV;
    private IlO vCE;

    public static class IlO {
        public String IlO;
        public String MY;
    }

    public JSONObject IlO() {
        return this.lEW;
    }

    public void IlO(JSONObject jSONObject) {
        this.lEW = jSONObject;
    }

    public Map<String, TreeMap<Float, String>> MY() {
        return this.IlO;
    }

    public void IlO(Map<String, TreeMap<Float, String>> map) {
        this.IlO = map;
    }

    public long EO() {
        return this.MY;
    }

    public void IlO(long j) {
        this.MY = j;
    }

    public int tV() {
        return this.EO;
    }

    public void IlO(int i) {
        this.EO = i;
    }

    public String Cc() {
        return this.tV;
    }

    public void IlO(String str) {
        this.tV = str;
    }

    public long vCE() {
        return this.Cc;
    }

    public void MY(long j) {
        this.Cc = j;
    }

    public IlO Bc() {
        return this.vCE;
    }

    public void IlO(IlO ilO) {
        this.vCE = ilO;
    }

    public String lEW() {
        return this.Bc;
    }

    public void MY(String str) {
        this.Bc = str;
    }

    public String toString() {
        return "AnimationModel{mKeyFramesMap=" + this.IlO + ", mDuration=" + this.MY + ", mPlayCount=" + this.EO + ", mPlayDirection=" + this.tV + ", mDelay=" + this.Cc + ", mTransformOrigin='" + this.vCE + "', mTimingFunction='" + this.Bc + "'}";
    }
}
