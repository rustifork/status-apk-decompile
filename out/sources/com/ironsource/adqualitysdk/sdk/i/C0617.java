package com.ironsource.adqualitysdk.sdk.i;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.adqualitysdk.sdk.ISAdQualityInitError;
import com.ironsource.adqualitysdk.sdk.ISAdQualityInitListener;
import com.ironsource.adqualitysdk.sdk.IronSourceAdQuality;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ւ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0617 {

    /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
    public final C1134 f1565;

    /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
    public final C0918 f1566;

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    public final C0544 f1567;

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    public final String f1568;

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    public volatile C0530 f1569;

    /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
    public static final String f1564 = StringFog.decrypt("2AQr7m+jwaXpJiTua6fQuA==\n", "m2tFgArAtco=\n");

    /* JADX INFO: renamed from: ףּ, reason: contains not printable characters */
    public static final String f1563 = StringFog.decrypt("FD1Tn6DOPg==\n", "UXMS3eyLel8=\n");

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final AtomicBoolean f1578 = new AtomicBoolean(false);

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public boolean f1577 = false;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public volatile ArrayList f1576 = new ArrayList();

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final ArrayList f1575 = new ArrayList();

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final HashMap f1574 = new HashMap();

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public final HashMap f1573 = new HashMap();

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    public final C0628 f1572 = new C0628();

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    public C0903 f1571 = C0903.m11055();

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    public HashMap f1570 = new HashMap();

    static {
        StringFog.decrypt("UkcXjoCzwco=\n", "Fg5Ez8L/hI4=\n");
    }

    public C0617(C0918 c0918, C0962 c0962, String str, C0530 c0530, C0544 c0544) {
        this.f1566 = c0918;
        C1134 c1134 = new C1134(AbstractC5073n.f499, c0962);
        this.f1565 = c1134;
        AbstractC1303.f3976 = new WeakReference(c1134);
        c1134.f3349.add(new C0724(this));
        this.f1568 = str;
        this.f1569 = c0530;
        this.f1567 = c0544;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static ArrayList m10947(C0617 c0617) {
        ArrayList arrayList;
        synchronized (c0617) {
            arrayList = c0617.f1575;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static HashMap m10948(C0617 c0617) {
        HashMap map;
        synchronized (c0617) {
            map = c0617.f1574;
        }
        return map;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static void m10949(C0617 c0617) {
        synchronized (c0617) {
            C5082s.m10847();
            C0530 c0530 = c0617.f1569;
            if (c0530 == null) {
                return;
            }
            if (c0530.m10924(c0617.m10954())) {
                ((C0544) c0617.m10959()).adQualitySdkInitSuccess();
            } else {
                ((C0544) c0617.m10959()).adQualitySdkInitFailed(ISAdQualityInitError.CONNECTOR_LOAD_TIMEOUT, StringFog.decrypt("MaL5qIDp0sUcuba5nKfLxQ2o+aeA5tjFG+2qvozk2dMMq6yng/4=\n", "f83Zy++HvKA=\n"));
            }
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static HashMap m10950(C0617 c0617) {
        HashMap map;
        synchronized (c0617) {
            map = c0617.f1573;
        }
        return map;
    }

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    public final synchronized void m10953() {
        if (this.f1578.getAndSet(true)) {
            return;
        }
        C0530 c0530 = this.f1569;
        AbstractC5073n.m10819(new C0691(this));
        if (c0530 != null) {
            AbstractC5073n.m10815(new C0564(c0530));
        }
        this.f1569 = null;
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public final synchronized boolean m10954() {
        return AbstractC1094.m11178().mo11181();
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final synchronized boolean m10955() {
        return this.f1577;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static JSONObject m10951(C0617 c0617, C1128 c1128) {
        c0617.getClass();
        String strM10930 = c1128.f3324.m10930();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(AbstractC1232.f3759, strM10930);
        } catch (JSONException e) {
            String str = f1564;
            AbstractC0522.m10910(str, str, StringFog.decrypt("/BFSpp38MiTcAlSggbtxNdYNTqyMqD4kmRVFu5y1PjiZCVOmgQ==\n", "uWMgye/cUVY=\n"), e, null, false);
        }
        try {
            jSONObject.put(AbstractC1232.f3760, c1128.f3327.f2350);
        } catch (JSONException e2) {
            String str2 = f1564;
            AbstractC0522.m10910(str2, str2, StringFog.decrypt("G0ISlYf/8kg7URSTm7ixWTFeDp+Wq/5IfkYFiIa2/lR+WhOVmw==\n", "XjBg+vXfkTo=\n"), e2, null, false);
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final synchronized List m10956() {
        return this.f1576;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final JSONObject m10957() {
        HashMap map;
        try {
            synchronized (this) {
                map = this.f1574;
            }
            return m10952(map);
        } catch (JSONException e) {
            String str = f1564;
            AbstractC0522.m10910(str, str, StringFog.decrypt("bVLQCxujHpVMScwDSeAQn0ZFwRAG8V+HTVLRDQbtDA==\n", "KCCiZGmDf/E=\n"), e, null, false);
            return new JSONObject();
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final synchronized HashMap m10958() {
        return this.f1573;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final synchronized void m10960(Context context, C0458 c0458, LinkedHashMap linkedHashMap) {
        if (this.f1578.get()) {
            return;
        }
        if (m10955()) {
            AbstractC5073n.m10815(new C0712(c0458));
            return;
        }
        String strDecrypt = StringFog.decrypt("60wDdVljeYLTexZL\n", "qihSADgPEPY=\n");
        AbstractC0522.m10911(strDecrypt, strDecrypt, AbstractC1169.m11281("xm8WBK4WUADLbxYErhZQ\n", "5kI7KYM7fS0=\n", new StringBuilder().append(StringFog.decrypt("12QG6e9TANHXZAbp71MNlYgmRZetC1+fn2lqoJMLTJCTPVLk\n", "+kkrxMJ+Lfw=\n")).append(IronSourceAdQuality.getSDKVersion())), true);
        boolean zM10954 = m10954();
        AbstractC5073n.m10815(new C0710(this, linkedHashMap, zM10954, context, AbstractC1094.m11178().mo11182()));
        C0695 c0695 = new C0695(this, c0458, context, linkedHashMap);
        if (zM10954) {
            String str = AbstractC0901.f2470;
            ArrayList arrayList = new ArrayList(Arrays.asList(new C0403(), new C0416(), new C0441()));
            ArrayList arrayList2 = new ArrayList(AbstractC0901.f2469);
            if (!arrayList.isEmpty()) {
                AbstractC5073n.m10815(new C0672(this, (String) arrayList2.remove(0), context, (AbstractC0464) arrayList.remove(0), arrayList.isEmpty() ? c0695 : new C0682(this, context, arrayList, arrayList2, c0695)));
            }
        } else {
            AbstractC5073n.m10815(new C0672(this, AbstractC0901.f2470, context, new C0408(), c0695));
        }
        this.f1577 = true;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final void m10962(Context context, LinkedHashMap linkedHashMap, C0647 c0647) {
        boolean zMo11179;
        if (linkedHashMap.size() > 0) {
            String str = (String) linkedHashMap.keySet().iterator().next();
            List list = (List) linkedHashMap.remove(str);
            String strMo10755 = (list == null || list.isEmpty() || list.get(0) == null) ? null : ((AbstractC0464) list.get(0)).mo10755();
            if (strMo10755 != null) {
                AbstractC5073n.m10817(new C0841(this, strMo10755, context, str, list, linkedHashMap, c0647));
                synchronized (this) {
                    zMo11179 = AbstractC1094.m11178().mo11179();
                }
                if (zMo11179) {
                    return;
                }
                m10962(context, linkedHashMap, c0647);
                return;
            }
            m10962(context, linkedHashMap, c0647);
            return;
        }
        AbstractC5073n.m10819(new C0827(c0647));
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final void m10964(String str, JSONObject jSONObject) {
        C0530 c0530 = this.f1569;
        if (c0530 != null) {
            AbstractC5073n.m10815(new C0575(c0530, str, EnumC0597.f1532));
        }
        if (jSONObject != null) {
            try {
                jSONObject.put(StringFog.decrypt("eRck\n", "HXRXuf3DALI=\n"), true);
            } catch (JSONException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final void m10961(Context context, String str, String str2, AbstractC0464 abstractC0464, AbstractRunnableC1109 abstractRunnableC1109) {
        HashMap map;
        int iMo11197;
        long j;
        AbstractC0819 c0859 = null;
        C0812 c0812 = abstractRunnableC1109 == null ? null : new C0812(new AtomicBoolean(false), abstractRunnableC1109);
        abstractC0464.getClass();
        String strMo11198 = AbstractC1094.m11178().mo11198();
        if (((C1095) AbstractC1094.m11178()).f3219.m10942()) {
            String strM10943 = ((C1095) AbstractC1094.m11178()).f3219.m10943(abstractC0464.mo10889());
            if (!TextUtils.isEmpty(strM10943)) {
                c0859 = new C0820(StringFog.decrypt("V9rL/yqXS3NGxoo=\n", "NLWlkU/0Pxw=\n") + abstractC0464.mo10889(), strMo11198, strM10943);
            }
        } else {
            c0859 = new C0859(StringFog.decrypt("QnakuOLv5kFTauU=\n", "IRnK1oeMki4=\n") + abstractC0464.mo10889(), strMo11198);
        }
        AbstractC0819 abstractC0819 = c0859;
        if (abstractC0819 != null) {
            AbstractC0548 abstractC0548Mo10754 = abstractC0464.mo10754();
            String strM10930 = abstractC0548Mo10754.m10930();
            synchronized (this) {
                map = this.f1574;
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(AbstractC1232.f3759, strM10930);
            } catch (JSONException e) {
                String str3 = f1564;
                AbstractC0522.m10910(str3, str3, StringFog.decrypt("/BFSpp38MiTcAlSggbtxNdYNTqyMqD4kmRVFu5y1PjiZCVOmgQ==\n", "uWMgye/cUVY=\n"), e, null, false);
            }
            map.put(str2, jSONObject);
            C0530 c0530 = this.f1569;
            if (c0530 != null) {
                AbstractC5073n.m10815(new C0575(c0530, str2, EnumC0597.f1535));
            }
            C0918 c0918 = this.f1566;
            c0918.getClass();
            C0780 c0780 = new C0780(this, context, this.f1566.m11091(abstractC0819, new C0809(this, c0918.f2501.m11154(C0918.m11088(abstractC0819).mo11029().replace(StringFog.decrypt("Lg==\n", "AVJvdcVBWbI=\n"), StringFog.decrypt("Cw==\n", "JSrjU93IFwA=\n"))) != null, str2, context, abstractC0548Mo10754, str, abstractC0464, c0812)), abstractC0548Mo10754, str, str2, abstractC0464, c0812);
            if (AbstractC1094.m11178().mo11183()) {
                iMo11197 = AbstractC1094.m11178().mo11197();
            } else {
                C0918 c09182 = this.f1566;
                c09182.getClass();
                if (c09182.f2501.m11154(C0918.m11088(abstractC0819).mo11029().replace(StringFog.decrypt("Lg==\n", "AVJvdcVBWbI=\n"), StringFog.decrypt("Cw==\n", "JSrjU93IFwA=\n"))) == null) {
                    iMo11197 = AbstractC1094.m11178().mo11197();
                } else {
                    j = 0;
                    AbstractC5073n.m10820(c0780, j);
                    return;
                }
            }
            j = iMo11197;
            AbstractC5073n.m10820(c0780, j);
            return;
        }
        AbstractC5073n.m10819(c0812);
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final boolean m10965(String str) {
        return this.f1570.containsKey(str) && ((C0852) this.f1570.get(str)).m11039(this.f1568);
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static JSONObject m10952(HashMap map) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        for (String str : new HashSet(map.keySet())) {
            jSONObject2.put(str.toLowerCase(), (JSONObject) map.get(str));
        }
        jSONObject.put(StringFog.decrypt("oKZ00g==\n", "1tUaoSVF7is=\n"), jSONObject2);
        return jSONObject;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final void m10963(String str, List list) {
        ArrayList arrayList;
        if (this.f1578.get()) {
            return;
        }
        if (this.f1576 != null) {
            arrayList = new ArrayList(this.f1576);
        } else {
            arrayList = new ArrayList();
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            for (C1212 c1212 : ((C1128) it.next()).m11237()) {
                c1212.getClass();
                String str2 = C1212.f3706 + str;
                AbstractC5073n.m10816(new C0706(c1212, str2, list));
                AbstractC5073n.m10815(new C0690(c1212, str2, list));
                try {
                    AbstractC5073n.m10817(new C0641(new C0651(c1212, str2, list)));
                } catch (Throwable unused) {
                }
            }
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final synchronized ISAdQualityInitListener m10959() {
        return this.f1567;
    }
}
