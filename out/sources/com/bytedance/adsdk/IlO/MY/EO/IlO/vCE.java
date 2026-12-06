package com.bytedance.adsdk.IlO.MY.EO.IlO;

import java.util.Deque;

/* JADX INFO: loaded from: classes9.dex */
public abstract class vCE {
    public abstract int IlO(String str, int i, Deque<com.bytedance.adsdk.IlO.MY.MY.IlO> deque, com.bytedance.adsdk.IlO.MY.EO.IlO ilO);

    protected char IlO(int i, String str) {
        if (i >= str.length()) {
            return (char) 26;
        }
        return str.charAt(i);
    }

    protected int MY(int i, String str) {
        while (com.bytedance.adsdk.IlO.MY.Cc.IlO.IlO(IlO(i, str))) {
            i++;
        }
        return i;
    }
}
