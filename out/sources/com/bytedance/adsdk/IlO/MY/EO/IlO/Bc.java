package com.bytedance.adsdk.IlO.MY.EO.IlO;

import com.bytedance.adsdk.IlO.MY.MY.IlO.ea;
import java.util.Deque;

/* JADX INFO: loaded from: classes9.dex */
public class Bc extends vCE {
    private boolean IlO(String str, int i, Deque<com.bytedance.adsdk.IlO.MY.MY.IlO> deque) {
        if ('-' == IlO(i, str)) {
            if (deque.peek() != null && !com.bytedance.adsdk.IlO.MY.tV.EO.IlO(deque.peek().IlO())) {
                return false;
            }
            if (com.bytedance.adsdk.IlO.MY.Cc.IlO.EO(IlO(i + 1, str))) {
                return true;
            }
            throw new IllegalArgumentException("Unrecognized - symbol, not a negative number or operator, problem range:" + str.substring(0, i));
        }
        return com.bytedance.adsdk.IlO.MY.Cc.IlO.EO(IlO(i, str));
    }

    @Override // com.bytedance.adsdk.IlO.MY.EO.IlO.vCE
    public int IlO(String str, int i, Deque<com.bytedance.adsdk.IlO.MY.MY.IlO> deque, com.bytedance.adsdk.IlO.MY.EO.IlO ilO) {
        char cIlO;
        if (!IlO(str, i, deque)) {
            return ilO.IlO(str, i, deque);
        }
        int i2 = IlO(i, str) == '-' ? i + 1 : i;
        boolean z = false;
        while (true) {
            cIlO = IlO(i2, str);
            if (!com.bytedance.adsdk.IlO.MY.Cc.IlO.EO(cIlO) && (z || cIlO != '.')) {
                break;
            }
            i2++;
            if (cIlO == '.') {
                z = true;
            }
        }
        if (cIlO == '.') {
            throw new IllegalArgumentException("Illegal negative number format, problem interval:" + str.substring(i, i2));
        }
        deque.push(new ea(str.substring(i, i2)));
        return i2;
    }
}
