package com.inmobi.media;

import io.ktor.sse.ServerSentEventKt;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.i6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4546i6 implements Closeable {
    public static final Pattern p = Pattern.compile("[a-z0-9_-]{1,64}");
    public static final C4348b6 q = new C4348b6();
    public final File b;
    public final File c;
    public final File d;
    public final File e;
    public final InterfaceC4489g6 g;
    public final long j;
    public BufferedWriter l;
    public int m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ThreadPoolExecutor f6484a = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue());
    public final LinkedHashMap i = new LinkedHashMap(0, 0.75f, true);
    public long k = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f6485n = 0;
    public final CallableC4377c6 o = new CallableC4377c6(this);
    public final int f = 1;
    public final int h = 2;

    public C4546i6(File file, long j, InterfaceC4489g6 interfaceC4489g6) {
        this.b = file;
        this.c = new File(file, "journal");
        this.d = new File(file, "journal.tmp");
        this.e = new File(file, "journal.bkp");
        this.j = j;
        this.g = interfaceC4489g6;
    }

    public final void a() throws IOException {
        File file = this.d;
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
        Iterator it = this.i.values().iterator();
        while (it.hasNext()) {
            C4461f6 c4461f6 = (C4461f6) it.next();
            int i = 0;
            if (c4461f6.d == null) {
                while (i < this.h) {
                    this.k += c4461f6.b[i];
                    i++;
                }
            } else {
                c4461f6.d = null;
                while (i < this.h) {
                    File fileA = c4461f6.a(i);
                    if (fileA.exists() && !fileA.delete()) {
                        throw new IOException();
                    }
                    File fileB = c4461f6.b(i);
                    if (fileB.exists() && !fileB.delete()) {
                        throw new IOException();
                    }
                    i++;
                }
                it.remove();
            }
        }
    }

    public final void b() {
        C4844sl c4844sl = new C4844sl(new FileInputStream(this.c), AbstractC4705nn.f6603a);
        try {
            String strA = c4844sl.a();
            String strA2 = c4844sl.a();
            String strA3 = c4844sl.a();
            String strA4 = c4844sl.a();
            String strA5 = c4844sl.a();
            if (!"libcore.io.DiskLruCache".equals(strA) || !"1".equals(strA2) || !Integer.toString(this.f).equals(strA3) || !Integer.toString(this.h).equals(strA4) || !"".equals(strA5)) {
                throw new IOException("unexpected journal header: [" + strA + ", " + strA2 + ", " + strA4 + ", " + strA5 + "]");
            }
            int i = 0;
            while (true) {
                try {
                    c(c4844sl.a());
                    i++;
                } catch (EOFException unused) {
                    this.m = i - this.i.size();
                    AbstractC4705nn.a(c4844sl);
                    return;
                }
            }
        } catch (Throwable th) {
            AbstractC4705nn.a(c4844sl);
            throw th;
        }
    }

    public final void c(String str) throws IOException {
        String strSubstring;
        int iIndexOf = str.indexOf(32);
        if (iIndexOf == -1) {
            throw new IOException("unexpected journal line: ".concat(str));
        }
        int i = iIndexOf + 1;
        int iIndexOf2 = str.indexOf(32, i);
        if (iIndexOf2 == -1) {
            strSubstring = str.substring(i);
            if (iIndexOf == 6 && str.startsWith("REMOVE")) {
                this.i.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i, iIndexOf2);
        }
        C4461f6 c4461f6 = (C4461f6) this.i.get(strSubstring);
        if (c4461f6 == null) {
            c4461f6 = new C4461f6(this, strSubstring);
            this.i.put(strSubstring, c4461f6);
        }
        if (iIndexOf2 == -1 || iIndexOf != 5 || !str.startsWith("CLEAN")) {
            if (iIndexOf2 == -1 && iIndexOf == 5 && str.startsWith("DIRTY")) {
                c4461f6.d = new C4432e6(this, c4461f6);
                return;
            } else {
                if (iIndexOf2 != -1 || iIndexOf != 4 || !str.startsWith("READ")) {
                    throw new IOException("unexpected journal line: ".concat(str));
                }
                return;
            }
        }
        String[] strArrSplit = str.substring(iIndexOf2 + 1).split(ServerSentEventKt.SPACE);
        c4461f6.c = true;
        c4461f6.d = null;
        if (strArrSplit.length != c4461f6.e.h) {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArrSplit));
        }
        for (int i2 = 0; i2 < strArrSplit.length; i2++) {
            try {
                c4461f6.b[i2] = Long.parseLong(strArrSplit[i2]);
            } catch (NumberFormatException unused) {
                throw new IOException("unexpected journal line: " + Arrays.toString(strArrSplit));
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        if (this.l == null) {
            return;
        }
        Iterator it = new ArrayList(this.i.values()).iterator();
        while (it.hasNext()) {
            C4432e6 c4432e6 = ((C4461f6) it.next()).d;
            if (c4432e6 != null) {
                c4432e6.d.a(c4432e6, false);
            }
        }
        while (this.k > this.j) {
            d((String) ((Map.Entry) this.i.entrySet().iterator().next()).getKey());
        }
        this.l.close();
        this.l = null;
    }

    public final synchronized void d(String str) {
        if (this.l == null) {
            throw new IllegalStateException("cache is closed");
        }
        if (!p.matcher(str).matches()) {
            throw new IllegalArgumentException("keys must match regex [a-z0-9_-]{1,64}: \"" + str + "\"");
        }
        C4461f6 c4461f6 = (C4461f6) this.i.get(str);
        if (c4461f6 != null && c4461f6.d == null) {
            for (int i = 0; i < this.h; i++) {
                File file = c4461f6.a(i);
                if (this.g != null) {
                    Intrinsics.checkNotNullParameter(file, "file");
                    if (str != null && i == 0) {
                        String str2 = "";
                        try {
                            String strA = AbstractC4705nn.a(new InputStreamReader(new FileInputStream(file), AbstractC4705nn.b));
                            Intrinsics.checkNotNullExpressionValue(strA, "readFully(...)");
                            str2 = strA;
                        } catch (Exception unused) {
                        }
                        Map mapMutableMapOf = MapsKt.mutableMapOf(TuplesKt.to("urlKey", str), TuplesKt.to("url", str2));
                        C4589jm c4589jm = C4589jm.f6516a;
                        C4589jm.b("ResourceDiskCacheFileEvicted", mapMutableMapOf, EnumC4704nm.f6602a);
                    }
                }
                if (file.exists() && !file.delete()) {
                    throw new IOException("failed to delete " + file);
                }
                long j = this.k;
                long[] jArr = c4461f6.b;
                this.k = j - jArr[i];
                jArr[i] = 0;
            }
            this.m++;
            this.l.append((CharSequence) ("REMOVE " + str + '\n'));
            this.i.remove(str);
            int i2 = this.m;
            if (i2 >= 2000 && i2 >= this.i.size()) {
                this.f6484a.submit(this.o);
            }
        }
    }

    public final C4432e6 a(String str) {
        synchronized (this) {
            if (this.l != null) {
                if (p.matcher(str).matches()) {
                    C4461f6 c4461f6 = (C4461f6) this.i.get(str);
                    if (c4461f6 == null) {
                        c4461f6 = new C4461f6(this, str);
                        this.i.put(str, c4461f6);
                    } else if (c4461f6.d != null) {
                        return null;
                    }
                    C4432e6 c4432e6 = new C4432e6(this, c4461f6);
                    c4461f6.d = c4432e6;
                    this.l.write("DIRTY " + str + '\n');
                    this.l.flush();
                    return c4432e6;
                }
                throw new IllegalArgumentException("keys must match regex [a-z0-9_-]{1,64}: \"" + str + "\"");
            }
            throw new IllegalStateException("cache is closed");
        }
    }

    public final synchronized void c() {
        BufferedWriter bufferedWriter = this.l;
        if (bufferedWriter != null) {
            bufferedWriter.close();
        }
        BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.d), AbstractC4705nn.f6603a));
        try {
            bufferedWriter2.write("libcore.io.DiskLruCache");
            bufferedWriter2.write("\n");
            bufferedWriter2.write("1");
            bufferedWriter2.write("\n");
            bufferedWriter2.write(Integer.toString(this.f));
            bufferedWriter2.write("\n");
            bufferedWriter2.write(Integer.toString(this.h));
            bufferedWriter2.write("\n");
            bufferedWriter2.write("\n");
            for (C4461f6 c4461f6 : this.i.values()) {
                if (c4461f6.d != null) {
                    bufferedWriter2.write("DIRTY " + c4461f6.f6427a + '\n');
                } else {
                    StringBuilder sbAppend = new StringBuilder().append("CLEAN ").append(c4461f6.f6427a);
                    StringBuilder sb = new StringBuilder();
                    for (long j : c4461f6.b) {
                        sb.append(' ').append(j);
                    }
                    bufferedWriter2.write(sbAppend.append(sb.toString()).append('\n').toString());
                }
            }
            bufferedWriter2.close();
            if (this.c.exists()) {
                File file = this.c;
                File file2 = this.e;
                if (file2.exists() && !file2.delete()) {
                    throw new IOException();
                }
                if (!file.renameTo(file2)) {
                    throw new IOException();
                }
            }
            if (this.d.renameTo(this.c)) {
                this.e.delete();
                this.l = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.c, true), AbstractC4705nn.f6603a));
            } else {
                throw new IOException();
            }
        } catch (Throwable th) {
            bufferedWriter2.close();
            throw th;
        }
    }

    public final synchronized void a(C4432e6 c4432e6, boolean z) {
        int i;
        C4461f6 c4461f6 = c4432e6.f6408a;
        if (c4461f6.d == c4432e6) {
            if (z && !c4461f6.c) {
                for (int i2 = 0; i2 < this.h; i2++) {
                    if (c4432e6.b[i2]) {
                        if (!c4461f6.b(i2).exists()) {
                            c4432e6.d.a(c4432e6, false);
                            return;
                        }
                    } else {
                        c4432e6.d.a(c4432e6, false);
                        throw new IllegalStateException("Newly created entry didn't create value for index " + i2);
                    }
                }
            }
            for (int i3 = 0; i3 < this.h; i3++) {
                File fileB = c4461f6.b(i3);
                if (z) {
                    if (fileB.exists()) {
                        File fileA = c4461f6.a(i3);
                        fileB.renameTo(fileA);
                        long j = c4461f6.b[i3];
                        long length = fileA.length();
                        c4461f6.b[i3] = length;
                        this.k = (this.k - j) + length;
                    }
                } else if (fileB.exists() && !fileB.delete()) {
                    throw new IOException();
                }
            }
            this.m++;
            c4461f6.d = null;
            if (c4461f6.c | z) {
                c4461f6.c = true;
                BufferedWriter bufferedWriter = this.l;
                StringBuilder sbAppend = new StringBuilder("CLEAN ").append(c4461f6.f6427a);
                StringBuilder sb = new StringBuilder();
                for (long j2 : c4461f6.b) {
                    sb.append(' ').append(j2);
                }
                bufferedWriter.write(sbAppend.append(sb.toString()).append('\n').toString());
                if (z) {
                    this.f6485n++;
                }
            } else {
                this.i.remove(c4461f6.f6427a);
                this.l.write("REMOVE " + c4461f6.f6427a + '\n');
            }
            this.l.flush();
            if (this.k > this.j || ((i = this.m) >= 2000 && i >= this.i.size())) {
                this.f6484a.submit(this.o);
                return;
            }
            return;
        }
        throw new IllegalStateException("CurrentEditor of Entry didn't match with CurrentEditor instance.");
    }

    public final synchronized C4517h6 b(String key) {
        InputStream inputStream;
        if (this.l != null) {
            if (p.matcher(key).matches()) {
                C4461f6 c4461f6 = (C4461f6) this.i.get(key);
                if (c4461f6 == null) {
                    return null;
                }
                if (!c4461f6.c) {
                    return null;
                }
                InputStream[] inputStreamArr = new InputStream[this.h];
                for (int i = 0; i < this.h; i++) {
                    try {
                        inputStreamArr[i] = new FileInputStream(c4461f6.a(i));
                    } catch (FileNotFoundException unused) {
                        if (this.g != null) {
                            Intrinsics.checkNotNullParameter(key, "key");
                            Map mapMutableMapOf = MapsKt.mutableMapOf(TuplesKt.to("urlKey", key));
                            C4589jm c4589jm = C4589jm.f6516a;
                            C4589jm.b("ResourceDiskCacheFileMissing", mapMutableMapOf, EnumC4704nm.f6602a);
                        }
                        for (int i2 = 0; i2 < this.h && (inputStream = inputStreamArr[i2]) != null; i2++) {
                            AbstractC4705nn.a(inputStream);
                        }
                        return null;
                    }
                }
                this.m++;
                this.l.append((CharSequence) ("READ " + key + '\n'));
                int i3 = this.m;
                if (i3 >= 2000 && i3 >= this.i.size()) {
                    this.f6484a.submit(this.o);
                }
                return new C4517h6(inputStreamArr);
            }
            throw new IllegalArgumentException("keys must match regex [a-z0-9_-]{1,64}: \"" + key + "\"");
        }
        throw new IllegalStateException("cache is closed");
    }
}
