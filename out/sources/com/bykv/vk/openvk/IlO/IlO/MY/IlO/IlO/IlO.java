package com.bykv.vk.openvk.IlO.IlO.MY.IlO.IlO;

import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes9.dex */
public class IlO implements com.bykv.vk.openvk.IlO.IlO.IlO.IlO.MY {
    private String IlO = "video_reward_full";
    private String MY = "video_brand";
    private String EO = "video_splash";
    private String tV = "video_default";
    private String Cc = null;
    private String vCE = null;
    private String Bc = null;
    private String lEW = null;
    private String DmF = null;

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.IlO.MY
    public void IlO(String str) {
        this.Cc = str;
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.IlO.MY
    public String EO() {
        if (this.DmF == null) {
            this.DmF = this.Cc + File.separator + this.tV;
            File file = new File(this.DmF);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        return this.DmF;
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.IlO.MY
    public String IlO() {
        if (this.vCE == null) {
            this.vCE = this.Cc + File.separator + this.IlO;
            File file = new File(this.vCE);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        return this.vCE;
    }

    public String Cc() {
        if (this.Bc == null) {
            this.Bc = this.Cc + File.separator + this.MY;
            File file = new File(this.Bc);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        return this.Bc;
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.IlO.MY
    public String MY() {
        if (this.lEW == null) {
            this.lEW = this.Cc + File.separator + this.EO;
            File file = new File(this.lEW);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        return this.lEW;
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.IlO.MY
    public synchronized void tV() {
        Set<String> setBc = null;
        for (com.bykv.vk.openvk.IlO.IlO.IlO.IlO.IlO ilO : vCE()) {
            File[] fileArrIlO = ilO.IlO();
            if (fileArrIlO != null && fileArrIlO.length >= ilO.MY()) {
                if (setBc == null) {
                    setBc = Bc();
                }
                int iMY = ilO.MY() - 2;
                if (iMY < 0) {
                    iMY = 0;
                }
                IlO(ilO.IlO(), iMY, setBc);
            }
        }
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.IlO.MY
    public boolean IlO(com.bykv.vk.openvk.IlO.IlO.IlO.EO.EO eo) {
        if (TextUtils.isEmpty(eo.Cc()) || TextUtils.isEmpty(eo.cl())) {
            return false;
        }
        return new File(eo.Cc(), eo.cl()).exists();
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.IlO.MY
    public long MY(com.bykv.vk.openvk.IlO.IlO.IlO.EO.EO eo) {
        if (TextUtils.isEmpty(eo.Cc()) || TextUtils.isEmpty(eo.cl())) {
            return 0L;
        }
        return com.bykv.vk.openvk.IlO.IlO.MY.tV.MY.IlO(eo.Cc(), eo.cl());
    }

    private static void IlO(File[] fileArr, int i, Set<String> set) {
        if (i >= 0 && fileArr != null) {
            try {
                if (fileArr.length > i) {
                    List listAsList = Arrays.asList(fileArr);
                    Collections.sort(listAsList, new Comparator<File>() { // from class: com.bykv.vk.openvk.IlO.IlO.MY.IlO.IlO.IlO.1
                        @Override // java.util.Comparator
                        /* JADX INFO: renamed from: IlO, reason: merged with bridge method [inline-methods] */
                        public int compare(File file, File file2) {
                            long jLastModified = file2.lastModified() - file.lastModified();
                            if (jLastModified == 0) {
                                return 0;
                            }
                            return jLastModified < 0 ? -1 : 1;
                        }
                    });
                    while (i < listAsList.size()) {
                        File file = (File) listAsList.get(i);
                        if (set != null && !set.contains(file.getAbsolutePath())) {
                            ((File) listAsList.get(i)).delete();
                        }
                        i++;
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    private List<com.bykv.vk.openvk.IlO.IlO.IlO.IlO.IlO> vCE() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new com.bykv.vk.openvk.IlO.IlO.IlO.IlO.IlO(new File(IlO()).listFiles(), com.bykv.vk.openvk.IlO.IlO.MY.IlO.EO()));
        arrayList.add(new com.bykv.vk.openvk.IlO.IlO.IlO.IlO.IlO(new File(MY()).listFiles(), com.bykv.vk.openvk.IlO.IlO.MY.IlO.MY()));
        arrayList.add(new com.bykv.vk.openvk.IlO.IlO.IlO.IlO.IlO(new File(Cc()).listFiles(), com.bykv.vk.openvk.IlO.IlO.MY.IlO.tV()));
        arrayList.add(new com.bykv.vk.openvk.IlO.IlO.IlO.IlO.IlO(new File(EO()).listFiles(), com.bykv.vk.openvk.IlO.IlO.MY.IlO.Cc()));
        return arrayList;
    }

    private Set<String> Bc() {
        HashSet hashSet = new HashSet();
        for (com.bykv.vk.openvk.IlO.IlO.MY.IlO.IlO ilO : com.bykv.vk.openvk.IlO.IlO.MY.IlO.IlO.IlO.values()) {
            if (ilO != null && ilO.IlO() != null) {
                com.bykv.vk.openvk.IlO.IlO.IlO.EO.EO eoIlO = ilO.IlO();
                hashSet.add(com.bykv.vk.openvk.IlO.IlO.MY.tV.MY.MY(eoIlO.Cc(), eoIlO.cl()).getAbsolutePath());
                hashSet.add(com.bykv.vk.openvk.IlO.IlO.MY.tV.MY.EO(eoIlO.Cc(), eoIlO.cl()).getAbsolutePath());
            }
        }
        for (com.bykv.vk.openvk.IlO.IlO.MY.IlO.MY.MY my : com.bykv.vk.openvk.IlO.IlO.MY.IlO.MY.EO.IlO.values()) {
            if (my != null && my.IlO() != null) {
                com.bykv.vk.openvk.IlO.IlO.IlO.EO.EO eoIlO2 = my.IlO();
                hashSet.add(com.bykv.vk.openvk.IlO.IlO.MY.tV.MY.MY(eoIlO2.Cc(), eoIlO2.cl()).getAbsolutePath());
                hashSet.add(com.bykv.vk.openvk.IlO.IlO.MY.tV.MY.EO(eoIlO2.Cc(), eoIlO2.cl()).getAbsolutePath());
            }
        }
        return hashSet;
    }
}
