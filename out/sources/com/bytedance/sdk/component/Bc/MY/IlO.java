package com.bytedance.sdk.component.Bc.MY;

import android.text.TextUtils;
import android.util.Log;
import com.bytedance.sdk.component.MY.IlO.EV;
import com.bytedance.sdk.component.MY.IlO.bWL;
import com.bytedance.sdk.component.MY.IlO.rp;
import com.bytedance.sdk.component.MY.IlO.vCE;
import com.google.common.net.HttpHeaders;
import com.inmobi.unification.sdk.InitializationStatus;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.util.HashMap;
import java.util.Map;
import java.util.zip.GZIPInputStream;

/* JADX INFO: loaded from: classes9.dex */
public class IlO extends EO {
    public File IlO;
    public File MY;
    private volatile boolean NV;

    public IlO(EV ev) {
        super(ev);
    }

    public void IlO(String str, String str2) {
        File file = new File(str);
        if (file.isFile()) {
            file.delete();
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        this.IlO = new File(str, str2);
        this.MY = new File(str, str2 + ".temp");
    }

    public void IlO(final com.bytedance.sdk.component.Bc.IlO.IlO ilO) {
        File file = this.IlO;
        if (file == null || this.MY == null) {
            if (ilO != null) {
                ilO.IlO(this, new IOException("File info is null, please exec setFileInfo(String dir, String fileName)"));
                return;
            }
            return;
        }
        if (file.exists() && this.IlO.length() != 0 && ilO != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            com.bytedance.sdk.component.Bc.MY my = new com.bytedance.sdk.component.Bc.MY(true, 200, InitializationStatus.SUCCESS, null, null, jCurrentTimeMillis, jCurrentTimeMillis);
            my.IlO(this.IlO);
            ilO.IlO(this, my);
            return;
        }
        long length = this.MY.length();
        final long j = length >= 0 ? length : 0L;
        rp.IlO ilO2 = new rp.IlO();
        ilO2.IlO((Object) EO());
        MY("Range", "bytes=" + j + "-");
        if (TextUtils.isEmpty(this.lEW)) {
            ilO.IlO(this, new IOException("Url is Empty"));
            return;
        }
        try {
            ilO2.MY(this.lEW);
            if (!TextUtils.isEmpty(this.Cc)) {
                ilO2.IlO(this.Cc);
            }
            if (this.vCE > 0) {
                ilO2.IlO(this.vCE);
            }
            IlO(ilO2);
            com.bytedance.sdk.component.MY.IlO.MY myIlO = this.EO.IlO(ilO2.IlO().MY());
            if (myIlO == null) {
                ilO.IlO(this, new IOException("new call error"));
            } else {
                myIlO.IlO(new com.bytedance.sdk.component.MY.IlO.EO() { // from class: com.bytedance.sdk.component.Bc.MY.IlO.1
                    @Override // com.bytedance.sdk.component.MY.IlO.EO
                    public void IlO(com.bytedance.sdk.component.MY.IlO.MY my2, IOException iOException) {
                        com.bytedance.sdk.component.Bc.IlO.IlO ilO3 = ilO;
                        if (ilO3 != null) {
                            ilO3.IlO(IlO.this, iOException);
                        }
                        IlO.this.Cc();
                    }

                    /* JADX WARN: Removed duplicated region for block: B:126:0x0192 A[SYNTHETIC] */
                    /* JADX WARN: Removed duplicated region for block: B:53:0x0162 A[Catch: all -> 0x021a, TryCatch #7 {all -> 0x021a, blocks: (B:45:0x0139, B:47:0x0147, B:49:0x014b, B:50:0x0151, B:51:0x0158, B:53:0x0162, B:55:0x016e, B:58:0x017f, B:61:0x018a, B:62:0x0191, B:57:0x0176, B:64:0x0194, B:66:0x019c, B:69:0x01a8, B:71:0x01b2, B:73:0x01be, B:75:0x01cc, B:76:0x01db, B:77:0x01e8, B:80:0x0202), top: B:120:0x0139 }] */
                    @Override // com.bytedance.sdk.component.MY.IlO.EO
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public void IlO(com.bytedance.sdk.component.MY.IlO.MY my2, bWL bwl) throws IOException {
                        RandomAccessFile randomAccessFile;
                        long j2;
                        InputStream inputStreamEO;
                        byte[] bArr;
                        int i;
                        long j3;
                        int i2;
                        if (ilO == null) {
                            return;
                        }
                        HashMap map = new HashMap();
                        if (bwl == null) {
                            return;
                        }
                        vCE vceBc = bwl.Bc();
                        if (vceBc != null) {
                            for (int i3 = 0; i3 < vceBc.IlO(); i3++) {
                                map.put(vceBc.IlO(i3), vceBc.MY(i3));
                            }
                        }
                        com.bytedance.sdk.component.Bc.MY my3 = new com.bytedance.sdk.component.Bc.MY(bwl.tV(), bwl.EO(), bwl.Cc(), map, null, bwl.MY(), bwl.IlO());
                        if (bwl.tV()) {
                            long jIlO = bwl.vCE().IlO();
                            long j4 = 0;
                            if (jIlO <= 0) {
                                jIlO = IlO.vCE(map);
                            }
                            boolean zCc = IlO.Cc(map);
                            if (zCc) {
                                jIlO += j;
                                String str = (String) map.get(HttpHeaders.CONTENT_RANGE);
                                if (!TextUtils.isEmpty(str)) {
                                    String str2 = "bytes " + j + "-" + (jIlO - 1);
                                    if (TextUtils.indexOf(str, str2) == -1) {
                                        IlO.this.Cc();
                                        ilO.IlO(IlO.this, new IOException("The Content-Range Header is invalid Assume[" + str2 + "] vs Real[" + str + "], please remove the temporary file [" + IlO.this.MY + "]."));
                                        return;
                                    }
                                }
                            }
                            if (jIlO > 0 && IlO.this.MY.exists() && IlO.this.MY.length() == jIlO) {
                                if (!IlO.this.MY.renameTo(IlO.this.IlO)) {
                                    ilO.IlO(IlO.this, new IOException("Rename fail"));
                                    return;
                                } else {
                                    my3.IlO(IlO.this.IlO);
                                    ilO.IlO(IlO.this, my3);
                                    return;
                                }
                            }
                            InputStream inputStream = null;
                            try {
                                randomAccessFile = new RandomAccessFile(IlO.this.MY, "rw");
                            } catch (Throwable unused) {
                                randomAccessFile = null;
                            }
                            if (zCc) {
                                randomAccessFile.seek(j);
                                j2 = j;
                                try {
                                    inputStreamEO = bwl.vCE().EO();
                                    if (IlO.Bc(map) && !(inputStreamEO instanceof GZIPInputStream)) {
                                        inputStreamEO = new GZIPInputStream(inputStreamEO);
                                    }
                                    bArr = new byte[16384];
                                    long j5 = 0;
                                    i = 0;
                                    while (true) {
                                        j3 = j4;
                                        i2 = inputStreamEO.read(bArr, i, 16384 - i);
                                        if (i2 == -1) {
                                            i += i2;
                                            j5 += (long) i2;
                                            if (j5 % 16384 == j3 || j5 == jIlO - j) {
                                                randomAccessFile.seek(j2);
                                                randomAccessFile.write(bArr, 0, i);
                                                j2 += (long) i;
                                                i = 0;
                                            }
                                            if (IlO.this.NV) {
                                                throw new IOException("net is cancel");
                                            }
                                            j4 = j3;
                                        } else {
                                            if (i != 0) {
                                                randomAccessFile.seek(j2);
                                                randomAccessFile.write(bArr, 0, i);
                                            }
                                            if (!zCc) {
                                                jIlO = IlO.this.MY.length();
                                            }
                                            if (jIlO > j3 && IlO.this.MY.exists() && IlO.this.MY.length() == jIlO) {
                                                if (!IlO.this.MY.renameTo(IlO.this.IlO)) {
                                                    ilO.IlO(IlO.this, new IOException("Rename fail"));
                                                } else {
                                                    my3.IlO(IlO.this.IlO);
                                                    ilO.IlO(IlO.this, my3);
                                                }
                                            } else {
                                                ilO.IlO(IlO.this, new IOException(" tempFile.length() == fileSize is" + (IlO.this.MY.length() == jIlO)));
                                            }
                                            if (inputStreamEO != null) {
                                                try {
                                                    inputStreamEO.close();
                                                } catch (Throwable unused2) {
                                                }
                                            }
                                            try {
                                                randomAccessFile.close();
                                                return;
                                            } catch (Throwable unused3) {
                                                return;
                                            }
                                        }
                                    }
                                } catch (Throwable th) {
                                    try {
                                        ilO.IlO(IlO.this, new IOException(th.getMessage()));
                                        if (!zCc) {
                                            IlO.this.Cc();
                                        }
                                        if (0 != 0) {
                                            try {
                                                inputStream.close();
                                            } catch (Throwable unused4) {
                                            }
                                        }
                                        try {
                                            randomAccessFile.close();
                                        } catch (Throwable unused5) {
                                        }
                                    } finally {
                                    }
                                }
                            } else {
                                randomAccessFile.setLength(0L);
                                j2 = 0;
                                inputStreamEO = bwl.vCE().EO();
                                if (IlO.Bc(map)) {
                                    inputStreamEO = new GZIPInputStream(inputStreamEO);
                                }
                                bArr = new byte[16384];
                                long j52 = 0;
                                i = 0;
                                while (true) {
                                    j3 = j4;
                                    i2 = inputStreamEO.read(bArr, i, 16384 - i);
                                    if (i2 == -1) {
                                    }
                                    j4 = j3;
                                }
                            }
                        } else {
                            ilO.IlO(IlO.this, my3);
                        }
                    }
                });
            }
        } catch (IllegalArgumentException unused) {
            ilO.IlO(this, new IOException("Url is not a valid HTTP or HTTPS URL"));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:194:0x01ef A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x014d A[PHI: r10
      0x014d: PHI (r10v4 long) = (r10v3 long), (r10v8 long) binds: [B:40:0x00f5, B:43:0x0104] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public com.bytedance.sdk.component.Bc.MY IlO() {
        com.bytedance.sdk.component.Bc.MY my;
        long j;
        RandomAccessFile randomAccessFile;
        long j2;
        InputStream inputStream;
        InputStream inputStreamEO;
        byte[] bArr;
        int i;
        int i2;
        IlO ilO = this;
        File file = ilO.IlO;
        if (file == null || ilO.MY == null) {
            return null;
        }
        if (file.exists() && ilO.IlO.length() != 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            com.bytedance.sdk.component.Bc.MY my2 = new com.bytedance.sdk.component.Bc.MY(true, 200, InitializationStatus.SUCCESS, null, null, jCurrentTimeMillis, jCurrentTimeMillis);
            my2.IlO(ilO.IlO);
            return my2;
        }
        long length = ilO.MY.length();
        if (length < 0) {
            length = 0;
        }
        rp.IlO ilO2 = new rp.IlO();
        ilO2.IlO((Object) ilO.EO());
        ilO.MY("Range", "bytes=" + length + "-");
        if (TextUtils.isEmpty(ilO.lEW)) {
            Log.e("DownloadExecutor", "execute: Url is Empty");
            return null;
        }
        try {
            ilO2.MY(ilO.lEW);
            ilO.IlO(ilO2);
            try {
                com.bytedance.sdk.component.MY.IlO.MY myIlO = ilO.EO.IlO(ilO2.IlO().MY());
                if (myIlO == null) {
                    return null;
                }
                bWL bwlMY = myIlO.MY();
                if (bwlMY == null || !bwlMY.tV()) {
                    return null;
                }
                HashMap map = new HashMap();
                vCE vceBc = bwlMY.Bc();
                if (vceBc != null) {
                    for (int i3 = 0; i3 < vceBc.IlO(); i3++) {
                        map.put(vceBc.IlO(i3), vceBc.MY(i3));
                    }
                }
                com.bytedance.sdk.component.Bc.MY my3 = new com.bytedance.sdk.component.Bc.MY(bwlMY.tV(), bwlMY.EO(), bwlMY.Cc(), map, null, bwlMY.MY(), bwlMY.IlO());
                long jIlO = bwlMY.vCE().IlO();
                if (jIlO <= 0) {
                    jIlO = vCE(map);
                }
                long length2 = ilO.MY.length();
                boolean zCc = Cc(map);
                my = null;
                if (zCc) {
                    jIlO += length2;
                    try {
                        String str = (String) map.get(HttpHeaders.CONTENT_RANGE);
                        if (TextUtils.isEmpty(str)) {
                            j = 0;
                        } else {
                            j = 0;
                            String str2 = "bytes " + length2 + "-" + (jIlO - 1);
                            if (TextUtils.indexOf(str, str2) == -1) {
                                new StringBuilder("execute: The Content-Range Header is invalid Assume[").append(str2).append("] vs Real[").append(str).append("], please remove the temporary file [").append(ilO.MY);
                                ilO.Cc();
                                return null;
                            }
                        }
                    } catch (IOException unused) {
                    }
                }
                if (jIlO > j && ilO.MY.exists() && ilO.MY.length() == jIlO) {
                    if (!ilO.MY.renameTo(ilO.IlO)) {
                        return null;
                    }
                    my3.IlO(ilO.IlO);
                    return my3;
                }
                try {
                    randomAccessFile = new RandomAccessFile(ilO.MY, "rw");
                } catch (Throwable unused2) {
                    randomAccessFile = null;
                }
                if (zCc) {
                    randomAccessFile.seek(length);
                    j2 = length;
                    try {
                        inputStreamEO = bwlMY.vCE().EO();
                        try {
                            if (Bc(map) && !(inputStreamEO instanceof GZIPInputStream)) {
                                inputStreamEO = new GZIPInputStream(inputStreamEO);
                            }
                            bArr = new byte[16384];
                            i = 0;
                            long j3 = 0;
                            while (true) {
                                i2 = inputStreamEO.read(bArr, i, 16384 - i);
                                inputStream = inputStreamEO;
                                if (i2 != -1) {
                                    if (i2 != 0) {
                                        randomAccessFile.seek(j2);
                                        randomAccessFile.write(bArr, 0, i);
                                    }
                                    if (!zCc || length == 0) {
                                        jIlO = ilO.MY.length();
                                    }
                                    if (jIlO <= 0 || !ilO.MY.exists() || ilO.MY.length() != jIlO) {
                                        ilO.MY.length();
                                        if (inputStream != null) {
                                            try {
                                                inputStream.close();
                                            } catch (Throwable unused3) {
                                            }
                                        }
                                        try {
                                            randomAccessFile.close();
                                        } catch (Throwable unused4) {
                                        }
                                        return null;
                                    }
                                    if (!ilO.MY.renameTo(ilO.IlO)) {
                                        if (inputStream != null) {
                                            try {
                                                inputStream.close();
                                            } catch (Throwable unused5) {
                                            }
                                        }
                                        try {
                                            randomAccessFile.close();
                                        } catch (Throwable unused6) {
                                        }
                                        return null;
                                    }
                                    my3.IlO(ilO.IlO);
                                    if (inputStream != null) {
                                        try {
                                            inputStream.close();
                                        } catch (Throwable unused7) {
                                        }
                                    }
                                    try {
                                        randomAccessFile.close();
                                    } catch (Throwable unused8) {
                                    }
                                    return my3;
                                }
                                i += i2;
                                j3 += (long) i2;
                                try {
                                    if (j3 % 16384 == 0 || j3 == jIlO - length) {
                                        randomAccessFile.seek(j2);
                                        randomAccessFile.write(bArr, 0, i);
                                        j2 += (long) i;
                                        i = 0;
                                    }
                                    ilO = this;
                                } catch (Throwable unused9) {
                                    ilO = this;
                                }
                                try {
                                    if (ilO.NV) {
                                        throw new IOException("net is cancel");
                                    }
                                    inputStreamEO = inputStream;
                                } catch (Throwable unused10) {
                                    if (!zCc) {
                                        try {
                                            ilO.Cc();
                                        } finally {
                                        }
                                    }
                                    if (inputStream != null) {
                                        try {
                                            inputStream.close();
                                        } catch (Throwable unused11) {
                                        }
                                    }
                                    try {
                                        randomAccessFile.close();
                                    } catch (Throwable unused12) {
                                    }
                                    return null;
                                }
                            }
                        } catch (Throwable unused13) {
                            inputStream = inputStreamEO;
                        }
                    } catch (Throwable unused14) {
                        inputStream = null;
                    }
                } else {
                    randomAccessFile.setLength(j);
                    j2 = 0;
                    inputStreamEO = bwlMY.vCE().EO();
                    if (Bc(map)) {
                        inputStreamEO = new GZIPInputStream(inputStreamEO);
                    }
                    bArr = new byte[16384];
                    i = 0;
                    long j32 = 0;
                    while (true) {
                        i2 = inputStreamEO.read(bArr, i, 16384 - i);
                        inputStream = inputStreamEO;
                        if (i2 != -1) {
                        }
                        inputStreamEO = inputStream;
                    }
                }
            } catch (IOException unused15) {
                my = null;
            }
            ilO.Cc();
            return my;
        } catch (IllegalArgumentException unused16) {
            Log.e("DownloadExecutor", "execute: Url is not a valid HTTP or HTTPS URL");
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean Cc(Map<String, String> map) {
        if (TextUtils.equals(map.get(HttpHeaders.ACCEPT_RANGES), "bytes") || TextUtils.equals(map.get("accept-ranges"), "bytes")) {
            return true;
        }
        String str = map.get(HttpHeaders.CONTENT_RANGE);
        if (TextUtils.isEmpty(str)) {
            str = map.get("content-range");
        }
        return str != null && str.startsWith("bytes");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long vCE(Map<String, String> map) {
        String str;
        if (map.containsKey("content-length")) {
            str = map.get("content-length");
        } else {
            str = map.containsKey("Content-Length") ? map.get("Content-Length") : null;
        }
        if (!TextUtils.isEmpty(str) && str != null) {
            try {
                return Long.valueOf(str).longValue();
            } catch (Throwable unused) {
            }
        }
        return 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean Bc(Map<String, String> map) {
        return TextUtils.equals(map.get(HttpHeaders.CONTENT_ENCODING), "gzip");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Cc() {
        try {
            this.IlO.delete();
        } catch (Throwable unused) {
        }
        try {
            this.MY.delete();
        } catch (Throwable unused2) {
        }
    }

    @Override // com.bytedance.sdk.component.Bc.MY.EO
    public void MY() {
        this.NV = true;
        super.MY();
    }
}
