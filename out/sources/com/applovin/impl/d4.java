package com.applovin.impl;

import android.os.Process;
import android.os.SystemClock;
import androidx.core.util.Consumer;
import com.applovin.impl.d4;
import com.applovin.impl.sdk.utils.CollectionUtils;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;
import org.bouncycastle.i18n.ErrorBundle;

/* JADX INFO: loaded from: classes9.dex */
public class d4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final PriorityBlockingQueue f4721a = new PriorityBlockingQueue();
    private final com.applovin.impl.sdk.l b;

    /* JADX INFO: Access modifiers changed from: private */
    static class b extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final BlockingQueue f4722a;
        private final com.applovin.impl.sdk.l b;

        private void a() {
            b((c) this.f4722a.take());
        }

        /* JADX WARN: Removed duplicated region for block: B:57:0x00ee A[Catch: all -> 0x019d, TRY_LEAVE, TryCatch #13 {all -> 0x019d, blocks: (B:55:0x00d6, B:57:0x00ee, B:80:0x012f), top: B:111:0x00d6 }] */
        /* JADX WARN: Removed duplicated region for block: B:82:0x0162  */
        /* JADX WARN: Removed duplicated region for block: B:98:0x00fb A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private void b(final c cVar) {
            int i;
            HttpURLConnection httpURLConnection;
            byte[] bArrA;
            Throwable th;
            long j;
            byte[] bArr;
            Throwable th2;
            byte[] bArr2;
            HttpURLConnection httpURLConnectionA;
            long jElapsedRealtime;
            byte[] bArr3;
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            int responseCode = 0;
            try {
                httpURLConnectionA = a(cVar);
                try {
                    if (cVar.d != null && cVar.d.length > 0) {
                        httpURLConnectionA.setDoOutput(true);
                        httpURLConnectionA.setFixedLengthStreamingMode(cVar.d.length);
                        try {
                            OutputStream outputStream = httpURLConnectionA.getOutputStream();
                            try {
                                outputStream.write(cVar.d);
                                outputStream.close();
                            } finally {
                            }
                        } catch (Throwable th3) {
                            HashMap map = new HashMap();
                            CollectionUtils.putStringIfValid(ErrorBundle.DETAIL_ENTRY, "outputStream", map);
                            CollectionUtils.putStringIfValid("url", cVar.f4723a, map);
                            CollectionUtils.putStringIfValid("code", Integer.toString(0), map);
                            this.b.E().a("NetworkCommunicationThread", "processRequest", th3, map);
                            throw th3;
                        }
                    }
                    jElapsedRealtime2 = SystemClock.elapsedRealtime();
                    responseCode = httpURLConnectionA.getResponseCode();
                    jElapsedRealtime = SystemClock.elapsedRealtime();
                    if (responseCode > 0) {
                        try {
                            InputStream inputStream = httpURLConnectionA.getInputStream();
                            try {
                                bArrA = s0.a(inputStream, this.b);
                                if (inputStream != null) {
                                    try {
                                        inputStream.close();
                                    } catch (Throwable th4) {
                                        th = th4;
                                        try {
                                            HashMap map2 = new HashMap();
                                            CollectionUtils.putStringIfValid(ErrorBundle.DETAIL_ENTRY, "responseDataInputStream", map2);
                                            CollectionUtils.putStringIfValid("url", cVar.f4723a, map2);
                                            CollectionUtils.putStringIfValid("code", Integer.toString(responseCode), map2);
                                            this.b.E().a("NetworkCommunicationThread", "processRequest", th, map2);
                                            throw th;
                                        } catch (Throwable th5) {
                                            th = th5;
                                            httpURLConnection = httpURLConnectionA;
                                            i = responseCode;
                                            long j2 = jElapsedRealtime2;
                                            th = th;
                                            try {
                                                long jElapsedRealtime3 = SystemClock.elapsedRealtime();
                                                this.b.Q().a("NetworkCommunicationThread", th);
                                                this.b.Q();
                                                if (com.applovin.impl.sdk.p.a()) {
                                                    this.b.Q().d("NetworkCommunicationThread", "Failed to make HTTP request", th);
                                                }
                                                if (httpURLConnection == null) {
                                                    try {
                                                        InputStream errorStream = httpURLConnection.getErrorStream();
                                                        try {
                                                            byte[] bArrA2 = s0.a(errorStream, this.b);
                                                            if (errorStream != null) {
                                                                try {
                                                                    errorStream.close();
                                                                } catch (Throwable th6) {
                                                                    th = th6;
                                                                    j = j2;
                                                                    bArr = bArrA2;
                                                                    this.b.Q().a("NetworkCommunicationThread", th);
                                                                    HashMap map3 = new HashMap();
                                                                    CollectionUtils.putStringIfValid(ErrorBundle.DETAIL_ENTRY, "responseErrorDataInputStream", map3);
                                                                    CollectionUtils.putStringIfValid("url", cVar.f4723a, map3);
                                                                    CollectionUtils.putStringIfValid("code", Integer.toString(i), map3);
                                                                    this.b.E().a("NetworkCommunicationThread", "processRequest", th, map3);
                                                                    th2 = th;
                                                                    bArr2 = bArr;
                                                                    responseCode = i;
                                                                    httpURLConnectionA = httpURLConnection;
                                                                    jElapsedRealtime = jElapsedRealtime3;
                                                                    bArr3 = bArrA;
                                                                    jElapsedRealtime2 = j;
                                                                }
                                                            }
                                                            th2 = th;
                                                            jElapsedRealtime2 = j2;
                                                            responseCode = i;
                                                            httpURLConnectionA = httpURLConnection;
                                                            jElapsedRealtime = jElapsedRealtime3;
                                                            bArr3 = bArrA;
                                                            bArr2 = bArrA2;
                                                        } catch (Throwable th7) {
                                                            j = j2;
                                                            if (errorStream == null) {
                                                                throw th7;
                                                            }
                                                            try {
                                                                try {
                                                                    errorStream.close();
                                                                    throw th7;
                                                                } catch (Throwable th8) {
                                                                    th7.addSuppressed(th8);
                                                                    throw th7;
                                                                }
                                                            } catch (Throwable th9) {
                                                                th = th9;
                                                                bArr = null;
                                                                this.b.Q().a("NetworkCommunicationThread", th);
                                                                HashMap map32 = new HashMap();
                                                                CollectionUtils.putStringIfValid(ErrorBundle.DETAIL_ENTRY, "responseErrorDataInputStream", map32);
                                                                CollectionUtils.putStringIfValid("url", cVar.f4723a, map32);
                                                                CollectionUtils.putStringIfValid("code", Integer.toString(i), map32);
                                                                this.b.E().a("NetworkCommunicationThread", "processRequest", th, map32);
                                                                th2 = th;
                                                                bArr2 = bArr;
                                                                responseCode = i;
                                                                httpURLConnectionA = httpURLConnection;
                                                                jElapsedRealtime = jElapsedRealtime3;
                                                                bArr3 = bArrA;
                                                                jElapsedRealtime2 = j;
                                                                q7.a(httpURLConnectionA, this.b);
                                                                final d dVarA = d.a().a(responseCode).a(bArr3).b(bArr2).a(jElapsedRealtime - jElapsedRealtime2).a(th2).a();
                                                                cVar.g.execute(new Runnable() { // from class: com.applovin.impl.d4$b$$ExternalSyntheticLambda0
                                                                    @Override // java.lang.Runnable
                                                                    public final void run() {
                                                                        d4.b.a(cVar, dVarA);
                                                                    }
                                                                });
                                                            }
                                                        }
                                                    } catch (Throwable th10) {
                                                        th = th10;
                                                        j = j2;
                                                    }
                                                } else {
                                                    th2 = th;
                                                    responseCode = i;
                                                    httpURLConnectionA = httpURLConnection;
                                                    jElapsedRealtime = jElapsedRealtime3;
                                                    bArr3 = bArrA;
                                                    jElapsedRealtime2 = j2;
                                                    bArr2 = null;
                                                }
                                                q7.a(httpURLConnectionA, this.b);
                                                final d dVarA2 = d.a().a(responseCode).a(bArr3).b(bArr2).a(jElapsedRealtime - jElapsedRealtime2).a(th2).a();
                                                cVar.g.execute(new Runnable() { // from class: com.applovin.impl.d4$b$$ExternalSyntheticLambda0
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        d4.b.a(cVar, dVarA2);
                                                    }
                                                });
                                            } catch (Throwable th11) {
                                                q7.a(httpURLConnection, this.b);
                                                throw th11;
                                            }
                                        }
                                    }
                                }
                                bArr3 = bArrA;
                                bArr2 = null;
                                th2 = null;
                            } catch (Throwable th12) {
                                if (inputStream == null) {
                                    throw th12;
                                }
                                try {
                                    inputStream.close();
                                    throw th12;
                                } catch (Throwable th13) {
                                    th12.addSuppressed(th13);
                                    throw th12;
                                }
                                HashMap map22 = new HashMap();
                                CollectionUtils.putStringIfValid(ErrorBundle.DETAIL_ENTRY, "responseDataInputStream", map22);
                                CollectionUtils.putStringIfValid("url", cVar.f4723a, map22);
                                CollectionUtils.putStringIfValid("code", Integer.toString(responseCode), map22);
                                this.b.E().a("NetworkCommunicationThread", "processRequest", th, map22);
                                throw th;
                            }
                        } catch (Throwable th14) {
                            th = th14;
                            bArrA = null;
                        }
                    } else {
                        bArr2 = null;
                        th2 = null;
                        bArr3 = null;
                    }
                } catch (Throwable th15) {
                    th = th15;
                    httpURLConnection = httpURLConnectionA;
                    bArrA = null;
                    i = responseCode;
                    long j22 = jElapsedRealtime2;
                    th = th;
                    long jElapsedRealtime32 = SystemClock.elapsedRealtime();
                    this.b.Q().a("NetworkCommunicationThread", th);
                    this.b.Q();
                    if (com.applovin.impl.sdk.p.a()) {
                    }
                    if (httpURLConnection == null) {
                    }
                    q7.a(httpURLConnectionA, this.b);
                    final d dVarA22 = d.a().a(responseCode).a(bArr3).b(bArr2).a(jElapsedRealtime - jElapsedRealtime2).a(th2).a();
                    cVar.g.execute(new Runnable() { // from class: com.applovin.impl.d4$b$$ExternalSyntheticLambda0
                        @Override // java.lang.Runnable
                        public final void run() {
                            d4.b.a(cVar, dVarA22);
                        }
                    });
                }
            } catch (Throwable th16) {
                th = th16;
                i = 0;
                httpURLConnection = null;
                bArrA = null;
            }
            q7.a(httpURLConnectionA, this.b);
            final d dVarA222 = d.a().a(responseCode).a(bArr3).b(bArr2).a(jElapsedRealtime - jElapsedRealtime2).a(th2).a();
            cVar.g.execute(new Runnable() { // from class: com.applovin.impl.d4$b$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    d4.b.a(cVar, dVarA222);
                }
            });
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Process.setThreadPriority(10);
            while (true) {
                try {
                    a();
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            }
        }

        private b(BlockingQueue blockingQueue, int i, com.applovin.impl.sdk.l lVar) {
            super("AppLovinSdk:network");
            if (blockingQueue == null) {
                throw new IllegalArgumentException("No request queue specified");
            }
            if (lVar == null) {
                throw new IllegalArgumentException("No sdk specified");
            }
            this.f4722a = blockingQueue;
            this.b = lVar;
            setPriority(((Integer) lVar.a(z4.S)).intValue());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void a(c cVar, d dVar) {
            cVar.f.accept(dVar);
        }

        private HttpURLConnection a(c cVar) throws ProtocolException {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(cVar.f4723a).openConnection();
            httpURLConnection.setRequestMethod(cVar.b);
            httpURLConnection.setConnectTimeout(cVar.e);
            httpURLConnection.setReadTimeout(cVar.e);
            httpURLConnection.setDefaultUseCaches(false);
            httpURLConnection.setAllowUserInteraction(false);
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setInstanceFollowRedirects(true);
            httpURLConnection.setDoInput(true);
            if (!cVar.c.isEmpty()) {
                for (Map.Entry entry : cVar.c.entrySet()) {
                    httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
                }
            }
            return httpURLConnection;
        }
    }

    public static class c implements Comparable {
        private static final AtomicInteger i = new AtomicInteger();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f4723a;
        private final String b;
        private final Map c;
        private final byte[] d;
        private final int e;
        private final Consumer f;
        private final Executor g;
        private final int h;

        public static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private String f4724a;
            private String b;
            private Map c = new HashMap();
            private byte[] d;
            private int e;
            private Consumer f;
            private Executor g;

            public a a(String str) {
                this.f4724a = str;
                return this;
            }

            public a b(String str) {
                this.b = str;
                return this;
            }

            public a a(Map map) {
                if (map == null) {
                    map = new HashMap();
                }
                this.c = map;
                return this;
            }

            public a a(String str, String str2) {
                this.c.put(str, str2);
                return this;
            }

            public a a(byte[] bArr) {
                this.d = bArr;
                return this;
            }

            public a a(int i) {
                this.e = i;
                return this;
            }

            public a a(Consumer consumer) {
                this.f = consumer;
                return this;
            }

            public a a(Executor executor) {
                this.g = executor;
                return this;
            }

            public c a() {
                return new c(this);
            }
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public int compareTo(c cVar) {
            return this.h - cVar.h;
        }

        private c(a aVar) {
            this.f4723a = aVar.f4724a;
            this.b = aVar.b;
            this.c = aVar.c != null ? aVar.c : Collections.emptyMap();
            this.d = aVar.d;
            this.e = aVar.e;
            this.f = aVar.f;
            this.g = aVar.g;
            this.h = i.incrementAndGet();
        }
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f4725a;
        private final byte[] b;
        private final byte[] c;
        private final long d;
        private final Throwable e;

        public static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private int f4726a;
            private byte[] b;
            private byte[] c;
            private long d;
            private Throwable e;

            public a a(int i) {
                this.f4726a = i;
                return this;
            }

            public a b(byte[] bArr) {
                this.c = bArr;
                return this;
            }

            public a a(byte[] bArr) {
                this.b = bArr;
                return this;
            }

            public a a(Throwable th) {
                this.e = th;
                return this;
            }

            public a a(long j) {
                this.d = j;
                return this;
            }

            public d a() {
                return new d(this);
            }
        }

        public static a a() {
            return new a();
        }

        public int b() {
            return this.f4725a;
        }

        public int c() throws Throwable {
            Throwable th = this.e;
            if (th == null) {
                return this.f4725a;
            }
            throw th;
        }

        public byte[] d() throws Throwable {
            Throwable th = this.e;
            if (th == null) {
                return this.b;
            }
            throw th;
        }

        public long e() {
            return this.d;
        }

        public byte[] f() {
            return this.c;
        }

        private d(a aVar) {
            this.f4725a = aVar.f4726a;
            this.b = aVar.b;
            this.c = aVar.c;
            this.d = aVar.d;
            this.e = aVar.e;
        }
    }

    public d4(com.applovin.impl.sdk.l lVar) {
        this.b = lVar;
    }

    public void a() {
        for (int i = 0; i < ((Integer) this.b.a(z4.R)).intValue(); i++) {
            new b(this.f4721a, i, this.b).start();
        }
    }

    public void a(c cVar) {
        if (cVar != null) {
            this.f4721a.add(cVar);
            return;
        }
        throw new IllegalArgumentException("No request specified");
    }
}
