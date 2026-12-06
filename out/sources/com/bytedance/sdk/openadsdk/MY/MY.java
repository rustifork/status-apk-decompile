package com.bytedance.sdk.openadsdk.MY;

import java.io.File;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes9.dex */
public class MY extends IlO {
    private int EO;
    private int MY;
    private volatile boolean tV;

    public MY(int i, int i2) {
        this.MY = 15;
        this.EO = 3;
        if (i <= 0) {
            throw new IllegalArgumentException("Max count must be positive number!");
        }
        this.MY = i;
        this.EO = i2;
    }

    public MY(int i, int i2, boolean z) {
        this.MY = 15;
        this.EO = 3;
        if (i <= 0) {
            throw new IllegalArgumentException("Max count must be positive number!");
        }
        this.MY = i;
        this.EO = i2;
        this.tV = z;
    }

    @Override // com.bytedance.sdk.openadsdk.MY.IlO
    protected boolean IlO(long j, int i) {
        return i <= this.MY;
    }

    @Override // com.bytedance.sdk.openadsdk.MY.IlO
    protected boolean IlO(File file, long j, int i) {
        return i <= this.EO;
    }

    @Override // com.bytedance.sdk.openadsdk.MY.IlO
    protected void IlO(List<File> list) {
        if (this.tV) {
            tV(list);
            this.tV = false;
        } else {
            EO(list);
        }
    }

    private void EO(List<File> list) {
        long jMY = MY(list);
        int size = list.size();
        if (IlO(jMY, size)) {
            return;
        }
        for (File file : list) {
            long length = file.length();
            if (file.delete()) {
                size--;
                jMY -= length;
            }
            if (IlO(file, jMY, size)) {
                return;
            }
        }
    }

    private void tV(List<File> list) {
        long jMY;
        int size;
        boolean zIlO;
        if (list != null) {
            try {
                if (list.size() != 0 && !(zIlO = IlO((jMY = MY(list)), (size = list.size())))) {
                    TreeMap treeMap = new TreeMap();
                    for (File file : list) {
                        treeMap.put(Long.valueOf(file.lastModified()), file);
                    }
                    for (Map.Entry entry : treeMap.entrySet()) {
                        if (entry != null && !zIlO) {
                            ((Long) entry.getKey()).longValue();
                            File file2 = (File) entry.getValue();
                            long length = file2.length();
                            if (file2.delete()) {
                                size--;
                                jMY -= length;
                            }
                            if (IlO(file2, jMY, size)) {
                                return;
                            }
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }
}
