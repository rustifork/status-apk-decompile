package com.ironsource.adqualitysdk.sdk.i;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ᘦ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0962 {

    /* JADX INFO: renamed from: סּ, reason: contains not printable characters */
    public final C0643 f2644;

    /* JADX INFO: renamed from: ףּ, reason: contains not printable characters */
    public final String f2645;

    /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
    public C0854 f2646;

    /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
    public final C5077p f2648;

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    public C0990 f2649;

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    public final Context f2650;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    public boolean f2653;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    public boolean f2654;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public final Handler f2655;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final C0946 f2656;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final C1271 f2657;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final C1064 f2658;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public boolean f2659;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final C5045b f2660;

    /* JADX INFO: renamed from: טּ, reason: contains not printable characters */
    public static final String f2643 = StringFog.decrypt("DWcy+orYmzs/\n", "TAlTlvOs8lg=\n");

    /* JADX INFO: renamed from: ﬤ, reason: contains not printable characters */
    public static final String f2642 = StringFog.decrypt("lF04+oF1x5WLATLvynPE2IFBOPWdY8+Vkw==\n", "4C9ZmeQXpvY=\n");

    /* JADX INFO: renamed from: 爫, reason: contains not printable characters */
    public static final String f2641 = StringFog.decrypt("4KLFFO9Nf2/2rtgc9wFmff2sxgD3RTFv\n", "k82qeYMsUhw=\n");

    /* JADX INFO: renamed from: 乁, reason: contains not printable characters */
    public static final String f2640 = StringFog.decrypt("ZzkUPfcwRIRHMw==\n", "DldgE4RVN/c=\n");

    /* JADX INFO: renamed from: 丫, reason: contains not printable characters */
    public static final String f2639 = StringFog.decrypt("l3UJuSNZhW+Lbha8LGvCeA==\n", "5AF70E0+qxw=\n");

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    public final ArrayList f2652 = new ArrayList();

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    public final ArrayList f2651 = new ArrayList();

    /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
    public final Thread.UncaughtExceptionHandler f2647 = Thread.getDefaultUncaughtExceptionHandler();

    public C0962(Context context, C5052d0 c5052d0, C5045b c5045b, boolean z, String str, C0643 c0643) {
        this.f2644 = c0643;
        Thread.setDefaultUncaughtExceptionHandler(new C1086(this));
        this.f2660 = c5045b;
        this.f2650 = context;
        C0982 c0982 = new C0982(context, StringFog.decrypt("bg4QyX4XP3lxUhrcNRE8NHsSEMZiATd5aQ==\n", "Gnxxqht1Xho=\n"), StringFog.decrypt("iAhugL4+jX+eBHOIpnKUbZUGbZSmNsN/\n", "+2cB7dJfoAw=\n"));
        this.f2657 = new C1271(c0982, StringFog.decrypt("wa4BFjtxzb8=\n", "iflEYF4fucw=\n"), StringFog.decrypt("JOPYaIIH\n", "QZW9BvYpE4E=\n"));
        String str2 = f2640;
        String strM11154 = c0982.m11154(str2);
        int i = !TextUtils.isEmpty(strM11154) ? Integer.parseInt(strM11154) + 1 : 1;
        c0982.m11155(str2, "" + i);
        String str3 = f2639;
        String strM111542 = c0982.m11154(str3);
        if (TextUtils.isEmpty(strM111542)) {
            strM111542 = UUID.randomUUID().toString();
            c0982.m11155(str3, strM111542);
        }
        String strM111543 = ((C1095) AbstractC1094.m11178()).f3224.m11154(C1095.f3201);
        this.f2656 = new C0946(context, c5052d0, i, strM111542, !TextUtils.isEmpty(strM111543) ? Long.parseLong(strM111543) : 0L);
        this.f2658 = new C1064(context);
        this.f2659 = false;
        HandlerThread handlerThread = new HandlerThread(StringFog.decrypt("cFS1wMvKJNZQUKXbweg=\n", "MzXWqK6aVrk=\n"));
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.f2655 = handler;
        this.f2648 = new C5077p(i);
        this.f2654 = !z;
        this.f2645 = str;
        synchronized (this) {
            handler.removeCallbacksAndMessages(null);
            handler.postDelayed(new C1161(this), 0);
        }
        m11132();
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static void m11126(C0962 c0962) {
        synchronized (c0962) {
            c0962.f2653 = false;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static void m11127(C0962 c0962) {
        synchronized (c0962) {
            if (c0962.m11135() && !TextUtils.isEmpty(c0962.f2656.f1231.m10776()) && !c0962.m11137()) {
                c0962.m11131();
                AbstractC0522.m10908(f2643, StringFog.decrypt("7zMK1k2zCRTZIAHcUK5OUs45CZJHvA1c2Q==\n", "vFZksiTdbjQ=\n"));
                C1271 c1271 = c0962.f2657;
                int iM11111 = c0962.m11138().m11111();
                C1151 c1151 = new C1151(c0962);
                c1271.getClass();
                C0982.m11152().post(new C1328(c1271, iM11111, c1151));
            }
        }
    }

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    public final void m11129() {
        C0990 c0990 = this.f2649;
        if (c0990 != null) {
            C1007 c1007 = this.f2658.f3131;
            synchronized (c1007) {
                c1007.f2924.remove(c0990);
            }
        }
        this.f2646.m11040();
        this.f2646 = null;
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    public final synchronized void m11130() {
        this.f2659 = false;
        Handler handler = this.f2655;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        C1064 c1064 = this.f2658;
        C1007 c1007 = c1064.f3131;
        c1007.f2926.unregisterReceiver(c1007);
        c1064.f3130 = true;
        m11129();
    }

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    public final synchronized void m11131() {
        this.f2653 = true;
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public final void m11132() {
        C0990 c0990 = new C0990(this);
        this.f2649 = c0990;
        C1007 c1007 = this.f2658.f3131;
        synchronized (c1007) {
            c1007.f2924.add(c0990);
        }
        this.f2646 = new C0854(new C0981(this));
        AbstractC1240.m11298().m11303(new C0979(this));
        AbstractC1094 abstractC1094M11178 = AbstractC1094.m11178();
        C0971 c0971 = new C0971(this);
        C1095 c1095 = (C1095) abstractC1094M11178;
        Handler handler = c1095.f3222;
        if (handler != null) {
            handler.post(new C1148(c1095, c0971));
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final void m11133() {
        synchronized (this) {
            Handler handler = this.f2655;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
            }
            m11144(true);
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final void m11134() {
        try {
            this.f2654 = true;
            AbstractC5073n.m10816(new C1079(this));
            m11133();
        } catch (Exception e) {
            AbstractC1303.m11318(f2643, StringFog.decrypt("CzqEQrQttdFuJ5hstn2I0AwplUahf7PKICw=\n", "Tkj2LcYN3L8=\n"), (Throwable) e, false);
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final synchronized boolean m11135() {
        return this.f2659;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final synchronized boolean m11137() {
        return this.f2653;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final void m11136(JSONObject jSONObject) {
        ArrayList arrayList;
        if (C1341.m11361().m11371()) {
            synchronized (this) {
                arrayList = new ArrayList(this.f2652);
            }
            AbstractC5073n.m10815(new C1089(arrayList, jSONObject));
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static void m11128(C0962 c0962, ArrayList arrayList, C1157 c1157) {
        JSONObject jSONObject;
        c0962.getClass();
        JSONArray jSONArray = new JSONArray();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C0959 c0959 = (C0959) it.next();
            synchronized (c0959) {
                jSONObject = c0959.f2636.f4036;
            }
            if (!jSONObject.has(StringFog.decrypt("7Sic\n", "iVzv4rtHm+U=\n"))) {
                try {
                    jSONObject.put(StringFog.decrypt("Kck+\n", "Tb1N9EQ+HBI=\n"), jSONObject.optLong(AbstractC1232.f3801));
                } catch (JSONException unused) {
                }
            }
            if (c0962.f2648.m10842(jSONObject)) {
                c0962.f2657.m11312(c0959.f2636, null);
            }
            jSONArray.put(jSONObject);
        }
        C0946 c0946 = c0962.f2656;
        c0946.f2604.post(new C0947(c0946, c0962.f2658.f3131.m11166(), jSONArray, new C1104(c0962, jSONArray, arrayList, c1157)));
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final synchronized void m11140(C0620 c0620) {
        this.f2652.add(c0620);
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final synchronized void m11139(C0577 c0577) {
        this.f2651.add(c0577);
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final void m11141(String str, JSONObject jSONObject) {
        m11142(str, jSONObject, null, null);
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final void m11142(String str, JSONObject jSONObject, JSONObject jSONObject2, C1179 c1179) {
        boolean z;
        String str2 = f2643;
        AbstractC0522.m10909(str2, str2, AbstractC1169.m11281("8GGCF61cJlGkZIpDrBIlRuo=\n", "0BbrY8V8Qyk=\n", AbstractC0701.m10990("E5goHx4KposoyiITHgmmmjGPPwJKTQ==\n", "R+pRdnBthv8=\n", new StringBuilder(), str)), jSONObject, true);
        try {
            if (m11138().m11113().contains(str)) {
                AbstractC0522.m10908(str2, StringFog.decrypt("iBiLpcoJMk6vGZil3Bo5RLJXiOzNBHxEpxqav5k=\n", "xnf/hblsXCo=\n") + str + StringFog.decrypt("wsCtRhVKM7KHjOhcDwY1s5CerUxf\n", "4ujIPnYmRtY=\n"));
                return;
            }
            AbstractC0522.m10908(str2, StringFog.decrypt("HQeIUKBEW0ImVYJcoEdbUz8Qn03uVBJCIVWfWKNGQRY=\n", "SXXxOc4jezY=\n") + str);
            C0946 c0946 = this.f2656;
            C1007 c1007 = this.f2658.f3131;
            synchronized (c1007) {
                z = c1007.f2925;
            }
            c0946.m11115(str, jSONObject, jSONObject2, z, new C1070(this, c1179));
        } catch (Exception e) {
            AbstractC1303.m11319(f2643, StringFog.decrypt("26Ux17E+KaK+pCbWp1s2qfCj\n", "ntdDuMMeQMw=\n"), e, false, false, true);
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final synchronized C0941 m11138() {
        return ((C1095) AbstractC1094.m11178()).f3220;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final synchronized void m11144(boolean z) {
        if (z) {
            this.f2655.removeCallbacksAndMessages(null);
            this.f2655.postDelayed(new C1161(this), 0);
        } else {
            C1271 c1271 = this.f2657;
            C0963 c0963 = new C0963(this);
            c1271.getClass();
            C0982.m11152().post(new C1300(c1271, c0963));
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final void m11143(JSONObject jSONObject) {
        JSONObject jSONObject2;
        C0941 c0941M11138 = m11138();
        C1140 c1140 = c0941M11138.f2634;
        JSONObject jSONObject3 = c1140.f3362;
        String str = c1140.f3364;
        List arrayList = new ArrayList();
        String str2 = AbstractC1138.f3356;
        JSONArray jSONArrayOptJSONArray = jSONObject3.optJSONArray(str);
        if (jSONArrayOptJSONArray != null) {
            arrayList = AbstractC1138.m11244(jSONArrayOptJSONArray);
        }
        synchronized (c0941M11138) {
            jSONObject2 = c0941M11138.f2635;
        }
        String strDecrypt = StringFog.decrypt("40V8\n", "hTEEnbxkuXo=\n");
        List arrayList2 = new ArrayList();
        JSONArray jSONArrayOptJSONArray2 = jSONObject2.optJSONArray(strDecrypt);
        if (jSONArrayOptJSONArray2 != null) {
            arrayList2 = AbstractC1138.m11244(jSONArrayOptJSONArray2);
        }
        arrayList.addAll(arrayList2);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            jSONObject.remove((String) it.next());
        }
    }
}
