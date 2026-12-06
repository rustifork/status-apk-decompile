package com.bytedance.adsdk.IlO.MY.EO.IlO;

import com.bytedance.adsdk.IlO.MY.MY.IlO.vAh;
import java.util.Deque;

/* JADX INFO: loaded from: classes9.dex */
public class EO extends vCE {
    @Override // com.bytedance.adsdk.IlO.MY.EO.IlO.vCE
    public int IlO(String str, int i, Deque<com.bytedance.adsdk.IlO.MY.MY.IlO> deque, com.bytedance.adsdk.IlO.MY.EO.IlO ilO) {
        char cIlO = IlO(i, str);
        if (!com.bytedance.adsdk.IlO.MY.Cc.IlO.MY(cIlO) && cIlO != '$') {
            return ilO.IlO(str, i, deque);
        }
        return IlO(str, i, deque);
    }

    private int IlO(String str, int i, Deque<com.bytedance.adsdk.IlO.MY.MY.IlO> deque) {
        int i2;
        int i3 = 0;
        while (true) {
            i2 = i3 + i;
            char cIlO = IlO(i2, str);
            if (!com.bytedance.adsdk.IlO.MY.Cc.IlO.MY(cIlO) && !com.bytedance.adsdk.IlO.MY.Cc.IlO.EO(cIlO) && '.' != cIlO && '[' != cIlO && ']' != cIlO && '_' != cIlO && '-' != cIlO && '$' != cIlO) {
                break;
            }
            i3++;
        }
        String strSubstring = str.substring(i, i2);
        if (com.bytedance.adsdk.IlO.MY.tV.IlO.IlO(strSubstring) != null) {
            deque.push(new com.bytedance.adsdk.IlO.MY.MY.IlO.Bc(strSubstring));
            return i2;
        }
        deque.push(new vAh(strSubstring));
        return i2;
    }
}
