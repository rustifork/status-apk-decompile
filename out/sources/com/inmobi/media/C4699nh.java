package com.inmobi.media;

import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import io.ktor.sse.ServerSentEventKt;
import java.lang.ref.WeakReference;
import java.net.URI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.nh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4699nh implements InterfaceC4728oh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC4613kh f6597a;
    public final Oj b;
    public final String c;
    public final AtomicBoolean d;

    public C4699nh(InterfaceC4613kh interfaceC4613kh, Oj oj) {
        this.f6597a = interfaceC4613kh;
        this.b = oj;
        String id = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(id, "toString(...)");
        this.c = id;
        this.d = new AtomicBoolean(false);
        C4691n9 c4691n9 = (C4691n9) Zg.c.getValue();
        c4691n9.getClass();
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(this, "listener");
        c4691n9.b.put(id, new WeakReference(this));
        Iterator it = c4691n9.b.entrySet().iterator();
        while (it.hasNext()) {
            Object next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            if (((WeakReference) ((Map.Entry) next).getValue()).get() == null) {
                it.remove();
            }
        }
        Q5 q5 = (Q5) Zg.d.getValue();
        q5.getClass();
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(this, "listener");
        q5.b.put(id, new WeakReference(this));
        Iterator it2 = q5.b.entrySet().iterator();
        while (it2.hasNext()) {
            Object next2 = it2.next();
            Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
            if (((WeakReference) ((Map.Entry) next2).getValue()).get() == null) {
                it2.remove();
            }
        }
    }

    public static Object a(Vg vg, C4671mh c4671mh) {
        String str = "resolvePing called with ping: " + vg;
        if (Intrinsics.areEqual(vg.e, "high")) {
            Object objC = ((C4691n9) Zg.c.getValue()).c(vg, c4671mh);
            if (objC != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                objC = Unit.INSTANCE;
            }
            return objC == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objC : Unit.INSTANCE;
        }
        Object objB = ((Q5) Zg.d.getValue()).b(vg, c4671mh);
        if (objB != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            objB = Unit.INSTANCE;
        }
        return objB == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objB : Unit.INSTANCE;
    }

    public final void b(String str) {
        try {
            Iterator it = a(str).iterator();
            while (it.hasNext()) {
                BuildersKt__Builders_commonKt.launch$default(AbstractC4664ma.e, null, null, new C4671mh(this, (Vg) it.next(), null), 3, null);
            }
        } catch (NoClassDefFoundError e) {
            Oj oj = this.b;
            if (oj != null) {
                oj.a(0, "unknown", (short) 2245);
            }
            String str2 = "Error processing pings: " + e.getMessage();
            Lazy lazy = Ba.f5784a;
            Ba.a(new C4570j3(e));
        } catch (JSONException e2) {
            Oj oj2 = this.b;
            if (oj2 != null) {
                oj2.a(0, "unknown", (short) 2243);
            }
            InterfaceC4613kh interfaceC4613kh = this.f6597a;
            if (interfaceC4613kh != null) {
                A6[] a6Arr = A6.f5759a;
                ((Aj) interfaceC4613kh).a("", -104, "Ping JSON is invalid", System.currentTimeMillis(), 0);
            }
            String str3 = "Error processing pings: " + e2.getMessage();
        } catch (Exception e3) {
            Oj oj3 = this.b;
            if (oj3 != null) {
                oj3.a(0, "unknown", (short) 2244);
            }
            String str4 = "Unexpected error processing pings: " + e3.getMessage();
            Lazy lazy2 = Ba.f5784a;
            U9.a(e3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final List a(String str) {
        JSONArray jSONArray = new JSONArray(str);
        if (jSONArray.length() == 0) {
            Oj oj = this.b;
            if (oj != null) {
                oj.a(0, "unknown", (short) 2253);
            }
            InterfaceC4613kh interfaceC4613kh = this.f6597a;
            if (interfaceC4613kh != null) {
                A6[] a6Arr = A6.f5759a;
                ((Aj) interfaceC4613kh).a("", -105, "Ping array is empty", System.currentTimeMillis(), 0);
            }
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject == null) {
                Oj oj2 = this.b;
                if (oj2 != null) {
                    oj2.a(0, "unknown", (short) 2254);
                }
            } else {
                String strOptString = jSONObjectOptJSONObject.optString("id");
                if (strOptString != null && !StringsKt.isBlank(strOptString)) {
                    String strOptString2 = jSONObjectOptJSONObject.optString("url");
                    if (a(strOptString, strOptString2)) {
                        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("headers");
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        if (jSONObjectOptJSONObject2 != null) {
                            Iterator<String> itKeys = jSONObjectOptJSONObject2.keys();
                            while (itKeys.hasNext()) {
                                String next = itKeys.next();
                                linkedHashMap.put(next, jSONObjectOptJSONObject2.optString(next, ""));
                            }
                        }
                        boolean zOptBoolean = jSONObjectOptJSONObject.optBoolean("allowRedirects", true);
                        String strOptString3 = jSONObjectOptJSONObject.optString(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, "normal");
                        boolean zOptBoolean2 = jSONObjectOptJSONObject.optBoolean("ackRequired", false);
                        Intrinsics.checkNotNull(strOptString2);
                        String str2 = strOptString3 == null ? "normal" : strOptString3;
                        String str3 = this.c;
                        Oj oj3 = this.b;
                        vg = new Vg(strOptString2, strOptString, linkedHashMap, zOptBoolean, str2, zOptBoolean2, 0, str3, System.currentTimeMillis(), null, oj3 != null ? oj3.f6079a : null, "idle");
                    }
                } else {
                    Intrinsics.checkNotNull(strOptString);
                    Oj oj4 = this.b;
                    if (oj4 != null) {
                        oj4.a(0, "unknown", (short) 2255);
                    }
                    InterfaceC4613kh interfaceC4613kh2 = this.f6597a;
                    if (interfaceC4613kh2 != null) {
                        A6[] a6Arr2 = A6.f5759a;
                        ((Aj) interfaceC4613kh2).a(strOptString, -101, "Ping ID is missing", System.currentTimeMillis(), 0);
                    }
                }
            }
            if (vg != null) {
                arrayList.add(vg);
            }
        }
        return arrayList;
    }

    public final boolean a(String str, String str2) {
        String host;
        if (str2 != null && !StringsKt.isBlank(str2)) {
            try {
                URI uri = new URI(str2);
                if ((Intrinsics.areEqual(uri.getScheme(), "http") || Intrinsics.areEqual(uri.getScheme(), "https")) && (host = uri.getHost()) != null) {
                    if (!StringsKt.isBlank(host)) {
                        return true;
                    }
                }
            } catch (Exception unused) {
            }
            Oj oj = this.b;
            if (oj != null) {
                oj.a(0, "unknown", (short) 2256);
            }
            InterfaceC4613kh interfaceC4613kh = this.f6597a;
            if (interfaceC4613kh != null) {
                A6[] a6Arr = A6.f5759a;
                ((Aj) interfaceC4613kh).a(str, -102, "Ping url is invalid", System.currentTimeMillis(), 0);
            }
            String str3 = "Invalid URL: " + str2 + " for ping ID: " + str;
            return false;
        }
        Oj oj2 = this.b;
        if (oj2 != null) {
            oj2.a(0, "unknown", (short) 2252);
        }
        InterfaceC4613kh interfaceC4613kh2 = this.f6597a;
        if (interfaceC4613kh2 != null) {
            A6[] a6Arr2 = A6.f5759a;
            ((Aj) interfaceC4613kh2).a(str, -103, "Ping URL is missing", System.currentTimeMillis(), 0);
        }
        String str4 = "Ping URL is null or empty for ping ID: " + str;
        return false;
    }

    public final void a(Vg ping, int i, long j) {
        Intrinsics.checkNotNullParameter(ping, "ping");
        if (this.d.get()) {
            return;
        }
        String str = "Ping resolved: " + ping.f6230a + ", Status Code: " + i + ", Priority: " + ping.e + " Retry Count: " + ping.g;
        if (Intrinsics.areEqual("high", ping.e) && ping.f) {
            String str2 = "Notifying pingAckListener about success for ping: " + ping.b;
            InterfaceC4613kh interfaceC4613kh = this.f6597a;
            if (interfaceC4613kh != null) {
                ((Aj) interfaceC4613kh).a(ping.b, i, null, j, ping.g);
            }
        }
        String str3 = ping.e;
        long jCurrentTimeMillis = System.currentTimeMillis() - ping.i;
        int i2 = ping.g;
        Oj oj = this.b;
        if (oj != null) {
            oj.a(i2, jCurrentTimeMillis, str3);
        }
    }

    public final void a(Vg ping, int i, String str, int i2, long j, short s) {
        Intrinsics.checkNotNullParameter(ping, "ping");
        if (this.d.get()) {
            return;
        }
        String str2 = "Ping resolution failed: " + ping.f6230a + ", Status Code: " + i + ", Error: " + str + ", Retry Count: " + i2;
        if (Intrinsics.areEqual("high", ping.e) && ping.f && ping.g < 1) {
            String str3 = "Notifying pingAckListener about failure for ping: " + ping.b;
            InterfaceC4613kh interfaceC4613kh = this.f6597a;
            if (interfaceC4613kh != null) {
                ((Aj) interfaceC4613kh).a(ping.b, i, str, j, ping.g);
            }
        } else {
            String str4 = "Not notifying pingAckListener about failure for ping: " + ping.b + ServerSentEventKt.SPACE + ping.g + ServerSentEventKt.SPACE + ping.f + ServerSentEventKt.SPACE + ping.e;
        }
        String str5 = ping.e;
        Oj oj = this.b;
        if (oj != null) {
            if (str5 == null) {
                str5 = "unknown";
            }
            oj.a(i2, str5, s);
        }
    }
}
