package com.ironsource.adqualitysdk.sdk.i;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.text.TextUtils;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.Calendar;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ᖽ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0946 extends C0521 {

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    public static final String f2603 = StringFog.decrypt("NB282PzXJusGNqvR69cI7RsWr9XxzD0=\n", "dXPdtIWjT4g=\n");

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    public final Handler f2604;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    public int f2605;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    public int f2606;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public final int f2607;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final String f2608;

    public C0946(Context context, C5052d0 c5052d0, int i, String str, long j) {
        super(context, c5052d0, j);
        this.f2607 = i;
        this.f2606 = 0;
        this.f2605 = 1;
        this.f2608 = str;
        HandlerThread handlerThread = new HandlerThread(StringFog.decrypt("qGvnRi82OXSaQPBPODYXcodg9EsiLSI=\n", "6QWGKlZCUBc=\n"));
        handlerThread.start();
        this.f2604 = new Handler(handlerThread.getLooper());
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final synchronized void m11115(String str, JSONObject jSONObject, JSONObject jSONObject2, boolean z, C1070 c1070) {
        try {
            try {
                this.f2604.post(new C0950(this, str, jSONObject, jSONObject2, z, c1070));
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.C0521
    /* JADX INFO: renamed from: ﾒ */
    public final JSONObject mo10899(JSONObject jSONObject, boolean z, boolean z2, boolean z3) throws JSONException {
        long timeInMillis;
        long jElapsedRealtime;
        synchronized (this) {
            String str = AbstractC0401.f905;
            timeInMillis = Calendar.getInstance().getTimeInMillis();
            jElapsedRealtime = SystemClock.elapsedRealtime();
        }
        JSONObject jSONObjectMo10899 = super.mo10899(jSONObject, z, z2, z3);
        try {
            String str2 = AbstractC1232.f3801;
            long jOptLong = jSONObjectMo10899.optLong(str2);
            jSONObjectMo10899.remove(str2);
            if (jOptLong != 0) {
                long j = jElapsedRealtime - (timeInMillis - jOptLong);
                jSONObjectMo10899.put(StringFog.decrypt("g8Z/\n", "8LIM05ojz3E=\n"), timeInMillis);
                jSONObjectMo10899.put(StringFog.decrypt("wu8O\n", "sZp6OPVyTSY=\n"), jElapsedRealtime);
                timeInMillis = jOptLong;
                jElapsedRealtime = j;
            }
            jSONObjectMo10899.put(StringFog.decrypt("ui0f\n", "3llsA1D7C5c=\n"), timeInMillis);
            jSONObjectMo10899.put(StringFog.decrypt("fd8=\n", "CKu3pFThgcg=\n"), jElapsedRealtime);
            jSONObjectMo10899.put(StringFog.decrypt("vP0I/A==\n", "z4hhmEV0dY4=\n"), this.f2608);
            jSONObjectMo10899.put(StringFog.decrypt("c2mi\n", "AADGnaNlRmk=\n"), this.f2607);
            String strDecrypt = StringFog.decrypt("/Xr4\n", "jhSVIDM4qL0=\n");
            int i = this.f2606;
            if (i == 0) {
                i = 1;
            }
            jSONObjectMo10899.put(strDecrypt, i);
            if (AbstractC1094.m11178().mo11179()) {
                jSONObjectMo10899.put(StringFog.decrypt("131H6Q==\n", "tA4rjZY4Hfg=\n"), true);
            }
            jSONObjectMo10899.put(StringFog.decrypt("s4VP\n", "0OI5+cT8ssE=\n"), AbstractC1094.m11178().mo11198());
            C1327 c1327 = ((C1095) AbstractC1094.m11178()).f3218;
            if (c1327 != null) {
                String strM11323 = c1327.m11323();
                if (!TextUtils.isEmpty(strM11323)) {
                    jSONObjectMo10899.put(StringFog.decrypt("TQ/A\n", "KHu0B8ue//k=\n"), strM11323);
                }
                Object objM11325 = c1327.m11325();
                if (objM11325 != null) {
                    jSONObjectMo10899.put(StringFog.decrypt("a2p0BA==\n", "Dh4Ad3+yJsg=\n"), objM11325);
                }
            }
            if (z2) {
                m11116(jSONObjectMo10899);
            }
            return jSONObjectMo10899;
        } catch (JSONException e) {
            String str3 = f2603;
            AbstractC0522.m10910(str3, str3, StringFog.decrypt("c+nr+M81MqlT+u3+03JxvkD+9+PwcCW6\n", "NpuZl70VUds=\n"), e, null, false);
            return jSONObjectMo10899;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final synchronized void m11116(JSONObject jSONObject) {
        C5090w c5090wM11161 = C1005.m11156().m11161();
        try {
            jSONObject.put(StringFog.decrypt("hVGV83OOmEOB\n", "6TDmhyfh7SA=\n"), AbstractC1138.m11245(c5090wM11161.f609, c5090wM11161.f608, c5090wM11161.f607, c5090wM11161.f606));
        } catch (JSONException e) {
            String str = f2603;
            AbstractC0522.m10910(str, str, StringFog.decrypt("2Lsv2lMYCc3ZoDPSAVQJ2smmKNZJGBzGnawr0E9M\n", "vcldtSE4aKk=\n"), e, null, false);
        }
    }
}
