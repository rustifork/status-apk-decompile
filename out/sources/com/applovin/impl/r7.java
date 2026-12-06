package com.applovin.impl;

import android.net.Uri;
import android.text.TextUtils;
import androidx.arch.core.util.Function;
import com.applovin.impl.sdk.utils.JsonUtils;
import io.bidmachine.unified.UnifiedMediationParams;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class r7 extends com.applovin.impl.sdk.ad.b implements s4 {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final String f4986n;
    private final String o;
    private final a8 p;
    private final long q;
    private final e8 r;
    private final u7 s;
    private final String t;
    private final t7 u;
    private final n4 v;
    private final Set w;
    private final Set x;

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private JSONObject f4987a;
        private JSONObject b;
        private com.applovin.impl.sdk.l c;
        private long d;
        private String e;
        private String f;
        private a8 g;
        private e8 h;
        private u7 i;
        private t7 j;
        private Set k;
        private Set l;

        public b b(JSONObject jSONObject) {
            if (jSONObject != null) {
                this.b = jSONObject;
                return this;
            }
            throw new IllegalArgumentException("No full ad response specified.");
        }

        public b b(String str) {
            this.e = str;
            return this;
        }

        public b b(Set set) {
            this.k = set;
            return this;
        }

        public b a(JSONObject jSONObject) {
            if (jSONObject != null) {
                this.f4987a = jSONObject;
                return this;
            }
            throw new IllegalArgumentException("No ad object specified.");
        }

        public b a(com.applovin.impl.sdk.l lVar) {
            if (lVar != null) {
                this.c = lVar;
                return this;
            }
            throw new IllegalArgumentException("No sdk specified.");
        }

        public b a(String str) {
            this.f = str;
            return this;
        }

        public b a(a8 a8Var) {
            this.g = a8Var;
            return this;
        }

        public b a(e8 e8Var) {
            this.h = e8Var;
            return this;
        }

        public b a(u7 u7Var) {
            this.i = u7Var;
            return this;
        }

        public b a(t7 t7Var) {
            this.j = t7Var;
            return this;
        }

        public b a(Set set) {
            this.l = set;
            return this;
        }

        public b a(long j) {
            this.d = j;
            return this;
        }

        public r7 a() {
            return new r7(this);
        }
    }

    public enum c {
        COMPANION_AD,
        VIDEO
    }

    public enum d {
        IMPRESSION,
        VIDEO_CLICK,
        COMPANION_CLICK,
        VIDEO,
        COMPANION,
        INDUSTRY_ICON_IMPRESSION,
        INDUSTRY_ICON_CLICK,
        ERROR
    }

    private Set b1() {
        u7 u7Var = this.s;
        return u7Var != null ? u7Var.b() : Collections.emptySet();
    }

    private String e1() {
        String stringFromAdObject = getStringFromAdObject("vimp_url", null);
        if (stringFromAdObject != null) {
            return stringFromAdObject.replace("{CLCODE}", getClCode());
        }
        return null;
    }

    private Set i1() {
        e8 e8Var = this.r;
        return e8Var != null ? e8Var.b() : Collections.emptySet();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List o(j5 j5Var) {
        return q7.a(j5Var.a("vimp_urls", new JSONObject()), getClCode(), null, e1(), J(), H0(), this.sdk);
    }

    @Override // com.applovin.impl.sdk.ad.b
    public List A() {
        List listA;
        j5 j5Var = this.synchronizedAdObject;
        if (j5Var != null) {
            return (List) j5Var.a(new Function() { // from class: com.applovin.impl.r7$$ExternalSyntheticLambda0
                @Override // androidx.arch.core.util.Function
                public final Object apply(Object obj) {
                    return this.f$0.o((j5) obj);
                }
            });
        }
        synchronized (this.adObjectLock) {
            listA = q7.a(getJsonObjectFromAdObject("vimp_urls", new JSONObject()), getClCode(), null, e1(), J(), H0(), this.sdk);
        }
        return listA;
    }

    @Override // com.applovin.impl.sdk.ad.b
    public void A0() {
    }

    @Override // com.applovin.impl.sdk.ad.b
    public String I() {
        return this.t;
    }

    public t7 Y0() {
        return this.u;
    }

    @Override // com.applovin.impl.sdk.ad.b
    public Uri Z() {
        return Z0();
    }

    public Uri Z0() {
        e8 e8Var = this.r;
        if (e8Var != null) {
            return e8Var.c();
        }
        return null;
    }

    public Set a(d dVar, String str) {
        return a(dVar, new String[]{str});
    }

    public u7 a1() {
        return this.s;
    }

    public void c(String str) {
        j5 j5Var = this.synchronizedAdObject;
        if (j5Var != null) {
            j5Var.b("html_template", str);
            return;
        }
        synchronized (this.adObjectLock) {
            JsonUtils.putString(this.adObject, "html_template", str);
        }
    }

    public String c1() {
        return getStringFromAdObject("html_template", "");
    }

    public c d1() {
        return "companion_ad".equalsIgnoreCase(getStringFromAdObject("vast_first_caching_operation", "companion_ad")) ? c.COMPANION_AD : c.VIDEO;
    }

    @Override // com.applovin.impl.sdk.ad.AppLovinAdImpl
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r7) || !super.equals(obj)) {
            return false;
        }
        r7 r7Var = (r7) obj;
        String str = this.f4986n;
        if (str == null ? r7Var.f4986n != null : !str.equals(r7Var.f4986n)) {
            return false;
        }
        String str2 = this.o;
        if (str2 == null ? r7Var.o != null : !str2.equals(r7Var.o)) {
            return false;
        }
        a8 a8Var = this.p;
        if (a8Var == null ? r7Var.p != null : !a8Var.equals(r7Var.p)) {
            return false;
        }
        e8 e8Var = this.r;
        if (e8Var == null ? r7Var.r != null : !e8Var.equals(r7Var.r)) {
            return false;
        }
        u7 u7Var = this.s;
        if (u7Var == null ? r7Var.s != null : !u7Var.equals(r7Var.s)) {
            return false;
        }
        t7 t7Var = this.u;
        if (t7Var == null ? r7Var.u != null : !t7Var.equals(r7Var.u)) {
            return false;
        }
        Set set = this.w;
        if (set == null ? r7Var.w != null : !set.equals(r7Var.w)) {
            return false;
        }
        Set set2 = this.x;
        Set set3 = r7Var.x;
        return set2 != null ? set2.equals(set3) : set3 == null;
    }

    public x7 f1() {
        e8 e8Var = this.r;
        if (e8Var != null) {
            return e8Var.f();
        }
        return null;
    }

    public long g1() {
        return getLongFromAdObject("real_close_delay", 0L);
    }

    @Override // com.applovin.impl.sdk.AppLovinAdBase
    public long getCreatedAtMillis() {
        return this.q;
    }

    @Override // com.applovin.impl.sdk.ad.AppLovinAdImpl
    public JSONObject getOriginalFullResponse() {
        return this.fullResponse;
    }

    public a8 h1() {
        return this.p;
    }

    @Override // com.applovin.impl.sdk.ad.AppLovinAdImpl
    public boolean hasVideoUrl() {
        List listG;
        e8 e8Var = this.r;
        return (e8Var == null || (listG = e8Var.g()) == null || listG.size() <= 0) ? false : true;
    }

    @Override // com.applovin.impl.sdk.ad.AppLovinAdImpl
    public int hashCode() {
        int iHashCode = super.hashCode() * 31;
        String str = this.f4986n;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.o;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        a8 a8Var = this.p;
        int iHashCode4 = (iHashCode3 + (a8Var != null ? a8Var.hashCode() : 0)) * 31;
        e8 e8Var = this.r;
        int iHashCode5 = (iHashCode4 + (e8Var != null ? e8Var.hashCode() : 0)) * 31;
        u7 u7Var = this.s;
        int iHashCode6 = (iHashCode5 + (u7Var != null ? u7Var.hashCode() : 0)) * 31;
        t7 t7Var = this.u;
        int iHashCode7 = (iHashCode6 + (t7Var != null ? t7Var.hashCode() : 0)) * 31;
        Set set = this.w;
        int iHashCode8 = (iHashCode7 + (set != null ? set.hashCode() : 0)) * 31;
        Set set2 = this.x;
        return iHashCode8 + (set2 != null ? set2.hashCode() : 0);
    }

    @Override // com.applovin.impl.sdk.ad.b
    public Uri i0() {
        f8 f8VarK1 = k1();
        if (f8VarK1 != null) {
            return f8VarK1.e();
        }
        return null;
    }

    @Override // com.applovin.impl.sdk.ad.b, com.applovin.impl.sdk.AppLovinAdBase, com.applovin.impl.g4
    public boolean isOpenMeasurementEnabled() {
        return getBooleanFromAdObject(UnifiedMediationParams.KEY_OM_SDK_ENABLED, Boolean.TRUE) && this.u != null;
    }

    public e8 j1() {
        return this.r;
    }

    public f8 k1() {
        Long lF = s0.f(this.sdk);
        return this.r.a(lF != null ? lF.longValue() : 0L);
    }

    public boolean l1() {
        return f1() != null;
    }

    public boolean m1() {
        return getBooleanFromAdObject("vast_immediate_ad_load", Boolean.TRUE);
    }

    public void n1() {
        j5 j5Var = this.synchronizedAdObject;
        if (j5Var != null) {
            j5Var.c("vast_is_streaming");
            return;
        }
        synchronized (this.adObjectLock) {
            this.adObject.remove("vast_is_streaming");
        }
    }

    public boolean o1() {
        return getBooleanFromAdObject("cache_companion_ad", Boolean.TRUE);
    }

    public boolean p1() {
        return getBooleanFromAdObject("cache_video", Boolean.TRUE);
    }

    public boolean q1() {
        return getBooleanFromAdObject("vast_fire_click_trackers_on_html_clicks", Boolean.FALSE);
    }

    public boolean r1() {
        return getBooleanFromAdObject("iopms", Boolean.FALSE);
    }

    public boolean s1() {
        return getBooleanFromAdObject("iopmsfsr", Boolean.TRUE);
    }

    @Override // com.applovin.impl.sdk.ad.AppLovinAdImpl
    public String toString() {
        return "VastAd{title='" + this.f4986n + "', adDescription='" + this.o + "', systemInfo=" + this.p + ", videoCreative=" + this.r + ", companionAd=" + this.s + ", adVerifications=" + this.u + ", impressionTrackers=" + this.w + ", errorTrackers=" + this.x + AbstractJsonLexerKt.END_OBJ;
    }

    @Override // com.applovin.impl.sdk.ad.b
    public boolean u0() {
        return getBooleanFromFullResponse("is_persisted_ad", false);
    }

    @Override // com.applovin.impl.sdk.ad.b
    public boolean x0() {
        return getBooleanFromAdObject("video_clickable", Boolean.FALSE) && Z0() != null;
    }

    @Override // com.applovin.impl.sdk.ad.b
    public boolean y0() {
        return getBooleanFromAdObject("vast_is_streaming", Boolean.FALSE);
    }

    private r7(b bVar) {
        super(bVar.f4987a, bVar.b, bVar.c);
        this.f4986n = bVar.e;
        this.p = bVar.g;
        this.o = bVar.f;
        this.r = bVar.h;
        this.s = bVar.i;
        this.u = bVar.j;
        this.w = bVar.k;
        this.x = bVar.l;
        this.v = new n4(this);
        Uri uriI0 = i0();
        if (uriI0 != null) {
            this.t = uriI0.toString();
        } else {
            this.t = "";
        }
        this.q = bVar.d;
    }

    public Set a(d dVar, String[] strArr) {
        this.sdk.Q();
        if (com.applovin.impl.sdk.p.a()) {
            this.sdk.Q().a("VastAd", "Retrieving trackers of type '" + dVar + "' and events '" + Arrays.toString(strArr) + "'...");
        }
        if (dVar == d.IMPRESSION) {
            return this.w;
        }
        if (dVar == d.VIDEO_CLICK) {
            return i1();
        }
        if (dVar == d.COMPANION_CLICK) {
            return b1();
        }
        if (dVar == d.VIDEO) {
            return a(c.VIDEO, strArr);
        }
        if (dVar == d.COMPANION) {
            return a(c.COMPANION_AD, strArr);
        }
        if (dVar == d.INDUSTRY_ICON_CLICK) {
            return f1().b();
        }
        if (dVar == d.INDUSTRY_ICON_IMPRESSION) {
            return f1().f();
        }
        if (dVar == d.ERROR) {
            return this.x;
        }
        this.sdk.Q();
        if (com.applovin.impl.sdk.p.a()) {
            this.sdk.Q().b("VastAd", "Failed to retrieve trackers of invalid type '" + dVar + "' and events '" + Arrays.toString(strArr) + "'");
        }
        return Collections.emptySet();
    }

    @Override // com.applovin.impl.sdk.ad.b, com.applovin.impl.sdk.AppLovinAdBase, com.applovin.impl.g4
    public n4 getAdEventTracker() {
        return this.v;
    }

    private Set a(c cVar, String[] strArr) {
        Map mapD;
        u7 u7Var;
        e8 e8Var;
        if (strArr != null && strArr.length > 0) {
            if (cVar == c.VIDEO && (e8Var = this.r) != null) {
                mapD = e8Var.e();
            } else {
                mapD = (cVar != c.COMPANION_AD || (u7Var = this.s) == null) ? null : u7Var.d();
            }
            HashSet hashSet = new HashSet();
            if (mapD != null && !mapD.isEmpty()) {
                for (String str : strArr) {
                    if (mapD.containsKey(str)) {
                        hashSet.addAll((Collection) mapD.get(str));
                    }
                }
            }
            return Collections.unmodifiableSet(hashSet);
        }
        return Collections.emptySet();
    }

    public static r7 a(JSONObject jSONObject, com.applovin.impl.sdk.l lVar) {
        if (jSONObject == null) {
            return null;
        }
        b bVar = new b();
        JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONObject, "full_response", (JSONObject) null);
        if (jSONObject2 == null) {
            return null;
        }
        bVar.b = jSONObject2;
        JSONObject jSONObject3 = JsonUtils.getJSONObject(JsonUtils.getJSONArray(jSONObject2, com.mbridge.msdk.foundation.entity.b.JSON_KEY_ADS, new JSONArray()), 0, (JSONObject) null);
        if (jSONObject3 == null) {
            return null;
        }
        bVar.f4987a = jSONObject3;
        bVar.c = lVar;
        bVar.d = JsonUtils.getLong(jSONObject, "created_at_millis", 0L);
        bVar.e = JsonUtils.getString(jSONObject, "title", "");
        bVar.f = JsonUtils.getString(jSONObject, "ad_description", "");
        bVar.g = a8.a(JsonUtils.getJSONObject(jSONObject, "system_info", (JSONObject) null), lVar);
        bVar.h = e8.a(JsonUtils.getJSONObject(jSONObject, "video_creative", (JSONObject) null), lVar);
        bVar.i = u7.a(JsonUtils.getJSONObject(jSONObject, "companion_ad", (JSONObject) null), lVar);
        bVar.j = t7.a(JsonUtils.getJSONObject(jSONObject, "ad_verifications", (JSONObject) null), lVar);
        JSONArray jSONArray = JsonUtils.getJSONArray(jSONObject, "impression_trackers", new JSONArray());
        HashSet hashSet = new HashSet();
        for (int i = 0; i < jSONArray.length(); i++) {
            b8 b8VarA = b8.a(JsonUtils.getJSONObject(jSONArray, i, (JSONObject) null), lVar);
            if (b8VarA != null) {
                hashSet.add(b8VarA);
            }
        }
        bVar.k = hashSet;
        JSONArray jSONArray2 = JsonUtils.getJSONArray(jSONObject, "error_trackers", new JSONArray());
        HashSet hashSet2 = new HashSet();
        for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
            b8 b8VarA2 = b8.a(JsonUtils.getJSONObject(jSONArray2, i2, (JSONObject) null), lVar);
            if (b8VarA2 != null) {
                hashSet2.add(b8VarA2);
            }
        }
        bVar.l = hashSet2;
        r7 r7Var = new r7(bVar);
        JSONObject jSONObject4 = JsonUtils.getJSONObject(jSONObject, "cached_ad_html_resources_urls", new JSONObject());
        Iterator<String> itKeys = jSONObject4.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            String string = JsonUtils.getString(jSONObject4, next, null);
            if (!TextUtils.isEmpty(next) && !TextUtils.isEmpty(string)) {
                r7Var.a(next, string);
            }
        }
        return r7Var;
    }

    @Override // com.applovin.impl.s4
    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        JsonUtils.putLong(jSONObject, "created_at_millis", this.q);
        JsonUtils.putString(jSONObject, "title", this.f4986n);
        JsonUtils.putString(jSONObject, "ad_description", this.o);
        a8 a8Var = this.p;
        if (a8Var != null) {
            JsonUtils.putJSONObject(jSONObject, "system_info", a8Var.a());
        }
        e8 e8Var = this.r;
        if (e8Var != null) {
            JsonUtils.putJSONObject(jSONObject, "video_creative", e8Var.a());
        }
        u7 u7Var = this.s;
        if (u7Var != null) {
            JsonUtils.putJSONObject(jSONObject, "companion_ad", u7Var.a());
        }
        t7 t7Var = this.u;
        if (t7Var != null) {
            JsonUtils.putJSONObject(jSONObject, "ad_verifications", t7Var.a());
        }
        if (this.w != null) {
            JSONArray jSONArray = new JSONArray();
            Iterator it = this.w.iterator();
            while (it.hasNext()) {
                jSONArray.put(((b8) it.next()).a());
            }
            JsonUtils.putJsonArray(jSONObject, "impression_trackers", jSONArray);
        }
        if (this.x != null) {
            JSONArray jSONArray2 = new JSONArray();
            Iterator it2 = this.x.iterator();
            while (it2.hasNext()) {
                jSONArray2.put(((b8) it2.next()).a());
            }
            JsonUtils.putJsonArray(jSONObject, "error_trackers", jSONArray2);
        }
        JSONObject jSONObject2 = new JSONObject();
        for (Map.Entry entry : l().entrySet()) {
            JsonUtils.putString(jSONObject2, (String) entry.getKey(), (String) entry.getValue());
        }
        JsonUtils.putJSONObject(jSONObject, "cached_ad_html_resources_urls", jSONObject2);
        j5 j5Var = this.synchronizedFullResponse;
        if (j5Var != null) {
            JsonUtils.putJSONObject(jSONObject, "full_response", j5Var.a());
            return jSONObject;
        }
        synchronized (this.fullResponseLock) {
            JsonUtils.putJSONObject(jSONObject, "full_response", this.fullResponse);
        }
        return jSONObject;
    }
}
