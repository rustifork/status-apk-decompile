package com.mbridge.msdk.thrid.okhttp.internal.cache;

import androidx.compose.material3.internal.CalendarModelKt;
import com.google.common.net.HttpHeaders;
import com.mbridge.msdk.thrid.okhttp.a0;
import com.mbridge.msdk.thrid.okhttp.internal.http.d;
import com.mbridge.msdk.thrid.okhttp.internal.http.e;
import com.mbridge.msdk.thrid.okhttp.r;
import com.mbridge.msdk.thrid.okhttp.y;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: CacheStrategy.java */
/* JADX INFO: loaded from: classes14.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final y f8046a;

    @Nullable
    public final a0 b;

    b(y yVar, a0 a0Var) {
        this.f8046a = yVar;
        this.b = a0Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0056, code lost:
    
        if (r3.h().b() == false) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean a(a0 a0Var, y yVar) {
        int iK = a0Var.k();
        if (iK != 200 && iK != 410 && iK != 414 && iK != 501 && iK != 203 && iK != 204) {
            if (iK != 307) {
                if (iK != 308 && iK != 404 && iK != 405) {
                    switch (iK) {
                        case 300:
                        case 301:
                            break;
                        case 302:
                            break;
                        default:
                            return false;
                    }
                }
            }
            if (a0Var.b(HttpHeaders.EXPIRES) == null) {
                if (a0Var.h().d() == -1) {
                    if (!a0Var.h().c()) {
                    }
                }
            }
        }
        return (a0Var.h().i() || yVar.b().i()) ? false : true;
    }

    /* JADX INFO: compiled from: CacheStrategy.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final long f8047a;
        final y b;
        final a0 c;
        private Date d;
        private String e;
        private Date f;
        private String g;
        private Date h;
        private long i;
        private long j;
        private String k;
        private int l;

        public a(long j, y yVar, a0 a0Var) {
            this.l = -1;
            this.f8047a = j;
            this.b = yVar;
            this.c = a0Var;
            if (a0Var != null) {
                this.i = a0Var.t();
                this.j = a0Var.r();
                r rVarM = a0Var.m();
                int iB = rVarM.b();
                for (int i = 0; i < iB; i++) {
                    String strA = rVarM.a(i);
                    String strB = rVarM.b(i);
                    if (HttpHeaders.DATE.equalsIgnoreCase(strA)) {
                        this.d = d.a(strB);
                        this.e = strB;
                    } else if (HttpHeaders.EXPIRES.equalsIgnoreCase(strA)) {
                        this.h = d.a(strB);
                    } else if (HttpHeaders.LAST_MODIFIED.equalsIgnoreCase(strA)) {
                        this.f = d.a(strB);
                        this.g = strB;
                    } else if ("ETag".equalsIgnoreCase(strA)) {
                        this.k = strB;
                    } else if (HttpHeaders.AGE.equalsIgnoreCase(strA)) {
                        this.l = e.a(strB, -1);
                    }
                }
            }
        }

        private long a() {
            Date date = this.d;
            long jMax = date != null ? Math.max(0L, this.j - date.getTime()) : 0L;
            int i = this.l;
            if (i != -1) {
                jMax = Math.max(jMax, TimeUnit.SECONDS.toMillis(i));
            }
            long j = this.j;
            return jMax + (j - this.i) + (this.f8047a - j);
        }

        private long b() {
            if (this.c.h().d() != -1) {
                return TimeUnit.SECONDS.toMillis(r0.d());
            }
            if (this.h != null) {
                Date date = this.d;
                long time = this.h.getTime() - (date != null ? date.getTime() : this.j);
                if (time > 0) {
                    return time;
                }
                return 0L;
            }
            if (this.f != null && this.c.s().g().k() == null) {
                Date date2 = this.d;
                long time2 = (date2 != null ? date2.getTime() : this.i) - this.f.getTime();
                if (time2 > 0) {
                    return time2 / 10;
                }
            }
            return 0L;
        }

        private b d() {
            String str;
            if (this.c == null) {
                return new b(this.b, null);
            }
            if (this.b.d() && this.c.l() == null) {
                return new b(this.b, null);
            }
            if (!b.a(this.c, this.b)) {
                return new b(this.b, null);
            }
            com.mbridge.msdk.thrid.okhttp.c cVarB = this.b.b();
            if (cVarB.h() || a(this.b)) {
                return new b(this.b, null);
            }
            com.mbridge.msdk.thrid.okhttp.c cVarH = this.c.h();
            long jA = a();
            long jB = b();
            if (cVarB.d() != -1) {
                jB = Math.min(jB, TimeUnit.SECONDS.toMillis(cVarB.d()));
            }
            long millis = 0;
            long millis2 = cVarB.f() != -1 ? TimeUnit.SECONDS.toMillis(cVarB.f()) : 0L;
            if (!cVarH.g() && cVarB.e() != -1) {
                millis = TimeUnit.SECONDS.toMillis(cVarB.e());
            }
            if (!cVarH.h()) {
                long j = millis2 + jA;
                if (j < millis + jB) {
                    a0.a aVarP = this.c.p();
                    if (j >= jB) {
                        aVarP.a(HttpHeaders.WARNING, "110 HttpURLConnection \"Response is stale\"");
                    }
                    if (jA > CalendarModelKt.MillisecondsIn24Hours && e()) {
                        aVarP.a(HttpHeaders.WARNING, "113 HttpURLConnection \"Heuristic expiration\"");
                    }
                    return new b(null, aVarP.a());
                }
            }
            String str2 = this.k;
            if (str2 != null) {
                str = HttpHeaders.IF_NONE_MATCH;
            } else {
                if (this.f != null) {
                    str2 = this.g;
                } else {
                    if (this.d == null) {
                        return new b(this.b, null);
                    }
                    str2 = this.e;
                }
                str = HttpHeaders.IF_MODIFIED_SINCE;
            }
            r.a aVarA = this.b.c().a();
            com.mbridge.msdk.thrid.okhttp.internal.a.f8041a.a(aVarA, str, str2);
            return new b(this.b.f().a(aVarA.a()).a(), this.c);
        }

        private boolean e() {
            return this.c.h().d() == -1 && this.h == null;
        }

        public b c() {
            b bVarD = d();
            return (bVarD.f8046a == null || !this.b.b().j()) ? bVarD : new b(null, null);
        }

        private static boolean a(y yVar) {
            return (yVar.a(HttpHeaders.IF_MODIFIED_SINCE) == null && yVar.a(HttpHeaders.IF_NONE_MATCH) == null) ? false : true;
        }
    }
}
