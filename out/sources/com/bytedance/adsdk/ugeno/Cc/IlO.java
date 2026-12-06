package com.bytedance.adsdk.ugeno.Cc;

import android.view.View;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
interface IlO {
    int IlO(int i, int i2, int i3);

    int IlO(View view);

    int IlO(View view, int i, int i2);

    View IlO(int i);

    void IlO(View view, int i, int i2, EO eo);

    void IlO(EO eo);

    boolean IlO();

    int MY(int i, int i2, int i3);

    View MY(int i);

    int getAlignContent();

    int getAlignItems();

    int getFlexDirection();

    int getFlexItemCount();

    List<EO> getFlexLinesInternal();

    int getFlexWrap();

    int getLargestMainSize();

    int getMaxLine();

    int getPaddingBottom();

    int getPaddingEnd();

    int getPaddingLeft();

    int getPaddingRight();

    int getPaddingStart();

    int getPaddingTop();

    int getSumOfCrossSize();

    void setFlexLines(List<EO> list);
}
