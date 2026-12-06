package com.mbridge.msdk.mbbid.common;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.amazon.a.a.o.b.f;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.facebook.react.uimanager.ViewProps;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.same.DomainNameUtils;
import com.mbridge.msdk.foundation.same.report.metrics.d;
import com.mbridge.msdk.foundation.same.report.metrics.e;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.foundation.tools.g0;
import com.mbridge.msdk.foundation.tools.k0;
import com.mbridge.msdk.foundation.tools.l0;
import com.mbridge.msdk.foundation.tools.m0;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.foundation.tools.t0;
import com.mbridge.msdk.foundation.tools.v0;
import com.mbridge.msdk.foundation.tools.x0;
import com.mbridge.msdk.mbbid.out.BidConstants;
import com.mbridge.msdk.out.MBConfiguration;
import com.mbridge.msdk.setting.g;
import com.mbridge.msdk.setting.i;
import com.sun.jna.Callback;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import io.bidmachine.iab.vast.tags.VastAttributes;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: BidCommon.java */
/* JADX INFO: loaded from: classes13.dex */
public class b extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Map<String, String> f7680a = new HashMap();
    public static JSONArray b;

    public static String a(Context context, String str) {
        HashMap map = new HashMap();
        map.put(BidConstants.BID_FILTER_KEY_UNIT_ID, str);
        return a(context, map);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x004b, code lost:
    
        r14 = java.lang.System.currentTimeMillis();
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0051, code lost:
    
        if (r12 <= 0) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0062, code lost:
    
        if ((r14 - r12) >= (((long) r7.optInt("ttl")) * 1000)) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0064, code lost:
    
        r8 = r7.optDouble("rate");
        r0 = new java.util.Random().nextInt(100);
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0079, code lost:
    
        if (r8 == 0.0d) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0081, code lost:
    
        if ((r8 * 100.0d) < r0) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0083, code lost:
    
        r0 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0085, code lost:
    
        r0 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0086, code lost:
    
        r4 = r0;
        r2 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x008d, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x008e, code lost:
    
        r2 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0090, code lost:
    
        a(r19, r9, r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0094, code lost:
    
        a(r19, r9, r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0097, code lost:
    
        r0 = 0;
        r2 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0099, code lost:
    
        r5 = r2;
        r2 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x009c, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x009d, code lost:
    
        r2 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00a1, code lost:
    
        r5 = r2;
        r2 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00af, code lost:
    
        if (com.mbridge.msdk.MBridgeConstans.DEBUG != false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00b1, code lost:
    
        com.mbridge.msdk.foundation.tools.q0.b("BidCommon", r0.getMessage());
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00ba, code lost:
    
        r0 = 0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean b(Context context, String str) {
        int i;
        int i2;
        JSONArray jSONArray = b;
        int i3 = 2;
        if (jSONArray == null || jSONArray.length() == 0) {
            a(str, 2);
            return false;
        }
        JSONObject jSONObject = new JSONObject();
        int i4 = 0;
        while (true) {
            try {
                if (i4 >= b.length()) {
                    i2 = 0;
                    i = 0;
                    break;
                }
                JSONObject jSONObjectOptJSONObject = b.optJSONObject(i4);
                if (jSONObjectOptJSONObject != null) {
                    String strOptString = jSONObjectOptJSONObject.optString("key_tpl");
                    String strOptString2 = jSONObjectOptJSONObject.optString("key_value");
                    long jLongValue = ((Long) x0.a(context, strOptString2, 0L)).longValue();
                    if (a(strOptString, strOptString2)) {
                        try {
                            break;
                        } catch (Exception e) {
                            e = e;
                            int i5 = 0;
                        }
                    }
                }
                i4++;
            } catch (Exception e2) {
                e = e2;
                i = 0;
            }
        }
        a(i3, jSONObject, i, i2);
        a(str, i3);
        return i3 == 1;
    }

    public static String a(Context context, Map<String, String> map) {
        String md5;
        String str;
        f7680a = map;
        try {
            if (com.mbridge.msdk.foundation.controller.c.n().d() == null) {
                com.mbridge.msdk.foundation.controller.c.n().b(context);
            }
            if (com.mbridge.msdk.config.manager.a.c().d()) {
                try {
                    String strA = com.mbridge.msdk.config.component.common.util.c.a();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    a("buyerIdStart", strA, 0, 0L);
                    if (com.mbridge.msdk.config.manager.a.c().e()) {
                        String strA2 = a(strA, map, jCurrentTimeMillis);
                        if (!TextUtils.isEmpty(strA2)) {
                            return strA2;
                        }
                    } else if (com.mbridge.msdk.config.manager.a.c().a(com.mbridge.msdk.config.manager.a.o)) {
                        String strA3 = a(strA, map, jCurrentTimeMillis);
                        if (!TextUtils.isEmpty(strA3)) {
                            return strA3;
                        }
                    } else {
                        a("buyerIdEnd", strA, 3, System.currentTimeMillis() - jCurrentTimeMillis);
                    }
                } catch (Throwable th) {
                    q0.b("BidCommon", th.getMessage());
                }
            }
            if (b == null) {
                b = i.b().d(com.mbridge.msdk.foundation.controller.c.n().b()).o0();
            }
            md5 = SameMD5.getMD5(v0.d());
            try {
                if (b(context, md5)) {
                    return "";
                }
                Map<String, String> map2 = f7680a;
                if (map2 == null || !map2.containsKey(BidConstants.BID_FILTER_KEY_UNIT_ID)) {
                    str = "";
                } else {
                    str = f7680a.get(BidConstants.BID_FILTER_KEY_UNIT_ID);
                }
                return a(context, str, md5);
            } catch (Exception unused) {
                return a(context, "", md5);
            }
        } catch (Exception unused2) {
            md5 = "";
            return a(context, "", md5);
        }
    }

    public static String a(Context context, String str, String str2) {
        long jA;
        StringBuffer stringBuffer = new StringBuffer();
        if (context != null) {
            try {
                if (com.mbridge.msdk.foundation.controller.c.n().d() == null) {
                    com.mbridge.msdk.foundation.controller.c.n().b(context);
                }
            } catch (Exception e) {
                if (MBridgeConstans.DEBUG) {
                    q0.b("BidCommon", e.getMessage());
                }
            }
        }
        g gVarF = i.b().f(com.mbridge.msdk.foundation.controller.c.n().b());
        if (gVarF == null) {
            gVarF = i.b().a();
        }
        stringBuffer.append(com.mbridge.msdk.foundation.tools.g.d()).append(f.c);
        stringBuffer.append(a.a(1, gVarF, context)).append(f.c);
        stringBuffer.append(a.a(2, gVarF, context)).append(f.c);
        stringBuffer.append(f.c);
        stringBuffer.append(f.c);
        stringBuffer.append(m0.t()).append(f.c);
        stringBuffer.append(m0.u()).append(f.c);
        stringBuffer.append(m0.s(context)).append(f.c);
        stringBuffer.append(MBConfiguration.SDK_VERSION).append(f.c);
        stringBuffer.append(m0.n(context)).append(VastAttributes.HORIZONTAL_POSITION).append(m0.m(context)).append(f.c);
        stringBuffer.append(m0.i()).append(f.c);
        stringBuffer.append(a.a(3, gVarF, context)).append(f.c);
        stringBuffer.append(v0.b(20)).append(f.c);
        stringBuffer.append(System.currentTimeMillis()).append(f.c);
        stringBuffer.append(com.mbridge.msdk.foundation.same.a.d).append(f.c);
        stringBuffer.append(m0.x()).append(f.c);
        stringBuffer.append(m0.h()).append(f.c);
        stringBuffer.append(a.a(4, gVarF, context)).append(f.c);
        stringBuffer.append(a.a(5, gVarF, context)).append(f.c);
        stringBuffer.append(a.a(6, gVarF, context)).append(f.c);
        stringBuffer.append(t0.c()).append(f.c);
        stringBuffer.append(t0.a()).append(f.c);
        try {
            jA = l0.a();
        } catch (Exception unused) {
            jA = 0;
        }
        if (jA > 0) {
            stringBuffer.append(jA).append(f.c);
        } else {
            stringBuffer.append("").append(f.c);
        }
        stringBuffer.append(f.c);
        stringBuffer.append(f.c);
        stringBuffer.append(com.mbridge.msdk.foundation.buffer.sharedperference.a.b().a(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B)).append(f.c);
        stringBuffer.append(com.mbridge.msdk.foundation.buffer.sharedperference.a.b().a("c"));
        stringBuffer.append(f.c).append(m0.j());
        stringBuffer.append(f.c).append(gVarF != null ? gVarF.a() : "");
        stringBuffer.append(f.c);
        stringBuffer.append(v0.a());
        stringBuffer.append(f.c);
        String strC = v0.c();
        if (TextUtils.isEmpty(strC)) {
            strC = "";
        }
        stringBuffer.append(strC);
        stringBuffer.append(f.c);
        stringBuffer.append(v0.c(str));
        stringBuffer.append(f.c);
        if (gVarF != null && gVarF.y0() == 1 && com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_DEVICE_ID)) {
            stringBuffer.append(a.a(7, gVarF, context));
        }
        stringBuffer.append(f.c);
        stringBuffer.append(m0.G());
        stringBuffer.append(f.c);
        stringBuffer.append(m0.E(context));
        stringBuffer.append(f.c);
        stringBuffer.append(m0.D() + "");
        stringBuffer.append(f.c);
        stringBuffer.append(m0.e(com.mbridge.msdk.foundation.controller.c.n().j()) + "");
        stringBuffer.append(f.c);
        stringBuffer.append(m0.E());
        stringBuffer.append(f.c);
        stringBuffer.append(com.mbridge.msdk.foundation.controller.authoritycontroller.b.i() ? "1" : "2");
        stringBuffer.append(f.c);
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
            if (com.mbridge.msdk.util.b.b()) {
                stringBuffer.append(m0.F());
            } else {
                stringBuffer.append(a.a(8, gVarF, context));
            }
        }
        stringBuffer.append(f.c).append("");
        stringBuffer.append(f.c).append("");
        stringBuffer.append(f.c).append("");
        stringBuffer.append(f.c).append("1");
        stringBuffer.append(f.c).append(com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c());
        stringBuffer.append(f.c);
        if (m0.A() != 0) {
            stringBuffer.append(m0.A() + "");
        }
        if (DomainNameUtils.getInstance().isExcludeCNDomain()) {
            stringBuffer.append(f.c).append(1);
        } else {
            stringBuffer.append(f.c).append("");
        }
        stringBuffer.append(f.c).append("");
        stringBuffer.append(f.c).append(str2);
        stringBuffer.append(f.c).append(m0.r(context));
        stringBuffer.append(f.c).append(m0.q(context));
        stringBuffer.append(f.c).append(com.mbridge.msdk.foundation.tools.g.e());
        stringBuffer.append(f.c).append(com.mbridge.msdk.foundation.tools.g.a());
        stringBuffer.append(f.c).append(com.mbridge.msdk.util.c.b);
        stringBuffer.append(f.c).append("");
        stringBuffer.append(f.c).append(g0.a().b());
        stringBuffer.append(f.c).append(m0.k(context));
        stringBuffer.append(f.c).append(m0.u(context));
        stringBuffer.append(f.c).append(m0.o(context));
        stringBuffer.append(f.c).append(Build.VERSION.RELEASE);
        stringBuffer.append(f.c).append(Build.VERSION.SDK_INT);
        stringBuffer.append(f.c).append(m0.v());
        return k0.b(stringBuffer.toString());
    }

    public static void a(Context context, String str, long j) {
        x0.b(context, str, Long.valueOf(j));
    }

    public static boolean a(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return false;
        }
        if (str.equals(str2)) {
            return true;
        }
        for (String str3 : str.split("-")) {
            if (!TextUtils.isEmpty(str3) && str3.length() > 2 && str3.startsWith("{") && str3.endsWith("}")) {
                String strSubstring = str3.substring(1, str3.length() - 1);
                Map<String, String> map = f7680a;
                if (map != null && map.containsKey(strSubstring)) {
                    String strValueOf = String.valueOf(f7680a.get(strSubstring));
                    if (!TextUtils.isEmpty(strValueOf)) {
                        str = str.replace(str3, strValueOf + "");
                    }
                } else if (BidConstants.BID_FILTER_KEY_NETWORK.equals(str3)) {
                    str = str.replace(str3, m0.s(com.mbridge.msdk.foundation.controller.c.n().d()) + "");
                }
            }
        }
        return str.equals(str2);
    }

    private static void a(int i, JSONObject jSONObject, int i2, int i3) {
        try {
            Context contextD = com.mbridge.msdk.foundation.controller.c.n().d();
            if (contextD != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("key", "2000122");
                jSONObject2.put(ViewProps.FILTER, i);
                jSONObject2.put("network_type", m0.s(contextD));
                jSONObject2.put("timeout", i2);
                if (jSONObject != null && jSONObject.length() > 0) {
                    jSONObject2.put("hitNode", jSONObject);
                }
                jSONObject2.put("hitRate", i3);
                Map<String, String> map = f7680a;
                if (map != null) {
                    if (map.containsKey(BidConstants.BID_FILTER_KEY_UNIT_ID)) {
                        jSONObject2.put(MBridgeConstans.PROPERTIES_UNIT_ID, f7680a.get(BidConstants.BID_FILTER_KEY_UNIT_ID));
                    }
                    if (f7680a.containsKey(BidConstants.BID_FILTER_KEY_PLACEMENT_ID)) {
                        jSONObject2.put(HandleInvocationsFromAdViewer.KEY_PLACEMENT_ID, f7680a.get(BidConstants.BID_FILTER_KEY_PLACEMENT_ID));
                    }
                    if (f7680a.containsKey(BidConstants.BID_FILTER_KEY_AD_TYPE)) {
                        jSONObject2.put("adType", f7680a.get(BidConstants.BID_FILTER_KEY_AD_TYPE));
                    }
                }
                d.b().a(jSONObject2);
            }
        } catch (Throwable th) {
            q0.b("BidCommon", th.getMessage());
        }
    }

    private static void a(String str, int i) {
        e eVar = new e();
        eVar.a(ViewProps.FILTER, Integer.valueOf(i));
        eVar.a("lrid", str);
        d.b().b("2000124", eVar);
    }

    private static void a(String str, String str2, int i, long j) {
        String str3;
        try {
            if (str.equals("buyerIdStart")) {
                str3 = "m_pipe_buyerid_start";
            } else {
                str3 = "m_pipe_buyerid_end";
            }
            HashMap map = new HashMap();
            map.put(SDKConstants.PARAM_CONTEXT_CONTEXT_ID, str2);
            if (str.equals("buyerIdEnd")) {
                map.put("result", Integer.valueOf(i));
                map.put(TypedValues.TransitionType.S_DURATION, Long.valueOf(j));
            }
            com.mbridge.msdk.config.component.common.metrics.b.a(str3, map);
        } catch (Throwable th) {
            q0.b("BidCommon", th.getMessage());
        }
    }

    private static String a(String str, Map<String, String> map, long j) {
        try {
            com.mbridge.msdk.config.component.common.util.a aVar = new com.mbridge.msdk.config.component.common.util.a();
            b$$ExternalSyntheticLambda0 b__externalsyntheticlambda0 = new b$$ExternalSyntheticLambda0(aVar);
            HashMap map2 = new HashMap();
            if (map != null) {
                map2.put(MBridgeConstans.PROPERTIES_UNIT_ID, map.get(BidConstants.BID_FILTER_KEY_UNIT_ID));
                map2.put("buyer_params", map);
            }
            HashMap map3 = new HashMap();
            map3.put(Callback.METHOD_NAME, b__externalsyntheticlambda0);
            map2.put("sdk_context", map3);
            com.mbridge.msdk.config.manager.a.c().a(str, "c4", map2);
            Object objA = aVar.a(com.mbridge.msdk.config.manager.a.o);
            if (objA instanceof Map) {
                Object obj = ((Map) objA).get("buyer_id");
                if (obj instanceof String) {
                    a("buyerIdEnd", str, 1, System.currentTimeMillis() - j);
                    return String.valueOf(obj);
                }
                a("buyerIdEnd", str, 2, System.currentTimeMillis() - j);
                return "";
            }
            return "";
        } catch (Throwable th) {
            q0.b("BidCommon", th.getMessage());
            return "";
        }
    }
}
