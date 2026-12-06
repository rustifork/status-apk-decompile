package com.ironsource.adqualitysdk.sdk.i;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ε, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0530 {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public ArrayList f1251;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public C0847 f1252;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final C0574 f1253;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public C1202 f1254;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final HashMap f1255 = new HashMap();

    public C0530(C0574 c0574) {
        this.f1253 = c0574;
        new Handler(Looper.getMainLooper());
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static ArrayList m10922(boolean z) {
        ArrayList arrayList = new ArrayList();
        if (!z) {
            arrayList.add(AbstractC0901.f2470.toLowerCase());
            return arrayList;
        }
        Iterator it = AbstractC0901.f2469.iterator();
        while (it.hasNext()) {
            arrayList.add(((String) it.next()).toLowerCase());
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0022, code lost:
    
        r0 = r3.f1255;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
    
        if (r0 == null) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002a, code lost:
    
        if (r0.isEmpty() == false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002d, code lost:
    
        r0 = r0.keySet().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0039, code lost:
    
        if (r0.hasNext() == false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003b, code lost:
    
        r1 = (java.lang.String) r0.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0045, code lost:
    
        if (r4.contains(r1) == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0048, code lost:
    
        r1 = m10925(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004c, code lost:
    
        if (r1 == null) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0052, code lost:
    
        if (r1.f1521 != com.ironsource.adqualitysdk.sdk.i.EnumC0597.f1533) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0054, code lost:
    
        r4 = true;
     */
    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized boolean m10924(boolean z) {
        boolean z2;
        ArrayList arrayListM10922 = m10922(z);
        Iterator it = arrayListM10922.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            C0595 c0595M10925 = m10925((String) it.next());
            if (c0595M10925 == null || c0595M10925.f1521 != EnumC0597.f1533) {
                break;
            }
        }
        z2 = false;
        return z2;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static void m10923(C0530 c0530, String str, C0595 c0595) {
        EnumC0597 enumC0597;
        EnumC0597 enumC05972;
        ArrayList arrayList;
        C1202 c1202 = c0530.f1254;
        if (c1202 != null && (enumC05972 = c0595.f1521) != EnumC0597.f1535 && enumC05972 != EnumC0597.f1534 && enumC05972 != EnumC0597.f1536 && !c1202.f3671) {
            String str2 = AbstractC0401.f905;
            c1202.f3667 = SystemClock.elapsedRealtime();
            c1202.f3666 = AbstractC1347.m11382(c1202.f3674.f1257);
            if (c1202.f3665 && !c1202.f3663) {
                Handler handler = c1202.f3673;
                if (handler != null) {
                    handler.removeCallbacksAndMessages(null);
                }
                Handler handler2 = c1202.f3673;
                if (handler2 != null) {
                    handler2.postDelayed(new C1231(c1202), c1202.f3664);
                }
            }
            if (c1202.f3670) {
                HashMap map = c1202.f3676.f1405.f1255;
                if (map != null && !map.isEmpty()) {
                    arrayList = new ArrayList(map.values());
                } else {
                    arrayList = new ArrayList();
                }
                Iterator it = arrayList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        EnumC0597 enumC05973 = ((C0595) it.next()).f1521;
                        if (enumC05973 == EnumC0597.f1535 || enumC05973 == EnumC0597.f1534 || enumC05973 == EnumC0597.f1536) {
                            break;
                        }
                    } else {
                        c1202.m11284(false);
                        break;
                    }
                }
            }
        }
        if (c0530.f1252 == null || !c0530.f1251.contains(str)) {
            return;
        }
        Iterator it2 = c0530.f1251.iterator();
        while (it2.hasNext()) {
            C0595 c0595M10925 = c0530.m10925((String) it2.next());
            if (c0595M10925 == null || c0595M10925.f1521 != EnumC0597.f1533) {
                Iterator it3 = c0530.f1251.iterator();
                while (it3.hasNext()) {
                    C0595 c0595M109252 = c0530.m10925((String) it3.next());
                    if (c0595M109252 != null && ((enumC0597 = c0595M109252.f1521) == EnumC0597.f1531 || enumC0597 == EnumC0597.f1532)) {
                        C0847 c0847 = c0530.f1252;
                        c0847.f2299 = true;
                        for (C0848 c0848 : new ArrayList(c0847.f2301)) {
                            if (!c0848.f2303) {
                                c0848.f2303 = true;
                                C0530 c05302 = c0847.f2302;
                                String str3 = c0848.f2306;
                                EnumC0604 enumC0604 = EnumC0604.f1544;
                                c05302.getClass();
                                AbstractC5073n.m10815(new C0593(c05302, str3, enumC0604));
                            }
                        }
                        return;
                    }
                }
                return;
            }
        }
        C0847 c08472 = c0530.f1252;
        c08472.f2300 = true;
        c08472.f2299 = false;
        ArrayList<C0848> arrayList2 = new ArrayList(c08472.f2301);
        c08472.f2301.clear();
        long jCurrentTimeMillis = System.currentTimeMillis();
        for (C0848 c08482 : arrayList2) {
            C0530 c05303 = c08472.f2302;
            String str4 = c08482.f2306;
            long j = jCurrentTimeMillis - c08482.f2304;
            C0595 c0595M109253 = c05303.m10925(str4);
            if (c0595M109253 != null) {
                c0595M109253.f1515 = j;
            }
            AbstractC5073n.m10819(c08482.f2305.f1513);
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final JSONObject m10926() throws JSONException {
        ArrayList<C0595> arrayList;
        JSONObject jSONObject = new JSONObject();
        HashMap map = this.f1255;
        if (map != null && !map.isEmpty()) {
            arrayList = new ArrayList(map.values());
        } else {
            arrayList = new ArrayList();
        }
        for (C0595 c0595 : arrayList) {
            String str = c0595.f1528;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put(AbstractC1232.f3760, c0595.f1526);
                if (c0595.f1519) {
                    jSONObject2.put(StringFog.decrypt("kAFuHrlF\n", "82ANdtwh7os=\n"), true);
                }
                jSONObject2.put(StringFog.decrypt("BkdaLSD9\n", "dTM7WVWOeeY=\n"), c0595.f1521.name());
                if (c0595.f1520 != EnumC0604.f1551) {
                    jSONObject2.put(StringFog.decrypt("1Wf4bYQ=\n", "sBWKAva8/rs=\n"), c0595.f1521 == EnumC0597.f1531 ? c0595.f1520.name() : null);
                    EnumC0604 enumC0604 = c0595.f1520;
                    if (enumC0604 == EnumC0604.f1549 || enumC0604 == EnumC0604.f1550) {
                        jSONObject2.put(AbstractC1232.f3759, c0595.f1525);
                        if (c0595.f1520 == EnumC0604.f1550) {
                            jSONObject2.put(StringFog.decrypt("Hd0nwtpjYW4=\n", "b7hWtqoVBBw=\n"), c0595.f1522);
                        }
                    }
                }
                if (c0595.f1517 > 0 && !c0595.f1519) {
                    jSONObject2.put(StringFog.decrypt("qb8=\n", "z8tw7sHgH78=\n"), c0595.f1517 - c0595.f1518);
                }
                if (c0595.f1516 > 0) {
                    jSONObject2.put(StringFog.decrypt("KyY=\n", "QlLEgy2BJHM=\n"), c0595.f1516 - c0595.f1517);
                }
                if (c0595.f1515 >= 0) {
                    jSONObject2.put(StringFog.decrypt("f/uY\n", "DIzsSDBz8VY=\n"), c0595.f1515);
                }
            } catch (JSONException unused) {
            }
            jSONObject.put(str, jSONObject2);
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final C0595 m10925(String str) {
        HashMap map = this.f1255;
        if (map != null) {
            return (C0595) map.get(str);
        }
        return null;
    }
}
