package com.bytedance.sdk.component.MY.IlO.MY;

import java.util.Arrays;

/* JADX INFO: loaded from: classes9.dex */
final class Bc extends tV {
    final transient byte[][] Bc;
    final transient int[] lEW;

    Bc(IlO ilO, int i) {
        super(null);
        DmF.IlO(ilO.MY, 0L, i);
        Cc cc = ilO.IlO;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            if (cc.EO == cc.MY) {
                throw new AssertionError("s.limit == s.pos");
            }
            i3 += cc.EO - cc.MY;
            i4++;
            cc = cc.vCE;
        }
        this.Bc = new byte[i4][];
        this.lEW = new int[i4 * 2];
        Cc cc2 = ilO.IlO;
        int i5 = 0;
        while (i2 < i) {
            this.Bc[i5] = cc2.IlO;
            i2 += cc2.EO - cc2.MY;
            if (i2 > i) {
                i2 = i;
            }
            int[] iArr = this.lEW;
            iArr[i5] = i2;
            iArr[this.Bc.length + i5] = cc2.MY;
            cc2.tV = true;
            i5++;
            cc2 = cc2.vCE;
        }
    }

    @Override // com.bytedance.sdk.component.MY.IlO.MY.tV
    public String IlO() {
        return Cc().IlO();
    }

    @Override // com.bytedance.sdk.component.MY.IlO.MY.tV
    public String MY() {
        return Cc().MY();
    }

    @Override // com.bytedance.sdk.component.MY.IlO.MY.tV
    public tV IlO(int i, int i2) {
        return Cc().IlO(i, i2);
    }

    @Override // com.bytedance.sdk.component.MY.IlO.MY.tV
    public byte IlO(int i) {
        DmF.IlO(this.lEW[this.Bc.length - 1], i, 1L);
        int iMY = MY(i);
        int i2 = iMY == 0 ? 0 : this.lEW[iMY - 1];
        int[] iArr = this.lEW;
        byte[][] bArr = this.Bc;
        return bArr[iMY][(i - i2) + iArr[bArr.length + iMY]];
    }

    private int MY(int i) {
        int iBinarySearch = Arrays.binarySearch(this.lEW, 0, this.Bc.length, i + 1);
        return iBinarySearch >= 0 ? iBinarySearch : ~iBinarySearch;
    }

    @Override // com.bytedance.sdk.component.MY.IlO.MY.tV
    public int EO() {
        return this.lEW[this.Bc.length - 1];
    }

    @Override // com.bytedance.sdk.component.MY.IlO.MY.tV
    public byte[] tV() {
        int[] iArr = this.lEW;
        byte[][] bArr = this.Bc;
        byte[] bArr2 = new byte[iArr[bArr.length - 1]];
        int length = bArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int[] iArr2 = this.lEW;
            int i3 = iArr2[length + i];
            int i4 = iArr2[i];
            System.arraycopy(this.Bc[i], i3, bArr2, i2, i4 - i2);
            i++;
            i2 = i4;
        }
        return bArr2;
    }

    @Override // com.bytedance.sdk.component.MY.IlO.MY.tV
    public boolean IlO(int i, tV tVVar, int i2, int i3) {
        if (i < 0 || i > EO() - i3) {
            return false;
        }
        int iMY = MY(i);
        while (i3 > 0) {
            int i4 = iMY == 0 ? 0 : this.lEW[iMY - 1];
            int iMin = Math.min(i3, ((this.lEW[iMY] - i4) + i4) - i);
            int[] iArr = this.lEW;
            byte[][] bArr = this.Bc;
            if (!tVVar.IlO(i2, bArr[iMY], (i - i4) + iArr[bArr.length + iMY], iMin)) {
                return false;
            }
            i += iMin;
            i2 += iMin;
            i3 -= iMin;
            iMY++;
        }
        return true;
    }

    @Override // com.bytedance.sdk.component.MY.IlO.MY.tV
    public boolean IlO(int i, byte[] bArr, int i2, int i3) {
        if (i < 0 || i > EO() - i3 || i2 < 0 || i2 > bArr.length - i3) {
            return false;
        }
        int iMY = MY(i);
        while (i3 > 0) {
            int i4 = iMY == 0 ? 0 : this.lEW[iMY - 1];
            int iMin = Math.min(i3, ((this.lEW[iMY] - i4) + i4) - i);
            int[] iArr = this.lEW;
            byte[][] bArr2 = this.Bc;
            if (!DmF.IlO(bArr2[iMY], (i - i4) + iArr[bArr2.length + iMY], bArr, i2, iMin)) {
                return false;
            }
            i += iMin;
            i2 += iMin;
            i3 -= iMin;
            iMY++;
        }
        return true;
    }

    private tV Cc() {
        return new tV(tV());
    }

    @Override // com.bytedance.sdk.component.MY.IlO.MY.tV
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof tV) {
            tV tVVar = (tV) obj;
            if (tVVar.EO() == EO() && IlO(0, tVVar, 0, EO())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.sdk.component.MY.IlO.MY.tV
    public int hashCode() {
        int i = this.Cc;
        if (i != 0) {
            return i;
        }
        int length = this.Bc.length;
        int i2 = 0;
        int i3 = 1;
        int i4 = 0;
        while (i2 < length) {
            byte[] bArr = this.Bc[i2];
            int[] iArr = this.lEW;
            int i5 = iArr[length + i2];
            int i6 = iArr[i2];
            int i7 = (i6 - i4) + i5;
            while (i5 < i7) {
                i3 = (i3 * 31) + bArr[i5];
                i5++;
            }
            i2++;
            i4 = i6;
        }
        this.Cc = i3;
        return i3;
    }

    @Override // com.bytedance.sdk.component.MY.IlO.MY.tV
    public String toString() {
        return Cc().toString();
    }
}
