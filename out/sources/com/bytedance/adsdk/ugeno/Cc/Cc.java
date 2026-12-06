package com.bytedance.adsdk.ugeno.Cc;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import com.bytedance.adsdk.ugeno.Bc.Bc;
import com.bytedance.adsdk.ugeno.Cc.tV;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class Cc extends ViewGroup implements com.bytedance.adsdk.ugeno.Cc.IlO {
    private Drawable Bc;
    private int Cc;
    private int DmF;
    private int EO;
    private int EV;
    private int IlO;
    private int MY;
    private int NV;
    private SparseIntArray bWL;
    private tV.IlO cL;

    /* JADX INFO: renamed from: cl, reason: collision with root package name */
    private com.bytedance.adsdk.ugeno.tV f5332cl;
    private tV ea;
    private int[] hp;
    private Drawable lEW;
    private int rp;
    private int tV;
    private int vCE;
    private List<EO> zPa;

    @Override // com.bytedance.adsdk.ugeno.Cc.IlO
    public int IlO(View view) {
        return 0;
    }

    public Cc(Context context) {
        super(context, null);
        this.vCE = -1;
        this.ea = new tV(this);
        this.zPa = new ArrayList();
        this.cL = new tV.IlO();
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        com.bytedance.adsdk.ugeno.tV tVVar = this.f5332cl;
        if (tVVar != null) {
            int[] iArrIlO = tVVar.IlO(i, i2);
            IlO(iArrIlO[0], iArrIlO[1]);
        } else {
            IlO(i, i2);
        }
        com.bytedance.adsdk.ugeno.tV tVVar2 = this.f5332cl;
        if (tVVar2 != null) {
            tVVar2.Cc();
        }
    }

    private void IlO(int i, int i2) {
        if (this.bWL == null) {
            this.bWL = new SparseIntArray(getChildCount());
        }
        if (this.ea.MY(this.bWL)) {
            this.hp = this.ea.IlO(this.bWL);
        }
        int i3 = this.IlO;
        if (i3 == 0 || i3 == 1) {
            MY(i, i2);
        } else {
            if (i3 == 2 || i3 == 3) {
                EO(i, i2);
                return;
            }
            throw new IllegalStateException("Invalid value for the flex direction is set: " + this.IlO);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.Cc.IlO
    public int getFlexItemCount() {
        return getChildCount();
    }

    @Override // com.bytedance.adsdk.ugeno.Cc.IlO
    public View IlO(int i) {
        return getChildAt(i);
    }

    public View EO(int i) {
        if (i < 0) {
            return null;
        }
        int[] iArr = this.hp;
        if (i >= iArr.length) {
            return null;
        }
        return getChildAt(iArr[i]);
    }

    @Override // com.bytedance.adsdk.ugeno.Cc.IlO
    public View MY(int i) {
        return EO(i);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (this.bWL == null) {
            this.bWL = new SparseIntArray(getChildCount());
        }
        this.hp = this.ea.IlO(view, i, layoutParams, this.bWL);
        super.addView(view, i, layoutParams);
    }

    private void MY(int i, int i2) {
        this.zPa.clear();
        this.cL.IlO();
        this.ea.IlO(this.cL, i, i2);
        this.zPa = this.cL.IlO;
        this.ea.IlO(i, i2);
        if (this.tV == 3) {
            for (EO eo : this.zPa) {
                int iMax = Integer.MIN_VALUE;
                for (int i3 = 0; i3 < eo.lEW; i3++) {
                    View viewEO = EO(eo.ea + i3);
                    if (viewEO != null && viewEO.getVisibility() != 8) {
                        IlO ilO = (IlO) viewEO.getLayoutParams();
                        if (this.MY != 2) {
                            iMax = Math.max(iMax, viewEO.getMeasuredHeight() + Math.max(eo.rp - viewEO.getBaseline(), ilO.topMargin) + ilO.bottomMargin);
                        } else {
                            iMax = Math.max(iMax, viewEO.getMeasuredHeight() + ilO.topMargin + Math.max((eo.rp - viewEO.getMeasuredHeight()) + viewEO.getBaseline(), ilO.bottomMargin));
                        }
                    }
                }
                eo.Bc = iMax;
            }
        }
        this.ea.MY(i, i2, getPaddingTop() + getPaddingBottom());
        this.ea.IlO();
        IlO(this.IlO, i, i2, this.cL.MY);
    }

    private void EO(int i, int i2) {
        this.zPa.clear();
        this.cL.IlO();
        this.ea.MY(this.cL, i, i2);
        this.zPa = this.cL.IlO;
        this.ea.IlO(i, i2);
        this.ea.MY(i, i2, getPaddingLeft() + getPaddingRight());
        this.ea.IlO();
        IlO(this.IlO, i, i2, this.cL.MY);
    }

    private void IlO(int i, int i2, int i3, int i4) {
        int sumOfCrossSize;
        int largestMainSize;
        int iResolveSizeAndState;
        int iResolveSizeAndState2;
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i3);
        int size2 = View.MeasureSpec.getSize(i3);
        if (i == 0 || i == 1) {
            sumOfCrossSize = getSumOfCrossSize() + getPaddingTop() + getPaddingBottom();
            largestMainSize = getLargestMainSize();
        } else if (i == 2 || i == 3) {
            sumOfCrossSize = getLargestMainSize();
            largestMainSize = getSumOfCrossSize() + getPaddingLeft() + getPaddingRight();
        } else {
            throw new IllegalArgumentException("Invalid flex direction: ".concat(String.valueOf(i)));
        }
        if (mode == Integer.MIN_VALUE) {
            if (size < largestMainSize) {
                i4 = View.combineMeasuredStates(i4, 16777216);
            } else {
                size = largestMainSize;
            }
            iResolveSizeAndState = View.resolveSizeAndState(size, i2, i4);
        } else if (mode == 0) {
            iResolveSizeAndState = View.resolveSizeAndState(largestMainSize, i2, i4);
        } else if (mode == 1073741824) {
            if (size < largestMainSize) {
                i4 = View.combineMeasuredStates(i4, 16777216);
            }
            iResolveSizeAndState = View.resolveSizeAndState(size, i2, i4);
        } else {
            throw new IllegalStateException("Unknown width mode is set: ".concat(String.valueOf(mode)));
        }
        if (mode2 == Integer.MIN_VALUE) {
            if (size2 < sumOfCrossSize) {
                i4 = View.combineMeasuredStates(i4, 256);
            } else {
                size2 = sumOfCrossSize;
            }
            iResolveSizeAndState2 = View.resolveSizeAndState(size2, i3, i4);
        } else if (mode2 == 0) {
            iResolveSizeAndState2 = View.resolveSizeAndState(sumOfCrossSize, i3, i4);
        } else if (mode2 == 1073741824) {
            if (size2 < sumOfCrossSize) {
                i4 = View.combineMeasuredStates(i4, 256);
            }
            iResolveSizeAndState2 = View.resolveSizeAndState(size2, i3, i4);
        } else {
            throw new IllegalStateException("Unknown height mode is set: ".concat(String.valueOf(mode2)));
        }
        setMeasuredDimension(iResolveSizeAndState, iResolveSizeAndState2);
    }

    @Override // com.bytedance.adsdk.ugeno.Cc.IlO
    public int getLargestMainSize() {
        Iterator<EO> it = this.zPa.iterator();
        int iMax = Integer.MIN_VALUE;
        while (it.hasNext()) {
            iMax = Math.max(iMax, it.next().Cc);
        }
        return iMax;
    }

    @Override // com.bytedance.adsdk.ugeno.Cc.IlO
    public int getSumOfCrossSize() {
        int i;
        int i2;
        int size = this.zPa.size();
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            EO eo = this.zPa.get(i4);
            if (tV(i4)) {
                if (IlO()) {
                    i2 = this.EV;
                } else {
                    i2 = this.rp;
                }
                i3 += i2;
            }
            if (vCE(i4)) {
                if (IlO()) {
                    i = this.EV;
                } else {
                    i = this.rp;
                }
                i3 += i;
            }
            i3 += eo.Bc;
        }
        return i3;
    }

    @Override // com.bytedance.adsdk.ugeno.Cc.IlO
    public boolean IlO() {
        int i = this.IlO;
        return i == 0 || i == 1;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        Cc cc;
        int i5;
        int i6;
        int i7;
        int i8;
        boolean z3;
        Cc cc2;
        int i9;
        int i10;
        int i11;
        int i12;
        boolean z4;
        com.bytedance.adsdk.ugeno.tV tVVar = this.f5332cl;
        if (tVVar != null) {
            tVVar.vCE();
        }
        int iIlO = Bc.IlO(this);
        int i13 = this.IlO;
        if (i13 == 0) {
            if (iIlO == 1) {
                z2 = true;
                cc = this;
                i5 = i;
                i8 = i2;
                i7 = i4;
                i6 = i3;
            } else {
                z2 = false;
                cc = this;
                i5 = i;
                i6 = i3;
                i7 = i4;
                i8 = i2;
            }
            cc.IlO(z2, i5, i8, i6, i7);
        } else if (i13 == 1) {
            if (iIlO != 1) {
                z3 = true;
                cc2 = this;
                i9 = i;
                i12 = i2;
                i11 = i4;
                i10 = i3;
            } else {
                z3 = false;
                cc2 = this;
                i9 = i;
                i10 = i3;
                i11 = i4;
                i12 = i2;
            }
            cc2.IlO(z3, i9, i12, i10, i11);
        } else if (i13 == 2) {
            z4 = iIlO == 1;
            if (this.MY == 2) {
                z4 = !z4;
            }
            IlO(z4, false, i, i2, i3, i4);
        } else if (i13 == 3) {
            z4 = iIlO == 1;
            if (this.MY == 2) {
                z4 = !z4;
            }
            IlO(z4, true, i, i2, i3, i4);
        } else {
            throw new IllegalStateException("Invalid flex direction is set: " + this.IlO);
        }
        com.bytedance.adsdk.ugeno.tV tVVar2 = this.f5332cl;
        if (tVVar2 != null) {
            tVVar2.IlO(i, i2, i3, i4);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00d8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void IlO(boolean z, int i, int i2, int i3, int i4) {
        float measuredWidth;
        int i5;
        float f;
        float f2;
        int i6;
        boolean z2;
        int i7;
        int i8;
        int i9;
        int i10;
        View view;
        EO eo;
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int i11 = i3 - i;
        int paddingBottom = (i4 - i2) - getPaddingBottom();
        int paddingTop = getPaddingTop();
        int size = this.zPa.size();
        for (int i12 = 0; i12 < size; i12++) {
            EO eo2 = this.zPa.get(i12);
            if (tV(i12)) {
                int i13 = this.EV;
                paddingBottom -= i13;
                paddingTop += i13;
            }
            int i14 = paddingBottom;
            int i15 = this.EO;
            char c = 4;
            int i16 = 2;
            boolean z3 = true;
            if (i15 == 0) {
                measuredWidth = paddingLeft;
                i5 = i11 - paddingRight;
            } else if (i15 == 1) {
                measuredWidth = (i11 - eo2.Cc) + paddingRight;
                i5 = eo2.Cc - paddingLeft;
            } else if (i15 == 2) {
                measuredWidth = paddingLeft + ((i11 - eo2.Cc) / 2.0f);
                f = (i11 - paddingRight) - ((i11 - eo2.Cc) / 2.0f);
                f2 = 0.0f;
                float fMax = Math.max(f2, 0.0f);
                i6 = 0;
                while (i6 < eo2.lEW) {
                }
                paddingTop += eo2.Bc;
                paddingBottom = i14 - eo2.Bc;
            } else {
                if (i15 == 3) {
                    measuredWidth = paddingLeft;
                    f2 = (i11 - eo2.Cc) / (eo2.MY() != 1 ? r7 - 1 : 1.0f);
                    f = i11 - paddingRight;
                } else if (i15 == 4) {
                    int iMY = eo2.MY();
                    float f3 = iMY != 0 ? (i11 - eo2.Cc) / iMY : 0.0f;
                    float f4 = f3 / 2.0f;
                    measuredWidth = paddingLeft + f4;
                    float f5 = (i11 - paddingRight) - f4;
                    f2 = f3;
                    f = f5;
                } else if (i15 == 5) {
                    f2 = eo2.MY() != 0 ? (i11 - eo2.Cc) / (r3 + 1) : 0.0f;
                    measuredWidth = paddingLeft + f2;
                    f = (i11 - paddingRight) - f2;
                } else {
                    throw new IllegalStateException("Invalid justifyContent is set: " + this.EO);
                }
                float fMax2 = Math.max(f2, 0.0f);
                i6 = 0;
                while (i6 < eo2.lEW) {
                    int i17 = eo2.ea + i6;
                    View viewEO = EO(i17);
                    char c2 = c;
                    if (viewEO != null) {
                        boolean z4 = z3;
                        if (viewEO.getVisibility() != 8) {
                            IlO ilO = (IlO) viewEO.getLayoutParams();
                            float f6 = measuredWidth + ilO.leftMargin;
                            float f7 = f - ilO.rightMargin;
                            if (tV(i17, i6)) {
                                int i18 = this.rp;
                                float f8 = i18;
                                f6 += f8;
                                f7 -= f8;
                                i10 = i18;
                            } else {
                                i10 = 0;
                            }
                            float f9 = f7;
                            int i19 = (i6 != eo2.lEW + (-1) || (this.NV & 4) <= 0) ? 0 : this.rp;
                            if (this.MY == i16) {
                                if (z) {
                                    i7 = i16;
                                    i8 = i6;
                                    view = viewEO;
                                    z2 = z4;
                                    this.ea.IlO(view, eo2, Math.round(f9) - viewEO.getMeasuredWidth(), i14 - viewEO.getMeasuredHeight(), Math.round(f9), i14);
                                } else {
                                    i8 = i6;
                                    view = viewEO;
                                    z2 = z4;
                                    i7 = i16;
                                    this.ea.IlO(view, eo2, Math.round(f6), i14 - view.getMeasuredHeight(), Math.round(f6) + view.getMeasuredWidth(), i14);
                                }
                                i9 = i14;
                            } else {
                                i8 = i6;
                                view = viewEO;
                                z2 = z4;
                                i7 = i16;
                                i9 = i14;
                                if (z) {
                                    this.ea.IlO(view, eo2, Math.round(f9) - view.getMeasuredWidth(), paddingTop, Math.round(f9), paddingTop + view.getMeasuredHeight());
                                } else {
                                    int i20 = paddingTop;
                                    this.ea.IlO(view, eo2, Math.round(f6), i20, view.getMeasuredWidth() + Math.round(f6), i20 + view.getMeasuredHeight());
                                    paddingTop = i20;
                                }
                            }
                            measuredWidth = f6 + view.getMeasuredWidth() + fMax2 + ilO.rightMargin;
                            float measuredWidth2 = f9 - ((view.getMeasuredWidth() + fMax2) + ilO.leftMargin);
                            if (z) {
                                eo = eo2;
                                eo.IlO(view, i19, 0, i10, 0);
                            } else {
                                eo = eo2;
                                eo.IlO(view, i10, 0, i19, 0);
                            }
                            eo2 = eo;
                            f = measuredWidth2;
                            i6 = i8 + 1;
                            c = c2;
                            i16 = i7;
                            z3 = z2;
                            i14 = i9;
                        } else {
                            z2 = z4;
                        }
                    } else {
                        z2 = z3;
                    }
                    i7 = i16;
                    i8 = i6;
                    i9 = i14;
                    i6 = i8 + 1;
                    c = c2;
                    i16 = i7;
                    z3 = z2;
                    i14 = i9;
                }
                paddingTop += eo2.Bc;
                paddingBottom = i14 - eo2.Bc;
            }
            f = i5;
            f2 = 0.0f;
            float fMax22 = Math.max(f2, 0.0f);
            i6 = 0;
            while (i6 < eo2.lEW) {
            }
            paddingTop += eo2.Bc;
            paddingBottom = i14 - eo2.Bc;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00d8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void IlO(boolean z, boolean z2, int i, int i2, int i3, int i4) {
        float measuredHeight;
        int i5;
        float f;
        float f2;
        int i6;
        char c;
        int i7;
        int i8;
        int i9;
        int i10;
        EO eo;
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int paddingRight = getPaddingRight();
        int paddingLeft = getPaddingLeft();
        int i11 = i4 - i2;
        int i12 = (i3 - i) - paddingRight;
        int size = this.zPa.size();
        for (int i13 = 0; i13 < size; i13++) {
            EO eo2 = this.zPa.get(i13);
            if (tV(i13)) {
                int i14 = this.rp;
                paddingLeft += i14;
                i12 -= i14;
            }
            int i15 = i12;
            int i16 = this.EO;
            char c2 = 4;
            int i17 = 1;
            if (i16 == 0) {
                measuredHeight = paddingTop;
                i5 = i11 - paddingBottom;
            } else if (i16 == 1) {
                measuredHeight = (i11 - eo2.Cc) + paddingBottom;
                i5 = eo2.Cc - paddingTop;
            } else if (i16 == 2) {
                measuredHeight = paddingTop + ((i11 - eo2.Cc) / 2.0f);
                f = (i11 - paddingBottom) - ((i11 - eo2.Cc) / 2.0f);
                f2 = 0.0f;
                float fMax = Math.max(f2, 0.0f);
                i6 = 0;
                while (i6 < eo2.lEW) {
                }
                paddingLeft += eo2.Bc;
                i12 = i15 - eo2.Bc;
            } else {
                if (i16 == 3) {
                    measuredHeight = paddingTop;
                    f2 = (i11 - eo2.Cc) / (eo2.MY() != 1 ? r13 - 1 : 1.0f);
                    f = i11 - paddingBottom;
                } else if (i16 == 4) {
                    int iMY = eo2.MY();
                    f2 = iMY != 0 ? (i11 - eo2.Cc) / iMY : 0.0f;
                    float f3 = f2 / 2.0f;
                    measuredHeight = paddingTop + f3;
                    f = (i11 - paddingBottom) - f3;
                } else if (i16 == 5) {
                    f2 = eo2.MY() != 0 ? (i11 - eo2.Cc) / (r5 + 1) : 0.0f;
                    measuredHeight = paddingTop + f2;
                    f = (i11 - paddingBottom) - f2;
                } else {
                    throw new IllegalStateException("Invalid justifyContent is set: " + this.EO);
                }
                float fMax2 = Math.max(f2, 0.0f);
                i6 = 0;
                while (i6 < eo2.lEW) {
                    int i18 = eo2.ea + i6;
                    int i19 = i17;
                    View viewEO = EO(i18);
                    if (viewEO != null) {
                        c = c2;
                        if (viewEO.getVisibility() != 8) {
                            IlO ilO = (IlO) viewEO.getLayoutParams();
                            float f4 = measuredHeight + ilO.topMargin;
                            float f5 = f - ilO.bottomMargin;
                            if (tV(i18, i6)) {
                                i10 = this.EV;
                                float f6 = i10;
                                f4 += f6;
                                f5 -= f6;
                            } else {
                                i10 = 0;
                            }
                            float f7 = f5;
                            int i20 = (i6 != eo2.lEW - i19 || (this.DmF & 4) <= 0) ? 0 : this.EV;
                            if (z) {
                                if (z2) {
                                    i8 = i19;
                                    i7 = i6;
                                    this.ea.IlO(viewEO, eo2, true, i15 - viewEO.getMeasuredWidth(), Math.round(f7) - viewEO.getMeasuredHeight(), i15, Math.round(f7));
                                } else {
                                    i7 = i6;
                                    i8 = i19;
                                    this.ea.IlO(viewEO, eo2, true, i15 - viewEO.getMeasuredWidth(), Math.round(f4), i15, Math.round(f4) + viewEO.getMeasuredHeight());
                                }
                                i9 = i15;
                            } else {
                                i7 = i6;
                                i8 = i19;
                                i9 = i15;
                                if (z2) {
                                    this.ea.IlO(viewEO, eo2, false, paddingLeft, Math.round(f7) - viewEO.getMeasuredHeight(), paddingLeft + viewEO.getMeasuredWidth(), Math.round(f7));
                                } else {
                                    int i21 = paddingLeft;
                                    this.ea.IlO(viewEO, eo2, false, i21, Math.round(f4), i21 + viewEO.getMeasuredWidth(), Math.round(f4) + viewEO.getMeasuredHeight());
                                    paddingLeft = i21;
                                }
                            }
                            measuredHeight = f4 + viewEO.getMeasuredHeight() + fMax2 + ilO.bottomMargin;
                            float measuredHeight2 = f7 - ((viewEO.getMeasuredHeight() + fMax2) + ilO.topMargin);
                            if (z2) {
                                eo = eo2;
                                eo.IlO(viewEO, 0, i20, 0, i10);
                            } else {
                                eo = eo2;
                                eo.IlO(viewEO, 0, i10, 0, i20);
                            }
                            eo2 = eo;
                            f = measuredHeight2;
                        }
                        i6 = i7 + 1;
                        c2 = c;
                        i17 = i8;
                        i15 = i9;
                    } else {
                        c = c2;
                    }
                    i7 = i6;
                    i8 = i19;
                    i9 = i15;
                    i6 = i7 + 1;
                    c2 = c;
                    i17 = i8;
                    i15 = i9;
                }
                paddingLeft += eo2.Bc;
                i12 = i15 - eo2.Bc;
            }
            f = i5;
            f2 = 0.0f;
            float fMax22 = Math.max(f2, 0.0f);
            i6 = 0;
            while (i6 < eo2.lEW) {
            }
            paddingLeft += eo2.Bc;
            i12 = i15 - eo2.Bc;
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.lEW == null && this.Bc == null) {
            return;
        }
        if (this.DmF == 0 && this.NV == 0) {
            return;
        }
        int iIlO = Bc.IlO(this);
        int i = this.IlO;
        if (i == 0) {
            IlO(canvas, iIlO == 1, this.MY == 2);
            return;
        }
        if (i == 1) {
            IlO(canvas, iIlO != 1, this.MY == 2);
            return;
        }
        if (i == 2) {
            boolean z = iIlO == 1;
            if (this.MY == 2) {
                z = !z;
            }
            MY(canvas, z, false);
            return;
        }
        if (i != 3) {
            return;
        }
        boolean z2 = iIlO == 1;
        if (this.MY == 2) {
            z2 = !z2;
        }
        MY(canvas, z2, true);
    }

    private void IlO(Canvas canvas, boolean z, boolean z2) {
        int i;
        int i2;
        int right;
        int left;
        int paddingLeft = getPaddingLeft();
        int iMax = Math.max(0, (getWidth() - getPaddingRight()) - paddingLeft);
        int size = this.zPa.size();
        for (int i3 = 0; i3 < size; i3++) {
            EO eo = this.zPa.get(i3);
            for (int i4 = 0; i4 < eo.lEW; i4++) {
                int i5 = eo.ea + i4;
                View viewEO = EO(i5);
                if (viewEO != null && viewEO.getVisibility() != 8) {
                    IlO ilO = (IlO) viewEO.getLayoutParams();
                    if (tV(i5, i4)) {
                        if (z) {
                            left = viewEO.getRight() + ilO.rightMargin;
                        } else {
                            left = (viewEO.getLeft() - ilO.leftMargin) - this.rp;
                        }
                        IlO(canvas, left, eo.MY, eo.Bc);
                    }
                    if (i4 == eo.lEW - 1 && (this.NV & 4) > 0) {
                        if (z) {
                            right = (viewEO.getLeft() - ilO.leftMargin) - this.rp;
                        } else {
                            right = viewEO.getRight() + ilO.rightMargin;
                        }
                        IlO(canvas, right, eo.MY, eo.Bc);
                    }
                }
            }
            if (tV(i3)) {
                if (z2) {
                    i2 = eo.tV;
                } else {
                    i2 = eo.MY - this.EV;
                }
                MY(canvas, paddingLeft, i2, iMax);
            }
            if (vCE(i3) && (this.DmF & 4) > 0) {
                if (z2) {
                    i = eo.MY - this.EV;
                } else {
                    i = eo.tV;
                }
                MY(canvas, paddingLeft, i, iMax);
            }
        }
    }

    private void MY(Canvas canvas, boolean z, boolean z2) {
        int i;
        int i2;
        int bottom;
        int top;
        int paddingTop = getPaddingTop();
        int iMax = Math.max(0, (getHeight() - getPaddingBottom()) - paddingTop);
        int size = this.zPa.size();
        for (int i3 = 0; i3 < size; i3++) {
            EO eo = this.zPa.get(i3);
            for (int i4 = 0; i4 < eo.lEW; i4++) {
                int i5 = eo.ea + i4;
                View viewEO = EO(i5);
                if (viewEO != null && viewEO.getVisibility() != 8) {
                    IlO ilO = (IlO) viewEO.getLayoutParams();
                    if (tV(i5, i4)) {
                        if (z2) {
                            top = viewEO.getBottom() + ilO.bottomMargin;
                        } else {
                            top = (viewEO.getTop() - ilO.topMargin) - this.EV;
                        }
                        MY(canvas, eo.IlO, top, eo.Bc);
                    }
                    if (i4 == eo.lEW - 1 && (this.DmF & 4) > 0) {
                        if (z2) {
                            bottom = (viewEO.getTop() - ilO.topMargin) - this.EV;
                        } else {
                            bottom = viewEO.getBottom() + ilO.bottomMargin;
                        }
                        MY(canvas, eo.IlO, bottom, eo.Bc);
                    }
                }
            }
            if (tV(i3)) {
                if (z) {
                    i2 = eo.EO;
                } else {
                    i2 = eo.IlO - this.rp;
                }
                IlO(canvas, i2, paddingTop, iMax);
            }
            if (vCE(i3) && (this.NV & 4) > 0) {
                if (z) {
                    i = eo.IlO - this.rp;
                } else {
                    i = eo.EO;
                }
                IlO(canvas, i, paddingTop, iMax);
            }
        }
    }

    private void IlO(Canvas canvas, int i, int i2, int i3) {
        Drawable drawable = this.lEW;
        if (drawable == null) {
            return;
        }
        drawable.setBounds(i, i2, this.rp + i, i3 + i2);
        this.lEW.draw(canvas);
    }

    private void MY(Canvas canvas, int i, int i2, int i3) {
        Drawable drawable = this.Bc;
        if (drawable == null) {
            return;
        }
        drawable.setBounds(i, i2, i3 + i, this.EV + i2);
        this.Bc.draw(canvas);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof IlO;
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof IlO) {
            return new IlO((IlO) layoutParams);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new IlO((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new IlO(layoutParams);
    }

    @Override // com.bytedance.adsdk.ugeno.Cc.IlO
    public int getFlexDirection() {
        return this.IlO;
    }

    public void setFlexDirection(int i) {
        if (this.IlO != i) {
            this.IlO = i;
            requestLayout();
        }
    }

    @Override // com.bytedance.adsdk.ugeno.Cc.IlO
    public int getFlexWrap() {
        return this.MY;
    }

    public void setFlexWrap(int i) {
        if (this.MY != i) {
            this.MY = i;
            requestLayout();
        }
    }

    public int getJustifyContent() {
        return this.EO;
    }

    public void setJustifyContent(int i) {
        if (this.EO != i) {
            this.EO = i;
            requestLayout();
        }
    }

    @Override // com.bytedance.adsdk.ugeno.Cc.IlO
    public int getAlignItems() {
        return this.tV;
    }

    public void setAlignItems(int i) {
        if (this.tV != i) {
            this.tV = i;
            requestLayout();
        }
    }

    @Override // com.bytedance.adsdk.ugeno.Cc.IlO
    public int getAlignContent() {
        return this.Cc;
    }

    public void setAlignContent(int i) {
        if (this.Cc != i) {
            this.Cc = i;
            requestLayout();
        }
    }

    @Override // com.bytedance.adsdk.ugeno.Cc.IlO
    public int getMaxLine() {
        return this.vCE;
    }

    public void setMaxLine(int i) {
        if (this.vCE != i) {
            this.vCE = i;
            requestLayout();
        }
    }

    public List<EO> getFlexLines() {
        ArrayList arrayList = new ArrayList(this.zPa.size());
        for (EO eo : this.zPa) {
            if (eo.MY() != 0) {
                arrayList.add(eo);
            }
        }
        return arrayList;
    }

    @Override // com.bytedance.adsdk.ugeno.Cc.IlO
    public int IlO(View view, int i, int i2) {
        int i3;
        int i4;
        if (IlO()) {
            i3 = tV(i, i2) ? this.rp : 0;
            if ((this.NV & 4) <= 0) {
                return i3;
            }
            i4 = this.rp;
        } else {
            i3 = tV(i, i2) ? this.EV : 0;
            if ((this.DmF & 4) <= 0) {
                return i3;
            }
            i4 = this.EV;
        }
        return i3 + i4;
    }

    @Override // com.bytedance.adsdk.ugeno.Cc.IlO
    public void IlO(EO eo) {
        if (IlO()) {
            if ((this.NV & 4) > 0) {
                eo.Cc += this.rp;
                eo.vCE += this.rp;
                return;
            }
            return;
        }
        if ((this.DmF & 4) > 0) {
            eo.Cc += this.EV;
            eo.vCE += this.EV;
        }
    }

    @Override // com.bytedance.adsdk.ugeno.Cc.IlO
    public int IlO(int i, int i2, int i3) {
        return getChildMeasureSpec(i, i2, i3);
    }

    @Override // com.bytedance.adsdk.ugeno.Cc.IlO
    public int MY(int i, int i2, int i3) {
        return getChildMeasureSpec(i, i2, i3);
    }

    @Override // com.bytedance.adsdk.ugeno.Cc.IlO
    public void IlO(View view, int i, int i2, EO eo) {
        if (tV(i, i2)) {
            if (IlO()) {
                eo.Cc += this.rp;
                eo.vCE += this.rp;
            } else {
                eo.Cc += this.EV;
                eo.vCE += this.EV;
            }
        }
    }

    @Override // com.bytedance.adsdk.ugeno.Cc.IlO
    public void setFlexLines(List<EO> list) {
        this.zPa = list;
    }

    @Override // com.bytedance.adsdk.ugeno.Cc.IlO
    public List<EO> getFlexLinesInternal() {
        return this.zPa;
    }

    public Drawable getDividerDrawableHorizontal() {
        return this.Bc;
    }

    public Drawable getDividerDrawableVertical() {
        return this.lEW;
    }

    public void setDividerDrawable(Drawable drawable) {
        setDividerDrawableHorizontal(drawable);
        setDividerDrawableVertical(drawable);
    }

    public void setDividerDrawableHorizontal(Drawable drawable) {
        if (drawable == this.Bc) {
            return;
        }
        this.Bc = drawable;
        if (drawable != null) {
            this.EV = drawable.getIntrinsicHeight();
        } else {
            this.EV = 0;
        }
        MY();
        requestLayout();
    }

    public void setDividerDrawableVertical(Drawable drawable) {
        if (drawable == this.lEW) {
            return;
        }
        this.lEW = drawable;
        if (drawable != null) {
            this.rp = drawable.getIntrinsicWidth();
        } else {
            this.rp = 0;
        }
        MY();
        requestLayout();
    }

    public int getShowDividerVertical() {
        return this.NV;
    }

    public int getShowDividerHorizontal() {
        return this.DmF;
    }

    public void setShowDivider(int i) {
        setShowDividerVertical(i);
        setShowDividerHorizontal(i);
    }

    public void setShowDividerVertical(int i) {
        if (i != this.NV) {
            this.NV = i;
            requestLayout();
        }
    }

    public void setShowDividerHorizontal(int i) {
        if (i != this.DmF) {
            this.DmF = i;
            requestLayout();
        }
    }

    private void MY() {
        if (this.Bc == null && this.lEW == null) {
            setWillNotDraw(true);
        } else {
            setWillNotDraw(false);
        }
    }

    private boolean tV(int i, int i2) {
        return Cc(i, i2) ? IlO() ? (this.NV & 1) != 0 : (this.DmF & 1) != 0 : IlO() ? (this.NV & 2) != 0 : (this.DmF & 2) != 0;
    }

    private boolean Cc(int i, int i2) {
        for (int i3 = 1; i3 <= i2; i3++) {
            View viewEO = EO(i - i3);
            if (viewEO != null && viewEO.getVisibility() != 8) {
                return false;
            }
        }
        return true;
    }

    private boolean tV(int i) {
        if (i >= 0 && i < this.zPa.size()) {
            if (Cc(i)) {
                return IlO() ? (this.DmF & 1) != 0 : (this.NV & 1) != 0;
            }
            if (IlO()) {
                return (this.DmF & 2) != 0;
            }
            if ((this.NV & 2) != 0) {
                return true;
            }
        }
        return false;
    }

    private boolean Cc(int i) {
        for (int i2 = 0; i2 < i; i2++) {
            if (this.zPa.get(i2).MY() > 0) {
                return false;
            }
        }
        return true;
    }

    private boolean vCE(int i) {
        if (i >= 0 && i < this.zPa.size()) {
            for (int i2 = i + 1; i2 < this.zPa.size(); i2++) {
                if (this.zPa.get(i2).MY() > 0) {
                    return false;
                }
            }
            if (IlO()) {
                return (this.DmF & 4) != 0;
            }
            if ((this.NV & 4) != 0) {
                return true;
            }
        }
        return false;
    }

    public static class IlO extends ViewGroup.MarginLayoutParams implements MY {
        public static final Parcelable.Creator<IlO> CREATOR = new Parcelable.Creator<IlO>() { // from class: com.bytedance.adsdk.ugeno.Cc.Cc.IlO.1
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: IlO, reason: merged with bridge method [inline-methods] */
            public IlO createFromParcel(Parcel parcel) {
                return new IlO(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: IlO, reason: merged with bridge method [inline-methods] */
            public IlO[] newArray(int i) {
                return new IlO[i];
            }
        };
        private int Bc;
        private float Cc;
        private int DmF;
        private float EO;
        private int IlO;
        private float MY;
        private boolean NV;
        private int lEW;
        private int tV;
        private int vCE;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public IlO(IlO ilO) {
            super((ViewGroup.MarginLayoutParams) ilO);
            this.IlO = 1;
            this.MY = 0.0f;
            this.EO = 0.0f;
            this.tV = -1;
            this.Cc = -1.0f;
            this.vCE = -1;
            this.Bc = -1;
            this.lEW = ViewCompat.MEASURED_SIZE_MASK;
            this.DmF = ViewCompat.MEASURED_SIZE_MASK;
            this.IlO = ilO.IlO;
            this.MY = ilO.MY;
            this.EO = ilO.EO;
            this.tV = ilO.tV;
            this.Cc = ilO.Cc;
            this.vCE = ilO.vCE;
            this.Bc = ilO.Bc;
            this.lEW = ilO.lEW;
            this.DmF = ilO.DmF;
            this.NV = ilO.NV;
        }

        public IlO(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.IlO = 1;
            this.MY = 0.0f;
            this.EO = 0.0f;
            this.tV = -1;
            this.Cc = -1.0f;
            this.vCE = -1;
            this.Bc = -1;
            this.lEW = ViewCompat.MEASURED_SIZE_MASK;
            this.DmF = ViewCompat.MEASURED_SIZE_MASK;
        }

        public IlO(int i, int i2) {
            super(new ViewGroup.LayoutParams(i, i2));
            this.IlO = 1;
            this.MY = 0.0f;
            this.EO = 0.0f;
            this.tV = -1;
            this.Cc = -1.0f;
            this.vCE = -1;
            this.Bc = -1;
            this.lEW = ViewCompat.MEASURED_SIZE_MASK;
            this.DmF = ViewCompat.MEASURED_SIZE_MASK;
        }

        public IlO(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.IlO = 1;
            this.MY = 0.0f;
            this.EO = 0.0f;
            this.tV = -1;
            this.Cc = -1.0f;
            this.vCE = -1;
            this.Bc = -1;
            this.lEW = ViewCompat.MEASURED_SIZE_MASK;
            this.DmF = ViewCompat.MEASURED_SIZE_MASK;
        }

        @Override // com.bytedance.adsdk.ugeno.Cc.MY
        public int IlO() {
            return this.width;
        }

        @Override // com.bytedance.adsdk.ugeno.Cc.MY
        public int MY() {
            return this.height;
        }

        @Override // com.bytedance.adsdk.ugeno.Cc.MY
        public int EO() {
            return this.IlO;
        }

        public void EO(int i) {
            this.IlO = i;
        }

        @Override // com.bytedance.adsdk.ugeno.Cc.MY
        public float tV() {
            return this.MY;
        }

        public void IlO(float f) {
            this.MY = f;
        }

        @Override // com.bytedance.adsdk.ugeno.Cc.MY
        public float Cc() {
            return this.EO;
        }

        public void MY(float f) {
            this.EO = f;
        }

        @Override // com.bytedance.adsdk.ugeno.Cc.MY
        public int vCE() {
            return this.tV;
        }

        public void tV(int i) {
            this.tV = i;
        }

        @Override // com.bytedance.adsdk.ugeno.Cc.MY
        public int Bc() {
            return this.vCE;
        }

        @Override // com.bytedance.adsdk.ugeno.Cc.MY
        public void IlO(int i) {
            this.vCE = i;
        }

        @Override // com.bytedance.adsdk.ugeno.Cc.MY
        public int lEW() {
            return this.Bc;
        }

        @Override // com.bytedance.adsdk.ugeno.Cc.MY
        public void MY(int i) {
            this.Bc = i;
        }

        @Override // com.bytedance.adsdk.ugeno.Cc.MY
        public int DmF() {
            return this.lEW;
        }

        @Override // com.bytedance.adsdk.ugeno.Cc.MY
        public int NV() {
            return this.DmF;
        }

        @Override // com.bytedance.adsdk.ugeno.Cc.MY
        public boolean EV() {
            return this.NV;
        }

        @Override // com.bytedance.adsdk.ugeno.Cc.MY
        public float rp() {
            return this.Cc;
        }

        public void EO(float f) {
            this.Cc = f;
        }

        @Override // com.bytedance.adsdk.ugeno.Cc.MY
        public int hp() {
            return this.leftMargin;
        }

        @Override // com.bytedance.adsdk.ugeno.Cc.MY
        public int bWL() {
            return this.topMargin;
        }

        @Override // com.bytedance.adsdk.ugeno.Cc.MY
        public int ea() {
            return this.rightMargin;
        }

        @Override // com.bytedance.adsdk.ugeno.Cc.MY
        public int zPa() {
            return this.bottomMargin;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.IlO);
            parcel.writeFloat(this.MY);
            parcel.writeFloat(this.EO);
            parcel.writeInt(this.tV);
            parcel.writeFloat(this.Cc);
            parcel.writeInt(this.vCE);
            parcel.writeInt(this.Bc);
            parcel.writeInt(this.lEW);
            parcel.writeInt(this.DmF);
            parcel.writeByte(this.NV ? (byte) 1 : (byte) 0);
            parcel.writeInt(this.bottomMargin);
            parcel.writeInt(this.leftMargin);
            parcel.writeInt(this.rightMargin);
            parcel.writeInt(this.topMargin);
            parcel.writeInt(this.height);
            parcel.writeInt(this.width);
        }

        protected IlO(Parcel parcel) {
            super(0, 0);
            this.IlO = 1;
            this.MY = 0.0f;
            this.EO = 0.0f;
            this.tV = -1;
            this.Cc = -1.0f;
            this.vCE = -1;
            this.Bc = -1;
            this.lEW = ViewCompat.MEASURED_SIZE_MASK;
            this.DmF = ViewCompat.MEASURED_SIZE_MASK;
            this.IlO = parcel.readInt();
            this.MY = parcel.readFloat();
            this.EO = parcel.readFloat();
            this.tV = parcel.readInt();
            this.Cc = parcel.readFloat();
            this.vCE = parcel.readInt();
            this.Bc = parcel.readInt();
            this.lEW = parcel.readInt();
            this.DmF = parcel.readInt();
            this.NV = parcel.readByte() != 0;
            this.bottomMargin = parcel.readInt();
            this.leftMargin = parcel.readInt();
            this.rightMargin = parcel.readInt();
            this.topMargin = parcel.readInt();
            this.height = parcel.readInt();
            this.width = parcel.readInt();
        }
    }

    public void IlO(com.bytedance.adsdk.ugeno.MY.EO eo) {
        this.f5332cl = eo;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.bytedance.adsdk.ugeno.tV tVVar = this.f5332cl;
        if (tVVar != null) {
            tVVar.Bc();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.bytedance.adsdk.ugeno.tV tVVar = this.f5332cl;
        if (tVVar != null) {
            tVVar.lEW();
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        com.bytedance.adsdk.ugeno.tV tVVar = this.f5332cl;
        if (tVVar != null) {
            tVVar.MY(i, i2, i3, i4);
        }
    }
}
