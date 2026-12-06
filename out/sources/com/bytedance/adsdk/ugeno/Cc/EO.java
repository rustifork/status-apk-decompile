package com.bytedance.adsdk.ugeno.Cc;

import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class EO {
    int Bc;
    int Cc;
    int DmF;
    float EV;
    float NV;
    boolean cL;

    /* JADX INFO: renamed from: cl, reason: collision with root package name */
    boolean f5333cl;
    int ea;
    int hp;
    int lEW;
    int rp;
    int vCE;
    int zPa;
    int IlO = Integer.MAX_VALUE;
    int MY = Integer.MAX_VALUE;
    int EO = Integer.MIN_VALUE;
    int tV = Integer.MIN_VALUE;
    List<Integer> bWL = new ArrayList();

    EO() {
    }

    public int IlO() {
        return this.Bc;
    }

    public int MY() {
        return this.lEW - this.DmF;
    }

    void IlO(View view, int i, int i2, int i3, int i4) {
        MY my = (MY) view.getLayoutParams();
        this.IlO = Math.min(this.IlO, (view.getLeft() - my.hp()) - i);
        this.MY = Math.min(this.MY, (view.getTop() - my.bWL()) - i2);
        this.EO = Math.max(this.EO, view.getRight() + my.ea() + i3);
        this.tV = Math.max(this.tV, view.getBottom() + my.zPa() + i4);
    }
}
