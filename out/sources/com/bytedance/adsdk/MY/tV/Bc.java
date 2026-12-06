package com.bytedance.adsdk.MY.tV;

import android.util.Pair;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes9.dex */
public class Bc {
    private final Cc IlO;

    public Bc(Cc cc) {
        this.IlO = cc;
    }

    Pair<EO, InputStream> IlO(String str) {
        EO eo;
        try {
            File fileMY = MY(str);
            if (fileMY == null) {
                return null;
            }
            FileInputStream fileInputStream = new FileInputStream(fileMY);
            if (fileMY.getAbsolutePath().endsWith(".zip")) {
                eo = EO.ZIP;
            } else {
                eo = EO.JSON;
            }
            fileMY.getAbsolutePath();
            return new Pair<>(eo, fileInputStream);
        } catch (FileNotFoundException unused) {
            return null;
        }
    }

    File IlO(String str, InputStream inputStream, EO eo) throws IOException {
        File file = new File(IlO(), IlO(str, eo, true));
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int i = inputStream.read(bArr);
                    if (i != -1) {
                        fileOutputStream.write(bArr, 0, i);
                    } else {
                        fileOutputStream.flush();
                        return file;
                    }
                }
            } finally {
                fileOutputStream.close();
            }
        } finally {
            inputStream.close();
        }
    }

    void IlO(String str, EO eo) {
        File file = new File(IlO(), IlO(str, eo, true));
        File file2 = new File(file.getAbsolutePath().replace(".temp", ""));
        boolean zRenameTo = file.renameTo(file2);
        new StringBuilder("Copying temp file to real file (").append(file2);
        if (zRenameTo) {
            return;
        }
        file.getAbsolutePath();
        file2.getAbsolutePath();
    }

    private File MY(String str) throws FileNotFoundException {
        File file = new File(IlO(), IlO(str, EO.JSON, false));
        if (file.exists()) {
            return file;
        }
        File file2 = new File(IlO(), IlO(str, EO.ZIP, false));
        if (file2.exists()) {
            return file2;
        }
        return null;
    }

    private File IlO() {
        File fileIlO = this.IlO.IlO();
        if (fileIlO.isFile()) {
            fileIlO.delete();
        }
        if (!fileIlO.exists()) {
            fileIlO.mkdirs();
        }
        return fileIlO;
    }

    private static String IlO(String str, EO eo, boolean z) {
        return "lottie_cache_" + str.replaceAll("\\W+", "") + (z ? eo.IlO() : eo.EO);
    }
}
