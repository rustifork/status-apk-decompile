package com.bytedance.sdk.openadsdk.zPa;

import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.oeT;
import com.google.common.base.Ascii;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class IlO implements Comparable<IlO> {
    private int Bc;
    private int Cc;
    private int EO;
    private final String MY;
    private long bWL;
    private final ArrayList<Long> IlO = new ArrayList<>();
    private final ArrayList<Long> tV = new ArrayList<>();
    private final ArrayList<Long> vCE = new ArrayList<>();
    private final ArrayList<Long> lEW = new ArrayList<>();
    private final HashMap<String, MY> DmF = new HashMap<>();
    private int NV = 0;
    private int EV = 0;
    private final HashMap<String, MY> rp = new HashMap<>();
    private int hp = 0;
    private final ArrayList<String> ea = new ArrayList<>();

    public IlO(String str) {
        this.MY = str;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public void IlO(String str, String str2) {
        MY my;
        MY my2;
        MY my3;
        MY my4;
        MY my5;
        MY my6;
        str.hashCode();
        byte b = -1;
        switch (str.hashCode()) {
            case -1908685858:
                if (str.equals("landingContinue")) {
                    b = 0;
                }
                break;
            case -1769688545:
                if (str.equals("landingPause")) {
                    b = 1;
                }
                break;
            case -1766371189:
                if (str.equals("landingStart")) {
                    b = 2;
                }
                break;
            case -1643912491:
                if (str.equals("feed_over")) {
                    b = 3;
                }
                break;
            case -1643892427:
                if (str.equals("feed_play")) {
                    b = 4;
                }
                break;
            case 3529469:
                if (str.equals("show")) {
                    b = 5;
                }
                break;
            case 94750088:
                if (str.equals(CampaignEx.JSON_NATIVE_VIDEO_CLICK)) {
                    b = 6;
                }
                break;
            case 533457448:
                if (str.equals("feed_continue")) {
                    b = 7;
                }
                break;
            case 566194974:
                if (str.equals("feed_break")) {
                    b = 8;
                }
                break;
            case 578633749:
                if (str.equals("feed_pause")) {
                    b = 9;
                }
                break;
            case 695109002:
                if (str.equals("landingFinish")) {
                    b = 10;
                }
                break;
            case 702698279:
                if (str.equals("videoPercent30")) {
                    b = Ascii.VT;
                }
                break;
            case 1338624943:
                if (str.equals("videoForceBreak")) {
                    b = Ascii.FF;
                }
                break;
            case 1671642405:
                if (str.equals("dislike")) {
                    b = Ascii.CR;
                }
                break;
            case 1912965437:
                if (str.equals("play_error")) {
                    b = Ascii.SO;
                }
                break;
        }
        switch (b) {
            case 0:
                if (!TextUtils.isEmpty(str2) && (my = this.rp.get(str2)) != null) {
                    my.tV(SystemClock.elapsedRealtime());
                    break;
                }
                break;
            case 1:
                if (!TextUtils.isEmpty(str2) && (my2 = this.rp.get(str2)) != null) {
                    my2.EO(SystemClock.elapsedRealtime());
                    break;
                }
                break;
            case 2:
                if (!TextUtils.isEmpty(str2) && this.rp.get(str2) == null) {
                    MY my7 = new MY();
                    this.rp.put(str2, my7);
                    my7.IlO(SystemClock.elapsedRealtime());
                    break;
                }
                break;
            case 3:
            case 8:
            case 12:
            case 14:
                if (!TextUtils.isEmpty(str2) && (my3 = this.DmF.get(str2)) != null && my3.IlO() != MY.Cc) {
                    my3.MY(SystemClock.elapsedRealtime());
                    if (com.bytedance.sdk.openadsdk.vCE.IlO.IlO().ea()) {
                        this.NV = (int) (((long) this.NV) + my3.IlO(this.bWL, SystemClock.elapsedRealtime()));
                    }
                    break;
                }
                break;
            case 4:
                this.vCE.add(Long.valueOf(SystemClock.elapsedRealtime()));
                if (com.bytedance.sdk.openadsdk.vCE.IlO.IlO().lEW()) {
                    this.Bc++;
                }
                if (!TextUtils.isEmpty(str2) && this.DmF.get(str2) == null) {
                    MY my8 = new MY();
                    this.DmF.put(str2, my8);
                    my8.IlO(SystemClock.elapsedRealtime());
                    break;
                }
                break;
            case 5:
                this.IlO.add(Long.valueOf(SystemClock.elapsedRealtime()));
                if (com.bytedance.sdk.openadsdk.vCE.IlO.IlO().vCE()) {
                    this.EO++;
                }
                break;
            case 6:
                if (!this.ea.contains(str2)) {
                    if (this.ea.size() > 50) {
                        this.ea.subList(0, 25).clear();
                    }
                    this.ea.add(str2);
                    this.tV.add(Long.valueOf(SystemClock.elapsedRealtime()));
                    if (com.bytedance.sdk.openadsdk.vCE.IlO.IlO().Bc()) {
                        this.Cc++;
                    }
                    break;
                }
                break;
            case 7:
                if (!TextUtils.isEmpty(str2) && (my4 = this.DmF.get(str2)) != null) {
                    my4.tV(SystemClock.elapsedRealtime());
                    break;
                }
                break;
            case 9:
                if (!TextUtils.isEmpty(str2) && (my5 = this.DmF.get(str2)) != null) {
                    my5.EO(SystemClock.elapsedRealtime());
                    break;
                }
                break;
            case 10:
                if (!TextUtils.isEmpty(str2) && (my6 = this.rp.get(str2)) != null && my6.IlO() != MY.Cc) {
                    my6.MY(SystemClock.elapsedRealtime());
                    if (com.bytedance.sdk.openadsdk.vCE.IlO.IlO().bWL()) {
                        this.hp = (int) (((long) this.hp) + my6.IlO(this.bWL, SystemClock.elapsedRealtime()));
                    }
                    break;
                }
                break;
            case 11:
                if (com.bytedance.sdk.openadsdk.vCE.IlO.IlO().cl()) {
                    this.EV++;
                }
                break;
            case 13:
                this.lEW.add(Long.valueOf(SystemClock.elapsedRealtime()));
                break;
        }
    }

    public JSONObject IlO(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            IlO(jSONObject2, jSONObject);
            MY(jSONObject2, jSONObject);
            return jSONObject2;
        } catch (Throwable th) {
            oeT.EO(th.getMessage(), new Object[0]);
            return jSONObject2;
        }
    }

    private void IlO(String str, JSONObject jSONObject, ArrayList<Long> arrayList, int[] iArr, long j, JSONObject jSONObject2) throws JSONException {
        int size = arrayList.size() - 1;
        int i = 0;
        for (int i2 : iArr) {
            long j2 = j - (((long) i2) * 60000);
            while (size >= 0 && arrayList.get(size).longValue() >= j2) {
                i++;
                size--;
            }
            if (i != 0) {
                jSONObject.put(str + i2, i);
                int iOptInt = jSONObject2.optInt(str + i2) + i;
                if (iOptInt != 0) {
                    jSONObject2.put(str + i2, iOptInt);
                }
            }
        }
        while (size >= 0) {
            arrayList.remove(0);
            size--;
        }
    }

    private void IlO(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        int i;
        int i2;
        int i3;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        IlO("show_c_", jSONObject, this.IlO, com.bytedance.sdk.openadsdk.vCE.IlO.IlO().DmF(), jElapsedRealtime, jSONObject2);
        IlO("click_c_", jSONObject, this.tV, com.bytedance.sdk.openadsdk.vCE.IlO.IlO().NV(), jElapsedRealtime, jSONObject2);
        IlO("v_play_c_", jSONObject, this.vCE, com.bytedance.sdk.openadsdk.vCE.IlO.IlO().EV(), jElapsedRealtime, jSONObject2);
        IlO("dislike_c_", jSONObject, this.lEW, com.bytedance.sdk.openadsdk.vCE.IlO.IlO().zPa(), jElapsedRealtime, jSONObject2);
        if (com.bytedance.sdk.openadsdk.vCE.IlO.IlO().vCE() && (i3 = this.EO) != 0) {
            jSONObject.put("show_c_s", i3);
            int iOptInt = jSONObject2.optInt("show_c_s") + this.EO;
            if (iOptInt != 0) {
                jSONObject2.put("show_c_s", iOptInt);
            }
        }
        if (com.bytedance.sdk.openadsdk.vCE.IlO.IlO().Bc() && (i2 = this.Cc) != 0) {
            jSONObject.put("click_c_s", i2);
            int iOptInt2 = jSONObject2.optInt("click_c_s") + this.Cc;
            if (iOptInt2 != 0) {
                jSONObject2.put("click_c_s", iOptInt2);
            }
        }
        if (!com.bytedance.sdk.openadsdk.vCE.IlO.IlO().lEW() || (i = this.Bc) == 0) {
            return;
        }
        jSONObject.put("v_play_c_s", i);
        int iOptInt3 = jSONObject2.optInt("v_play_c_s") + this.Bc;
        if (iOptInt3 != 0) {
            jSONObject2.put("v_play_c_s", iOptInt3);
        }
    }

    private void MY(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        int i;
        int i2;
        int i3;
        int[] iArr;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        int[] iArrRp = com.bytedance.sdk.openadsdk.vCE.IlO.IlO().rp();
        if (iArrRp != null) {
            int i4 = 0;
            while (i4 < iArrRp.length) {
                int i5 = iArrRp[i4];
                long j = 60000;
                long j2 = jElapsedRealtime - (((long) i5) * 60000);
                Iterator<String> it = this.rp.keySet().iterator();
                long j3 = 0;
                while (it.hasNext()) {
                    long j4 = j;
                    String next = it.next();
                    Iterator<String> it2 = it;
                    MY my = this.rp.get(next);
                    if (my != null) {
                        long jIlO = my.IlO(j2, jElapsedRealtime);
                        j3 += jIlO;
                        if (jIlO <= 0 && i4 == iArrRp.length - 1) {
                            hashSet.add(next);
                        }
                    }
                    it = it2;
                    j = j4;
                }
                if (j3 != 0) {
                    jSONObject.put("lp_stay_t_".concat(String.valueOf(i5)), j3);
                    iArr = iArrRp;
                    long jOptInt = ((long) jSONObject2.optInt("lp_stay_t_".concat(String.valueOf(i5)))) + j3;
                    if (jOptInt != 0) {
                        jSONObject2.put("lp_stay_t_".concat(String.valueOf(i5)), jOptInt);
                    }
                } else {
                    iArr = iArrRp;
                }
                i4++;
                iArrRp = iArr;
            }
        }
        int[] iArrHp = com.bytedance.sdk.openadsdk.vCE.IlO.IlO().hp();
        if (iArrHp != null) {
            int i6 = 0;
            while (i6 < iArrHp.length) {
                int i7 = iArrHp[i6];
                long j5 = jElapsedRealtime - (((long) i7) * 60000);
                long j6 = 0;
                int i8 = 0;
                for (String str : this.DmF.keySet()) {
                    HashSet hashSet3 = hashSet;
                    int i9 = i7;
                    MY my2 = this.DmF.get(str);
                    if (my2 != null) {
                        long jIlO2 = my2.IlO(j5, jElapsedRealtime);
                        j6 += jIlO2;
                        if (jIlO2 > 20000) {
                            i8++;
                        }
                        if (jIlO2 <= 0 && i6 == iArrHp.length - 1) {
                            hashSet2.add(str);
                        }
                    }
                    i7 = i9;
                    hashSet = hashSet3;
                }
                HashSet hashSet4 = hashSet;
                int i10 = i7;
                if (j6 != 0) {
                    jSONObject.put("v_stay_t_".concat(String.valueOf(i10)), j6);
                    long jOptInt2 = ((long) jSONObject2.optInt("v_stay_t_".concat(String.valueOf(i10)))) + j6;
                    if (jOptInt2 != 0) {
                        jSONObject2.put("v_stay_t_".concat(String.valueOf(i10)), jOptInt2);
                    }
                }
                if (i8 != 0) {
                    jSONObject.put("v_20s_play_c_".concat(String.valueOf(i10)), i8);
                    int iOptInt = jSONObject2.optInt("v_20s_play_c_".concat(String.valueOf(i10))) + i8;
                    if (iOptInt != 0) {
                        jSONObject2.put("v_20s_play_c_".concat(String.valueOf(i10)), iOptInt);
                    }
                }
                i6++;
                hashSet = hashSet4;
            }
        }
        HashSet hashSet5 = hashSet;
        if (!hashSet5.isEmpty()) {
            Iterator it3 = hashSet5.iterator();
            while (it3.hasNext()) {
                this.rp.remove((String) it3.next());
            }
        }
        if (!hashSet2.isEmpty()) {
            Iterator it4 = hashSet2.iterator();
            while (it4.hasNext()) {
                this.DmF.remove((String) it4.next());
            }
        }
        if (com.bytedance.sdk.openadsdk.vCE.IlO.IlO().ea() && (i3 = this.NV) != 0) {
            jSONObject.put("v_stay_t_s", i3);
            int iOptInt2 = jSONObject2.optInt("v_stay_t_s") + this.NV;
            if (iOptInt2 != 0) {
                jSONObject2.put("v_stay_t_s", iOptInt2);
            }
        }
        if (com.bytedance.sdk.openadsdk.vCE.IlO.IlO().bWL() && (i2 = this.hp) != 0) {
            jSONObject.put("lp_stay_t_s", i2);
            int iOptInt3 = jSONObject2.optInt("lp_stay_t_s") + this.hp;
            if (iOptInt3 != 0) {
                jSONObject2.put("lp_stay_t_s", iOptInt3);
            }
        }
        if (!com.bytedance.sdk.openadsdk.vCE.IlO.IlO().cl() || (i = this.EV) == 0) {
            return;
        }
        jSONObject.put("v_30p_play_c_s", i);
        int iOptInt4 = jSONObject2.optInt("v_30p_play_c_s") + this.EV;
        if (iOptInt4 != 0) {
            jSONObject2.put("v_30p_play_c_s", iOptInt4);
        }
    }

    public void IlO() {
        this.bWL = SystemClock.elapsedRealtime();
        this.EV = 0;
        this.Cc = 0;
        this.EO = 0;
        this.hp = 0;
        this.NV = 0;
        this.Bc = 0;
    }

    public String MY() {
        return this.MY;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: IlO, reason: merged with bridge method [inline-methods] */
    public int compareTo(IlO ilO) {
        return ilO.EO - this.EO;
    }
}
