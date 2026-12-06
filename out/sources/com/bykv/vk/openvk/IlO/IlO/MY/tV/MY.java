package com.bykv.vk.openvk.IlO.IlO.MY.tV;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: loaded from: classes9.dex */
public class MY {
    public static long IlO(String str, String str2) {
        File fileEO = EO(str, str2);
        if (fileEO.exists()) {
            return fileEO.length();
        }
        File fileMY = MY(str, str2);
        if (fileMY.exists()) {
            return fileMY.length();
        }
        return 0L;
    }

    public static File MY(String str, String str2) {
        File file = new File(str);
        if (file.isFile()) {
            file.delete();
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        return new File(file, str2 + ".temp");
    }

    public static File EO(String str, String str2) {
        File file = new File(str);
        if (file.isFile()) {
            file.delete();
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        return new File(file, str2);
    }

    public static void IlO(RandomAccessFile randomAccessFile, byte[] bArr, int i, int i2, String str) throws IOException {
        try {
            randomAccessFile.seek(i);
            randomAccessFile.write(bArr, 0, i2);
        } catch (Throwable unused) {
        }
    }
}
