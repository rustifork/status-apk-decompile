package com.bykv.vk.openvk.IlO.IlO.IlO.EO;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import io.ktor.http.ContentDisposition;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class MY {
    private String Bc;
    private String Cc;
    private String DmF;
    private long EO;
    private double EV;
    private int IlO;
    private int MY;
    private String NV;
    private int hp;
    private String lEW;
    private int rp;
    private double tV;
    private String vCE;
    private float bWL = -1.0f;
    private int ea = 0;
    private int zPa = 0;

    /* JADX INFO: renamed from: cl, reason: collision with root package name */
    private int f5187cl = 0;
    private int cL = 0;
    private int es = 307200;
    private int xF = 1;

    public int IlO() {
        return this.rp;
    }

    public void IlO(int i) {
        this.rp = i;
    }

    public int MY() {
        return this.IlO;
    }

    public void MY(int i) {
        this.IlO = i;
    }

    public int EO() {
        return this.MY;
    }

    public void EO(int i) {
        this.MY = i;
    }

    public int tV() {
        return this.hp;
    }

    public void tV(int i) {
        this.hp = i;
    }

    public long Cc() {
        return this.EO;
    }

    public void IlO(long j) {
        this.EO = j;
    }

    public double vCE() {
        return this.tV;
    }

    public void IlO(double d) {
        this.tV = d;
    }

    public double Bc() {
        return this.EV;
    }

    public float lEW() {
        return this.bWL;
    }

    public String DmF() {
        return this.Cc;
    }

    public void IlO(String str) {
        this.Cc = str;
    }

    public String NV() {
        return this.vCE;
    }

    public void MY(String str) {
        this.vCE = str;
    }

    public String EV() {
        return this.Bc;
    }

    public void EO(String str) {
        this.Bc = str;
    }

    public String rp() {
        return this.lEW;
    }

    public void tV(String str) {
        this.lEW = str;
    }

    public String hp() {
        return this.DmF;
    }

    public void Cc(String str) {
        this.DmF = str;
    }

    public String bWL() {
        if (TextUtils.isEmpty(this.NV)) {
            this.NV = com.bykv.vk.openvk.IlO.IlO.IlO.Bc.MY.IlO(this.Bc);
        }
        return this.NV;
    }

    public void vCE(String str) {
        this.NV = str;
    }

    public int ea() {
        if (this.es < 0) {
            this.es = 307200;
        }
        long j = this.es;
        long j2 = this.EO;
        if (j > j2) {
            this.es = (int) j2;
        }
        return this.es;
    }

    public void Cc(int i) {
        this.es = i;
    }

    public int zPa() {
        return this.f5187cl;
    }

    public void vCE(int i) {
        this.f5187cl = i;
    }

    public int cl() {
        return this.cL;
    }

    public void Bc(int i) {
        this.cL = i;
    }

    public JSONObject cL() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("cover_height", MY());
            jSONObject.put("cover_url", NV());
            jSONObject.put("cover_width", EO());
            jSONObject.put(CampaignEx.JSON_NATIVE_VIDEO_ENDCARD, rp());
            jSONObject.put("file_hash", bWL());
            jSONObject.put("resolution", DmF());
            jSONObject.put(ContentDisposition.Parameters.Size, Cc());
            jSONObject.put("video_duration", vCE());
            jSONObject.put(CampaignEx.JSON_KEY_VIDEO_URL, EV());
            jSONObject.put("playable_download_url", hp());
            jSONObject.put("if_playable_loading_show", es());
            jSONObject.put("remove_loading_page_type", xF());
            jSONObject.put("fallback_endcard_judge", IlO());
            jSONObject.put("video_preload_size", ea());
            jSONObject.put("reward_video_cached_type", zPa());
            jSONObject.put("execute_cached_type", cl());
            jSONObject.put("endcard_render", tV());
            jSONObject.put("replay_time", oeT());
            jSONObject.put("play_speed_ratio", lEW());
            if (Bc() > 0.0d) {
                jSONObject.put("start", Bc());
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public int es() {
        return this.ea;
    }

    public void lEW(int i) {
        this.ea = i;
    }

    public int xF() {
        return this.zPa;
    }

    public void DmF(int i) {
        this.zPa = i;
    }

    public boolean AXM() {
        return this.f5187cl == 0;
    }

    public void NV(int i) {
        this.xF = Math.min(4, Math.max(1, i));
    }

    public int oeT() {
        return this.xF;
    }
}
