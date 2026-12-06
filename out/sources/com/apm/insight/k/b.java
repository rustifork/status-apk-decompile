package com.apm.insight.k;

import android.content.Context;
import android.text.TextUtils;
import com.apm.insight.CrashType;
import com.apm.insight.Npth;
import com.apm.insight.entity.Header;
import com.apm.insight.entity.b;
import com.apm.insight.k.c;
import com.apm.insight.l.n;
import com.apm.insight.nativecrash.NativeImpl;
import com.apm.insight.runtime.m;
import com.apm.insight.runtime.o;
import com.facebook.device.yearclass.YearClass;
import com.facebook.react.devsupport.StackTraceHelper;
import com.google.android.gms.ads.RequestConfiguration;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: CrashFileCollector.java */
/* JADX INFO: loaded from: classes7.dex */
public final class b {
    private static volatile b b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f4547a;
    private C0167b f;
    private HashMap<String, C0167b> g;
    private List<File> c = new ArrayList();
    private List<File> d = new ArrayList();
    private int e = -1;
    private volatile boolean h = false;
    private Runnable i = new Runnable() { // from class: com.apm.insight.k.b.1
        @Override // java.lang.Runnable
        public final void run() throws Throwable {
            b.this.f();
        }
    };
    private Runnable j = new Runnable() { // from class: com.apm.insight.k.b.2
        @Override // java.lang.Runnable
        public final void run() throws Throwable {
            b.this.d();
        }
    };

    private b(Context context) {
        this.f4547a = context;
    }

    public static b a() {
        if (b == null) {
            synchronized (b.class) {
                if (b == null) {
                    b = new b(com.apm.insight.e.g());
                }
            }
        }
        return b;
    }

    /* JADX INFO: renamed from: com.apm.insight.k.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CrashFileCollector.java */
    static class C0167b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f4553a;
        a d;
        a e;
        List<a> b = new ArrayList();
        List<a> c = new ArrayList();
        boolean f = false;
        int g = 0;

        C0167b(String str) {
            this.f4553a = str;
        }
    }

    /* JADX INFO: compiled from: CrashFileCollector.java */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        File f4552a;
        long b;
        long c;
        CrashType d;
        String e;

        a(File file, CrashType crashType) {
            this.b = -1L;
            this.c = -1L;
            this.f4552a = file;
            this.d = crashType;
            this.e = file.getName();
        }

        a(File file, long j, CrashType crashType) {
            this.c = -1L;
            this.f4552a = file;
            this.b = j;
            this.d = crashType;
            this.e = file.getName();
        }
    }

    public final void a(boolean z) throws Throwable {
        if (!Npth.isStopUpload() && z) {
            if (this.f == null) {
                this.f = new C0167b("old_uuid");
                HashMap<String, C0167b> map = new HashMap<>();
                this.g = map;
                a(map);
                a(this.g, this.f);
                com.apm.insight.l.f.a(com.apm.insight.l.j.b(this.f4547a));
                b(this.g);
                b(this.f, true, null);
                a(this.f, true, null);
                this.f = null;
                if (this.g.isEmpty()) {
                    e();
                } else {
                    f();
                }
            }
            g();
            com.apm.insight.a.c();
        }
    }

    public final void b() {
        try {
            if (!this.h && com.apm.insight.l.a.b(com.apm.insight.e.g())) {
                m.a().a(this.j);
            }
        } catch (Throwable unused) {
        }
    }

    public final boolean c() {
        return this.h;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() throws Throwable {
        if (this.h || this.g == null) {
            return;
        }
        if (!com.apm.insight.l.k.b(this.f4547a)) {
            e();
        }
        if (this.e == -1) {
            if (com.apm.insight.runtime.a.a() && com.apm.insight.runtime.a.f()) {
                this.e = 1;
            } else {
                this.e = 0;
            }
        }
        boolean z = this.e == 1;
        com.apm.insight.runtime.f fVar = new com.apm.insight.runtime.f(this.f4547a);
        Iterator<C0167b> it = this.g.values().iterator();
        while (it.hasNext()) {
            b(it.next(), z, fVar);
        }
        Iterator<C0167b> it2 = this.g.values().iterator();
        while (it2.hasNext()) {
            a(it2.next(), z, fVar);
        }
        Iterator<C0167b> it3 = this.g.values().iterator();
        while (it3.hasNext()) {
            com.apm.insight.l.f.a(com.apm.insight.l.j.a(this.f4547a, it3.next().f4553a));
        }
        fVar.a();
        com.apm.insight.runtime.b.a();
        e();
    }

    private void e() {
        this.h = true;
        this.g = null;
        NativeImpl.j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() throws Throwable {
        if (this.h) {
            return;
        }
        if (com.apm.insight.l.k.b(this.f4547a) && (System.currentTimeMillis() - com.apm.insight.e.j() > 5000 || !com.apm.insight.e.i().isApmExists() || Npth.hasCrash())) {
            d();
        } else {
            m.a().a(this.i, 5000L);
        }
    }

    private void a(HashMap<String, C0167b> map) {
        File[] fileArrListFiles = com.apm.insight.l.j.f(this.f4547a).listFiles();
        if (fileArrListFiles == null || fileArrListFiles.length == 0) {
            return;
        }
        for (int i = 0; i < fileArrListFiles.length && i < 5; i++) {
            File file = fileArrListFiles[i];
            try {
                if (!file.isDirectory()) {
                    com.apm.insight.l.f.a(file);
                } else if (file.getName().endsWith(RequestConfiguration.MAX_AD_CONTENT_RATING_G)) {
                    String name = file.getName();
                    C0167b c0167b = map.get(name);
                    if (c0167b == null) {
                        c0167b = new C0167b(name);
                        map.put(name, c0167b);
                    }
                    JSONArray jSONArrayA = com.apm.insight.nativecrash.b.a(com.apm.insight.l.j.l(file), com.apm.insight.l.j.m(file));
                    c0167b.g = jSONArrayA.length();
                    if (c0167b.g > 0) {
                        try {
                            com.apm.insight.l.f.a(com.apm.insight.l.j.n(file), jSONArrayA);
                        } catch (Throwable unused) {
                        }
                    }
                } else {
                    com.apm.insight.l.f.a(file);
                }
            } catch (Throwable th) {
                com.apm.insight.c.a();
                com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
                com.apm.insight.l.f.a(file);
            }
        }
    }

    private void b(HashMap<String, C0167b> map) {
        File[] fileArrListFiles = com.apm.insight.l.j.d(this.f4547a).listFiles();
        if (fileArrListFiles == null || fileArrListFiles.length == 0) {
            return;
        }
        for (int i = 0; i < fileArrListFiles.length && i < 5; i++) {
            File file = fileArrListFiles[i];
            try {
                if (!file.isDirectory()) {
                    com.apm.insight.l.f.a(file);
                } else if (file.getName().endsWith(RequestConfiguration.MAX_AD_CONTENT_RATING_G)) {
                    String name = file.getName();
                    C0167b c0167b = map.get(name);
                    if (c0167b == null) {
                        c0167b = new C0167b(name);
                        map.put(name, c0167b);
                    }
                    c0167b.c.add(new a(file, CrashType.NATIVE));
                } else {
                    com.apm.insight.l.f.a(file);
                }
            } catch (Throwable th) {
                com.apm.insight.c.a();
                com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
                com.apm.insight.l.f.a(file);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00d3 A[Catch: all -> 0x0135, TryCatch #1 {all -> 0x0135, blocks: (B:9:0x0024, B:11:0x0032, B:12:0x0037, B:15:0x003f, B:18:0x004f, B:20:0x0055, B:21:0x005a, B:23:0x0066, B:25:0x0071, B:29:0x008b, B:55:0x00d5, B:57:0x00dd, B:58:0x00e5, B:60:0x00f0, B:68:0x010a, B:63:0x00fc, B:65:0x0100, B:67:0x0108, B:52:0x00cd, B:53:0x00d0, B:54:0x00d3, B:36:0x00a4, B:39:0x00ae, B:42:0x00b8, B:69:0x0110, B:70:0x0131, B:27:0x007d), top: B:78:0x0024, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00dd A[Catch: all -> 0x0135, TryCatch #1 {all -> 0x0135, blocks: (B:9:0x0024, B:11:0x0032, B:12:0x0037, B:15:0x003f, B:18:0x004f, B:20:0x0055, B:21:0x005a, B:23:0x0066, B:25:0x0071, B:29:0x008b, B:55:0x00d5, B:57:0x00dd, B:58:0x00e5, B:60:0x00f0, B:68:0x010a, B:63:0x00fc, B:65:0x0100, B:67:0x0108, B:52:0x00cd, B:53:0x00d0, B:54:0x00d3, B:36:0x00a4, B:39:0x00ae, B:42:0x00b8, B:69:0x0110, B:70:0x0131, B:27:0x007d), top: B:78:0x0024, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00f0 A[Catch: all -> 0x0135, TryCatch #1 {all -> 0x0135, blocks: (B:9:0x0024, B:11:0x0032, B:12:0x0037, B:15:0x003f, B:18:0x004f, B:20:0x0055, B:21:0x005a, B:23:0x0066, B:25:0x0071, B:29:0x008b, B:55:0x00d5, B:57:0x00dd, B:58:0x00e5, B:60:0x00f0, B:68:0x010a, B:63:0x00fc, B:65:0x0100, B:67:0x0108, B:52:0x00cd, B:53:0x00d0, B:54:0x00d3, B:36:0x00a4, B:39:0x00ae, B:42:0x00b8, B:69:0x0110, B:70:0x0131, B:27:0x007d), top: B:78:0x0024, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00fa A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void a(HashMap<String, C0167b> map, C0167b c0167b) {
        byte b2;
        CrashType crashType;
        C0167b c0167b2;
        a aVar;
        File[] fileArrListFiles = com.apm.insight.l.j.a(this.f4547a).listFiles();
        if (fileArrListFiles == null) {
            return;
        }
        Arrays.sort(fileArrListFiles, Collections.reverseOrder());
        char c = 0;
        int i = 0;
        while (i < fileArrListFiles.length) {
            File file = fileArrListFiles[i];
            try {
                if (com.apm.insight.e.a.a().a(file.getAbsolutePath())) {
                    com.apm.insight.l.f.a(file);
                } else if (!com.apm.insight.l.f.e(file) && !com.apm.insight.g.a.a().b(file.getName())) {
                    if (file.isFile()) {
                        com.apm.insight.l.f.a(file);
                    } else {
                        String name = file.getName();
                        if (name.endsWith(RequestConfiguration.MAX_AD_CONTENT_RATING_G)) {
                            String[] strArrSplit = name.split("_");
                            if (strArrSplit.length < 5) {
                                c0167b.b.add(new a(file, null));
                            } else {
                                try {
                                    long j = Long.parseLong(strArrSplit[c]);
                                    long j2 = Long.parseLong(strArrSplit[4]);
                                    String str = strArrSplit[2];
                                    String str2 = strArrSplit[1];
                                    int iHashCode = str2.hashCode();
                                    if (iHashCode == -1109843021) {
                                        if (str2.equals("launch")) {
                                            b2 = 0;
                                        }
                                        if (b2 == 0) {
                                        }
                                        c0167b2 = map.get(str);
                                        if (c0167b2 == null) {
                                        }
                                        aVar = new a(file, j, crashType);
                                        aVar.c = j2;
                                        if (c0167b2.d == null) {
                                        }
                                    } else if (iHashCode != 96741) {
                                        b2 = (iHashCode == 3254818 && str2.equals("java")) ? (byte) 1 : (byte) -1;
                                        if (b2 == 0) {
                                            crashType = CrashType.LAUNCH;
                                        } else if (b2 == 1) {
                                            crashType = CrashType.JAVA;
                                        } else {
                                            crashType = b2 != 2 ? null : CrashType.ANR;
                                        }
                                        c0167b2 = map.get(str);
                                        if (c0167b2 == null) {
                                            c0167b2 = new C0167b(str);
                                            map.put(str, c0167b2);
                                        }
                                        aVar = new a(file, j, crashType);
                                        aVar.c = j2;
                                        if ((c0167b2.d == null || c0167b2.d.b > aVar.b) && crashType != null && crashType != CrashType.ANR && !name.contains("ignore")) {
                                            c0167b2.d = aVar;
                                        }
                                        c0167b2.b.add(aVar);
                                    } else {
                                        if (str2.equals("anr")) {
                                            b2 = 2;
                                        }
                                        if (b2 == 0) {
                                        }
                                        c0167b2 = map.get(str);
                                        if (c0167b2 == null) {
                                        }
                                        aVar = new a(file, j, crashType);
                                        aVar.c = j2;
                                        if (c0167b2.d == null) {
                                            c0167b2.d = aVar;
                                            c0167b2.b.add(aVar);
                                        } else {
                                            c0167b2.d = aVar;
                                            c0167b2.b.add(aVar);
                                        }
                                    }
                                } catch (Throwable unused) {
                                    c0167b.b.add(new a(file, null));
                                    com.apm.insight.c.a();
                                    com.apm.insight.runtime.j.a(new RuntimeException("err format crashTime:".concat(String.valueOf(name))), "NPTH_CATCH");
                                }
                            }
                        } else {
                            com.apm.insight.l.f.a(file);
                        }
                    }
                }
            } catch (Throwable th) {
                com.apm.insight.c.a();
                com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
            }
            i++;
            c = 0;
        }
    }

    private static JSONObject a(com.apm.insight.nativecrash.a aVar) {
        JSONObject jSONObjectB = aVar.b();
        if (jSONObjectB != null && jSONObjectB.length() != 0) {
            return jSONObjectB;
        }
        if (com.apm.insight.e.d()) {
            aVar.j();
        }
        if (!aVar.a()) {
            aVar.i();
            return null;
        }
        if (!aVar.d()) {
            aVar.i();
            return null;
        }
        if (aVar.e()) {
            aVar.i();
            return null;
        }
        aVar.c();
        return aVar.h();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:(5:88|35|36|(1:38)(1:40)|41)|(17:43|86|44|(1:46)|94|50|51|92|52|64|65|84|66|(1:68)|69|82|112)(1:47)|48|(5:94|50|51|92|52)(4:59|(0)(1:63)|82|112)|64|65|84|66|(0)|69|82|112) */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0161, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Removed duplicated region for block: B:68:0x014c A[Catch: all -> 0x0161, TryCatch #0 {all -> 0x0161, blocks: (B:66:0x0140, B:68:0x014c, B:69:0x015b), top: B:84:0x0140 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void a(final C0167b c0167b, boolean z, com.apm.insight.runtime.f fVar) {
        Iterator<a> it;
        final File file;
        CrashType crashType;
        final com.apm.insight.f.b bVarA;
        JSONArray jSONArray;
        JSONObject jSONObjectOptJSONObject;
        CrashType crashType2;
        if (!c0167b.b.isEmpty()) {
            if (c0167b.e == null) {
                c0167b.e = c0167b.d;
            }
            Iterator<a> it2 = c0167b.b.iterator();
            while (it2.hasNext()) {
                a next = it2.next();
                try {
                    file = next.f4552a;
                    crashType = next.d;
                    try {
                        bVarA = a(file, crashType, c0167b.f4553a, next.b, next.c);
                    } catch (Throwable th) {
                        th = th;
                        it = it2;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    it = it2;
                }
                if (bVarA == null) {
                    com.apm.insight.l.f.a(file);
                } else {
                    JSONObject jSONObjectB = bVarA.b();
                    if (jSONObjectB == null) {
                        com.apm.insight.l.f.a(file);
                    } else {
                        JSONObject jSONObjectOptJSONObject2 = jSONObjectB.optJSONObject("header");
                        if (jSONObjectOptJSONObject2 == null) {
                            com.apm.insight.l.f.a(file);
                        } else if (crashType == null && (new File(file, file.getName()).exists() || file.getName().split("_").length < 5)) {
                            if (e.b(bVarA.a(), jSONObjectB.toString()).a()) {
                                com.apm.insight.l.f.a(file);
                            }
                        } else {
                            File fileA = com.apm.insight.entity.b.a(file);
                            if (!fileA.exists()) {
                                com.apm.insight.l.f.a(file);
                            } else {
                                try {
                                    jSONArray = new JSONArray(com.apm.insight.l.f.a(fileA, "\n"));
                                    jSONObjectOptJSONObject = crashType == CrashType.LAUNCH ? ((JSONArray) jSONObjectB.opt("data")).optJSONObject(0) : jSONObjectB;
                                } catch (Throwable unused) {
                                    it = it2;
                                }
                                if (z) {
                                    it = it2;
                                } else {
                                    it = it2;
                                    try {
                                        if (c0167b.e == next) {
                                        }
                                        try {
                                            com.apm.insight.entity.a.a(jSONObjectOptJSONObject, "filters", "aid", String.valueOf(String.valueOf(jSONObjectOptJSONObject2.opt("aid"))));
                                            crashType2 = crashType;
                                            try {
                                                com.apm.insight.entity.a.a(jSONObjectOptJSONObject, "filters", "has_ignore", String.valueOf(next.e.contains("ignore")));
                                                jSONObjectOptJSONObject2.put("aid", YearClass.CLASS_2010);
                                            } catch (Throwable th3) {
                                                th = th3;
                                                com.apm.insight.c.a();
                                                com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
                                            }
                                        } catch (Throwable th4) {
                                            th = th4;
                                            crashType2 = crashType;
                                        }
                                        com.apm.insight.entity.a.a(jSONObjectOptJSONObject, "filters", "start_uuid", c0167b.f4553a);
                                        com.apm.insight.entity.a.a(jSONObjectOptJSONObject, "filters", "leak_threads_count", String.valueOf(c0167b.g));
                                        com.apm.insight.entity.a.a(jSONObjectOptJSONObject, "filters", "crash_thread_name", jSONObjectOptJSONObject.optString("crash_thread_name", "unknown"));
                                        com.apm.insight.entity.b.a(jSONObjectB, jSONArray, new b.a() { // from class: com.apm.insight.k.b.3
                                            @Override // com.apm.insight.entity.b.a
                                            public final void a(JSONObject jSONObject) {
                                                e.a(bVarA.a(), jSONObject.toString(), new File(file, "logZip"), com.apm.insight.l.j.a(b.this.f4547a, c0167b.f4553a));
                                            }
                                        });
                                        if (!com.apm.insight.l.f.a(file)) {
                                            com.apm.insight.e.a.a().a(com.apm.insight.d.a.b(file.getAbsolutePath()));
                                        }
                                        c.a(crashType2, jSONObjectB);
                                    } catch (Throwable th5) {
                                        th = th5;
                                        com.apm.insight.c.a();
                                        com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
                                        com.apm.insight.l.f.a(next.f4552a);
                                        it2 = it;
                                    }
                                    it2 = it;
                                }
                                if (next.e.contains("ignore")) {
                                    com.apm.insight.entity.a.a(jSONObjectOptJSONObject, "filters", "aid", String.valueOf(String.valueOf(jSONObjectOptJSONObject2.opt("aid"))));
                                    crashType2 = crashType;
                                    com.apm.insight.entity.a.a(jSONObjectOptJSONObject, "filters", "has_ignore", String.valueOf(next.e.contains("ignore")));
                                    jSONObjectOptJSONObject2.put("aid", YearClass.CLASS_2010);
                                } else {
                                    crashType2 = crashType;
                                    if (fVar != null && !fVar.a(jSONObjectOptJSONObject.optString("crash_md5", "default"))) {
                                        com.apm.insight.l.f.a(next.f4552a);
                                    }
                                    it2 = it;
                                }
                                com.apm.insight.entity.a.a(jSONObjectOptJSONObject, "filters", "start_uuid", c0167b.f4553a);
                                com.apm.insight.entity.a.a(jSONObjectOptJSONObject, "filters", "leak_threads_count", String.valueOf(c0167b.g));
                                com.apm.insight.entity.a.a(jSONObjectOptJSONObject, "filters", "crash_thread_name", jSONObjectOptJSONObject.optString("crash_thread_name", "unknown"));
                                com.apm.insight.entity.b.a(jSONObjectB, jSONArray, new b.a() { // from class: com.apm.insight.k.b.3
                                    @Override // com.apm.insight.entity.b.a
                                    public final void a(JSONObject jSONObject) {
                                        e.a(bVarA.a(), jSONObject.toString(), new File(file, "logZip"), com.apm.insight.l.j.a(b.this.f4547a, c0167b.f4553a));
                                    }
                                });
                                if (!com.apm.insight.l.f.a(file)) {
                                }
                                c.a(crashType2, jSONObjectB);
                                it2 = it;
                            }
                        }
                    }
                }
            }
        }
    }

    private void b(final C0167b c0167b, boolean z, com.apm.insight.runtime.f fVar) {
        boolean z2;
        JSONObject jSONObjectA;
        if (c0167b.c.size() <= 1 && c0167b.c.isEmpty()) {
            c0167b.e = c0167b.d;
            return;
        }
        boolean zB = com.apm.insight.l.k.b(this.f4547a);
        c0167b.e = c0167b.d;
        com.apm.insight.nativecrash.a aVar = new com.apm.insight.nativecrash.a(this.f4547a);
        for (a aVar2 : c0167b.c) {
            final File file = aVar2.f4552a;
            try {
                aVar.a(file);
                jSONObjectA = a(aVar);
            } catch (Throwable th) {
                th = th;
                z2 = zB;
            }
            if (jSONObjectA == null || jSONObjectA.length() == 0) {
                z2 = zB;
                aVar.i();
            } else if (jSONObjectA.length() != 0) {
                if (!z) {
                    long jOptLong = jSONObjectA.optLong("crash_time");
                    try {
                        if (c0167b.e == null) {
                            c0167b.e = aVar2;
                            c0167b.f = true;
                            if (fVar == null || fVar.a("default")) {
                                z2 = zB;
                            } else {
                                aVar.i();
                            }
                        } else {
                            if (c0167b.f) {
                                z2 = zB;
                            } else {
                                z2 = zB;
                                try {
                                    if (jOptLong < c0167b.e.b) {
                                        c0167b.e = aVar2;
                                        if (fVar != null && !fVar.a("default")) {
                                            aVar.i();
                                            zB = z2;
                                        } else {
                                            a(file);
                                            c0167b.f = true;
                                        }
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    com.apm.insight.c.a();
                                    com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
                                    com.apm.insight.l.f.a(file);
                                    zB = z2;
                                }
                            }
                            com.apm.insight.entity.a.a(jSONObjectA, "filters", "aid", String.valueOf(jSONObjectA.optJSONObject("header").opt("aid")));
                            jSONObjectA.optJSONObject("header").put("aid", YearClass.CLASS_2010);
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        z2 = zB;
                    }
                } else {
                    z2 = zB;
                    if (fVar != null && !fVar.a("default")) {
                        aVar.i();
                    }
                }
                com.apm.insight.entity.a.a(jSONObjectA, "filters", "start_uuid", c0167b.f4553a);
                com.apm.insight.entity.a.a(jSONObjectA, "filters", "crash_thread_name", jSONObjectA.optString("crash_thread_name", "unknown"));
                if (z2) {
                    try {
                        c.a aVar3 = new c.a(jSONObjectA, CrashType.NATIVE);
                        com.apm.insight.entity.b.a(jSONObjectA, com.apm.insight.entity.b.a(aVar3.c(), aVar3.a(), o.a().b(aVar3.b() == -1 ? System.currentTimeMillis() : aVar3.b())), new b.a() { // from class: com.apm.insight.k.b.4
                            @Override // com.apm.insight.entity.b.a
                            public final void a(JSONObject jSONObject) {
                                d.a();
                                d.a(jSONObject, file, com.apm.insight.l.j.a(b.this.f4547a, c0167b.f4553a));
                            }
                        });
                        if (!aVar.i()) {
                            aVar.f();
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        com.apm.insight.c.a();
                        com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
                        com.apm.insight.l.f.a(file);
                    }
                }
                c.a(CrashType.NATIVE, jSONObjectA);
            } else {
                z2 = zB;
            }
            zB = z2;
        }
    }

    private static boolean a(File file) {
        String[] list = file.list();
        if (list == null) {
            return false;
        }
        for (String str : list) {
            if (!TextUtils.isEmpty(str) && str.endsWith("")) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00af A[Catch: all -> 0x01e4, TRY_ENTER, TryCatch #3 {all -> 0x01e4, blocks: (B:32:0x0075, B:40:0x0093, B:43:0x00a0, B:48:0x00b6, B:47:0x00af), top: B:99:0x0075 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private com.apm.insight.f.b a(File file, CrashType crashType, String str, long j, long j2) {
        File file2;
        com.apm.insight.f.b bVar;
        JSONObject jSONObjectB;
        com.apm.insight.f.b bVar2 = null;
        try {
            if (file.isFile()) {
                try {
                    com.apm.insight.l.f.a(file);
                    return null;
                } catch (Throwable th) {
                    th = th;
                    file2 = file;
                }
            } else {
                boolean z = crashType == CrashType.LAUNCH;
                if (crashType == null) {
                    try {
                        file2 = file;
                        try {
                            return com.apm.insight.l.f.b(new File(file2, file.getName()).getAbsolutePath());
                        } catch (Throwable th2) {
                            th = th2;
                            com.apm.insight.l.f.a(file2);
                            com.apm.insight.c.a();
                            com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
                            return bVar2;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        file2 = file;
                    }
                } else {
                    file2 = file;
                    try {
                        com.apm.insight.f.b bVarA = com.apm.insight.l.f.a(file, crashType);
                        try {
                            jSONObjectB = bVarA.b();
                            try {
                            } catch (Throwable th4) {
                                th = th4;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            bVar = bVarA;
                        }
                        if (bVarA.b() != null) {
                            boolean z2 = z;
                            if (crashType == CrashType.ANR) {
                                return bVarA;
                            }
                            jSONObjectB.put("crash_time", j);
                            try {
                                jSONObjectB.put("app_start_time", j2);
                                JSONObject jSONObjectOptJSONObject = jSONObjectB.optJSONObject("header");
                                try {
                                    if (jSONObjectOptJSONObject == null) {
                                        jSONObjectOptJSONObject = Header.a(j).f();
                                    } else if (z2) {
                                        jSONObjectB.remove("header");
                                    }
                                    String strOptString = jSONObjectOptJSONObject.optString("sdk_version_name", null);
                                    if (strOptString == null) {
                                        strOptString = "2007-20250613121539";
                                    }
                                    com.apm.insight.entity.a.a(jSONObjectB, "filters", "sdk_version", strOptString);
                                    JSONArray jSONArrayOptJSONArray = jSONObjectB.optJSONArray("logcat");
                                    if (jSONArrayOptJSONArray != null) {
                                        if (jSONArrayOptJSONArray.length() == 0) {
                                            jSONObjectB.put("logcat", com.apm.insight.runtime.h.a(str));
                                        }
                                        com.apm.insight.entity.a.a(jSONObjectB, "filters", "has_dump", "true");
                                        com.apm.insight.entity.a.a(jSONObjectB, "filters", "has_logcat", String.valueOf(!com.apm.insight.a.a(jSONObjectB, "logcat")));
                                        com.apm.insight.entity.a.a(jSONObjectB, "filters", "memory_leak", String.valueOf(com.apm.insight.entity.a.a(str)));
                                        com.apm.insight.entity.a.a(jSONObjectB, "filters", "fd_leak", String.valueOf(com.apm.insight.entity.a.b(str)));
                                        com.apm.insight.entity.a.a(jSONObjectB, "filters", "threads_leak", String.valueOf(com.apm.insight.entity.a.c(str)));
                                        com.apm.insight.entity.a.a(jSONObjectB, "filters", "is_64_devices", String.valueOf(Header.a()));
                                        com.apm.insight.entity.a.a(jSONObjectB, "filters", "is_64_runtime", String.valueOf(NativeImpl.f()));
                                        com.apm.insight.entity.a.a(jSONObjectB, "filters", "is_x86_devices", String.valueOf(Header.b()));
                                        com.apm.insight.entity.a.a(jSONObjectB, "filters", "has_meminfo_file", String.valueOf(com.apm.insight.l.j.d(str).exists()));
                                        com.apm.insight.entity.a.a(jSONObjectB, "filters", "is_root", String.valueOf(com.apm.insight.nativecrash.a.k()));
                                        try {
                                            jSONObjectB.put("launch_did", com.apm.insight.i.a.a(this.f4547a));
                                            jSONObjectB.put("crash_uuid", file2.getName());
                                            try {
                                                long j3 = Long.parseLong(com.apm.insight.runtime.b.a(j, str));
                                                com.apm.insight.entity.a.a(jSONObjectB, "filters", "lastAliveTime", Math.abs(j3 - j) < 60000 ? "< 60s" : "> 60s");
                                                jSONObjectB.put("lastAliveTime", String.valueOf(j3));
                                            } catch (Throwable unused) {
                                                jSONObjectB.put("lastAliveTime", "unknown");
                                                com.apm.insight.entity.a.a(jSONObjectB, "filters", "lastAliveTime", "unknown");
                                            }
                                            jSONObjectB.put("has_dump", "true");
                                            if (jSONObjectB.opt("storage") == null) {
                                                try {
                                                    com.apm.insight.e.g();
                                                    com.apm.insight.entity.a.a(jSONObjectB, n.a());
                                                } catch (Throwable th6) {
                                                    th = th6;
                                                    bVar2 = bVarA;
                                                    com.apm.insight.l.f.a(file2);
                                                    com.apm.insight.c.a();
                                                    com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
                                                    return bVar2;
                                                }
                                            }
                                            if (Header.b(jSONObjectOptJSONObject)) {
                                                com.apm.insight.entity.a.a(jSONObjectB, "filters", "unauthentic_version", "unauthentic_version");
                                            }
                                            com.apm.insight.entity.d.b(jSONObjectB);
                                            bVarA.b().put("upload_scene", "launch_scan");
                                            if (z2) {
                                                JSONObject jSONObject = new JSONObject();
                                                jSONObjectB.put("event_type", "start_crash");
                                                jSONObjectB.put(StackTraceHelper.STACK_KEY, jSONObjectB.remove("data"));
                                                jSONObject.put("data", new JSONArray().put(jSONObjectB));
                                                jSONObject.put("header", jSONObjectOptJSONObject);
                                                bVar = bVarA;
                                                bVar.a(jSONObject);
                                            } else {
                                                bVar = bVarA;
                                                jSONObjectB.put("isJava", 1);
                                            }
                                        } catch (Throwable th7) {
                                            th = th7;
                                            bVar = bVarA;
                                            bVar2 = bVar;
                                            com.apm.insight.l.f.a(file2);
                                            com.apm.insight.c.a();
                                            com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
                                            return bVar2;
                                        }
                                    }
                                } catch (Throwable th8) {
                                    th = th8;
                                }
                            } catch (Throwable th9) {
                                th = th9;
                            }
                            bVar2 = bVar;
                        } else {
                            bVar = bVarA;
                            com.apm.insight.l.f.a(file2);
                        }
                        return bVar;
                    } catch (Throwable th10) {
                        th = th10;
                    }
                }
            }
        } catch (Throwable th11) {
            th = th11;
            file2 = file;
        }
        com.apm.insight.l.f.a(file2);
        com.apm.insight.c.a();
        com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
        return bVar2;
    }

    private void g() {
        File[] fileArrListFiles = com.apm.insight.l.j.i(this.f4547a).listFiles();
        if (fileArrListFiles == null) {
            return;
        }
        for (int i = 0; i < fileArrListFiles.length && i < 5; i++) {
            File file = fileArrListFiles[i];
            if (file.getName().endsWith(".atmp")) {
                com.apm.insight.a.a.a();
                file.getAbsolutePath();
            } else {
                try {
                    com.apm.insight.f.b bVarC = com.apm.insight.l.f.c(file.getAbsolutePath());
                    if (bVarC != null) {
                        if (bVarC.b() != null) {
                            bVarC.b().put("upload_scene", "launch_scan");
                        }
                        if (e.a(e.d(), bVarC.e(), bVarC.d(), bVarC.f(), bVarC.g())) {
                            com.apm.insight.l.f.a(file);
                            String strC = bVarC.c();
                            if (!TextUtils.isEmpty(strC)) {
                                com.apm.insight.l.f.a(new File(strC));
                            }
                        }
                    } else {
                        com.apm.insight.l.f.a(file);
                    }
                } catch (Throwable th) {
                    com.apm.insight.c.a();
                    com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
                }
            }
        }
    }
}
