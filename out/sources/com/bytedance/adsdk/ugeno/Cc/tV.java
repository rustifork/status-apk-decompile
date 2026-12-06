package com.bytedance.adsdk.ugeno.Cc;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.bouncycastle.asn1.cmc.BodyPartID;

/* JADX INFO: loaded from: classes9.dex */
class tV {
    static final /* synthetic */ boolean EO = true;
    private boolean[] Cc;
    int[] IlO;
    long[] MY;
    private final com.bytedance.adsdk.ugeno.Cc.IlO tV;
    private long[] vCE;

    int IlO(long j) {
        return (int) j;
    }

    int MY(long j) {
        return (int) (j >> 32);
    }

    long MY(int i, int i2) {
        return (((long) i) & BodyPartID.bodyIdMax) | (((long) i2) << 32);
    }

    tV(com.bytedance.adsdk.ugeno.Cc.IlO ilO) {
        this.tV = ilO;
    }

    /* JADX WARN: Multi-variable type inference failed */
    int[] IlO(View view, int i, ViewGroup.LayoutParams layoutParams, SparseIntArray sparseIntArray) {
        int flexItemCount = this.tV.getFlexItemCount();
        List<MY> listMY = MY(flexItemCount);
        MY my = new MY();
        if (view != null && (layoutParams instanceof com.bytedance.adsdk.ugeno.Cc.MY)) {
            my.MY = ((com.bytedance.adsdk.ugeno.Cc.MY) layoutParams).EO();
        } else {
            my.MY = 1;
        }
        if (i != -1 && i != flexItemCount && i < this.tV.getFlexItemCount()) {
            my.IlO = i;
            while (i < flexItemCount) {
                listMY.get(i).IlO++;
                i++;
            }
        } else {
            my.IlO = flexItemCount;
        }
        listMY.add(my);
        return IlO(flexItemCount + 1, listMY, sparseIntArray);
    }

    int[] IlO(SparseIntArray sparseIntArray) {
        int flexItemCount = this.tV.getFlexItemCount();
        return IlO(flexItemCount, MY(flexItemCount), sparseIntArray);
    }

    private List<MY> MY(int i) {
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            com.bytedance.adsdk.ugeno.Cc.MY my = (com.bytedance.adsdk.ugeno.Cc.MY) this.tV.IlO(i2).getLayoutParams();
            MY my2 = new MY();
            my2.MY = my.EO();
            my2.IlO = i2;
            arrayList.add(my2);
        }
        return arrayList;
    }

    boolean MY(SparseIntArray sparseIntArray) {
        int flexItemCount = this.tV.getFlexItemCount();
        if (sparseIntArray.size() != flexItemCount) {
            return true;
        }
        for (int i = 0; i < flexItemCount; i++) {
            View viewIlO = this.tV.IlO(i);
            if (viewIlO != null && ((com.bytedance.adsdk.ugeno.Cc.MY) viewIlO.getLayoutParams()).EO() != sparseIntArray.get(i)) {
                return true;
            }
        }
        return false;
    }

    private int[] IlO(int i, List<MY> list, SparseIntArray sparseIntArray) {
        Collections.sort(list);
        sparseIntArray.clear();
        int[] iArr = new int[i];
        int i2 = 0;
        for (MY my : list) {
            iArr[i2] = my.IlO;
            sparseIntArray.append(my.IlO, my.MY);
            i2++;
        }
        return iArr;
    }

    void IlO(IlO ilO, int i, int i2) {
        IlO(ilO, i, i2, Integer.MAX_VALUE, 0, -1, (List<EO>) null);
    }

    void MY(IlO ilO, int i, int i2) {
        IlO(ilO, i2, i, Integer.MAX_VALUE, 0, -1, (List<EO>) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    void IlO(IlO ilO, int i, int i2, int i3, int i4, int i5, List<EO> list) {
        int i6;
        IlO ilO2;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int iIlO;
        int i12;
        int i13;
        int i14;
        EO eo;
        int i15;
        int i16;
        boolean z;
        int i17;
        boolean z2;
        int i18;
        int i19 = i;
        boolean zIlO = this.tV.IlO();
        int mode = View.MeasureSpec.getMode(i19);
        int size = View.MeasureSpec.getSize(i19);
        List<EO> arrayList = list == null ? new ArrayList() : list;
        ilO.IlO = arrayList;
        boolean z3 = i5 == -1;
        int iIlO2 = IlO(zIlO);
        int iMY = MY(zIlO);
        int iEO = EO(zIlO);
        int iTV = tV(zIlO);
        EO eo2 = new EO();
        int i20 = i4;
        eo2.ea = i20;
        int i21 = iIlO2 + iMY;
        eo2.Cc = i21;
        int flexItemCount = this.tV.getFlexItemCount();
        boolean z4 = z3;
        EO eo3 = eo2;
        int i22 = Integer.MIN_VALUE;
        int i23 = 0;
        int iCombineMeasuredStates = 0;
        int i24 = 0;
        while (true) {
            if (i20 >= flexItemCount) {
                i6 = iCombineMeasuredStates;
                ilO2 = ilO;
                break;
            }
            View viewMY = this.tV.MY(i20);
            if (viewMY == null) {
                if (IlO(i20, flexItemCount, eo3)) {
                    IlO(arrayList, eo3, i20, i23);
                }
                i7 = i21;
            } else {
                i7 = i21;
                if (viewMY.getVisibility() == 8) {
                    eo3.DmF++;
                    eo3.lEW++;
                    if (IlO(i20, flexItemCount, eo3)) {
                        IlO(arrayList, eo3, i20, i23);
                    }
                } else {
                    if (viewMY instanceof CompoundButton) {
                        IlO((CompoundButton) viewMY);
                    }
                    com.bytedance.adsdk.ugeno.Cc.MY my = (com.bytedance.adsdk.ugeno.Cc.MY) viewMY.getLayoutParams();
                    int i25 = flexItemCount;
                    if (my.vCE() == 4) {
                        eo3.bWL.add(Integer.valueOf(i20));
                    }
                    int iIlO3 = IlO(my, zIlO);
                    if (my.rp() != -1.0f && mode == 1073741824) {
                        iIlO3 = Math.round(size * my.rp());
                    }
                    if (zIlO) {
                        i9 = mode;
                        iIlO = this.tV.IlO(i19, i7 + EO(my, true) + tV(my, true), iIlO3);
                        i8 = size;
                        i10 = i23;
                        int iMY2 = this.tV.MY(i2, iEO + iTV + Cc(my, true) + vCE(my, true) + i23, MY(my, true));
                        viewMY.measure(iIlO, iMY2);
                        IlO(i20, iIlO, iMY2, viewMY);
                        i11 = 0;
                    } else {
                        i8 = size;
                        i9 = mode;
                        i10 = i23;
                        i11 = 0;
                        int iIlO4 = this.tV.IlO(i2, iEO + iTV + Cc(my, false) + vCE(my, false) + i10, MY(my, false));
                        int iMY3 = this.tV.MY(i19, i7 + EO(my, false) + tV(my, false), iIlO3);
                        viewMY.measure(iIlO4, iMY3);
                        IlO(i20, iIlO4, iMY3, viewMY);
                        iIlO = iMY3;
                    }
                    IlO(viewMY, i20);
                    iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, viewMY.getMeasuredState());
                    int i26 = i11;
                    i12 = i20;
                    int i27 = iIlO;
                    EO eo4 = eo3;
                    int i28 = i24;
                    i13 = i7;
                    i14 = i10;
                    boolean z5 = zIlO;
                    size = i8;
                    if (IlO(viewMY, i9, size, eo3.Cc, IlO(viewMY, zIlO) + EO(my, zIlO) + tV(my, zIlO), my, i12, i28, arrayList.size())) {
                        if (eo4.MY() > 0) {
                            IlO(arrayList, eo4, i12 > 0 ? i12 - 1 : i26, i14);
                            i18 = i14 + eo4.Bc;
                        } else {
                            i18 = i14;
                        }
                        if (z5) {
                            if (my.MY() == -1) {
                                com.bytedance.adsdk.ugeno.Cc.IlO ilO3 = this.tV;
                                viewMY.measure(i27, ilO3.MY(i2, ilO3.getPaddingTop() + this.tV.getPaddingBottom() + my.bWL() + my.zPa() + i18, my.MY()));
                                IlO(viewMY, i12);
                            }
                        } else if (my.IlO() == -1) {
                            com.bytedance.adsdk.ugeno.Cc.IlO ilO4 = this.tV;
                            viewMY.measure(ilO4.IlO(i2, ilO4.getPaddingLeft() + this.tV.getPaddingRight() + my.hp() + my.ea() + i18, my.IlO()), i27);
                            IlO(viewMY, i12);
                        }
                        EO eo5 = new EO();
                        eo5.lEW = 1;
                        eo5.Cc = i13;
                        eo5.ea = i12;
                        i14 = i18;
                        i15 = i26;
                        eo = eo5;
                        i16 = Integer.MIN_VALUE;
                    } else {
                        eo = eo4;
                        eo.lEW++;
                        i15 = i28 + 1;
                        i16 = i22;
                    }
                    eo.f5333cl = (eo.f5333cl ? 1 : 0) | (my.tV() != 0.0f ? 1 : i26);
                    eo.cL = (eo.cL ? 1 : 0) | (my.Cc() != 0.0f ? 1 : i26);
                    int[] iArr = this.IlO;
                    if (iArr != null) {
                        iArr[i12] = arrayList.size();
                    }
                    z = z5;
                    eo.Cc += IlO(viewMY, z) + EO(my, z) + tV(my, z);
                    eo.NV += my.tV();
                    eo.EV += my.Cc();
                    this.tV.IlO(viewMY, i12, i15, eo);
                    int iMax = Math.max(i16, MY(viewMY, z) + Cc(my, z) + vCE(my, z) + this.tV.IlO(viewMY));
                    eo.Bc = Math.max(eo.Bc, iMax);
                    if (z) {
                        if (this.tV.getFlexWrap() != 2) {
                            eo.rp = Math.max(eo.rp, viewMY.getBaseline() + my.bWL());
                        } else {
                            eo.rp = Math.max(eo.rp, (viewMY.getMeasuredHeight() - viewMY.getBaseline()) + my.zPa());
                        }
                    }
                    i17 = i25;
                    if (IlO(i12, i17, eo)) {
                        IlO(arrayList, eo, i12, i14);
                        i14 += eo.Bc;
                    }
                    if (i5 != -1 && arrayList.size() > 0) {
                        if (arrayList.get(arrayList.size() - 1).zPa >= i5 && i12 >= i5 && !z4) {
                            i14 = -eo.IlO();
                            z2 = true;
                        }
                        if (i14 <= i3 && z2) {
                            ilO2 = ilO;
                            i6 = iCombineMeasuredStates;
                            break;
                        }
                        i22 = iMax;
                        z4 = z2;
                        i24 = i15;
                        int i29 = i12 + 1;
                        zIlO = z;
                        eo3 = eo;
                        i21 = i13;
                        i23 = i14;
                        i19 = i;
                        flexItemCount = i17;
                        i20 = i29;
                        mode = i9;
                    }
                    z2 = z4;
                    if (i14 <= i3) {
                    }
                    i22 = iMax;
                    z4 = z2;
                    i24 = i15;
                    int i292 = i12 + 1;
                    zIlO = z;
                    eo3 = eo;
                    i21 = i13;
                    i23 = i14;
                    i19 = i;
                    flexItemCount = i17;
                    i20 = i292;
                    mode = i9;
                }
            }
            i12 = i20;
            i9 = mode;
            i17 = flexItemCount;
            i14 = i23;
            z = zIlO;
            i13 = i7;
            eo = eo3;
            int i2922 = i12 + 1;
            zIlO = z;
            eo3 = eo;
            i21 = i13;
            i23 = i14;
            i19 = i;
            flexItemCount = i17;
            i20 = i2922;
            mode = i9;
        }
        ilO2.MY = i6;
    }

    private void IlO(CompoundButton compoundButton) {
        com.bytedance.adsdk.ugeno.Cc.MY my = (com.bytedance.adsdk.ugeno.Cc.MY) compoundButton.getLayoutParams();
        int iBc = my.Bc();
        int iLEW = my.lEW();
        Drawable drawableIlO = com.bytedance.adsdk.ugeno.Bc.Cc.IlO(compoundButton);
        int minimumWidth = drawableIlO == null ? 0 : drawableIlO.getMinimumWidth();
        int minimumHeight = drawableIlO != null ? drawableIlO.getMinimumHeight() : 0;
        if (iBc == -1) {
            iBc = minimumWidth;
        }
        my.IlO(iBc);
        if (iLEW == -1) {
            iLEW = minimumHeight;
        }
        my.MY(iLEW);
    }

    private int IlO(boolean z) {
        if (z) {
            return this.tV.getPaddingStart();
        }
        return this.tV.getPaddingTop();
    }

    private int MY(boolean z) {
        if (z) {
            return this.tV.getPaddingEnd();
        }
        return this.tV.getPaddingBottom();
    }

    private int EO(boolean z) {
        if (z) {
            return this.tV.getPaddingTop();
        }
        return this.tV.getPaddingStart();
    }

    private int tV(boolean z) {
        if (z) {
            return this.tV.getPaddingBottom();
        }
        return this.tV.getPaddingEnd();
    }

    private int IlO(View view, boolean z) {
        if (z) {
            return view.getMeasuredWidth();
        }
        return view.getMeasuredHeight();
    }

    private int MY(View view, boolean z) {
        if (z) {
            return view.getMeasuredHeight();
        }
        return view.getMeasuredWidth();
    }

    private int IlO(com.bytedance.adsdk.ugeno.Cc.MY my, boolean z) {
        if (z) {
            return my.IlO();
        }
        return my.MY();
    }

    private int MY(com.bytedance.adsdk.ugeno.Cc.MY my, boolean z) {
        if (z) {
            return my.MY();
        }
        return my.IlO();
    }

    private int EO(com.bytedance.adsdk.ugeno.Cc.MY my, boolean z) {
        if (z) {
            return my.hp();
        }
        return my.bWL();
    }

    private int tV(com.bytedance.adsdk.ugeno.Cc.MY my, boolean z) {
        if (z) {
            return my.ea();
        }
        return my.zPa();
    }

    private int Cc(com.bytedance.adsdk.ugeno.Cc.MY my, boolean z) {
        if (z) {
            return my.bWL();
        }
        return my.hp();
    }

    private int vCE(com.bytedance.adsdk.ugeno.Cc.MY my, boolean z) {
        if (z) {
            return my.zPa();
        }
        return my.ea();
    }

    private boolean IlO(View view, int i, int i2, int i3, int i4, com.bytedance.adsdk.ugeno.Cc.MY my, int i5, int i6, int i7) {
        if (this.tV.getFlexWrap() == 0) {
            return false;
        }
        if (my.EV()) {
            return true;
        }
        if (i == 0) {
            return false;
        }
        int maxLine = this.tV.getMaxLine();
        if (maxLine != -1 && maxLine <= i7 + 1) {
            return false;
        }
        int iIlO = this.tV.IlO(view, i5, i6);
        if (iIlO > 0) {
            i4 += iIlO;
        }
        return i2 < i3 + i4;
    }

    private boolean IlO(int i, int i2, EO eo) {
        return i == i2 - 1 && eo.MY() != 0;
    }

    private void IlO(List<EO> list, EO eo, int i, int i2) {
        eo.hp = i2;
        this.tV.IlO(eo);
        eo.zPa = i;
        list.add(eo);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void IlO(View view, int i) {
        boolean z;
        com.bytedance.adsdk.ugeno.Cc.MY my = (com.bytedance.adsdk.ugeno.Cc.MY) view.getLayoutParams();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        boolean z2 = true;
        if (measuredWidth < my.Bc()) {
            measuredWidth = my.Bc();
        } else if (measuredWidth > my.DmF()) {
            measuredWidth = my.DmF();
        } else {
            z = false;
            if (measuredHeight >= my.lEW()) {
                measuredHeight = my.lEW();
            } else if (measuredHeight > my.NV()) {
                measuredHeight = my.NV();
            } else {
                z2 = z;
            }
            if (z2) {
                return;
            }
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
            int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            IlO(i, iMakeMeasureSpec, iMakeMeasureSpec2, view);
            return;
        }
        z = true;
        if (measuredHeight >= my.lEW()) {
        }
        if (z2) {
        }
    }

    void IlO(int i, int i2) {
        IlO(i, i2, 0);
    }

    void IlO(int i, int i2, int i3) {
        int size;
        int paddingLeft;
        int paddingRight;
        int i4;
        int i5;
        EO(this.tV.getFlexItemCount());
        if (i3 >= this.tV.getFlexItemCount()) {
            return;
        }
        int flexDirection = this.tV.getFlexDirection();
        int flexDirection2 = this.tV.getFlexDirection();
        if (flexDirection2 == 0 || flexDirection2 == 1) {
            int mode = View.MeasureSpec.getMode(i);
            size = View.MeasureSpec.getSize(i);
            int largestMainSize = this.tV.getLargestMainSize();
            if (mode != 1073741824) {
                size = Math.min(largestMainSize, size);
            }
            paddingLeft = this.tV.getPaddingLeft();
            paddingRight = this.tV.getPaddingRight();
        } else if (flexDirection2 == 2 || flexDirection2 == 3) {
            int mode2 = View.MeasureSpec.getMode(i2);
            size = View.MeasureSpec.getSize(i2);
            if (mode2 != 1073741824) {
                size = this.tV.getLargestMainSize();
            }
            paddingLeft = this.tV.getPaddingTop();
            paddingRight = this.tV.getPaddingBottom();
        } else {
            throw new IllegalArgumentException("Invalid flex direction: ".concat(String.valueOf(flexDirection)));
        }
        int i6 = paddingLeft + paddingRight;
        int i7 = size;
        int[] iArr = this.IlO;
        int i8 = iArr != null ? iArr[i3] : 0;
        List<EO> flexLinesInternal = this.tV.getFlexLinesInternal();
        int size2 = flexLinesInternal.size();
        while (i8 < size2) {
            EO eo = flexLinesInternal.get(i8);
            if (eo.Cc < i7 && eo.f5333cl) {
                i4 = i;
                i5 = i2;
                IlO(i4, i5, eo, i7, i6, false);
            } else {
                i4 = i;
                i5 = i2;
                if (eo.Cc > i7 && eo.cL) {
                    MY(i4, i5, eo, i7, i6, false);
                }
            }
            i8++;
            i = i4;
            i2 = i5;
        }
    }

    private void EO(int i) {
        boolean[] zArr = this.Cc;
        if (zArr == null) {
            this.Cc = new boolean[Math.max(i, 10)];
        } else if (zArr.length < i) {
            this.Cc = new boolean[Math.max(zArr.length * 2, i)];
        } else {
            Arrays.fill(zArr, false);
        }
    }

    private void IlO(int i, int i2, EO eo, int i3, int i4, boolean z) {
        float f;
        float f2;
        int iMax;
        double d;
        double d2;
        float f3 = 0.0f;
        if (eo.NV <= 0.0f || i3 < eo.Cc) {
            return;
        }
        int i5 = eo.Cc;
        float f4 = (i3 - eo.Cc) / eo.NV;
        eo.Cc = i4 + eo.vCE;
        if (!z) {
            eo.Bc = Integer.MIN_VALUE;
        }
        int i6 = 0;
        float f5 = 0.0f;
        boolean z2 = false;
        int i7 = 0;
        while (i6 < eo.lEW) {
            int i8 = eo.ea + i6;
            View viewMY = this.tV.MY(i8);
            if (viewMY == null || viewMY.getVisibility() == 8) {
                f = f3;
                f2 = f4;
            } else {
                com.bytedance.adsdk.ugeno.Cc.MY my = (com.bytedance.adsdk.ugeno.Cc.MY) viewMY.getLayoutParams();
                int flexDirection = this.tV.getFlexDirection();
                f = f3;
                if (flexDirection == 0 || flexDirection == 1) {
                    f2 = f4;
                    int measuredWidth = viewMY.getMeasuredWidth();
                    long[] jArr = this.vCE;
                    if (jArr != null) {
                        measuredWidth = IlO(jArr[i8]);
                    }
                    int measuredHeight = viewMY.getMeasuredHeight();
                    long[] jArr2 = this.vCE;
                    if (jArr2 != null) {
                        measuredHeight = MY(jArr2[i8]);
                    }
                    if (!this.Cc[i8] && my.tV() > f) {
                        float fTV = measuredWidth + (f2 * my.tV());
                        if (i6 == eo.lEW - 1) {
                            fTV += f5;
                            f5 = f;
                        }
                        int iRound = Math.round(fTV);
                        if (iRound > my.DmF()) {
                            iRound = my.DmF();
                            this.Cc[i8] = true;
                            eo.NV -= my.tV();
                            z2 = true;
                        } else {
                            f5 += fTV - iRound;
                            double d3 = f5;
                            if (d3 > 1.0d) {
                                iRound++;
                                d = d3 - 1.0d;
                            } else if (d3 < -1.0d) {
                                iRound--;
                                d = d3 + 1.0d;
                            }
                            f5 = (float) d;
                        }
                        int iMY = MY(i2, my, eo.hp);
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iRound, 1073741824);
                        viewMY.measure(iMakeMeasureSpec, iMY);
                        int measuredWidth2 = viewMY.getMeasuredWidth();
                        int measuredHeight2 = viewMY.getMeasuredHeight();
                        IlO(i8, iMakeMeasureSpec, iMY, viewMY);
                        measuredWidth = measuredWidth2;
                        measuredHeight = measuredHeight2;
                    }
                    int iMax2 = Math.max(i7, measuredHeight + my.bWL() + my.zPa() + this.tV.IlO(viewMY));
                    eo.Cc += measuredWidth + my.hp() + my.ea();
                    iMax = iMax2;
                } else {
                    int measuredHeight3 = viewMY.getMeasuredHeight();
                    long[] jArr3 = this.vCE;
                    if (jArr3 != null) {
                        measuredHeight3 = MY(jArr3[i8]);
                    }
                    int measuredWidth3 = viewMY.getMeasuredWidth();
                    long[] jArr4 = this.vCE;
                    f2 = f4;
                    if (jArr4 != null) {
                        measuredWidth3 = IlO(jArr4[i8]);
                    }
                    if (!this.Cc[i8] && my.tV() > f) {
                        float fTV2 = measuredHeight3 + (f2 * my.tV());
                        if (i6 == eo.lEW - 1) {
                            fTV2 += f5;
                            f5 = f;
                        }
                        int iRound2 = Math.round(fTV2);
                        if (iRound2 > my.NV()) {
                            iRound2 = my.NV();
                            this.Cc[i8] = true;
                            eo.NV -= my.tV();
                            z2 = true;
                        } else {
                            f5 += fTV2 - iRound2;
                            double d4 = f5;
                            if (d4 > 1.0d) {
                                iRound2++;
                                d2 = d4 - 1.0d;
                            } else if (d4 < -1.0d) {
                                iRound2--;
                                d2 = d4 + 1.0d;
                            }
                            f5 = (float) d2;
                        }
                        int iIlO = IlO(i, my, eo.hp);
                        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iRound2, 1073741824);
                        viewMY.measure(iIlO, iMakeMeasureSpec2);
                        int measuredWidth4 = viewMY.getMeasuredWidth();
                        int measuredHeight4 = viewMY.getMeasuredHeight();
                        IlO(i8, iIlO, iMakeMeasureSpec2, viewMY);
                        measuredWidth3 = measuredWidth4;
                        measuredHeight3 = measuredHeight4;
                    }
                    iMax = Math.max(i7, measuredWidth3 + my.hp() + my.ea() + this.tV.IlO(viewMY));
                    eo.Cc += measuredHeight3 + my.bWL() + my.zPa();
                }
                eo.Bc = Math.max(eo.Bc, iMax);
                i7 = iMax;
            }
            i6++;
            f4 = f2;
            f3 = f;
        }
        if (!z2 || i5 == eo.Cc) {
            return;
        }
        IlO(i, i2, eo, i3, i4, true);
    }

    private void MY(int i, int i2, EO eo, int i3, int i4, boolean z) {
        float f;
        int iMax;
        int i5 = eo.Cc;
        float f2 = 0.0f;
        if (eo.EV <= 0.0f || i3 > eo.Cc) {
            return;
        }
        float f3 = (eo.Cc - i3) / eo.EV;
        eo.Cc = i4 + eo.vCE;
        if (!z) {
            eo.Bc = Integer.MIN_VALUE;
        }
        int i6 = 0;
        float f4 = 0.0f;
        boolean z2 = false;
        int i7 = 0;
        while (i6 < eo.lEW) {
            int i8 = eo.ea + i6;
            View viewMY = this.tV.MY(i8);
            if (viewMY == null || viewMY.getVisibility() == 8) {
                f = f2;
            } else {
                com.bytedance.adsdk.ugeno.Cc.MY my = (com.bytedance.adsdk.ugeno.Cc.MY) viewMY.getLayoutParams();
                int flexDirection = this.tV.getFlexDirection();
                f = f2;
                if (flexDirection == 0 || flexDirection == 1) {
                    int measuredWidth = viewMY.getMeasuredWidth();
                    long[] jArr = this.vCE;
                    if (jArr != null) {
                        measuredWidth = IlO(jArr[i8]);
                    }
                    int measuredHeight = viewMY.getMeasuredHeight();
                    long[] jArr2 = this.vCE;
                    if (jArr2 != null) {
                        measuredHeight = MY(jArr2[i8]);
                    }
                    if (!this.Cc[i8] && my.Cc() > f) {
                        float fCc = measuredWidth - (my.Cc() * f3);
                        if (i6 == eo.lEW - 1) {
                            fCc += f4;
                            f4 = f;
                        }
                        int iRound = Math.round(fCc);
                        if (iRound < my.Bc()) {
                            iRound = my.Bc();
                            this.Cc[i8] = true;
                            eo.EV -= my.Cc();
                            z2 = true;
                        } else {
                            f4 += fCc - iRound;
                            double d = f4;
                            if (d > 1.0d) {
                                iRound++;
                                f4 -= 1.0f;
                            } else if (d < -1.0d) {
                                iRound--;
                                f4 += 1.0f;
                            }
                        }
                        int iMY = MY(i2, my, eo.hp);
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iRound, 1073741824);
                        viewMY.measure(iMakeMeasureSpec, iMY);
                        int measuredWidth2 = viewMY.getMeasuredWidth();
                        int measuredHeight2 = viewMY.getMeasuredHeight();
                        IlO(i8, iMakeMeasureSpec, iMY, viewMY);
                        measuredWidth = measuredWidth2;
                        measuredHeight = measuredHeight2;
                    }
                    int iMax2 = Math.max(i7, measuredHeight + my.bWL() + my.zPa() + this.tV.IlO(viewMY));
                    eo.Cc += measuredWidth + my.hp() + my.ea();
                    iMax = iMax2;
                } else {
                    int measuredHeight3 = viewMY.getMeasuredHeight();
                    long[] jArr3 = this.vCE;
                    if (jArr3 != null) {
                        measuredHeight3 = MY(jArr3[i8]);
                    }
                    int measuredWidth3 = viewMY.getMeasuredWidth();
                    long[] jArr4 = this.vCE;
                    if (jArr4 != null) {
                        measuredWidth3 = IlO(jArr4[i8]);
                    }
                    if (!this.Cc[i8] && my.Cc() > f) {
                        float fCc2 = measuredHeight3 - (my.Cc() * f3);
                        if (i6 == eo.lEW - 1) {
                            fCc2 += f4;
                            f4 = f;
                        }
                        int iRound2 = Math.round(fCc2);
                        if (iRound2 < my.lEW()) {
                            iRound2 = my.lEW();
                            this.Cc[i8] = true;
                            eo.EV -= my.Cc();
                            z2 = true;
                        } else {
                            f4 += fCc2 - iRound2;
                            double d2 = f4;
                            if (d2 > 1.0d) {
                                iRound2++;
                                f4 -= 1.0f;
                            } else if (d2 < -1.0d) {
                                iRound2--;
                                f4 += 1.0f;
                            }
                        }
                        int iIlO = IlO(i, my, eo.hp);
                        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iRound2, 1073741824);
                        viewMY.measure(iIlO, iMakeMeasureSpec2);
                        int measuredWidth4 = viewMY.getMeasuredWidth();
                        int measuredHeight4 = viewMY.getMeasuredHeight();
                        IlO(i8, iIlO, iMakeMeasureSpec2, viewMY);
                        measuredWidth3 = measuredWidth4;
                        measuredHeight3 = measuredHeight4;
                    }
                    iMax = Math.max(i7, measuredWidth3 + my.hp() + my.ea() + this.tV.IlO(viewMY));
                    eo.Cc += measuredHeight3 + my.bWL() + my.zPa();
                }
                eo.Bc = Math.max(eo.Bc, iMax);
                i7 = iMax;
            }
            i6++;
            f2 = f;
        }
        if (!z2 || i5 == eo.Cc) {
            return;
        }
        MY(i, i2, eo, i3, i4, true);
    }

    private int IlO(int i, com.bytedance.adsdk.ugeno.Cc.MY my, int i2) {
        com.bytedance.adsdk.ugeno.Cc.IlO ilO = this.tV;
        int iIlO = ilO.IlO(i, ilO.getPaddingLeft() + this.tV.getPaddingRight() + my.hp() + my.ea() + i2, my.IlO());
        int size = View.MeasureSpec.getSize(iIlO);
        if (size > my.DmF()) {
            return View.MeasureSpec.makeMeasureSpec(my.DmF(), View.MeasureSpec.getMode(iIlO));
        }
        return size < my.Bc() ? View.MeasureSpec.makeMeasureSpec(my.Bc(), View.MeasureSpec.getMode(iIlO)) : iIlO;
    }

    private int MY(int i, com.bytedance.adsdk.ugeno.Cc.MY my, int i2) {
        com.bytedance.adsdk.ugeno.Cc.IlO ilO = this.tV;
        int iMY = ilO.MY(i, ilO.getPaddingTop() + this.tV.getPaddingBottom() + my.bWL() + my.zPa() + i2, my.MY());
        int size = View.MeasureSpec.getSize(iMY);
        if (size > my.NV()) {
            return View.MeasureSpec.makeMeasureSpec(my.NV(), View.MeasureSpec.getMode(iMY));
        }
        return size < my.lEW() ? View.MeasureSpec.makeMeasureSpec(my.lEW(), View.MeasureSpec.getMode(iMY)) : iMY;
    }

    void MY(int i, int i2, int i3) {
        int mode;
        int size;
        int flexDirection = this.tV.getFlexDirection();
        if (flexDirection == 0 || flexDirection == 1) {
            int mode2 = View.MeasureSpec.getMode(i2);
            int size2 = View.MeasureSpec.getSize(i2);
            mode = mode2;
            size = size2;
        } else if (flexDirection == 2 || flexDirection == 3) {
            mode = View.MeasureSpec.getMode(i);
            size = View.MeasureSpec.getSize(i);
        } else {
            throw new IllegalArgumentException("Invalid flex direction: ".concat(String.valueOf(flexDirection)));
        }
        List<EO> flexLinesInternal = this.tV.getFlexLinesInternal();
        if (mode == 1073741824) {
            int sumOfCrossSize = this.tV.getSumOfCrossSize() + i3;
            int i4 = 0;
            if (flexLinesInternal.size() == 1) {
                flexLinesInternal.get(0).Bc = size - i3;
                return;
            }
            if (flexLinesInternal.size() >= 2) {
                int alignContent = this.tV.getAlignContent();
                if (alignContent == 1) {
                    int i5 = size - sumOfCrossSize;
                    EO eo = new EO();
                    eo.Bc = i5;
                    flexLinesInternal.add(0, eo);
                    return;
                }
                if (alignContent == 2) {
                    this.tV.setFlexLines(IlO(flexLinesInternal, size, sumOfCrossSize));
                    return;
                }
                if (alignContent == 3) {
                    if (sumOfCrossSize < size) {
                        float size3 = (size - sumOfCrossSize) / (flexLinesInternal.size() - 1);
                        ArrayList arrayList = new ArrayList();
                        int size4 = flexLinesInternal.size();
                        float f = 0.0f;
                        while (i4 < size4) {
                            arrayList.add(flexLinesInternal.get(i4));
                            if (i4 != flexLinesInternal.size() - 1) {
                                EO eo2 = new EO();
                                if (i4 == flexLinesInternal.size() - 2) {
                                    eo2.Bc = Math.round(f + size3);
                                    f = 0.0f;
                                } else {
                                    eo2.Bc = Math.round(size3);
                                }
                                f += size3 - eo2.Bc;
                                if (f > 1.0f) {
                                    eo2.Bc++;
                                    f -= 1.0f;
                                } else if (f < -1.0f) {
                                    eo2.Bc--;
                                    f += 1.0f;
                                }
                                arrayList.add(eo2);
                            }
                            i4++;
                        }
                        this.tV.setFlexLines(arrayList);
                        return;
                    }
                    return;
                }
                if (alignContent == 4) {
                    if (sumOfCrossSize >= size) {
                        this.tV.setFlexLines(IlO(flexLinesInternal, size, sumOfCrossSize));
                        return;
                    }
                    int size5 = (size - sumOfCrossSize) / (flexLinesInternal.size() * 2);
                    ArrayList arrayList2 = new ArrayList();
                    EO eo3 = new EO();
                    eo3.Bc = size5;
                    for (EO eo4 : flexLinesInternal) {
                        arrayList2.add(eo3);
                        arrayList2.add(eo4);
                        arrayList2.add(eo3);
                    }
                    this.tV.setFlexLines(arrayList2);
                    return;
                }
                if (alignContent == 5 && sumOfCrossSize < size) {
                    float size6 = (size - sumOfCrossSize) / flexLinesInternal.size();
                    int size7 = flexLinesInternal.size();
                    float f2 = 0.0f;
                    while (i4 < size7) {
                        EO eo5 = flexLinesInternal.get(i4);
                        float f3 = eo5.Bc + size6;
                        if (i4 == flexLinesInternal.size() - 1) {
                            f3 += f2;
                            f2 = 0.0f;
                        }
                        int iRound = Math.round(f3);
                        f2 += f3 - iRound;
                        if (f2 > 1.0f) {
                            iRound++;
                            f2 -= 1.0f;
                        } else if (f2 < -1.0f) {
                            iRound--;
                            f2 += 1.0f;
                        }
                        eo5.Bc = iRound;
                        i4++;
                    }
                }
            }
        }
    }

    private List<EO> IlO(List<EO> list, int i, int i2) {
        int i3 = (i - i2) / 2;
        ArrayList arrayList = new ArrayList();
        EO eo = new EO();
        eo.Bc = i3;
        int size = list.size();
        for (int i4 = 0; i4 < size; i4++) {
            if (i4 == 0) {
                arrayList.add(eo);
            }
            arrayList.add(list.get(i4));
            if (i4 == list.size() - 1) {
                arrayList.add(eo);
            }
        }
        return arrayList;
    }

    void IlO() {
        IlO(0);
    }

    void IlO(int i) {
        View viewMY;
        if (i >= this.tV.getFlexItemCount()) {
            return;
        }
        int flexDirection = this.tV.getFlexDirection();
        if (this.tV.getAlignItems() == 4) {
            int[] iArr = this.IlO;
            List<EO> flexLinesInternal = this.tV.getFlexLinesInternal();
            int size = flexLinesInternal.size();
            for (int i2 = iArr != null ? iArr[i] : 0; i2 < size; i2++) {
                EO eo = flexLinesInternal.get(i2);
                int i3 = eo.lEW;
                for (int i4 = 0; i4 < i3; i4++) {
                    int i5 = eo.ea + i4;
                    if (i4 < this.tV.getFlexItemCount() && (viewMY = this.tV.MY(i5)) != null && viewMY.getVisibility() != 8) {
                        com.bytedance.adsdk.ugeno.Cc.MY my = (com.bytedance.adsdk.ugeno.Cc.MY) viewMY.getLayoutParams();
                        if (my.vCE() == -1 || my.vCE() == 4) {
                            if (flexDirection == 0 || flexDirection == 1) {
                                IlO(viewMY, eo.Bc, i5);
                            } else if (flexDirection == 2 || flexDirection == 3) {
                                MY(viewMY, eo.Bc, i5);
                            } else {
                                throw new IllegalArgumentException("Invalid flex direction: ".concat(String.valueOf(flexDirection)));
                            }
                        }
                    }
                }
            }
            return;
        }
        for (EO eo2 : this.tV.getFlexLinesInternal()) {
            for (Integer num : eo2.bWL) {
                View viewMY2 = this.tV.MY(num.intValue());
                if (flexDirection == 0 || flexDirection == 1) {
                    IlO(viewMY2, eo2.Bc, num.intValue());
                } else if (flexDirection == 2 || flexDirection == 3) {
                    MY(viewMY2, eo2.Bc, num.intValue());
                } else {
                    throw new IllegalArgumentException("Invalid flex direction: ".concat(String.valueOf(flexDirection)));
                }
            }
        }
    }

    private void IlO(View view, int i, int i2) {
        int measuredWidth;
        com.bytedance.adsdk.ugeno.Cc.MY my = (com.bytedance.adsdk.ugeno.Cc.MY) view.getLayoutParams();
        int iMin = Math.min(Math.max(((i - my.bWL()) - my.zPa()) - this.tV.IlO(view), my.lEW()), my.NV());
        long[] jArr = this.vCE;
        if (jArr != null) {
            measuredWidth = IlO(jArr[i2]);
        } else {
            measuredWidth = view.getMeasuredWidth();
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        IlO(i2, iMakeMeasureSpec, iMakeMeasureSpec2, view);
    }

    private void MY(View view, int i, int i2) {
        int measuredHeight;
        com.bytedance.adsdk.ugeno.Cc.MY my = (com.bytedance.adsdk.ugeno.Cc.MY) view.getLayoutParams();
        int iMin = Math.min(Math.max(((i - my.hp()) - my.ea()) - this.tV.IlO(view), my.Bc()), my.DmF());
        long[] jArr = this.vCE;
        if (jArr != null) {
            measuredHeight = MY(jArr[i2]);
        } else {
            measuredHeight = view.getMeasuredHeight();
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
        view.measure(iMakeMeasureSpec2, iMakeMeasureSpec);
        IlO(i2, iMakeMeasureSpec2, iMakeMeasureSpec, view);
    }

    void IlO(View view, EO eo, int i, int i2, int i3, int i4) {
        com.bytedance.adsdk.ugeno.Cc.MY my = (com.bytedance.adsdk.ugeno.Cc.MY) view.getLayoutParams();
        int alignItems = this.tV.getAlignItems();
        if (my.vCE() != -1) {
            alignItems = my.vCE();
        }
        int i5 = eo.Bc;
        if (alignItems != 0) {
            if (alignItems == 1) {
                if (this.tV.getFlexWrap() != 2) {
                    int i6 = i2 + i5;
                    view.layout(i, (i6 - view.getMeasuredHeight()) - my.zPa(), i3, i6 - my.zPa());
                    return;
                } else {
                    view.layout(i, (i2 - i5) + view.getMeasuredHeight() + my.bWL(), i3, (i4 - i5) + view.getMeasuredHeight() + my.bWL());
                    return;
                }
            }
            if (alignItems == 2) {
                int measuredHeight = (((i5 - view.getMeasuredHeight()) + my.bWL()) - my.zPa()) / 2;
                if (this.tV.getFlexWrap() != 2) {
                    int i7 = i2 + measuredHeight;
                    view.layout(i, i7, i3, view.getMeasuredHeight() + i7);
                    return;
                } else {
                    int i8 = i2 - measuredHeight;
                    view.layout(i, i8, i3, view.getMeasuredHeight() + i8);
                    return;
                }
            }
            if (alignItems == 3) {
                if (this.tV.getFlexWrap() != 2) {
                    int iMax = Math.max(eo.rp - view.getBaseline(), my.bWL());
                    view.layout(i, i2 + iMax, i3, i4 + iMax);
                    return;
                } else {
                    int iMax2 = Math.max((eo.rp - view.getMeasuredHeight()) + view.getBaseline(), my.zPa());
                    view.layout(i, i2 - iMax2, i3, i4 - iMax2);
                    return;
                }
            }
            if (alignItems != 4) {
                return;
            }
        }
        if (this.tV.getFlexWrap() != 2) {
            view.layout(i, i2 + my.bWL(), i3, i4 + my.bWL());
        } else {
            view.layout(i, i2 - my.zPa(), i3, i4 - my.zPa());
        }
    }

    void IlO(View view, EO eo, boolean z, int i, int i2, int i3, int i4) {
        com.bytedance.adsdk.ugeno.Cc.MY my = (com.bytedance.adsdk.ugeno.Cc.MY) view.getLayoutParams();
        int alignItems = this.tV.getAlignItems();
        if (my.vCE() != -1) {
            alignItems = my.vCE();
        }
        int i5 = eo.Bc;
        if (alignItems != 0) {
            if (alignItems == 1) {
                if (!z) {
                    view.layout(((i + i5) - view.getMeasuredWidth()) - my.ea(), i2, ((i3 + i5) - view.getMeasuredWidth()) - my.ea(), i4);
                    return;
                } else {
                    view.layout((i - i5) + view.getMeasuredWidth() + my.hp(), i2, (i3 - i5) + view.getMeasuredWidth() + my.hp(), i4);
                    return;
                }
            }
            if (alignItems == 2) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                int measuredWidth = (((i5 - view.getMeasuredWidth()) + com.bytedance.adsdk.ugeno.Bc.vCE.IlO(marginLayoutParams)) - com.bytedance.adsdk.ugeno.Bc.vCE.MY(marginLayoutParams)) / 2;
                if (!z) {
                    view.layout(i + measuredWidth, i2, i3 + measuredWidth, i4);
                    return;
                } else {
                    view.layout(i - measuredWidth, i2, i3 - measuredWidth, i4);
                    return;
                }
            }
            if (alignItems != 3 && alignItems != 4) {
                return;
            }
        }
        if (!z) {
            view.layout(i + my.hp(), i2, i3 + my.hp(), i4);
        } else {
            view.layout(i - my.ea(), i2, i3 - my.ea(), i4);
        }
    }

    private void IlO(int i, int i2, int i3, View view) {
        long[] jArr = this.MY;
        if (jArr != null) {
            jArr[i] = MY(i2, i3);
        }
        long[] jArr2 = this.vCE;
        if (jArr2 != null) {
            jArr2[i] = MY(view.getMeasuredWidth(), view.getMeasuredHeight());
        }
    }

    private static class MY implements Comparable<MY> {
        int IlO;
        int MY;

        private MY() {
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: IlO, reason: merged with bridge method [inline-methods] */
        public int compareTo(MY my) {
            int i = this.MY;
            int i2 = my.MY;
            return i != i2 ? i - i2 : this.IlO - my.IlO;
        }

        public String toString() {
            return "Order{order=" + this.MY + ", index=" + this.IlO + AbstractJsonLexerKt.END_OBJ;
        }
    }

    static class IlO {
        List<EO> IlO;
        int MY;

        IlO() {
        }

        void IlO() {
            this.IlO = null;
            this.MY = 0;
        }
    }
}
