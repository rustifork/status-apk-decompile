package com.bytedance.sdk.component.Cc.EO.IlO.IlO;

import android.util.Log;
import com.bytedance.sdk.component.utils.NV;
import com.facebook.cache.disk.DefaultDiskStorage;
import io.ktor.sse.ServerSentEventKt;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes9.dex */
public final class IlO implements Closeable {
    private final File Bc;
    private final File Cc;
    private long DmF;
    final ExecutorService MY;
    private final int NV;
    private int bWL;
    private final int lEW;
    private Writer rp;
    private final File tV;
    private final File vCE;
    static final Pattern IlO = Pattern.compile("[a-z0-9_-]{1,120}");
    public static final OutputStream EO = new OutputStream() { // from class: com.bytedance.sdk.component.Cc.EO.IlO.IlO.IlO.2
        @Override // java.io.OutputStream
        public void write(int i) throws IOException {
        }
    };
    private long EV = 0;
    private final LinkedHashMap<String, MY> hp = new LinkedHashMap<>(0, 0.75f, true);
    private long ea = -1;
    private long zPa = 0;

    /* JADX INFO: renamed from: cl, reason: collision with root package name */
    private final Callable<Void> f5346cl = new Callable<Void>() { // from class: com.bytedance.sdk.component.Cc.EO.IlO.IlO.IlO.1
        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: IlO, reason: merged with bridge method [inline-methods] */
        public Void call() throws Exception {
            synchronized (IlO.this) {
                if (IlO.this.rp == null) {
                    return null;
                }
                IlO.this.lEW();
                if (IlO.this.vCE()) {
                    IlO.this.Cc();
                    IlO.this.bWL = 0;
                }
                return null;
            }
        }
    };

    private IlO(File file, int i, int i2, long j, ExecutorService executorService) {
        this.tV = file;
        this.lEW = i;
        this.Cc = new File(file, "journal");
        this.vCE = new File(file, "journal.tmp");
        this.Bc = new File(file, "journal.bkp");
        this.NV = i2;
        this.DmF = j;
        this.MY = executorService;
    }

    public static IlO IlO(File file, int i, int i2, long j, ExecutorService executorService) throws IOException {
        if (j <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        if (i2 <= 0) {
            throw new IllegalArgumentException("valueCount <= 0");
        }
        File file2 = new File(file, "journal.bkp");
        if (file2.exists()) {
            File file3 = new File(file, "journal");
            if (file3.exists()) {
                file2.delete();
            } else {
                IlO(file2, file3, false);
            }
        }
        IlO ilO = new IlO(file, i, i2, j, executorService);
        if (ilO.Cc.exists()) {
            try {
                ilO.EO();
                ilO.tV();
                return ilO;
            } catch (IOException e) {
                Log.w("DiskLruCache ", file + " is corrupt: " + e.getMessage() + ", removing");
                ilO.MY();
            }
        }
        file.mkdirs();
        IlO ilO2 = new IlO(file, i, i2, j, executorService);
        ilO2.Cc();
        return ilO2;
    }

    private void EO() throws IOException {
        com.bytedance.sdk.component.Cc.EO.IlO.IlO.EO eo = new com.bytedance.sdk.component.Cc.EO.IlO.IlO.EO(new FileInputStream(this.Cc), tV.IlO);
        try {
            String strIlO = eo.IlO();
            String strIlO2 = eo.IlO();
            String strIlO3 = eo.IlO();
            String strIlO4 = eo.IlO();
            String strIlO5 = eo.IlO();
            if (!"libcore.io.DiskLruCache".equals(strIlO) || !"1".equals(strIlO2) || !Integer.toString(this.lEW).equals(strIlO3) || !Integer.toString(this.NV).equals(strIlO4) || !"".equals(strIlO5)) {
                throw new IOException("unexpected journal header: [" + strIlO + ", " + strIlO2 + ", " + strIlO4 + ", " + strIlO5 + "]");
            }
            int i = 0;
            while (true) {
                try {
                    tV(eo.IlO());
                    i++;
                } catch (EOFException unused) {
                    this.bWL = i - this.hp.size();
                    if (eo.MY()) {
                        Cc();
                    } else {
                        this.rp = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.Cc, true), tV.IlO));
                    }
                    NV.IlO(eo);
                    return;
                }
            }
        } catch (Throwable th) {
            NV.IlO(eo);
            throw th;
        }
    }

    private void tV(String str) throws IOException {
        String strSubstring;
        int iIndexOf = str.indexOf(32);
        if (iIndexOf == -1) {
            throw new IOException("unexpected journal line: ".concat(String.valueOf(str)));
        }
        int i = iIndexOf + 1;
        int iIndexOf2 = str.indexOf(32, i);
        if (iIndexOf2 == -1) {
            strSubstring = str.substring(i);
            if (iIndexOf == 6 && str.startsWith("REMOVE")) {
                this.hp.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i, iIndexOf2);
        }
        MY my = this.hp.get(strSubstring);
        if (my == null) {
            my = new MY(strSubstring);
            this.hp.put(strSubstring, my);
        }
        if (iIndexOf2 != -1 && iIndexOf == 5 && str.startsWith("CLEAN")) {
            String[] strArrSplit = str.substring(iIndexOf2 + 1).split(ServerSentEventKt.SPACE);
            my.tV = true;
            my.Cc = null;
            my.IlO(strArrSplit);
            return;
        }
        if (iIndexOf2 != -1 || iIndexOf != 5 || !str.startsWith("DIRTY")) {
            if (iIndexOf2 != -1 || iIndexOf != 4 || !str.startsWith("READ")) {
                throw new IOException("unexpected journal line: ".concat(String.valueOf(str)));
            }
            return;
        }
        my.Cc = new C0227IlO(my);
    }

    private void tV() throws IOException {
        IlO(this.vCE);
        Iterator<MY> it = this.hp.values().iterator();
        while (it.hasNext()) {
            MY next = it.next();
            int i = 0;
            if (next.Cc == null) {
                while (i < this.NV) {
                    this.EV += next.EO[i];
                    i++;
                }
            } else {
                next.Cc = null;
                while (i < this.NV) {
                    IlO(next.IlO(i));
                    IlO(next.MY(i));
                    i++;
                }
                it.remove();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void Cc() throws IOException {
        Writer writer = this.rp;
        if (writer != null) {
            writer.close();
        }
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.vCE), tV.IlO));
        try {
            bufferedWriter.write("libcore.io.DiskLruCache");
            bufferedWriter.write("\n");
            bufferedWriter.write("1");
            bufferedWriter.write("\n");
            bufferedWriter.write(Integer.toString(this.lEW));
            bufferedWriter.write("\n");
            bufferedWriter.write(Integer.toString(this.NV));
            bufferedWriter.write("\n");
            bufferedWriter.write("\n");
            for (MY my : this.hp.values()) {
                if (my.Cc != null) {
                    bufferedWriter.write("DIRTY " + my.MY + '\n');
                } else {
                    bufferedWriter.write("CLEAN " + my.MY + my.IlO() + '\n');
                }
            }
            bufferedWriter.close();
            if (this.Cc.exists()) {
                IlO(this.Cc, this.Bc, true);
            }
            IlO(this.vCE, this.Cc, false);
            this.Bc.delete();
            this.rp = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.Cc, true), tV.IlO));
        } catch (Throwable th) {
            bufferedWriter.close();
            throw th;
        }
    }

    private static void IlO(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    private static void IlO(File file, File file2, boolean z) throws IOException {
        if (z) {
            IlO(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    public synchronized EO IlO(String str) throws Throwable {
        Throwable th;
        InputStream inputStream;
        try {
            Bc();
            Cc(str);
            MY my = this.hp.get(str);
            if (my == null) {
                return null;
            }
            if (!my.tV) {
                return null;
            }
            InputStream[] inputStreamArr = new InputStream[this.NV];
            for (int i = 0; i < this.NV; i++) {
                try {
                    try {
                        try {
                            inputStreamArr[i] = new FileInputStream(my.IlO(i));
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } catch (FileNotFoundException unused) {
                        for (int i2 = 0; i2 < this.NV && (inputStream = inputStreamArr[i2]) != null; i2++) {
                            NV.IlO(inputStream);
                        }
                        return null;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    th = th;
                }
            }
            this.bWL++;
            this.rp.append((CharSequence) ("READ " + str + '\n'));
            if (vCE()) {
                this.MY.submit(this.f5346cl);
            }
            return new EO(str, my.vCE, inputStreamArr, my.EO);
        } catch (Throwable th4) {
            th = th4;
        }
        th = th;
        throw th;
    }

    public C0227IlO MY(String str) throws IOException {
        return IlO(str, -1L);
    }

    private synchronized C0227IlO IlO(String str, long j) throws IOException {
        Bc();
        Cc(str);
        MY my = this.hp.get(str);
        if (j != -1 && (my == null || my.vCE != j)) {
            return null;
        }
        if (my == null) {
            my = new MY(str);
            this.hp.put(str, my);
        } else if (my.Cc != null) {
            return null;
        }
        C0227IlO c0227IlO = new C0227IlO(my);
        my.Cc = c0227IlO;
        this.rp.write("DIRTY " + str + '\n');
        this.rp.flush();
        return c0227IlO;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void IlO(C0227IlO c0227IlO, boolean z) throws IOException {
        MY my = c0227IlO.MY;
        if (my.Cc != c0227IlO) {
            throw new IllegalStateException();
        }
        if (z && !my.tV) {
            for (int i = 0; i < this.NV; i++) {
                if (!c0227IlO.EO[i]) {
                    c0227IlO.MY();
                    throw new IllegalStateException("Newly created entry didn't create value for index ".concat(String.valueOf(i)));
                }
                if (!my.MY(i).exists()) {
                    c0227IlO.MY();
                    return;
                }
            }
        }
        for (int i2 = 0; i2 < this.NV; i2++) {
            File fileMY = my.MY(i2);
            if (z) {
                if (fileMY.exists()) {
                    File fileIlO = my.IlO(i2);
                    fileMY.renameTo(fileIlO);
                    long j = my.EO[i2];
                    long length = fileIlO.length();
                    my.EO[i2] = length;
                    this.EV = (this.EV - j) + length;
                }
            } else {
                IlO(fileMY);
            }
        }
        this.bWL++;
        my.Cc = null;
        if (my.tV | z) {
            my.tV = true;
            this.rp.write("CLEAN " + my.MY + my.IlO() + '\n');
            if (z) {
                long j2 = this.zPa;
                this.zPa = 1 + j2;
                my.vCE = j2;
            }
        } else {
            this.hp.remove(my.MY);
            this.rp.write("REMOVE " + my.MY + '\n');
        }
        this.rp.flush();
        if (this.EV > this.DmF || vCE()) {
            this.MY.submit(this.f5346cl);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean vCE() {
        int i = this.bWL;
        return i >= 2000 && i >= this.hp.size();
    }

    public synchronized boolean EO(String str) throws IOException {
        Bc();
        Cc(str);
        MY my = this.hp.get(str);
        if (my != null && my.Cc == null) {
            for (int i = 0; i < this.NV; i++) {
                File fileIlO = my.IlO(i);
                if (fileIlO.exists() && !fileIlO.delete()) {
                    throw new IOException("failed to delete ".concat(String.valueOf(fileIlO)));
                }
                this.EV -= my.EO[i];
                my.EO[i] = 0;
            }
            this.bWL++;
            this.rp.append((CharSequence) ("REMOVE " + str + '\n'));
            this.hp.remove(str);
            if (vCE()) {
                this.MY.submit(this.f5346cl);
            }
            return true;
        }
        return false;
    }

    private void Bc() {
        if (this.rp == null) {
            throw new IllegalStateException("cache is closed");
        }
    }

    public synchronized void IlO() throws IOException {
        Bc();
        lEW();
        this.rp.flush();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        if (this.rp == null) {
            return;
        }
        for (MY my : new ArrayList(this.hp.values())) {
            if (my.Cc != null) {
                my.Cc.MY();
            }
        }
        lEW();
        this.rp.close();
        this.rp = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lEW() throws IOException {
        long j = this.DmF;
        long j2 = this.ea;
        if (j2 >= 0) {
            j = j2;
        }
        while (this.EV > j) {
            EO(this.hp.entrySet().iterator().next().getKey());
        }
        this.ea = -1L;
    }

    public void MY() throws IOException {
        close();
        tV.IlO(this.tV);
    }

    private void Cc(String str) {
        if (!IlO.matcher(str).matches()) {
            throw new IllegalArgumentException("keys must match regex [a-z0-9_-]{1,120}: \"" + str + "\"");
        }
    }

    public final class EO implements Closeable {
        private final long[] Cc;
        private final long EO;
        private final String MY;
        private final InputStream[] tV;

        private EO(String str, long j, InputStream[] inputStreamArr, long[] jArr) {
            this.MY = str;
            this.EO = j;
            this.tV = inputStreamArr;
            this.Cc = jArr;
        }

        public InputStream IlO(int i) {
            return this.tV[i];
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            for (InputStream inputStream : this.tV) {
                NV.IlO(inputStream);
            }
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.component.Cc.EO.IlO.IlO.IlO$IlO, reason: collision with other inner class name */
    public final class C0227IlO {
        private boolean Cc;
        private final boolean[] EO;
        private final MY MY;
        private boolean tV;

        private C0227IlO(MY my) {
            this.MY = my;
            this.EO = my.tV ? null : new boolean[IlO.this.NV];
        }

        public OutputStream IlO(int i) throws IOException {
            FileOutputStream fileOutputStream;
            C0228IlO c0228IlO;
            if (i < 0 || i >= IlO.this.NV) {
                throw new IllegalArgumentException("Expected index " + i + " to be greater than 0 and less than the maximum value count of " + IlO.this.NV);
            }
            synchronized (IlO.this) {
                if (this.MY.Cc != this) {
                    throw new IllegalStateException();
                }
                if (!this.MY.tV) {
                    this.EO[i] = true;
                }
                File fileMY = this.MY.MY(i);
                try {
                    fileOutputStream = new FileOutputStream(fileMY);
                } catch (FileNotFoundException unused) {
                    IlO.this.tV.mkdirs();
                    try {
                        fileOutputStream = new FileOutputStream(fileMY);
                    } catch (FileNotFoundException unused2) {
                        return IlO.EO;
                    }
                }
                c0228IlO = new C0228IlO(fileOutputStream);
            }
            return c0228IlO;
        }

        public void IlO() throws IOException {
            if (this.tV) {
                IlO.this.IlO(this, false);
                IlO.this.EO(this.MY.MY);
            } else {
                IlO.this.IlO(this, true);
            }
            this.Cc = true;
        }

        public void MY() throws IOException {
            IlO.this.IlO(this, false);
        }

        /* JADX INFO: renamed from: com.bytedance.sdk.component.Cc.EO.IlO.IlO.IlO$IlO$IlO, reason: collision with other inner class name */
        private class C0228IlO extends FilterOutputStream {
            private C0228IlO(OutputStream outputStream) {
                super(outputStream);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public void write(int i) {
                try {
                    this.out.write(i);
                } catch (IOException unused) {
                    C0227IlO.this.tV = true;
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public void write(byte[] bArr, int i, int i2) {
                try {
                    this.out.write(bArr, i, i2);
                } catch (IOException unused) {
                    C0227IlO.this.tV = true;
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                try {
                    this.out.close();
                } catch (IOException unused) {
                    C0227IlO.this.tV = true;
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
            public void flush() {
                try {
                    this.out.flush();
                } catch (IOException unused) {
                    C0227IlO.this.tV = true;
                }
            }
        }
    }

    private final class MY {
        private C0227IlO Cc;
        private final long[] EO;
        private final String MY;
        private boolean tV;
        private long vCE;

        private MY(String str) {
            this.MY = str;
            this.EO = new long[IlO.this.NV];
        }

        public String IlO() throws IOException {
            StringBuilder sb = new StringBuilder();
            for (long j : this.EO) {
                sb.append(' ').append(j);
            }
            return sb.toString();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void IlO(String[] strArr) throws IOException {
            if (strArr.length != IlO.this.NV) {
                throw MY(strArr);
            }
            for (int i = 0; i < strArr.length; i++) {
                try {
                    this.EO[i] = Long.parseLong(strArr[i]);
                } catch (NumberFormatException unused) {
                    throw MY(strArr);
                }
            }
        }

        private IOException MY(String[] strArr) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        public File IlO(int i) {
            return new File(IlO.this.tV, this.MY + "." + i);
        }

        public File MY(int i) {
            return new File(IlO.this.tV, this.MY + "." + i + DefaultDiskStorage.FileType.TEMP);
        }
    }
}
