package com.apm.insight.b;

import android.content.Context;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.credentials.exceptions.publickeycredential.DomExceptionUtils;
import com.apm.insight.CrashType;
import com.apm.insight.ICrashCallback;
import com.apm.insight.Npth;
import com.apm.insight.entity.Header;
import com.apm.insight.entity.b;
import com.apm.insight.l.c;
import com.apm.insight.l.m;
import com.apm.insight.nativecrash.NativeImpl;
import com.apm.insight.runtime.l;
import com.apm.insight.runtime.n;
import com.facebook.hermes.intl.Constants;
import com.mbridge.msdk.MBridgeConstans;
import com.unity3d.services.UnityAdsConstants;
import java.io.File;
import java.io.IOException;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ANRManager.java */
/* JADX INFO: loaded from: classes7.dex */
public final class b {
    private static volatile boolean z = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c f4488a;
    private final Context b;
    private volatile boolean c;
    private JSONObject g;
    private JSONObject h;
    private JSONArray m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private JSONObject f4489n;
    private JSONArray q;
    private JSONArray r;
    private JSONObject s;
    private boolean t;
    private volatile boolean v;
    private long d = -1;
    private File e = null;
    private boolean f = true;
    private String i = "unknown";
    private String j = "unknown";
    private String k = "unknown";
    private String l = "npth_inner_default";
    private int o = 0;
    private long p = -1;
    private final Object u = new Object();
    private long w = -1;
    private long x = 0;
    private final Runnable y = new Runnable() { // from class: com.apm.insight.b.b.1
        @Override // java.lang.Runnable
        public final void run() {
            try {
                b.this.g();
            } catch (Throwable th) {
                com.apm.insight.c.a();
                com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
            }
        }
    };
    private int A = 0;
    private List<Pattern> B = null;
    private Pattern C = null;
    private File D = null;

    public b(Context context) {
        this.b = context;
    }

    public final void a() {
        if (this.c) {
            return;
        }
        this.f4488a = new c(this);
        this.d = com.apm.insight.e.j();
        this.c = true;
    }

    public final void b() {
        if (this.c) {
            this.c = false;
            c cVar = this.f4488a;
            if (cVar != null) {
                cVar.b();
            }
            this.f4488a = null;
        }
    }

    public final void c() {
        c cVar = this.f4488a;
        if (cVar != null) {
            cVar.a();
        }
    }

    public final void d() {
        synchronized (this.u) {
        }
        this.y.run();
    }

    public final void e() {
        if (NativeImpl.h()) {
            try {
                com.apm.insight.l.f.a(i(), String.valueOf(this.A + 1), false);
            } catch (Throwable th) {
                com.apm.insight.c.a();
                com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
            }
        }
        this.w = SystemClock.uptimeMillis();
        this.v = true;
    }

    public final void f() {
        File fileI = i();
        try {
            int iIntValue = Integer.decode(com.apm.insight.l.f.a(fileI.getAbsolutePath(), "\n")).intValue();
            this.A = iIntValue;
            if (iIntValue >= 2) {
                NativeImpl.a(false);
            } else {
                NativeImpl.a(true);
            }
        } catch (IOException unused) {
            NativeImpl.a(true);
        } catch (Throwable unused2) {
            com.apm.insight.l.f.a(fileI);
        }
    }

    private boolean a(long j) {
        if (this.v) {
            this.v = false;
            b(j);
        }
        return false;
    }

    private static boolean h() {
        boolean zA = com.apm.insight.l.a.a();
        boolean z2 = !zA;
        if (zA || com.apm.insight.runtime.a.b.d().e() > 2000) {
            return z2;
        }
        return false;
    }

    private void b(long j) {
        if (this.x != this.w) {
            try {
                this.p = System.currentTimeMillis();
                if (com.apm.insight.e.x()) {
                    this.r = f.b().b();
                    this.q = j.a(j);
                    this.h = f.b().a(j).a();
                }
                JSONObject jSONObject = new JSONObject();
                this.s = jSONObject;
                com.apm.insight.l.a.a(this.b, jSONObject);
                this.t = h();
                this.f = !Npth.hasCrash();
            } catch (Throwable unused) {
            }
            try {
                this.d = this.p;
                String strB = com.apm.insight.l.j.b();
                File file = new File(new File(com.apm.insight.l.j.f(this.b), strB), "trace_" + com.apm.insight.l.a.c(this.b).replace(AbstractJsonLexerKt.COLON, '_') + ".txt");
                file.getParentFile().mkdirs();
                com.apm.insight.l.f.a(file, com.apm.insight.l.b.a().format(new Date(System.currentTimeMillis())) + "\n", false);
                n.a("anr_trace", strB);
                NativeImpl.i(file.getAbsolutePath());
                try {
                    JSONArray jSONArrayA = com.apm.insight.l.f.a(file.getAbsolutePath());
                    this.m = jSONArrayA;
                    a(jSONArrayA);
                } catch (IOException unused2) {
                } catch (Throwable th) {
                    com.apm.insight.c.a();
                    com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
                }
                if (this.g == null) {
                    this.g = d.a();
                }
            } catch (Throwable th2) {
                com.apm.insight.c.a();
                com.apm.insight.runtime.j.a(th2, "NPTH_CATCH");
            }
            com.apm.insight.a.d();
        } else {
            try {
                this.d = this.p;
                String strB2 = com.apm.insight.l.j.b();
                File file2 = new File(new File(com.apm.insight.l.j.f(this.b), strB2), "trace" + com.apm.insight.l.a.c(this.b).replace(AbstractJsonLexerKt.COLON, '_') + ".txt");
                file2.getParentFile().mkdirs();
                com.apm.insight.l.f.a(file2, com.apm.insight.l.b.a().format(new Date(System.currentTimeMillis())) + "\n", false);
                n.a("anr_trace", strB2);
                NativeImpl.i(file2.getAbsolutePath());
                try {
                    JSONArray jSONArrayA2 = com.apm.insight.l.f.a(file2.getAbsolutePath());
                    this.m = jSONArrayA2;
                    a(jSONArrayA2);
                } catch (IOException unused3) {
                } catch (Throwable th3) {
                    com.apm.insight.c.a();
                    com.apm.insight.runtime.j.a(th3, "NPTH_CATCH");
                }
                if (this.g == null) {
                    this.g = d.a();
                }
            } catch (Throwable th4) {
                com.apm.insight.c.a();
                com.apm.insight.runtime.j.a(th4, "NPTH_CATCH");
            }
        }
        long j2 = this.w;
        this.x = j2;
        this.w = -1L;
        if (j2 == -1) {
            this.x = (-1) - 1;
        }
    }

    private void a(JSONArray jSONArray) {
        int[] iArrB;
        int[] iArrB2;
        if (jSONArray == null) {
            return;
        }
        this.g = null;
        this.f4489n = null;
        this.o = 0;
        JSONArray jSONArray2 = new JSONArray();
        JSONArray jSONArray3 = new JSONArray();
        JSONArray jSONArray4 = new JSONArray();
        this.i = "unknown";
        this.j = "unknown";
        this.k = "unknown";
        int[] iArr = new int[3];
        iArr[0] = 0;
        iArr[1] = 0;
        int i = 2;
        iArr[2] = 0;
        JSONArray jSONArray5 = jSONArray4;
        String strTrim = null;
        boolean z2 = false;
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            String strOptString = jSONArray.optString(i2);
            int i3 = i;
            if (TextUtils.isEmpty(strOptString)) {
                if (jSONArray5.length() > 0 && !TextUtils.isEmpty(strTrim)) {
                    if (this.g == null && "main".equals(strTrim)) {
                        this.g = c(jSONArray5);
                    } else {
                        jSONArray2.put(a(strTrim, jSONArray5));
                    }
                    try {
                        if (!"main".equals(strTrim)) {
                            strTrim = strTrim.substring(0, strTrim.indexOf(40)).trim();
                        }
                    } catch (Throwable unused) {
                    }
                    String str = strTrim;
                    if (!a(str)) {
                        try {
                            iArrB2 = b(jSONArray5);
                        } catch (IllegalArgumentException e) {
                            com.apm.insight.c.a();
                            com.apm.insight.runtime.j.a(e, "NPTH_CATCH");
                            iArrB2 = null;
                        } catch (Throwable unused2) {
                            iArrB2 = null;
                        }
                        if (iArrB2 != null) {
                            int i4 = iArrB2[0];
                            if (i4 > iArr[0]) {
                                iArr[0] = i4;
                                this.i = str;
                            }
                            int i5 = iArrB2[1];
                            if (i5 > iArr[1]) {
                                iArr[1] = i5;
                                this.j = str;
                            }
                            int i6 = iArrB2[i3];
                            if (i6 > iArr[i3]) {
                                iArr[i3] = i6;
                                this.k = str;
                            }
                        }
                    }
                }
                if (jSONArray5.length() > 0) {
                    jSONArray5 = new JSONArray();
                }
                i = i3;
                strTrim = null;
            } else if (!z2) {
                i = i3;
                if (strOptString.startsWith("DALVIK THREADS") || strOptString.startsWith("suspend") || strOptString.startsWith("\"")) {
                    z2 = true;
                }
                jSONArray3.put(strOptString);
            } else if (!z2) {
                i = i3;
            } else if (strOptString.contains(" prio=")) {
                if (jSONArray5.length() > 0 && !TextUtils.isEmpty(strTrim)) {
                    if (this.g == null && "main".equals(strTrim)) {
                        this.g = c(jSONArray5);
                    } else {
                        jSONArray2.put(a(strTrim, jSONArray5));
                    }
                    try {
                        if (!"main".equals(strTrim)) {
                            strTrim = strTrim.substring(0, strTrim.indexOf(40)).trim();
                        }
                    } catch (Throwable unused3) {
                    }
                    String str2 = strTrim;
                    if (!a(str2)) {
                        try {
                            iArrB = b(jSONArray5);
                        } catch (IllegalArgumentException e2) {
                            com.apm.insight.c.a();
                            com.apm.insight.runtime.j.a(e2, "NPTH_CATCH");
                            iArrB = null;
                        } catch (Throwable unused4) {
                            iArrB = null;
                        }
                        if (iArrB != null) {
                            int i7 = iArrB[0];
                            if (i7 > iArr[0]) {
                                iArr[0] = i7;
                                this.i = str2;
                            }
                            int i8 = iArrB[1];
                            if (i8 > iArr[1]) {
                                iArr[1] = i8;
                                this.j = str2;
                            }
                            int i9 = iArrB[i3];
                            if (i9 > iArr[i3]) {
                                iArr[i3] = i9;
                                this.k = str2;
                            }
                        }
                    }
                }
                String strSubstring = strOptString.substring(1, strOptString.indexOf(34, 1));
                if ("main".equals(strSubstring)) {
                    i = i3;
                    strTrim = strSubstring;
                } else {
                    i = i3;
                    strTrim = strSubstring + "  (" + strOptString.substring(strOptString.indexOf(34, i) + 1) + " )";
                }
                if (jSONArray5.length() > 0) {
                    jSONArray5 = new JSONArray();
                }
                jSONArray5.put(strOptString);
            } else {
                i = i3;
                if (TextUtils.isEmpty(strTrim)) {
                    jSONArray3.put(strOptString);
                } else {
                    jSONArray5.put(strOptString);
                }
            }
        }
        if (jSONArray2.length() > 0) {
            this.m = jSONArray3;
            try {
                JSONObject jSONObject = new JSONObject();
                this.f4489n = jSONObject;
                jSONObject.put("thread_all_count", jSONArray2.length());
                this.f4489n.put("thread_stacks", jSONArray2);
            } catch (JSONException e3) {
                e3.printStackTrace();
            }
        }
    }

    private boolean a(String str) {
        if (this.B == null) {
            JSONArray jSONArrayB = com.apm.insight.runtime.a.b();
            if (jSONArrayB != null) {
                this.B = new LinkedList();
                this.l = jSONArrayB.optString(0);
                for (int i = 1; i < jSONArrayB.length(); i++) {
                    try {
                        this.B.add(Pattern.compile(jSONArrayB.optString(i)));
                    } catch (Throwable unused) {
                    }
                }
            }
            if (this.B == null) {
                LinkedList linkedList = new LinkedList();
                this.B = linkedList;
                linkedList.add(Pattern.compile("^main$"));
                this.B.add(Pattern.compile("^default_npth_thread$"));
                this.B.add(Pattern.compile("^RenderThread$"));
                this.B.add(Pattern.compile("^Jit thread pool worker thread.*$"));
            }
        }
        Iterator<Pattern> it = this.B.iterator();
        while (it.hasNext()) {
            if (it.next().matcher(str).matches()) {
                return true;
            }
        }
        return false;
    }

    private int[] b(JSONArray jSONArray) throws IllegalArgumentException {
        for (int i = 0; i < jSONArray.length(); i++) {
            String strOptString = jSONArray.optString(i);
            int iIndexOf = (strOptString == null || strOptString.isEmpty()) ? -1 : strOptString.indexOf("utm=");
            if (iIndexOf > 0) {
                if (this.C == null) {
                    this.C = Pattern.compile("[^0-9]+");
                }
                String[] strArrSplit = this.C.split(strOptString.substring(iIndexOf));
                if (strArrSplit == null || strArrSplit.length < 2) {
                    return null;
                }
                int iIntValue = Integer.decode(strArrSplit[1]).intValue();
                int iIntValue2 = Integer.decode(strArrSplit[2]).intValue();
                return new int[]{iIntValue, iIntValue2, iIntValue + iIntValue2};
            }
        }
        return null;
    }

    private JSONObject c(JSONArray jSONArray) {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArrayB = com.apm.insight.a.b(jSONArray);
        if (jSONArrayB.length() != jSONArray.length()) {
            this.o++;
        }
        try {
            jSONObject.put("thread_number", 1);
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < jSONArrayB.length(); i++) {
                sb.append(jSONArrayB.getString(i)).append('\n');
            }
            jSONObject.put("mainStackFromTrace", sb.toString());
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    private JSONObject a(String str, JSONArray jSONArray) {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArrayB = com.apm.insight.a.b(jSONArray);
        if (jSONArrayB.length() != jSONArray.length()) {
            this.o++;
        }
        try {
            jSONObject.put("thread_name", str);
            jSONObject.put("thread_stack", jSONArrayB);
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    private File i() {
        if (this.D == null) {
            this.D = new File(this.b.getFilesDir(), "has_anr_signal_" + com.apm.insight.l.a.c(this.b).replaceAll(":", "_"));
        }
        return this.D;
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x0205, code lost:
    
        r12 = "softirq";
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0208, code lost:
    
        if (r8 != 0) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x020a, code lost:
    
        r27 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x020d, code lost:
    
        if (r8 != 1) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0210, code lost:
    
        if (r8 != 2) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0213, code lost:
    
        if (r8 != 3) goto L110;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0216, code lost:
    
        if (r8 != 4) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0218, code lost:
    
        r28 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x021b, code lost:
    
        if (r8 != 5) goto L137;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x021f, code lost:
    
        r28 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0222, code lost:
    
        r28 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0225, code lost:
    
        r28 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x0228, code lost:
    
        r28 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x022b, code lost:
    
        r27 = r4;
        r28 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x0238, code lost:
    
        if ("user".equalsIgnoreCase(r27[r10]) != false) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x023a, code lost:
    
        r12 = "user";
        r8 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x0247, code lost:
    
        if ("kernel".equalsIgnoreCase(r27[r10]) != false) goto L124;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x0249, code lost:
    
        r12 = "kernel";
        r8 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x0254, code lost:
    
        if ("iowait".equalsIgnoreCase(r27[r10]) == false) goto L128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x0256, code lost:
    
        r12 = "iowait";
        r8 = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x0262, code lost:
    
        if ("irq".equalsIgnoreCase(r27[r10]) == false) goto L131;
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x0264, code lost:
    
        r12 = "irq";
        r8 = 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x026e, code lost:
    
        if ("softirq".equalsIgnoreCase(r27[r10]) == false) goto L134;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x0270, code lost:
    
        r8 = 5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x0278, code lost:
    
        if ("softirq".equalsIgnoreCase(r27[r10]) != false) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x027a, code lost:
    
        r8 = 6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x027d, code lost:
    
        r8 = r28;
        r12 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x0280, code lost:
    
        if (r12 != null) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x0284, code lost:
    
        r4 = java.lang.Float.valueOf(r27[r10 - 1].replace(r3, "")).floatValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x0292, code lost:
    
        r26 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x0294, code lost:
    
        r3 = r5 + r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x02a5, code lost:
    
        if (r0 == r6) goto L144;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x02a8, code lost:
    
        r4 = r4 / com.apm.insight.l.d.d();
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x02b1, code lost:
    
        r0.put(r3, java.lang.Float.valueOf(r4));
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x02b9, code lost:
    
        r26 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x02bb, code lost:
    
        r0.put(r5 + r12, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x02d0, code lost:
    
        r26 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x02d3, code lost:
    
        if (r8 >= 6) goto L237;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x02d5, code lost:
    
        r10 = r10 + 3;
        r3 = r26;
        r4 = r27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01b0, code lost:
    
        r10 = java.lang.Float.valueOf(r4[r8].replace("%", "")).floatValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01be, code lost:
    
        r24 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x01c0, code lost:
    
        r8 = r5 + "total";
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x01d1, code lost:
    
        if (r0 != r6) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x01d4, code lost:
    
        r10 = r10 / com.apm.insight.l.d.d();
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x01dd, code lost:
    
        r0.put(r8, java.lang.Float.valueOf(r10));
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01e5, code lost:
    
        r24 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x01e7, code lost:
    
        r0.put(r5 + "total", r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x01fb, code lost:
    
        r10 = r24 + 3;
        r24 = r12;
        r8 = 0;
     */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x025a A[PHI: r27 r28
      0x025a: PHI (r27v3 java.lang.String[]) = (r27v2 java.lang.String[]), (r27v8 java.lang.String[]) binds: [B:126:0x0254, B:116:0x0222] A[DONT_GENERATE, DONT_INLINE]
      0x025a: PHI (r28v3 char) = (r28v2 char), (r28v10 char) binds: [B:126:0x0254, B:116:0x0222] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0268 A[PHI: r27 r28
      0x0268: PHI (r27v4 java.lang.String[]) = (r27v3 java.lang.String[]), (r27v8 java.lang.String[]) binds: [B:129:0x0262, B:115:0x021f] A[DONT_GENERATE, DONT_INLINE]
      0x0268: PHI (r28v4 char) = (r28v3 char), (r28v11 char) binds: [B:129:0x0262, B:115:0x021f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0272 A[PHI: r27 r28
      0x0272: PHI (r27v7 java.lang.String[]) = (r27v4 java.lang.String[]), (r27v8 java.lang.String[]) binds: [B:132:0x026e, B:113:0x021b] A[DONT_GENERATE, DONT_INLINE]
      0x0272: PHI (r28v7 char) = (r28v4 char), (r28v12 char) binds: [B:132:0x026e, B:113:0x021b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02d5 A[LOOP:2: B:100:0x0202->B:153:0x02d5, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:182:0x037c  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x03b5  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x041b A[EDGE_INSN: B:233:0x041b->B:208:0x041b BREAK  A[LOOP:0: B:3:0x0048->B:206:0x0408], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0408 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:237:0x02e1 A[EDGE_INSN: B:237:0x02e1->B:155:0x02e1 BREAK  A[LOOP:2: B:100:0x0202->B:153:0x02d5], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void a(String str, JSONObject jSONObject) throws JSONException {
        HashMap map;
        HashMap map2;
        String[] strArr;
        float[] fArr;
        int i;
        char c;
        String str2;
        char c2;
        boolean z2;
        String str3;
        String str4;
        String strTrim;
        String string;
        HashMap map3;
        int i2;
        b bVar = this;
        SystemClock.uptimeMillis();
        String[] strArrSplit = str.split("\n");
        int i3 = 0;
        Float fValueOf = Float.valueOf(-1.0f);
        float[] fArr2 = {-1.0f, -1.0f, -1.0f};
        HashMap map4 = new HashMap();
        HashMap map5 = new HashMap();
        HashMap map6 = new HashMap();
        HashMap map7 = new HashMap();
        HashMap map8 = new HashMap();
        int length = strArrSplit.length;
        char c3 = 0;
        boolean z3 = false;
        String strTrim2 = "unknown";
        String str5 = strTrim2;
        while (true) {
            if (i3 >= length) {
                map = map5;
                map2 = map7;
                break;
            }
            String strTrim3 = strArrSplit[i3];
            if (TextUtils.isEmpty(strTrim3)) {
                strArr = strArrSplit;
                fArr = fArr2;
                i = i3;
                map = map5;
                map2 = map7;
            } else {
                strArr = strArrSplit;
                fArr = fArr2;
                if (c3 == 0) {
                    c = c3;
                    i = i3;
                    map = map5;
                    map2 = map7;
                    str2 = strTrim2;
                    String strTrim4 = strTrim3.trim();
                    if (strTrim4.startsWith("tag:")) {
                        strTrim2 = strTrim4.replace("tag:", "").trim();
                        c2 = 4;
                        c3 = 1;
                        if (c3 < c2) {
                        }
                    }
                    strTrim2 = str2;
                    c3 = c;
                } else if (c3 == 1) {
                    c = c3;
                    i = i3;
                    map = map5;
                    map2 = map7;
                    strTrim3 = strTrim3.trim();
                    String lowerCase = strTrim3.toLowerCase();
                    if (lowerCase.startsWith("shortmsg")) {
                        strTrim3.substring(strTrim3.indexOf(58));
                        z2 = false;
                    } else if (lowerCase.startsWith("reason:")) {
                        strTrim3.substring(strTrim3.indexOf(58));
                        z2 = true;
                    } else {
                        str2 = strTrim2;
                        if (lowerCase.contains("appfreeze")) {
                            str5 = "AppFreeze";
                            c3 = '\n';
                            strTrim2 = str2;
                        }
                        strTrim2 = str2;
                        c3 = c;
                    }
                    if (lowerCase.contains("input dispatch")) {
                        str4 = "Input dispatching timed out";
                    } else if (lowerCase.contains("broadcast of intent")) {
                        str4 = "Broadcast of Intent";
                    } else if (lowerCase.contains("executing service")) {
                        str3 = strTrim2;
                        if (!"null".equalsIgnoreCase(str3)) {
                            str5 = "executing service";
                            strTrim2 = str3;
                            if (z2) {
                            }
                            strTrim = strTrim3.trim();
                            if (strTrim.startsWith("Load:")) {
                            }
                        } else {
                            strTrim2 = strTrim3.substring(strTrim3.indexOf("service ") + 8).trim();
                            str5 = "executing service";
                            if (z2) {
                                c2 = 4;
                                c3 = 2;
                                if (c3 < c2) {
                                }
                            }
                            strTrim = strTrim3.trim();
                            if (strTrim.startsWith("Load:")) {
                            }
                        }
                    } else {
                        str3 = strTrim2;
                        if (lowerCase.contains("service.startforeground")) {
                            str5 = "not call Service.startForeground";
                            strTrim2 = str3;
                            if (z2) {
                            }
                            strTrim = strTrim3.trim();
                            if (strTrim.startsWith("Load:")) {
                            }
                        } else {
                            strTrim2 = str3;
                            str5 = "unknown";
                            if (z2) {
                            }
                            strTrim = strTrim3.trim();
                            if (strTrim.startsWith("Load:")) {
                            }
                        }
                    }
                    str5 = str4;
                    if (z2) {
                    }
                    strTrim = strTrim3.trim();
                    if (strTrim.startsWith("Load:")) {
                    }
                } else if (c3 != 2) {
                    if (c3 != 3) {
                        c = c3;
                        i = i3;
                        map = map5;
                        map2 = map7;
                        str2 = strTrim2;
                    } else {
                        String[] strArrSplit2 = strTrim3.split("\\s");
                        c = c3;
                        i = i3;
                        if (strArrSplit2.length >= 2) {
                            if ("CPU".equalsIgnoreCase(strArrSplit2[0]) && Constants.COLLATION_OPTION_USAGE.equalsIgnoreCase(strArrSplit2[1])) {
                                if (strTrim3.contains("ago")) {
                                    z3 = true;
                                }
                                if (map4.isEmpty() && map5.isEmpty() && map6.isEmpty() && map8.isEmpty() && map7.isEmpty()) {
                                    map = map5;
                                    map2 = map7;
                                    c3 = c;
                                    c2 = 4;
                                }
                                if (c3 < c2) {
                                    break;
                                }
                            } else if (map4.isEmpty() || map5.isEmpty() || map6.isEmpty() || map8.isEmpty() || map7.isEmpty()) {
                                if (map4.isEmpty() && strArrSplit2[1].equalsIgnoreCase("TOTAL:")) {
                                    string = "";
                                    map3 = map4;
                                } else if (strTrim3.contains(bVar.b.getPackageName())) {
                                    int i4 = 0;
                                    string = "";
                                    while (i4 < strArrSplit2.length) {
                                        int i5 = i4;
                                        if (strArrSplit2[i4].contains(bVar.b.getPackageName())) {
                                            StringBuilder sb = new StringBuilder();
                                            String str6 = strArrSplit2[i5];
                                            string = sb.append(str6.substring(str6.indexOf(47) + 1, strArrSplit2[i5].length() - 1)).append('_').toString();
                                        }
                                        i4 = i5 + 1;
                                        bVar = this;
                                    }
                                    map3 = map6;
                                } else if (map5.isEmpty() && strTrim3.contains("system_server:")) {
                                    string = "";
                                    map3 = map5;
                                } else if (map8.isEmpty() && strTrim3.contains("kswapd")) {
                                    string = "";
                                    map3 = map8;
                                } else if (!map7.isEmpty() || !strTrim3.contains("dex2oat")) {
                                    string = "";
                                    map3 = null;
                                } else {
                                    string = "";
                                    map3 = map7;
                                }
                                if (map3 != null) {
                                    int i6 = 0;
                                    while (true) {
                                        String str7 = strArrSplit2[i6];
                                        int i7 = i6;
                                        String str8 = "%";
                                        if (str7.contains("%")) {
                                            map = map5;
                                            i2 = i7;
                                            break;
                                        } else {
                                            i2 = i7 + 1;
                                            map = map5;
                                            if (i2 < strArrSplit2.length) {
                                                i6 = i2;
                                                map5 = map;
                                            }
                                        }
                                    }
                                }
                                str2 = strTrim2;
                            }
                            map = map5;
                            map2 = map7;
                            c2 = 4;
                            c3 = 4;
                            if (c3 < c2) {
                            }
                        }
                        map = map5;
                        map2 = map7;
                        str2 = strTrim2;
                    }
                    strTrim2 = str2;
                    c3 = c;
                } else {
                    c = c3;
                    i = i3;
                    map = map5;
                    map2 = map7;
                    strTrim = strTrim3.trim();
                    if (strTrim.startsWith("Load:")) {
                        c3 = c;
                    } else {
                        String[] strArrSplit3 = strTrim.replace("Load:", "").trim().split(DomExceptionUtils.SEPARATOR);
                        if (3 == strArrSplit3.length) {
                            for (int i8 = 0; i8 < strArrSplit3.length; i8++) {
                                fArr[i8] = Float.valueOf(strArrSplit3[i8]).floatValue();
                            }
                        }
                        c3 = 3;
                    }
                }
                c2 = 4;
                if (c3 < c2) {
                }
            }
            i3 = i + 1;
            bVar = this;
            strArrSplit = strArr;
            fArr2 = fArr;
            map7 = map2;
            map5 = map;
        }
        jSONObject.put("anr_tag", strTrim2);
        jSONObject.put("anr_has_ago", String.valueOf(z3));
        jSONObject.put("anr_reason", str5);
        a(map6, jSONObject, MBridgeConstans.DYNAMIC_VIEW_WX_APP);
        a(map4, jSONObject, "total");
        if (map.isEmpty()) {
            jSONObject.put("npth_anr_systemserver_total", "not found");
        } else {
            jSONObject.put("npth_anr_systemserver_total", b(c.AnonymousClass1.a(map).floatValue()));
        }
        if (map8.isEmpty()) {
            jSONObject.put("npth_anr_kswapd_total", "not found");
        } else {
            jSONObject.put("npth_anr_kswapd_total", b(c.AnonymousClass1.a(map8).floatValue()));
        }
        if (map2.isEmpty()) {
            jSONObject.put("npth_anr_dex2oat_total", "not found");
        } else {
            jSONObject.put("npth_anr_dex2oat_total", b(c.AnonymousClass1.a(map2).floatValue()));
        }
    }

    private static void a(HashMap<String, Float> map, JSONObject jSONObject, String str) throws JSONException {
        String strConcat = "npth_anr_".concat(String.valueOf(str));
        if (map.isEmpty()) {
            jSONObject.put(strConcat + "_total", "not found");
            return;
        }
        float fFloatValue = 0.0f;
        float fFloatValue2 = 0.0f;
        float fFloatValue3 = 0.0f;
        float fFloatValue4 = 0.0f;
        float fFloatValue5 = 0.0f;
        for (Map.Entry<String, Float> entry : map.entrySet()) {
            String key = entry.getKey();
            if (key.endsWith("user")) {
                fFloatValue += entry.getValue().floatValue();
            } else if (key.endsWith("kernel")) {
                fFloatValue2 += entry.getValue().floatValue();
            } else if (key.endsWith("iowait")) {
                fFloatValue3 += entry.getValue().floatValue();
            } else if (key.endsWith("irq")) {
                fFloatValue4 += entry.getValue().floatValue();
            } else if (key.endsWith("softirq")) {
                fFloatValue5 += entry.getValue().floatValue();
            }
        }
        float f = fFloatValue + fFloatValue2 + fFloatValue3 + fFloatValue4 + fFloatValue5;
        jSONObject.put(strConcat + "_total", b(f));
        jSONObject.put(strConcat + "_kernel_user_ratio", a(fFloatValue2, f));
        jSONObject.put(strConcat + "_iowait_user_ratio", a(fFloatValue3, f));
    }

    private static String a(float f, float f2) {
        if (f2 > 0.0f) {
            return a(f / f2);
        }
        return f > 0.0f ? "100%" : "0%";
    }

    private static String a(float f) {
        if (f <= 0.0f) {
            return "0%";
        }
        if (f <= 0.1f) {
            return "0% - 10%";
        }
        if (f <= 0.3f) {
            return "10% - 30%";
        }
        if (f <= 0.6f) {
            return "30% - 60%";
        }
        if (f <= 0.9f) {
            return "60% - 90%";
        }
        return "90% - 100%";
    }

    private static String b(float f) {
        return a(f / 100.0f);
    }

    private static void b(String str, JSONArray jSONArray) {
        for (ICrashCallback iCrashCallback : l.a().e()) {
            try {
                if (iCrashCallback instanceof com.apm.insight.b) {
                    ((com.apm.insight.b) iCrashCallback).a(CrashType.ANR, str, (Thread) null, jSONArray);
                } else {
                    iCrashCallback.onCrash(CrashType.ANR, str, null);
                }
            } catch (Throwable th) {
                com.apm.insight.c.a();
                com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    final boolean g() {
        boolean z2;
        int i;
        String str;
        String str2;
        boolean z3;
        JSONArray jSONArrayB;
        boolean z4;
        JSONArray jSONArrayA;
        JSONObject jSONObject;
        JSONObject jSONObjectA;
        String str3;
        String str4;
        JSONArray jSONArray;
        final long j;
        JSONObject jSONObjectA2;
        boolean z5;
        JSONObject jSONObject2;
        String str5;
        boolean zB = com.apm.insight.runtime.i.a().b();
        long jUptimeMillis = SystemClock.uptimeMillis();
        a(jUptimeMillis);
        String strA = d.a(this.b);
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str6 = "normal";
        TextUtils.isEmpty(strA);
        if (TextUtils.isEmpty(strA)) {
            z2 = zB;
            i = 1;
            str = "unknown";
            str2 = "unknown";
            z3 = false;
            jSONArrayB = null;
            z4 = false;
            jSONArrayA = null;
            jSONObject = null;
            jSONObjectA = null;
            str3 = "normal";
            str4 = "unknown";
            jSONArray = null;
            j = jCurrentTimeMillis;
            jSONObjectA2 = null;
        } else {
            synchronized (this.u) {
            }
            if (this.g != null && System.currentTimeMillis() - this.d <= 20000) {
                str6 = "trace_last";
            } else {
                if (this.v) {
                    this.v = false;
                    str6 = "trace_after";
                }
                b(jUptimeMillis);
            }
            JSONObject jSONObject3 = this.g;
            String str7 = this.i;
            String str8 = this.j;
            String str9 = this.k;
            JSONArray jSONArray2 = this.m;
            JSONArray jSONArray3 = this.r;
            JSONArray jSONArray4 = this.q;
            i = 1;
            JSONObject jSONObject4 = this.s;
            JSONObject jSONObject5 = this.h;
            z2 = zB;
            z3 = this.t;
            long j2 = this.p;
            this.g = null;
            this.m = null;
            this.q = null;
            this.h = null;
            this.r = null;
            this.i = "unknown";
            this.j = "unknown";
            this.k = "unknown";
            this.o = 0;
            str2 = str9;
            str4 = str7;
            jSONArray = jSONArray2;
            jSONObjectA = jSONObject5;
            jSONArrayA = jSONArray4;
            jSONArrayB = jSONArray3;
            str = str8;
            str3 = str6;
            j = j2;
            jSONObjectA2 = jSONObject3;
            jSONObject = jSONObject4;
            z4 = true;
        }
        if (TextUtils.isEmpty(strA)) {
            if (this.g != null && System.currentTimeMillis() - this.d > 20000) {
                this.g = null;
                this.m = null;
                this.q = null;
                this.h = null;
                this.r = null;
                this.i = "unknown";
                this.j = "unknown";
                this.k = "unknown";
                this.o = 0;
                this.e = null;
                return false;
            }
            if (this.g == null || System.currentTimeMillis() - this.d <= 2000 || !NativeImpl.h()) {
                return false;
            }
            com.apm.insight.l.f.a(i());
            return false;
        }
        if (jSONObjectA2 == null) {
            if (jSONArrayA == null) {
                try {
                    jSONArrayB = f.b().b();
                    jSONArrayA = j.a(jUptimeMillis);
                    z5 = z3;
                    try {
                        jSONObjectA = f.b().a(jUptimeMillis).a();
                        JSONObject jSONObject6 = new JSONObject();
                        try {
                            com.apm.insight.l.a.a(this.b, jSONObject6);
                            jSONObject = jSONObject6;
                        } catch (Throwable unused) {
                            jSONObject = jSONObject6;
                        }
                    } catch (Throwable unused2) {
                    }
                } catch (Throwable unused3) {
                    z5 = z3;
                }
            } else {
                z5 = z3;
            }
            jSONObjectA2 = d.a();
        } else {
            z5 = z3;
        }
        JSONObject jSONObject7 = jSONObject;
        JSONObject jSONObject8 = jSONObjectA;
        if (jSONObjectA2 == null || jSONObjectA2.length() <= 0) {
            return z4;
        }
        boolean z6 = z4;
        try {
            jSONObjectA2.put("pid", Process.myPid());
            jSONObjectA2.put("package", this.b.getPackageName());
            jSONObjectA2.put("is_remote_process", 0);
            jSONObjectA2.put("is_new_stack", 10);
            com.apm.insight.entity.a aVar = new com.apm.insight.entity.a(new JSONObject());
            JSONObject jSONObject9 = jSONObjectA2;
            aVar.a("data", (Object) jSONObject9.toString());
            aVar.a("is_anr", Integer.valueOf(i));
            aVar.a("anrType", (Object) str3);
            if (com.apm.insight.e.x()) {
                aVar.a("history_message", (Object) jSONArrayB);
                aVar.a("current_message", jSONObject8);
                aVar.a("pending_messages", (Object) jSONArrayA);
            }
            aVar.a("anr_time", Long.valueOf(System.currentTimeMillis()));
            aVar.a("crash_time", Long.valueOf(j));
            com.apm.insight.c.a.b();
            aVar.c(jSONObject7);
            aVar.a("anr_info", (Object) strA);
            if (jSONArray != null) {
                aVar.a("dump_trace", (Object) jSONArray);
            }
            JSONObject jSONObject10 = this.f4489n;
            aVar.a("all_thread_stacks", (jSONObject10 == null || jSONObject10.length() == 0) ? m.b((String) null) : this.f4489n);
            com.apm.insight.entity.a aVarA = com.apm.insight.runtime.a.f.a().a(CrashType.ANR, aVar);
            aVarA.a("is_background", Boolean.valueOf(z5));
            aVarA.a("logcat", (Object) com.apm.insight.runtime.h.a(com.apm.insight.e.f()));
            aVarA.a("has_dump", (Object) "true");
            aVarA.a("crash_uuid", (Object) com.apm.insight.e.a(j, CrashType.ANR, false, false));
            JSONObject jSONObjectOptJSONObject = aVarA.c().optJSONObject("filters");
            com.apm.insight.entity.d.b(aVarA.c());
            if (jSONObjectOptJSONObject == null) {
                try {
                    jSONObject2 = new JSONObject();
                    try {
                        aVarA.a("filters", jSONObject2);
                    } catch (Throwable unused4) {
                        jSONObjectOptJSONObject = jSONObject2;
                        jSONObject2 = jSONObjectOptJSONObject;
                    }
                } catch (Throwable unused5) {
                    jSONObject2 = jSONObjectOptJSONObject;
                }
            } else {
                jSONObject2 = jSONObjectOptJSONObject;
            }
            jSONObject2.put("anrType", str3);
            jSONObject2.put("max_utm_thread", str4);
            jSONObject2.put("max_stm_thread", str);
            jSONObject2.put("max_utm_stm_thread", str2);
            jSONObject2.put("max_utm_thread_version", this.l);
            long j3 = j - com.apm.insight.e.j();
            if (j3 < 30000) {
                str5 = "0 - 30s";
            } else if (j3 < 60000) {
                str5 = "30s - 1min";
            } else if (j3 < UnityAdsConstants.Timeout.INIT_TIMEOUT_MS) {
                str5 = "1min - 2min";
            } else if (j3 < 300000) {
                str5 = "2min - 5min";
            } else if (j3 < 600000) {
                str5 = "5min - 10min";
            } else if (j3 < 1800000) {
                str5 = "10min - 30min";
            } else if (j3 < 3600000) {
                str5 = "30min - 1h";
            } else {
                str5 = "1h - ";
            }
            jSONObject2.put("crash_length", str5);
            jSONObject2.put("disable_looper_monitor", String.valueOf(com.apm.insight.runtime.a.c()));
            jSONObject2.put("npth_force_apm_crash", String.valueOf(com.apm.insight.c.a.b()));
            jSONObject2.put("sdk_version", "2007-20250613121539");
            jSONObject2.put("has_logcat", String.valueOf(aVarA.a()));
            jSONObject2.put("memory_leak", String.valueOf(com.apm.insight.entity.a.a(com.apm.insight.e.f())));
            jSONObject2.put("fd_leak", String.valueOf(com.apm.insight.entity.a.b(com.apm.insight.e.f())));
            jSONObject2.put("threads_leak", String.valueOf(com.apm.insight.entity.a.c(com.apm.insight.e.f())));
            jSONObject2.put("is_64_devices", String.valueOf(Header.a()));
            jSONObject2.put("is_64_runtime", String.valueOf(NativeImpl.f()));
            jSONObject2.put("is_x86_devices", String.valueOf(Header.b()));
            jSONObject2.put("has_meminfo_file", String.valueOf(com.apm.insight.l.j.d(com.apm.insight.e.f()).exists()));
            jSONObject2.put("is_root", com.apm.insight.nativecrash.a.k() ? "true" : "false");
            jSONObject2.put("anr_normal_trace", String.valueOf(!this.v));
            jSONObject2.put("anr_no_run", String.valueOf(z2));
            jSONObject2.put("crash_after_crash", Npth.hasCrash() ? "true" : "false");
            jSONObject2.put("from_file", String.valueOf(d.b()));
            jSONObject2.put("has_dump", "true");
            jSONObject2.put("from_kill", "false");
            jSONObject2.put("last_resume_activity", com.apm.insight.runtime.a.b.d().h());
            int i2 = this.o;
            if (i2 > 0) {
                jSONObject2.put("may_have_stack_overflow", String.valueOf(i2));
            }
            try {
                a(strA, jSONObject2);
            } catch (Throwable th) {
                com.apm.insight.c.a();
                com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
            }
            com.apm.insight.a.a.a();
            CrashType crashType = CrashType.ANR;
            com.apm.insight.e.e();
            try {
                if (com.apm.insight.a.e().length() > 1024) {
                    aVarA.a("has_system_traces", "true");
                }
            } catch (Throwable unused6) {
            }
            try {
                JSONArray jSONArrayA2 = com.apm.insight.nativecrash.b.a(com.apm.insight.l.j.e(com.apm.insight.e.f()), com.apm.insight.l.j.f(com.apm.insight.e.f()));
                jSONObject2.put("leak_threads_count", String.valueOf(jSONArrayA2.length()));
                if (jSONArrayA2.length() > 0) {
                    com.apm.insight.l.f.a(com.apm.insight.l.j.g(com.apm.insight.e.f()), jSONArrayA2);
                }
            } catch (Throwable unused7) {
            }
            String strOptString = jSONObject9.optString("mainStackFromTrace");
            JSONArray jSONArrayA3 = com.apm.insight.entity.b.a(strOptString);
            com.apm.insight.entity.b.a(aVarA.c(), jSONArrayA3, new b.a() { // from class: com.apm.insight.b.b.2
                @Override // com.apm.insight.entity.b.a
                public final void a(JSONObject jSONObject11) {
                    com.apm.insight.k.d.a().a(jSONObject11, j, b.this.f);
                }
            });
            b(strOptString, jSONArrayA3);
            return z6;
        } catch (Throwable th2) {
            com.apm.insight.c.a();
            com.apm.insight.runtime.j.a(th2, "NPTH_CATCH");
            return z6;
        }
    }
}
