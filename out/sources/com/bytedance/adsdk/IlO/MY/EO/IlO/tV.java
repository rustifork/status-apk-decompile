package com.bytedance.adsdk.IlO.MY.EO.IlO;

import com.bytedance.adsdk.IlO.MY.MY.IlO.oeT;
import java.util.Deque;

/* JADX INFO: loaded from: classes9.dex */
public class tV extends vCE {
    @Override // com.bytedance.adsdk.IlO.MY.EO.IlO.vCE
    public int IlO(String str, int i, Deque<com.bytedance.adsdk.IlO.MY.MY.IlO> deque, com.bytedance.adsdk.IlO.MY.EO.IlO ilO) {
        if ('(' != IlO(i, str)) {
            return ilO.IlO(str, i, deque);
        }
        deque.push(new oeT(com.bytedance.adsdk.IlO.MY.tV.tV.LEFT_PAREN));
        return i + 1;
    }
}
