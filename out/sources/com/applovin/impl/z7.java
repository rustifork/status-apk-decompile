package com.applovin.impl;

import android.net.Uri;
import android.webkit.URLUtil;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class z7 implements s4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f5151a;
    private Uri b;
    private String c;

    public enum a {
        UNSPECIFIED,
        STATIC,
        IFRAME,
        HTML
    }

    private z7() {
    }

    static z7 a(q8 q8Var, z7 z7Var, com.applovin.impl.sdk.l lVar) {
        if (q8Var == null) {
            throw new IllegalArgumentException("No node specified.");
        }
        if (lVar == null) {
            throw new IllegalArgumentException("No sdk specified.");
        }
        if (z7Var == null) {
            try {
                z7Var = new z7();
            } catch (Throwable th) {
                lVar.Q();
                if (com.applovin.impl.sdk.p.a()) {
                    lVar.Q().a("VastNonVideoResource", "Error occurred while initializing", th);
                }
                lVar.E().a("VastNonVideoResource", th);
                return null;
            }
        }
        if (z7Var.b == null && !StringUtils.isValidString(z7Var.c)) {
            String strA = a(q8Var, "StaticResource");
            if (URLUtil.isValidUrl(strA)) {
                z7Var.b = Uri.parse(strA);
                z7Var.f5151a = a.STATIC;
                return z7Var;
            }
            String strA2 = a(q8Var, "IFrameResource");
            if (StringUtils.isValidString(strA2)) {
                z7Var.f5151a = a.IFRAME;
                if (URLUtil.isValidUrl(strA2)) {
                    z7Var.b = Uri.parse(strA2);
                    return z7Var;
                }
                z7Var.c = strA2;
                return z7Var;
            }
            String strA3 = a(q8Var, "HTMLResource");
            if (StringUtils.isValidString(strA3)) {
                z7Var.f5151a = a.HTML;
                if (URLUtil.isValidUrl(strA3)) {
                    z7Var.b = Uri.parse(strA3);
                    return z7Var;
                }
                z7Var.c = strA3;
            }
        }
        return z7Var;
    }

    public String b() {
        return this.c;
    }

    public Uri c() {
        return this.b;
    }

    public a d() {
        return this.f5151a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z7)) {
            return false;
        }
        z7 z7Var = (z7) obj;
        if (this.f5151a != z7Var.f5151a) {
            return false;
        }
        Uri uri = this.b;
        if (uri == null ? z7Var.b != null : !uri.equals(z7Var.b)) {
            return false;
        }
        String str = this.c;
        String str2 = z7Var.c;
        return str != null ? str.equals(str2) : str2 == null;
    }

    public int hashCode() {
        a aVar = this.f5151a;
        int iHashCode = (aVar != null ? aVar.hashCode() : 0) * 31;
        Uri uri = this.b;
        int iHashCode2 = (iHashCode + (uri != null ? uri.hashCode() : 0)) * 31;
        String str = this.c;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "VastNonVideoResource{type=" + this.f5151a + ", resourceUri=" + this.b + ", resourceContents='" + this.c + "'}";
    }

    private static String a(q8 q8Var, String str) {
        q8 q8VarC = q8Var.c(str);
        if (q8VarC != null) {
            return q8VarC.d();
        }
        return null;
    }

    public void a(Uri uri) {
        this.b = uri;
    }

    public void a(String str) {
        this.c = str;
    }

    public static z7 a(JSONObject jSONObject, com.applovin.impl.sdk.l lVar) {
        if (jSONObject == null) {
            return null;
        }
        String string = JsonUtils.getString(jSONObject, "type", null);
        a aVarValueOf = string == null ? null : a.valueOf(string);
        String string2 = JsonUtils.getString(jSONObject, "resource_uri", null);
        Uri uri = StringUtils.isValidString(string2) ? Uri.parse(string2) : null;
        z7 z7Var = new z7();
        z7Var.f5151a = aVarValueOf;
        z7Var.b = uri;
        z7Var.c = JsonUtils.getString(jSONObject, "resource_contents", null);
        return z7Var;
    }

    @Override // com.applovin.impl.s4
    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        a aVar = this.f5151a;
        JsonUtils.putString(jSONObject, "type", aVar == null ? null : aVar.toString());
        Uri uri = this.b;
        JsonUtils.putString(jSONObject, "resource_uri", uri != null ? uri.toString() : null);
        JsonUtils.putString(jSONObject, "resource_contents", this.c);
        return jSONObject;
    }
}
