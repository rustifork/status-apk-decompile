package com.mbridge.msdk.thrid.okhttp;

import androidx.collection.SieveCacheKt;
import com.google.common.net.HttpHeaders;
import io.ktor.client.utils.CacheControl;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: CacheControl.java */
/* JADX INFO: loaded from: classes14.dex */
public final class c {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final c f8029n = new a().b().a();
    public static final c o = new a().c().a(Integer.MAX_VALUE, TimeUnit.SECONDS).a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f8030a;
    private final boolean b;
    private final int c;
    private final int d;
    private final boolean e;
    private final boolean f;
    private final boolean g;
    private final int h;
    private final int i;
    private final boolean j;
    private final boolean k;
    private final boolean l;

    @Nullable
    String m;

    private c(boolean z, boolean z2, int i, int i2, boolean z3, boolean z4, boolean z5, int i3, int i4, boolean z6, boolean z7, boolean z8, @Nullable String str) {
        this.f8030a = z;
        this.b = z2;
        this.c = i;
        this.d = i2;
        this.e = z3;
        this.f = z4;
        this.g = z5;
        this.h = i3;
        this.i = i4;
        this.j = z6;
        this.k = z7;
        this.l = z8;
        this.m = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static c a(r rVar) {
        int i;
        int iA;
        String strTrim;
        r rVar2 = rVar;
        int iB = rVar2.b();
        int i2 = 0;
        boolean z = true;
        String str = null;
        boolean z2 = false;
        boolean z3 = false;
        int iA2 = -1;
        int iA3 = -1;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        int iA4 = -1;
        int iA5 = -1;
        boolean z7 = false;
        boolean z8 = false;
        boolean z9 = false;
        while (i2 < iB) {
            String strA = rVar2.a(i2);
            String strB = rVar2.b(i2);
            if (strA.equalsIgnoreCase("Cache-Control")) {
                if (str == null) {
                    str = strB;
                }
                for (i = 0; i < strB.length(); i = iA) {
                    int iA6 = com.mbridge.msdk.thrid.okhttp.internal.http.e.a(strB, i, "=,;");
                    String strTrim2 = strB.substring(i, iA6).trim();
                    if (iA6 == strB.length() || strB.charAt(iA6) == ',' || strB.charAt(iA6) == ';') {
                        iA = iA6 + 1;
                        strTrim = null;
                    } else {
                        int iB2 = com.mbridge.msdk.thrid.okhttp.internal.http.e.b(strB, iA6 + 1);
                        if (iB2 >= strB.length() || strB.charAt(iB2) != '\"') {
                            iA = com.mbridge.msdk.thrid.okhttp.internal.http.e.a(strB, iB2, ",;");
                            strTrim = strB.substring(iB2, iA).trim();
                        } else {
                            int i3 = iB2 + 1;
                            int iA7 = com.mbridge.msdk.thrid.okhttp.internal.http.e.a(strB, i3, "\"");
                            strTrim = strB.substring(i3, iA7);
                            iA = iA7 + 1;
                        }
                    }
                    if (CacheControl.NO_CACHE.equalsIgnoreCase(strTrim2)) {
                        z2 = true;
                    } else if (CacheControl.NO_STORE.equalsIgnoreCase(strTrim2)) {
                        z3 = true;
                    } else {
                        if (CacheControl.MAX_AGE.equalsIgnoreCase(strTrim2)) {
                            iA2 = com.mbridge.msdk.thrid.okhttp.internal.http.e.a(strTrim, -1);
                        } else if (CacheControl.S_MAX_AGE.equalsIgnoreCase(strTrim2)) {
                            iA3 = com.mbridge.msdk.thrid.okhttp.internal.http.e.a(strTrim, -1);
                        } else if (CacheControl.PRIVATE.equalsIgnoreCase(strTrim2)) {
                            z4 = true;
                        } else if (CacheControl.PUBLIC.equalsIgnoreCase(strTrim2)) {
                            z5 = true;
                        } else if (CacheControl.MUST_REVALIDATE.equalsIgnoreCase(strTrim2)) {
                            z6 = true;
                        } else if (CacheControl.MAX_STALE.equalsIgnoreCase(strTrim2)) {
                            iA4 = com.mbridge.msdk.thrid.okhttp.internal.http.e.a(strTrim, Integer.MAX_VALUE);
                        } else if (CacheControl.MIN_FRESH.equalsIgnoreCase(strTrim2)) {
                            iA5 = com.mbridge.msdk.thrid.okhttp.internal.http.e.a(strTrim, -1);
                        } else if (CacheControl.ONLY_IF_CACHED.equalsIgnoreCase(strTrim2)) {
                            z7 = true;
                        } else if (CacheControl.NO_TRANSFORM.equalsIgnoreCase(strTrim2)) {
                            z8 = true;
                        } else if ("immutable".equalsIgnoreCase(strTrim2)) {
                            z9 = true;
                        }
                    }
                }
                i2++;
                rVar2 = rVar;
            } else if (!strA.equalsIgnoreCase(HttpHeaders.PRAGMA)) {
                i2++;
                rVar2 = rVar;
            }
            z = false;
            while (i < strB.length()) {
            }
            i2++;
            rVar2 = rVar;
        }
        return new c(z2, z3, iA2, iA3, z4, z5, z6, iA4, iA5, z7, z8, z9, !z ? null : str);
    }

    public boolean b() {
        return this.e;
    }

    public boolean c() {
        return this.f;
    }

    public int d() {
        return this.c;
    }

    public int e() {
        return this.h;
    }

    public int f() {
        return this.i;
    }

    public boolean g() {
        return this.g;
    }

    public boolean h() {
        return this.f8030a;
    }

    public boolean i() {
        return this.b;
    }

    public boolean j() {
        return this.j;
    }

    public String toString() {
        String str = this.m;
        if (str != null) {
            return str;
        }
        String strA = a();
        this.m = strA;
        return strA;
    }

    /* JADX INFO: compiled from: CacheControl.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f8031a;
        boolean b;
        int c = -1;
        int d = -1;
        int e = -1;
        boolean f;
        boolean g;
        boolean h;

        public a a(int i, TimeUnit timeUnit) {
            if (i < 0) {
                throw new IllegalArgumentException("maxStale < 0: " + i);
            }
            long seconds = timeUnit.toSeconds(i);
            this.d = seconds > SieveCacheKt.NodeLinkMask ? Integer.MAX_VALUE : (int) seconds;
            return this;
        }

        public a b() {
            this.f8031a = true;
            return this;
        }

        public a c() {
            this.f = true;
            return this;
        }

        public c a() {
            return new c(this);
        }
    }

    c(a aVar) {
        this.f8030a = aVar.f8031a;
        this.b = aVar.b;
        this.c = aVar.c;
        this.d = -1;
        this.e = false;
        this.f = false;
        this.g = false;
        this.h = aVar.d;
        this.i = aVar.e;
        this.j = aVar.f;
        this.k = aVar.g;
        this.l = aVar.h;
    }

    private String a() {
        StringBuilder sb = new StringBuilder();
        if (this.f8030a) {
            sb.append("no-cache, ");
        }
        if (this.b) {
            sb.append("no-store, ");
        }
        if (this.c != -1) {
            sb.append("max-age=").append(this.c).append(", ");
        }
        if (this.d != -1) {
            sb.append("s-maxage=").append(this.d).append(", ");
        }
        if (this.e) {
            sb.append("private, ");
        }
        if (this.f) {
            sb.append("public, ");
        }
        if (this.g) {
            sb.append("must-revalidate, ");
        }
        if (this.h != -1) {
            sb.append("max-stale=").append(this.h).append(", ");
        }
        if (this.i != -1) {
            sb.append("min-fresh=").append(this.i).append(", ");
        }
        if (this.j) {
            sb.append("only-if-cached, ");
        }
        if (this.k) {
            sb.append("no-transform, ");
        }
        if (this.l) {
            sb.append("immutable, ");
        }
        if (sb.length() == 0) {
            return "";
        }
        sb.delete(sb.length() - 2, sb.length());
        return sb.toString();
    }
}
