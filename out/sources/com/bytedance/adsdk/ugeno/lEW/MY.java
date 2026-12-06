package com.bytedance.adsdk.ugeno.lEW;

import android.database.DataSetObservable;
import android.database.DataSetObserver;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes9.dex */
public abstract class MY {
    private final DataSetObservable IlO = new DataSetObservable();
    private DataSetObserver MY;

    public float IlO(int i) {
        return 1.0f;
    }

    public abstract int IlO();

    public int IlO(Object obj) {
        return -1;
    }

    public abstract boolean IlO(View view, Object obj);

    public Parcelable MY() {
        return null;
    }

    public Object IlO(ViewGroup viewGroup, int i) {
        return IlO((View) viewGroup, i);
    }

    public void IlO(ViewGroup viewGroup, int i, Object obj) {
        IlO((View) viewGroup, i, obj);
    }

    @Deprecated
    public Object IlO(View view, int i) {
        throw new UnsupportedOperationException("Required method instantiateItem was not overridden");
    }

    @Deprecated
    public void IlO(View view, int i, Object obj) {
        throw new UnsupportedOperationException("Required method destroyItem was not overridden");
    }

    public void EO() {
        synchronized (this) {
            DataSetObserver dataSetObserver = this.MY;
            if (dataSetObserver != null) {
                dataSetObserver.onChanged();
            }
        }
        this.IlO.notifyChanged();
    }

    void IlO(DataSetObserver dataSetObserver) {
        synchronized (this) {
            this.MY = dataSetObserver;
        }
    }
}
