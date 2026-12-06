package com.bytedance.adsdk.IlO.MY.tV;

import com.amazon.a.a.o.b.f;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public enum tV implements Cc {
    LEFT_PAREN("("),
    RIGHT_PAREN(")"),
    LEFT_BRACKET("["),
    RIGHT_BRACKET("]"),
    COMMA(f.f4369a);

    private static final Map<String, tV> vCE;
    private final String Bc;

    static {
        HashMap map = new HashMap(128);
        vCE = map;
        for (tV tVVar : map.values()) {
            vCE.put(tVVar.IlO(), tVVar);
        }
    }

    tV(String str) {
        this.Bc = str;
    }

    public static boolean IlO(Cc cc) {
        return cc instanceof tV;
    }

    public String IlO() {
        return this.Bc;
    }
}
