package com.bytedance.sdk.component.Cc.tV.EO.IlO.IlO;

import android.text.TextUtils;
import com.bytedance.sdk.component.utils.Bc;
import com.bytedance.sdk.component.utils.NV;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class IlO {
    private int IlO;
    private File MY;

    private IlO(int i, File file) {
        this.IlO = i;
        this.MY = file;
    }

    public static IlO IlO(int i, File file) {
        try {
            IlO ilO = new IlO(i, file);
            if (file != null) {
                file.mkdirs();
            }
            return ilO;
        } catch (Throwable unused) {
            return null;
        }
    }

    public synchronized InputStream IlO(String str) {
        FileInputStream fileInputStream;
        if (this.IlO <= 0) {
            return null;
        }
        File fileMY = MY(str);
        try {
            try {
                fileInputStream = new FileInputStream(fileMY);
            } catch (Throwable unused) {
                return null;
            }
        } catch (FileNotFoundException unused2) {
            fileInputStream = null;
        }
        try {
            EO(fileMY);
            return fileInputStream;
        } catch (FileNotFoundException unused3) {
            NV.IlO(fileInputStream);
            return null;
        }
    }

    public synchronized boolean IlO(String str, byte[] bArr) {
        if (this.IlO > 0 && str != null && bArr != null) {
            File fileEO = EO(str);
            FileOutputStream fileOutputStream = null;
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(fileEO);
                try {
                    fileOutputStream2.write(bArr);
                    if (fileEO.exists()) {
                        IlO(fileEO, MY(str), true);
                    }
                    NV.IlO(fileOutputStream2);
                    List<File> listIlO = IlO(this.MY);
                    if (listIlO != null) {
                        int size = listIlO.size();
                        int i = this.IlO;
                        if (size > i) {
                            IlO((int) (((double) i) * 0.7d));
                        }
                    }
                    return true;
                } catch (FileNotFoundException unused) {
                    fileOutputStream = fileOutputStream2;
                    try {
                        File file = this.MY;
                        if (file != null) {
                            file.mkdirs();
                        }
                        NV.IlO(fileOutputStream);
                        List<File> listIlO2 = IlO(this.MY);
                        if (listIlO2 != null) {
                            int size2 = listIlO2.size();
                            int i2 = this.IlO;
                            if (size2 > i2) {
                                IlO((int) (((double) i2) * 0.7d));
                            }
                        }
                        return false;
                    } finally {
                        NV.IlO(fileOutputStream);
                        List<File> listIlO3 = IlO(this.MY);
                        if (listIlO3 != null) {
                            int size3 = listIlO3.size();
                            int i3 = this.IlO;
                            if (size3 > i3) {
                                IlO((int) (((double) i3) * 0.7d));
                            }
                        }
                    }
                } catch (Throwable unused2) {
                    fileOutputStream = fileOutputStream2;
                    return false;
                }
            } catch (FileNotFoundException unused3) {
            } catch (Throwable unused4) {
            }
        }
        return false;
    }

    private List<File> IlO(File file) {
        File[] fileArrListFiles;
        if (file != null) {
            try {
                if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null && fileArrListFiles.length != 0) {
                    List<File> listAsList = Arrays.asList(fileArrListFiles);
                    ArrayList arrayList = new ArrayList();
                    for (File file2 : listAsList) {
                        if (file2 != null && file2.isFile() && !TextUtils.isEmpty(file2.getName()) && !file2.getName().endsWith(".temp")) {
                            arrayList.add(file2);
                        }
                    }
                    return arrayList;
                }
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    public synchronized void IlO(int i) {
        try {
            if (i > this.IlO) {
                return;
            }
            List<File> listMY = MY(this.MY);
            if (listMY != null && listMY.size() > i) {
                while (i < listMY.size()) {
                    File file = listMY.get(i);
                    if (file != null && file.exists()) {
                        file.delete();
                    }
                    i++;
                }
            }
        } catch (Throwable unused) {
        }
    }

    private List<File> MY(File file) {
        List<File> listIlO = IlO(file);
        if (listIlO == null || listIlO.isEmpty()) {
            return null;
        }
        final HashMap map = new HashMap();
        for (File file2 : listIlO) {
            map.put(file2, Long.valueOf(file2.lastModified()));
        }
        Collections.sort(listIlO, new Comparator<File>() { // from class: com.bytedance.sdk.component.Cc.tV.EO.IlO.IlO.IlO.1
            @Override // java.util.Comparator
            /* JADX INFO: renamed from: IlO, reason: merged with bridge method [inline-methods] */
            public int compare(File file3, File file4) {
                if (file3 == null && file4 == null) {
                    return 0;
                }
                if (file3 == null) {
                    return 1;
                }
                if (file4 == null) {
                    return -1;
                }
                return Long.compare(((Long) map.get(file4)).longValue(), ((Long) map.get(file3)).longValue());
            }
        });
        return listIlO;
    }

    private void EO(File file) {
        if (file == null) {
            return;
        }
        try {
            Bc.MY(file);
        } catch (Throwable unused) {
        }
    }

    private void IlO(File file, File file2, boolean z) throws IOException {
        if (z) {
            tV(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    private static void tV(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    private File MY(String str) {
        return new File(this.MY, str);
    }

    private File EO(String str) {
        return new File(this.MY, str + ".temp");
    }
}
