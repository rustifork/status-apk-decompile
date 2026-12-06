package com.inmobi.media;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import io.ktor.sse.ServerSentEventKt;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.ra, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC4805ra {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f6681a = new Object();
    public static final Object b = new Object();
    public static boolean c;
    public static boolean d;
    public static JSONObject e;
    public static JSONObject f;

    public static final void a(JSONObject jSONObject) {
        synchronized (b) {
            String str = "setPublisherProvidedUnifiedId " + f + ServerSentEventKt.SPACE + jSONObject;
            f = jSONObject;
            d = true;
            Context context = AbstractC4674mk.f6581a;
            if (context != null) {
                ConcurrentHashMap concurrentHashMap = Db.b;
                Db dbA = Cb.a(context, "unified_id_info_store");
                JSONObject jSONObject2 = f;
                if (jSONObject2 == null) {
                    dbA.a("publisher_provided_unified_id");
                } else {
                    dbA.a("publisher_provided_unified_id", String.valueOf(jSONObject2), false);
                    Unit unit = Unit.INSTANCE;
                }
            }
        }
    }

    public static final JSONObject b() {
        synchronized (f6681a) {
            if (c) {
                return e;
            }
            c = true;
            Context context = AbstractC4674mk.f6581a;
            if (context != null) {
                ConcurrentHashMap concurrentHashMap = Db.b;
                Db dbA = Cb.a(context, "unified_id_info_store");
                Intrinsics.checkNotNullParameter("ufids", "key");
                String string = dbA.f5821a.getString("ufids", null);
                if (string != null) {
                    try {
                        e = new JSONObject(string);
                    } catch (JSONException e2) {
                        String str = "Exception caught in getUnifiedIds : " + e2.getMessage();
                    }
                    return e;
                }
            }
            return null;
        }
    }

    public static final JSONObject a() {
        synchronized (b) {
            if (d) {
                String str = "publisherProvidedUnifiedIdInitialised initialised " + f;
                return f;
            }
            d = true;
            Context context = AbstractC4674mk.f6581a;
            String string = null;
            if (context != null) {
                ConcurrentHashMap concurrentHashMap = Db.b;
                Db dbA = Cb.a(context, "unified_id_info_store");
                Intrinsics.checkNotNullParameter("publisher_provided_unified_id", "key");
                string = dbA.f5821a.getString("publisher_provided_unified_id", null);
            }
            try {
                f = new JSONObject(string);
            } catch (NullPointerException e2) {
                String str2 = "Exception caught in getPublisherProvidedUnifiedIds : " + e2.getMessage();
            } catch (JSONException e3) {
                String str3 = "Exception caught in getPublisherProvidedUnifiedIds : " + e3.getMessage();
            }
            String str4 = "publisherProvidedUnifiedIdInitialised after initialising " + f;
            return f;
        }
    }

    public static final void b(JSONObject jSONObject) {
        synchronized (f6681a) {
            e = jSONObject;
            c = true;
            Context context = AbstractC4674mk.f6581a;
            if (context != null) {
                ConcurrentHashMap concurrentHashMap = Db.b;
                Db dbA = Cb.a(context, "unified_id_info_store");
                JSONObject jSONObject2 = e;
                if (jSONObject2 == null) {
                    dbA.a("ufids");
                } else {
                    dbA.a("ufids", String.valueOf(jSONObject2), false);
                }
                SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(context).edit();
                JSONObject jSONObject3 = e;
                if (jSONObject3 == null) {
                    editorEdit.remove("InMobi_unifiedId");
                } else {
                    editorEdit.putString("InMobi_unifiedId", String.valueOf(jSONObject3));
                }
                editorEdit.apply();
            }
        }
    }
}
