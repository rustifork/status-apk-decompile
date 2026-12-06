package com.applovin.impl.sdk;

import android.content.Context;
import android.net.Uri;
import android.os.SystemClock;
import androidx.core.util.AtomicFile;
import androidx.credentials.exceptions.publickeycredential.DomExceptionUtils;
import com.applovin.impl.f2;
import com.applovin.impl.f4;
import com.applovin.impl.f6;
import com.applovin.impl.i2;
import com.applovin.impl.j2;
import com.applovin.impl.k5;
import com.applovin.impl.q7;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.u6;
import com.applovin.impl.z4;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import org.bouncycastle.i18n.ErrorBundle;

/* JADX INFO: loaded from: classes9.dex */
public class n {
    private final l b;
    private final p c;
    private final boolean f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f5050a = "FileManager";
    private final Object d = new Object();
    private final Set e = new HashSet();
    private final i2 g = a();

    n(l lVar) {
        this.b = lVar;
        this.c = lVar.Q();
        this.f = ((Boolean) lVar.a(z4.V0)).booleanValue();
    }

    private i2 a() {
        if (((Boolean) this.b.a(z4.v3)).booleanValue()) {
            try {
                return new f4(this.b);
            } catch (Throwable th) {
                if (p.a()) {
                    this.c.a("FileManager", "Error instantiating OkHttpLoader, falling back to HttpUrlConnectionLoader", th);
                }
                this.b.E().a("FileManager", "instantiateOkHttpLoader", th);
            }
        }
        return new j2(this.b);
    }

    private boolean e(File file) {
        if (file == null) {
            return false;
        }
        String absolutePath = file.getAbsolutePath();
        synchronized (this.d) {
            if (this.e.contains(absolutePath)) {
                return false;
            }
            d(file);
            return true;
        }
    }

    private boolean g(File file) {
        if (p.a()) {
            this.c.a("FileManager", "Removing file " + file.getName() + " from filesystem...");
        }
        try {
            d(file);
            boolean zDelete = file.delete();
            if (!zDelete) {
                HashMap<String, String> mapHashMap = CollectionUtils.hashMap(MBridgeConstans.DYNAMIC_VIEW_WX_PATH, file.getAbsolutePath());
                mapHashMap.put(ErrorBundle.DETAIL_ENTRY, b(file));
                this.b.E().a(f2.X0, "removeFile", mapHashMap);
            }
            return zDelete;
        } catch (Throwable th) {
            try {
                if (p.a()) {
                    this.c.a("FileManager", "Failed to remove file " + file.getName() + " from filesystem!", th);
                }
                this.b.E().a("FileManager", "removeFile", th);
                h(file);
                return false;
            } finally {
                h(file);
            }
        }
    }

    private void h(File file) {
        String absolutePath = file.getAbsolutePath();
        synchronized (this.d) {
            if (!this.e.remove(absolutePath)) {
                this.b.E().a(f2.X0, "unlockFile", CollectionUtils.hashMap(MBridgeConstans.DYNAMIC_VIEW_WX_PATH, absolutePath));
            }
            this.d.notifyAll();
        }
    }

    public void b(Context context) {
        if (this.b.G0()) {
            if (p.a()) {
                this.c.a("FileManager", "Compacting cache...");
            }
            a(a(context), context);
        }
    }

    public void c(final com.applovin.impl.sdk.ad.b bVar, final Context context) {
        this.b.s0().a((k5) new u6(this.b, false, "removeCachedResourcesForAd", new Runnable() { // from class: com.applovin.impl.sdk.n$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.a(bVar, context);
            }
        }), f6.b.CACHING);
    }

    public void d(final com.applovin.impl.sdk.ad.b bVar, final Context context) {
        this.b.s0().a((k5) new u6(this.b, false, "removeCachedVideoResourceForAd", new Runnable() { // from class: com.applovin.impl.sdk.n$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.b(bVar, context);
            }
        }), f6.b.CACHING);
    }

    public String f(File file) throws Throwable {
        if (file == null) {
            return null;
        }
        if (p.a()) {
            this.c.a("FileManager", "Reading resource from filesystem: " + file.getName());
        }
        boolean z = true;
        try {
            try {
                try {
                    try {
                        FileInputStream fileInputStream = new FileInputStream(file);
                        try {
                            d(file);
                            String strA = a(fileInputStream);
                            boolean z2 = strA == null;
                            fileInputStream.close();
                            if (z2 && ((Boolean) this.b.a(z4.N0)).booleanValue()) {
                                a(file, "removeFileAfterReadFail");
                            }
                            h(file);
                            return strA;
                        } catch (Throwable th) {
                            try {
                                fileInputStream.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    } catch (IOException e) {
                        if (p.a()) {
                            this.c.a("FileManager", "Failed to read file: " + file.getName() + e);
                        }
                        this.c.a("FileManager", e);
                        this.b.E().a("FileManager", "readFileIO", e);
                        if (((Boolean) this.b.a(z4.N0)).booleanValue()) {
                            a(file, "removeFileAfterReadFail");
                        }
                        h(file);
                        return null;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    if (z && ((Boolean) this.b.a(z4.N0)).booleanValue()) {
                        a(file, "removeFileAfterReadFail");
                    }
                    h(file);
                    throw th;
                }
            } catch (FileNotFoundException e2) {
                if (p.a()) {
                    this.c.d("FileManager", "File not found. " + e2);
                }
                this.c.a("FileManager", e2);
                this.b.E().a("FileManager", "readFileNotFound", e2);
                if (0 != 0 && ((Boolean) this.b.a(z4.N0)).booleanValue()) {
                    a(file, "removeFileAfterReadFail");
                }
                h(file);
                return null;
            } catch (Throwable th4) {
                if (p.a()) {
                    this.c.a("FileManager", "Unknown failure to read file.", th4);
                }
                this.c.a("FileManager", th4);
                this.b.E().a("FileManager", "readFile", th4);
                if (((Boolean) this.b.a(z4.N0)).booleanValue()) {
                    a(file, "removeFileAfterReadFail");
                }
                h(file);
                return null;
            }
        } catch (Throwable th5) {
            th = th5;
            z = false;
        }
    }

    private boolean c(File file) {
        boolean zContains;
        String absolutePath = file.getAbsolutePath();
        synchronized (this.d) {
            zContains = this.e.contains(absolutePath);
        }
        return zContains;
    }

    private void d(File file) {
        String absolutePath = file.getAbsolutePath();
        synchronized (this.d) {
            boolean zAdd = this.e.add(absolutePath);
            while (!zAdd) {
                try {
                    this.d.wait();
                    zAdd = this.e.add(absolutePath);
                } catch (InterruptedException e) {
                    if (p.a()) {
                        this.c.a("FileManager", "Lock '" + absolutePath + "' interrupted", e);
                    }
                    throw new RuntimeException(e);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(com.applovin.impl.sdk.ad.b bVar, Context context) {
        if (bVar.i0() == null) {
            return;
        }
        g(a(bVar.i0().getLastPathSegment(), context));
    }

    private List c(Context context) {
        File[] fileArrListFiles;
        File fileD = d(context);
        if (fileD.isDirectory() && (fileArrListFiles = fileD.listFiles()) != null) {
            return Arrays.asList(fileArrListFiles);
        }
        return Collections.emptyList();
    }

    private String b(File file) {
        try {
            boolean zExists = file.exists();
            boolean zIsDirectory = file.isDirectory();
            String[] list = file.list();
            boolean z = true;
            boolean z2 = zIsDirectory && list != null && list.length == 0;
            File parentFile = file.getParentFile();
            boolean z3 = parentFile != null && parentFile.exists();
            if (!z3 || !parentFile.canWrite()) {
                z = false;
            }
            return "fileExists: " + zExists + "\nisDirectory: " + zIsDirectory + "\nisEmptyDirectory: " + z2 + "\nparentDirectoryExists: " + z3 + "\nisParentDirectoryWritable: " + z;
        } catch (Throwable th) {
            return "Error retrieving file deletion failure reason: " + th;
        }
    }

    public void e(Context context) {
        try {
            a(".nomedia", context);
            File file = new File(d(context), ".nomedia");
            if (a(file)) {
                return;
            }
            if (p.a()) {
                this.c.a("FileManager", "Creating .nomedia file at " + file.getAbsolutePath());
            }
            if (file.createNewFile()) {
                return;
            }
            if (p.a()) {
                this.c.b("FileManager", "Failed to create .nomedia file");
            }
            this.b.E().a(f2.X0, "createNoMediaFile");
        } catch (IOException e) {
            if (p.a()) {
                this.c.a("FileManager", "Failed to create .nomedia file", e);
            }
        }
    }

    public File a(String str, Context context) {
        return a(str, true, context);
    }

    private File a(String str, boolean z, Context context) {
        if (!StringUtils.isValidString(str)) {
            if (p.a()) {
                this.c.a("FileManager", "Nothing to look up, skipping...");
            }
            return null;
        }
        if (p.a()) {
            this.c.a("FileManager", "Looking up cached resource: " + str);
        }
        if (str.contains(RewardPlus.ICON)) {
            str = str.replace(DomExceptionUtils.SEPARATOR, "_").replace(".", "_");
        }
        File fileD = d(context);
        File file = new File(fileD, str);
        if (!z) {
            return file;
        }
        try {
            fileD.mkdirs();
            return file;
        } catch (Throwable th) {
            if (p.a()) {
                this.c.a("FileManager", "Unable to make cache directory at " + fileD, th);
            }
            this.b.E().a("FileManager", "createCacheDir", th);
            return null;
        }
    }

    public boolean c(String str, Context context) {
        if (this.f) {
            return b(str, context);
        }
        boolean z = false;
        File fileA = a(str, false, context);
        if (!e(fileA)) {
            return false;
        }
        if (fileA.exists() && !fileA.isDirectory()) {
            z = true;
        }
        h(fileA);
        return z;
    }

    private long b() {
        long jLongValue = ((Long) this.b.a(z4.C0)).longValue();
        if (jLongValue >= 0) {
            return jLongValue;
        }
        return -1L;
    }

    private File d(Context context) {
        return new File(context.getFilesDir(), CampaignEx.JSON_KEY_AD_AL);
    }

    public boolean b(String str, Context context) {
        return a(a(str, false, context));
    }

    public String a(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream;
        byte[] bArr;
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                bArr = new byte[8192];
            } finally {
            }
        } catch (Throwable th) {
            this.c.a("FileManager", th);
            this.b.E().a("FileManager", "readInputStreamAsString", th);
            return null;
        }
        while (true) {
            int i = inputStream.read(bArr, 0, 8192);
            if (i >= 0) {
                byteArrayOutputStream.write(bArr, 0, i);
            } else {
                String string = byteArrayOutputStream.toString("UTF-8");
                byteArrayOutputStream.close();
                return string;
            }
            this.c.a("FileManager", th);
            this.b.E().a("FileManager", "readInputStreamAsString", th);
            return null;
        }
    }

    public boolean a(InputStream inputStream, File file, boolean z) {
        return a(inputStream, file, z, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:165:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x02f0 A[Catch: all -> 0x0339, TRY_LEAVE, TryCatch #16 {all -> 0x0339, blocks: (B:184:0x02ea, B:186:0x02f0), top: B:254:0x02ea }] */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x025f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:236:0x02c8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0175 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0318 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:272:0x02b0 A[EDGE_INSN: B:272:0x02b0->B:163:0x02b0 BREAK  A[LOOP:1: B:138:0x0258->B:273:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:281:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:285:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0148 A[Catch: all -> 0x0196, TryCatch #14 {all -> 0x0196, blocks: (B:74:0x0142, B:76:0x0148, B:77:0x014d), top: B:250:0x0142 }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0162  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean a(InputStream inputStream, File file, boolean z, boolean z2) throws Throwable {
        AtomicFile atomicFile;
        FileOutputStream fileOutputStreamStartWrite;
        boolean z3;
        Throwable th;
        byte[] bArr;
        int i;
        boolean z4;
        Throwable th2;
        Throwable th3;
        if (p.a()) {
            this.c.a("FileManager", "Writing resource to filesystem: " + file.getName());
        }
        if (!this.f) {
            if (!z2) {
                d(file);
            }
            if (((Boolean) this.b.a(z4.R0)).booleanValue() && !z && file.exists()) {
                if (p.a()) {
                    this.c.a("FileManager", "Overwrite not allowed for local resource: " + file.getName() + " - aborting write.");
                }
                this.b.E().a(f2.X0, "cacheResourceOverwriteAttempted", CollectionUtils.hashMap(MBridgeConstans.DYNAMIC_VIEW_WX_PATH, file.getAbsolutePath()));
                return true;
            }
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                int i2 = 8192;
                try {
                    byte[] bArr2 = new byte[8192];
                    while (true) {
                        int i3 = inputStream.read(bArr2, 0, i2);
                        if (i3 < 0) {
                            break;
                        }
                        try {
                            fileOutputStream.write(bArr2, 0, i3);
                            i2 = 8192;
                        } catch (Throwable th4) {
                            if (p.a()) {
                                this.c.a("FileManager", "Failed to write next buffer to file", th4);
                            }
                            try {
                                this.b.E().a("FileManager", "writeResourceStream", th4);
                                try {
                                    fileOutputStream.close();
                                    a(file, "removeFileAfterCacheFail");
                                    if (!z2) {
                                        h(file);
                                    }
                                    if (!((Boolean) this.b.a(z4.u3)).booleanValue()) {
                                        return false;
                                    }
                                    try {
                                        inputStream.close();
                                        return false;
                                    } catch (Throwable th5) {
                                        if (p.a()) {
                                            this.c.a("FileManager", "Unable to close resourceStream.", th5);
                                        }
                                        this.b.E().a("FileManager", "closeResourceStream", th5);
                                        return false;
                                    }
                                } catch (Throwable th6) {
                                    th = th6;
                                    z4 = true;
                                    try {
                                        if (p.a()) {
                                            this.c.a("FileManager", "Unknown failure to write file.", th);
                                        }
                                        this.c.a("FileManager", th);
                                        try {
                                            this.b.E().a("FileManager", "writeResource", th);
                                            a(file, "removeFileAfterCacheFail");
                                            if (!z2) {
                                                h(file);
                                            }
                                            if (((Boolean) this.b.a(z4.u3)).booleanValue()) {
                                                return false;
                                            }
                                            try {
                                                inputStream.close();
                                                return false;
                                            } catch (Throwable th7) {
                                                if (p.a()) {
                                                    this.c.a("FileManager", "Unable to close resourceStream.", th7);
                                                }
                                                this.b.E().a("FileManager", "closeResourceStream", th7);
                                                return false;
                                            }
                                        } catch (Throwable th8) {
                                            th2 = th8;
                                            z4 = true;
                                            if (z4) {
                                                a(file, "removeFileAfterCacheFail");
                                            }
                                            if (!z2) {
                                                h(file);
                                            }
                                            if (((Boolean) this.b.a(z4.u3)).booleanValue()) {
                                                try {
                                                    inputStream.close();
                                                    throw th2;
                                                } catch (Throwable th9) {
                                                    if (p.a()) {
                                                        this.c.a("FileManager", "Unable to close resourceStream.", th9);
                                                    }
                                                    this.b.E().a("FileManager", "closeResourceStream", th9);
                                                    throw th2;
                                                }
                                            }
                                            throw th2;
                                        }
                                    } catch (Throwable th10) {
                                        th2 = th10;
                                    }
                                }
                            } catch (Throwable th11) {
                                th3 = th11;
                                z4 = true;
                                try {
                                    try {
                                        fileOutputStream.close();
                                        throw th3;
                                    } catch (Throwable th12) {
                                        th3.addSuppressed(th12);
                                        throw th3;
                                    }
                                } catch (Throwable th13) {
                                    th = th13;
                                    if (p.a()) {
                                    }
                                    this.c.a("FileManager", th);
                                    this.b.E().a("FileManager", "writeResource", th);
                                    a(file, "removeFileAfterCacheFail");
                                    if (!z2) {
                                    }
                                    if (((Boolean) this.b.a(z4.u3)).booleanValue()) {
                                    }
                                }
                            }
                        }
                    }
                    fileOutputStream.close();
                    if (!z2) {
                        h(file);
                    }
                    if (((Boolean) this.b.a(z4.u3)).booleanValue()) {
                        try {
                            inputStream.close();
                        } catch (Throwable th14) {
                            if (p.a()) {
                                this.c.a("FileManager", "Unable to close resourceStream.", th14);
                            }
                            this.b.E().a("FileManager", "closeResourceStream", th14);
                        }
                    }
                    return true;
                } catch (Throwable th15) {
                    th3 = th15;
                    z4 = false;
                    fileOutputStream.close();
                    throw th3;
                }
            } catch (Throwable th16) {
                th = th16;
                z4 = false;
            }
        } else {
            if (!z2) {
                try {
                    d(file);
                    if (!((Boolean) this.b.a(z4.R0)).booleanValue() && !z && file.exists()) {
                        if (p.a()) {
                            this.c.a("FileManager", "Overwrite not allowed for local resource: " + file.getName() + " - aborting write.");
                        }
                        this.b.E().a(f2.X0, "cacheResourceOverwriteAttempted", CollectionUtils.hashMap(MBridgeConstans.DYNAMIC_VIEW_WX_PATH, file.getAbsolutePath()));
                        if (!z2) {
                            h(file);
                        }
                        if (((Boolean) this.b.a(z4.u3)).booleanValue()) {
                            try {
                                inputStream.close();
                                return true;
                            } catch (Throwable th17) {
                                if (p.a()) {
                                    this.c.a("FileManager", "Unable to close resourceStream.", th17);
                                }
                                this.b.E().a("FileManager", "closeResourceStream", th17);
                            }
                        }
                        return true;
                    }
                    atomicFile = new AtomicFile(file);
                    try {
                        fileOutputStreamStartWrite = atomicFile.startWrite();
                        try {
                            bArr = new byte[8192];
                            while (true) {
                                i = inputStream.read(bArr, 0, 8192);
                                if (i >= 0) {
                                    break;
                                }
                                try {
                                    fileOutputStreamStartWrite.write(bArr, 0, i);
                                } catch (Throwable th18) {
                                    if (p.a()) {
                                        this.c.a("FileManager", "Failed to write next buffer to file", th18);
                                    }
                                    try {
                                        this.b.E().a("FileManager", "writeResourceStream", th18);
                                        atomicFile.failWrite(fileOutputStreamStartWrite);
                                        if (!z2) {
                                            h(file);
                                        }
                                        if (!((Boolean) this.b.a(z4.u3)).booleanValue()) {
                                            return false;
                                        }
                                        try {
                                            inputStream.close();
                                            return false;
                                        } catch (Throwable th19) {
                                            if (p.a()) {
                                                this.c.a("FileManager", "Unable to close resourceStream.", th19);
                                            }
                                            this.b.E().a("FileManager", "closeResourceStream", th19);
                                            return false;
                                        }
                                    } catch (Throwable th20) {
                                        th = th20;
                                        z3 = true;
                                    }
                                }
                            }
                            atomicFile.finishWrite(fileOutputStreamStartWrite);
                            if (!z2) {
                                h(file);
                            }
                            if (((Boolean) this.b.a(z4.u3)).booleanValue()) {
                                try {
                                    inputStream.close();
                                } catch (Throwable th21) {
                                    if (p.a()) {
                                        this.c.a("FileManager", "Unable to close resourceStream.", th21);
                                    }
                                    this.b.E().a("FileManager", "closeResourceStream", th21);
                                }
                            }
                            return true;
                        } catch (Throwable th22) {
                            th = th22;
                            z3 = false;
                        }
                    } catch (Throwable th23) {
                        th = th23;
                        fileOutputStreamStartWrite = null;
                        z3 = false;
                        if (p.a()) {
                        }
                        try {
                            this.b.E().a("FileManager", "writeResource", th);
                            if (atomicFile != null) {
                            }
                            if (!z2) {
                            }
                            if (!((Boolean) this.b.a(z4.u3)).booleanValue()) {
                            }
                        } catch (Throwable th24) {
                            th = th24;
                            z3 = true;
                            if (atomicFile != null) {
                                if (z3) {
                                    atomicFile.failWrite(fileOutputStreamStartWrite);
                                } else {
                                    atomicFile.finishWrite(fileOutputStreamStartWrite);
                                }
                            }
                            if (!z2) {
                                h(file);
                            }
                            if (((Boolean) this.b.a(z4.u3)).booleanValue()) {
                                try {
                                    inputStream.close();
                                    throw th;
                                } catch (Throwable th25) {
                                    if (p.a()) {
                                        this.c.a("FileManager", "Unable to close resourceStream.", th25);
                                    }
                                    this.b.E().a("FileManager", "closeResourceStream", th25);
                                    throw th;
                                }
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th26) {
                    th = th26;
                    atomicFile = null;
                    fileOutputStreamStartWrite = null;
                    z3 = false;
                    if (p.a()) {
                    }
                    this.b.E().a("FileManager", "writeResource", th);
                    if (atomicFile != null) {
                    }
                    if (!z2) {
                    }
                    if (!((Boolean) this.b.a(z4.u3)).booleanValue()) {
                    }
                }
            } else {
                if (!((Boolean) this.b.a(z4.R0)).booleanValue()) {
                }
                atomicFile = new AtomicFile(file);
                fileOutputStreamStartWrite = atomicFile.startWrite();
                bArr = new byte[8192];
                while (true) {
                    i = inputStream.read(bArr, 0, 8192);
                    if (i >= 0) {
                    }
                }
                atomicFile.finishWrite(fileOutputStreamStartWrite);
                if (!z2) {
                }
                if (((Boolean) this.b.a(z4.u3)).booleanValue()) {
                }
                return true;
            }
            try {
                if (p.a()) {
                    this.c.a("FileManager", "Unknown failure to write file.", th);
                }
                this.b.E().a("FileManager", "writeResource", th);
                if (atomicFile != null) {
                    atomicFile.failWrite(fileOutputStreamStartWrite);
                }
                if (!z2) {
                    h(file);
                }
                if (!((Boolean) this.b.a(z4.u3)).booleanValue()) {
                    return false;
                }
                try {
                    inputStream.close();
                    return false;
                } catch (Throwable th27) {
                    if (p.a()) {
                        this.c.a("FileManager", "Unable to close resourceStream.", th27);
                    }
                    this.b.E().a("FileManager", "closeResourceStream", th27);
                    return false;
                }
            } catch (Throwable th28) {
                th = th28;
            }
        }
    }

    public boolean a(File file, String str, List list, int i, String str2, Map map) {
        return a(file, str, list, true, i, str2, map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private boolean a(File file, String str, List list, boolean z, int i, String str2, Map map) {
        HashMap<String, String> mapHashMap = CollectionUtils.hashMap("url", str);
        Map map2 = map;
        mapHashMap.putAll(map2);
        this.b.g().d(f2.L, mapHashMap);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int i2 = 1;
        while (i2 <= i) {
            if (a(file, str, list, z, str2, map2)) {
                a(true, str, i2, jElapsedRealtime, map);
                return true;
            }
            i2++;
            map2 = map;
        }
        a(false, str, i, jElapsedRealtime, map);
        return false;
    }

    private boolean a(File file, String str, List list, boolean z, String str2, Map map) {
        Boolean bool = (Boolean) this.b.a(z4.W0);
        if (bool.booleanValue()) {
            d(file);
        }
        if (a(file)) {
            if (p.a()) {
                this.c.a("FileManager", "File exists for " + str);
            }
            HashMap<String, String> mapHashMap = CollectionUtils.hashMap("url", str);
            mapHashMap.putAll(map);
            this.b.g().d(f2.M, mapHashMap);
            if (((Boolean) this.b.a(z4.Y0)).booleanValue() && !file.setLastModified(System.currentTimeMillis())) {
                if (p.a()) {
                    this.c.b("FileManager", "Failed to refresh cache TTL for " + file.getName());
                }
                this.b.E().a(f2.X0, "setLastModifiedFailed", mapHashMap);
            }
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            InputStream inputStreamA = a(str, list, z, map);
            try {
                if (p.a()) {
                    this.c.a("FileManager", "Caching " + file.getAbsolutePath() + "...");
                }
                boolean zA = a(inputStreamA, file, false, bool.booleanValue());
                long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                if (zA) {
                    if (p.a()) {
                        this.c.a("FileManager", "Caching completed for " + file);
                    }
                    double d = q7.d(jElapsedRealtime2);
                    double dC = q7.c(file.length());
                    long j = (long) (dC / d);
                    Map mapA = a(file, str, jElapsedRealtime2, map);
                    CollectionUtils.putObjectToStringIfValid("network_throughput_kbps", Long.valueOf(j), mapA);
                    CollectionUtils.putObjectToStringIfValid(ErrorBundle.DETAIL_ENTRY, Double.valueOf(dC), mapA);
                    this.b.g().d(f2.R, mapA);
                    this.b.f0().b(j, str, str2);
                } else {
                    if (p.a()) {
                        this.c.b("FileManager", "Unable to cache " + file.getAbsolutePath());
                    }
                    this.b.g().d(f2.S, a(file, str, jElapsedRealtime2, map));
                }
                if (inputStreamA != null) {
                    inputStreamA.close();
                }
                if (bool.booleanValue()) {
                    h(file);
                }
                return zA;
            } finally {
            }
        } catch (Throwable th) {
            try {
                this.c.a("FileManager", th);
                this.b.E().a("FileManager", "loadAndCacheResource", th);
                if (bool.booleanValue()) {
                    h(file);
                }
                return false;
            } finally {
                if (bool.booleanValue()) {
                    h(file);
                }
            }
        }
    }

    private Map a(File file, String str, long j, Map map) {
        HashMap<String, String> mapHashMap = CollectionUtils.hashMap(MBridgeConstans.DYNAMIC_VIEW_WX_PATH, file.getAbsolutePath());
        CollectionUtils.putStringIfValid("url", str, mapHashMap);
        CollectionUtils.putObjectToStringIfValid("duration_ms", Long.valueOf(j), mapHashMap);
        mapHashMap.putAll(map);
        return mapHashMap;
    }

    private void a(boolean z, String str, int i, long j, Map map) {
        f2 f2Var = z ? f2.N : f2.O;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - j;
        HashMap map2 = new HashMap(3);
        map2.put("attempt_number", Integer.toString(i));
        map2.put("url", str);
        map2.put("duration_ms", String.valueOf(jElapsedRealtime));
        map2.putAll(map);
        this.b.g().d(f2Var, map2);
    }

    public InputStream a(String str, List list, boolean z, Map map) {
        if (z && !q7.a(str, list)) {
            if (p.a()) {
                this.c.a("FileManager", "Domain is not whitelisted, skipping precache for url: " + str);
            }
            return null;
        }
        String httpsString = StringUtils.toHttpsString(str);
        if (p.a()) {
            this.c.a("FileManager", "Loading " + httpsString + "...");
        }
        HashMap<String, String> mapHashMap = CollectionUtils.hashMap("url", httpsString);
        mapHashMap.putAll(map);
        this.b.g().d(f2.P, mapHashMap);
        try {
            return this.g.a(httpsString, map);
        } catch (Throwable th) {
            if (p.a()) {
                this.c.a("FileManager", "Error loading " + httpsString, th);
            }
            this.b.E().a("FileManager", "loadResource", th, CollectionUtils.hashMap("url", httpsString));
            return null;
        }
    }

    public int a(String str, com.applovin.impl.sdk.ad.b bVar) {
        List listT = bVar.T();
        if (bVar.G0() || listT.contains(str)) {
            return bVar.B();
        }
        return 1;
    }

    public String a(Context context, String str, String str2, List list, boolean z, int i, String str3, Map map) {
        return a(context, str, str2, list, z, false, i, str3, map);
    }

    public String a(Context context, String str, String str2, List list, boolean z, boolean z2, int i, String str3, Map map) {
        if (!StringUtils.isValidString(str)) {
            if (p.a()) {
                this.c.a("FileManager", "Nothing to cache, skipping...");
            }
            this.b.E().a(f2.X0, "cacheResource");
            return null;
        }
        String strA = q7.a(Uri.parse(str), str2, this.b);
        File fileA = a(strA, context);
        if (!a(fileA, str, list, z, i, str3, map)) {
            return null;
        }
        if (p.a()) {
            this.c.a("FileManager", "Caching succeeded for file " + strA);
        }
        return z2 ? Uri.fromFile(fileA).toString() : strA;
    }

    private long a(Context context) {
        boolean zG;
        long jB = b();
        boolean z = jB != -1;
        long seconds = TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis());
        List listC = this.b.c(z4.H0);
        long length = 0;
        for (File file : c(context)) {
            if (!z || listC.contains(file.getName()) || c(file) || seconds - TimeUnit.MILLISECONDS.toSeconds(file.lastModified()) <= jB) {
                zG = false;
            } else {
                if (p.a()) {
                    this.c.a("FileManager", "File " + file.getName() + " has expired, removing...");
                }
                zG = g(file);
            }
            if (!zG) {
                length += file.length();
            }
        }
        return length;
    }

    private void a(long j, Context context) {
        long jIntValue = ((Integer) this.b.a(z4.D0)).intValue();
        if (jIntValue == -1) {
            if (p.a()) {
                this.c.a("FileManager", "Cache has no maximum size set; skipping drop...");
            }
        } else {
            if (a(j) > jIntValue) {
                if (p.a()) {
                    this.c.a("FileManager", "Cache has exceeded maximum size; dropping...");
                }
                Iterator it = c(context).iterator();
                while (it.hasNext()) {
                    g((File) it.next());
                }
                return;
            }
            if (p.a()) {
                this.c.a("FileManager", "Cache is present but under size limit; not dropping...");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(com.applovin.impl.sdk.ad.b bVar, Context context) {
        Iterator it = new ArrayList(bVar.l().keySet()).iterator();
        while (it.hasNext()) {
            g(a(Uri.parse((String) it.next()).getLastPathSegment(), context));
        }
        Uri uriI0 = bVar.i0();
        if (uriI0 != null) {
            g(a(uriI0.getLastPathSegment(), context));
        }
    }

    public void a(File file, String str) {
        if (p.a()) {
            this.c.a("FileManager", "Removing file " + file.getName() + " for source " + str + ".");
        }
        try {
            if (file.delete()) {
                return;
            }
            HashMap<String, String> mapHashMap = CollectionUtils.hashMap(MBridgeConstans.DYNAMIC_VIEW_WX_PATH, file.getAbsolutePath());
            mapHashMap.put(ErrorBundle.DETAIL_ENTRY, b(file));
            this.b.E().a(f2.X0, str, mapHashMap);
        } catch (Throwable th) {
            if (p.a()) {
                this.c.a("FileManager", "Failed to remove file " + file.getName() + " from filesystem after failed operation.", th);
            }
            this.b.E().a("FileManager", str, th);
        }
    }

    private long a(long j) {
        return j / 1048576;
    }

    public boolean a(File file) {
        return (file == null || !file.exists() || file.isDirectory()) ? false : true;
    }
}
