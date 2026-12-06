package com.bytedance.adsdk.MY;

import android.graphics.Rect;
import android.util.LongSparseArray;
import android.util.SparseArray;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes9.dex */
public class Bc {
    private SparseArray<com.bytedance.adsdk.MY.EO.tV> Bc;
    private Map<String, com.bytedance.adsdk.MY.EO.EO> Cc;
    private List<com.bytedance.adsdk.MY.EO.EO.Cc> DmF;
    private Map<String, List<com.bytedance.adsdk.MY.EO.EO.Cc>> EO;
    private float EV;
    private Rect NV;
    private boolean bWL;
    private IlO cL;
    private MY es;
    private float hp;
    private LongSparseArray<com.bytedance.adsdk.MY.EO.EO.Cc> lEW;
    private float rp;
    private Map<String, NV> tV;
    private List<com.bytedance.adsdk.MY.EO.vCE> vCE;
    private EO zPa;
    private final es IlO = new es();
    private final HashSet<String> MY = new HashSet<>();
    private int ea = 0;

    /* JADX INFO: renamed from: cl, reason: collision with root package name */
    private String f5324cl = "";

    public static class EO {
        public JSONArray Bc;
        public int[] Cc;
        public String EO;
        public int IlO;
        public String MY;
        public String tV;
        public String vCE;
    }

    public static class IlO {
        public JSONArray Bc;
        public int Cc;
        public Map<String, Object> EO;
        public int IlO;
        public Map<String, Object> MY;
        public int tV;
        public String vCE;
    }

    public static class MY {
        public JSONArray EO;
        public String IlO;
        public int[][] MY;
    }

    public void IlO(Rect rect, float f, float f2, float f3, List<com.bytedance.adsdk.MY.EO.EO.Cc> list, LongSparseArray<com.bytedance.adsdk.MY.EO.EO.Cc> longSparseArray, Map<String, List<com.bytedance.adsdk.MY.EO.EO.Cc>> map, Map<String, NV> map2, SparseArray<com.bytedance.adsdk.MY.EO.tV> sparseArray, Map<String, com.bytedance.adsdk.MY.EO.EO> map3, List<com.bytedance.adsdk.MY.EO.vCE> list2, EO eo, String str, IlO ilO, MY my) {
        this.NV = rect;
        this.EV = f;
        this.rp = f2;
        this.hp = f3;
        this.DmF = list;
        this.lEW = longSparseArray;
        this.EO = map;
        this.tV = map2;
        this.Bc = sparseArray;
        this.Cc = map3;
        this.vCE = list2;
        this.zPa = eo;
        this.f5324cl = str;
        this.cL = ilO;
        this.es = my;
    }

    public void IlO(String str) {
        this.MY.add(str);
    }

    public void IlO(boolean z) {
        this.bWL = z;
    }

    public void IlO(int i) {
        this.ea += i;
    }

    public boolean IlO() {
        return this.bWL;
    }

    public int MY() {
        return this.ea;
    }

    public void MY(boolean z) {
        this.IlO.IlO(z);
    }

    public es EO() {
        return this.IlO;
    }

    public com.bytedance.adsdk.MY.EO.EO.Cc IlO(long j) {
        return this.lEW.get(j);
    }

    public Rect tV() {
        return this.NV;
    }

    public float Cc() {
        return (long) ((cl() / this.hp) * 1000.0f);
    }

    public float vCE() {
        return this.EV;
    }

    public float Bc() {
        return this.rp;
    }

    public float IlO(float f) {
        return com.bytedance.adsdk.MY.vCE.Cc.IlO(this.EV, this.rp, f);
    }

    public EO lEW() {
        return this.zPa;
    }

    public String DmF() {
        return this.f5324cl;
    }

    public MY NV() {
        return this.es;
    }

    public IlO EV() {
        return this.cL;
    }

    public float rp() {
        return this.hp;
    }

    public List<com.bytedance.adsdk.MY.EO.EO.Cc> hp() {
        return this.DmF;
    }

    public List<com.bytedance.adsdk.MY.EO.EO.Cc> MY(String str) {
        return this.EO.get(str);
    }

    public SparseArray<com.bytedance.adsdk.MY.EO.tV> bWL() {
        return this.Bc;
    }

    public Map<String, com.bytedance.adsdk.MY.EO.EO> ea() {
        return this.Cc;
    }

    public com.bytedance.adsdk.MY.EO.vCE EO(String str) {
        int size = this.vCE.size();
        for (int i = 0; i < size; i++) {
            com.bytedance.adsdk.MY.EO.vCE vce = this.vCE.get(i);
            if (vce.IlO(str)) {
                return vce;
            }
        }
        return null;
    }

    public Map<String, NV> zPa() {
        return this.tV;
    }

    public float cl() {
        return this.rp - this.EV;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("LottieComposition:\n");
        Iterator<com.bytedance.adsdk.MY.EO.EO.Cc> it = this.DmF.iterator();
        while (it.hasNext()) {
            sb.append(it.next().IlO("\t"));
        }
        return sb.toString();
    }
}
