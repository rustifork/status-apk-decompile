package com.bytedance.sdk.component.MY.IlO;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public final class Cc extends hp {
    List<String> IlO;
    List<String> MY;

    Cc(List<String> list, List<String> list2) {
        this.IlO = list;
        this.MY = list2;
    }

    public static final class IlO {
        private final List<String> IlO = new ArrayList();
        private final List<String> MY = new ArrayList();

        public IlO IlO(String str, String str2) {
            this.IlO.add(str);
            this.MY.add(str2);
            return this;
        }

        public Cc IlO() {
            return new Cc(this.IlO, this.MY);
        }
    }
}
