package com.applovin.impl;

import android.content.Context;
import android.content.SharedPreferences;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.mediation.MaxAdFormat;
import com.facebook.fbreact.specs.NativeSettingsManagerSpec;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class a5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final com.applovin.impl.sdk.l f4655a;
    protected final Context b;
    protected final SharedPreferences c;
    private final Map d = new HashMap();
    private final Object e = new Object();

    public a5(com.applovin.impl.sdk.l lVar) {
        this.f4655a = lVar;
        Context contextP = com.applovin.impl.sdk.l.p();
        this.b = contextP;
        this.c = contextP.getSharedPreferences("com.applovin.sdk.1", 0);
        try {
            Class.forName(z4.class.getName());
            Class.forName(t3.class.getName());
        } catch (Throwable unused) {
        }
        d();
    }

    private void d() {
        String strB = ((Boolean) c5.a(b5.j, Boolean.FALSE, com.applovin.impl.sdk.l.p())).booleanValue() ? "" : b();
        synchronized (this.e) {
            for (z4 z4Var : z4.c()) {
                try {
                    Object objA = this.f4655a.a(strB + z4Var.b(), null, z4Var.a().getClass(), this.c);
                    if (objA != null) {
                        this.d.put(z4Var.b(), objA);
                    }
                } catch (Throwable th) {
                    com.applovin.impl.sdk.p.c(NativeSettingsManagerSpec.NAME, "Unable to load \"" + z4Var.b() + "\"", th);
                    this.f4655a.E().a(NativeSettingsManagerSpec.NAME, "initSettings", th);
                }
            }
        }
    }

    public Object a(z4 z4Var) {
        if (z4Var == null) {
            throw new IllegalArgumentException("No setting type specified");
        }
        synchronized (this.e) {
            Object obj = this.d.get(z4Var.b());
            if (obj == null) {
                return z4Var.a();
            }
            return z4Var.a(obj);
        }
    }

    public List b(z4 z4Var) {
        ArrayList arrayList = new ArrayList(6);
        Iterator it = c(z4Var).iterator();
        while (it.hasNext()) {
            arrayList.add(MaxAdFormat.formatFromString((String) it.next()));
        }
        return arrayList;
    }

    public List c(z4 z4Var) {
        return CollectionUtils.explode((String) a(z4Var));
    }

    public void e() {
        Boolean bool = (Boolean) c5.a(b5.j, Boolean.FALSE, com.applovin.impl.sdk.l.p());
        String strB = b();
        synchronized (this.e) {
            SharedPreferences.Editor editorEdit = this.c.edit();
            for (z4 z4Var : z4.c()) {
                Object obj = this.d.get(z4Var.b());
                if (obj != null) {
                    String strB2 = z4Var.b();
                    this.f4655a.a(strB + z4Var.b(), obj, editorEdit);
                    if (bool.booleanValue()) {
                        this.f4655a.a(strB2, obj, editorEdit);
                    }
                }
            }
            if (((Boolean) this.f4655a.a(z4.H6)).booleanValue()) {
                c5.a(editorEdit);
            } else {
                editorEdit.apply();
            }
        }
    }

    public boolean c() {
        return this.f4655a.p0().isVerboseLoggingEnabled() || ((Boolean) a(z4.k)).booleanValue();
    }

    private String b() {
        return "com.applovin.sdk." + q7.f(this.f4655a.k0()) + ".";
    }

    public void a(z4 z4Var, Object obj) {
        if (z4Var == null) {
            throw new IllegalArgumentException("No setting type specified");
        }
        if (obj != null) {
            synchronized (this.e) {
                this.d.put(z4Var.b(), obj);
            }
            return;
        }
        throw new IllegalArgumentException("No new value specified");
    }

    public void a(JSONObject jSONObject) {
        synchronized (this.e) {
            boolean zBooleanValue = JsonUtils.getBoolean(jSONObject, z4.u.b(), Boolean.FALSE).booleanValue();
            HashMap map = zBooleanValue ? new HashMap() : null;
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (next != null && next.length() > 0) {
                    try {
                        z4 z4VarA = z4.a(next);
                        if (z4VarA != null) {
                            Object objA = zBooleanValue ? a(z4VarA) : null;
                            Object objA2 = a(next, jSONObject, z4VarA.a());
                            this.d.put(z4VarA.b(), objA2);
                            if (z4VarA == z4.K5) {
                                this.d.put(z4.L5.b(), Long.valueOf(System.currentTimeMillis()));
                            }
                            if (zBooleanValue && !objA2.equals(objA)) {
                                map.put(z4VarA, objA);
                            }
                        }
                    } catch (JSONException e) {
                        com.applovin.impl.sdk.p.c(NativeSettingsManagerSpec.NAME, "Unable to parse JSON settingsValues array", e);
                        this.f4655a.E().a(NativeSettingsManagerSpec.NAME, "loadSettingsException", e);
                    } catch (Throwable th) {
                        com.applovin.impl.sdk.p.c(NativeSettingsManagerSpec.NAME, "Unable to convert setting object ", th);
                        this.f4655a.E().a(NativeSettingsManagerSpec.NAME, "loadSettingsThrowable", th);
                    }
                }
            }
            if (zBooleanValue && map.size() > 0) {
                x2 x2Var = new x2();
                x2Var.a("========== UPDATED SETTINGS ==========");
                for (z4 z4Var : map.keySet()) {
                    x2Var.a(z4Var.b(), a(z4Var) + " (" + map.get(z4Var) + ")");
                }
                x2Var.a("========== END ==========");
                this.f4655a.Q();
                if (com.applovin.impl.sdk.p.a()) {
                    this.f4655a.Q().a(NativeSettingsManagerSpec.NAME, x2Var.toString());
                }
            }
            c5.b(b5.j, (Boolean) a(z4.U6), com.applovin.impl.sdk.l.p());
        }
    }

    public void a() {
        synchronized (this.e) {
            this.d.clear();
        }
        this.f4655a.a(this.c);
    }

    private static Object a(String str, JSONObject jSONObject, Object obj) {
        if (obj instanceof Boolean) {
            return Boolean.valueOf(jSONObject.getBoolean(str));
        }
        if (obj instanceof Float) {
            return Float.valueOf((float) jSONObject.getDouble(str));
        }
        if (obj instanceof Double) {
            return Double.valueOf(jSONObject.getDouble(str));
        }
        if (obj instanceof Integer) {
            return Integer.valueOf(jSONObject.getInt(str));
        }
        if (obj instanceof Long) {
            return Long.valueOf(jSONObject.getLong(str));
        }
        if (obj instanceof String) {
            return jSONObject.getString(str);
        }
        throw new RuntimeException("SDK Error: unknown value type: " + obj.getClass());
    }
}
