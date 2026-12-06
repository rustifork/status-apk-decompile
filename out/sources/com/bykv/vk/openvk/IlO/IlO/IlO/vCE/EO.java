package com.bykv.vk.openvk.IlO.IlO.IlO.vCE;

import android.content.Context;
import android.view.SurfaceHolder;
import android.view.View;
import android.view.ViewGroup;
import com.bykv.vk.openvk.IlO.IlO.IlO.vCE.MY;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes9.dex */
public class EO extends Cc implements SurfaceHolder.Callback, MY {
    private static final ArrayList<vCE> EO = new ArrayList<>();
    private WeakReference<IlO> IlO;
    private vCE MY;
    private MY.IlO tV;

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.vCE.MY
    public View getView() {
        return this;
    }

    public EO(Context context) {
        super(context);
        IlO();
    }

    private void IlO() {
        vCE vce = new vCE(this);
        this.MY = vce;
        EO.add(vce);
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.vCE.MY
    public void IlO(IlO ilO) {
        this.IlO = new WeakReference<>(ilO);
        SurfaceHolder holder = getHolder();
        holder.setFormat(-3);
        Iterator<vCE> it = EO.iterator();
        while (it.hasNext()) {
            vCE next = it.next();
            if (next != null && next.IlO() == null) {
                holder.removeCallback(next);
                it.remove();
            }
        }
        holder.addCallback(this.MY);
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.vCE.MY
    public void IlO(int i, int i2) {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.height = i2;
        layoutParams.width = i;
        setLayoutParams(layoutParams);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        WeakReference<IlO> weakReference = this.IlO;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.IlO.get().IlO(surfaceHolder);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        WeakReference<IlO> weakReference = this.IlO;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.IlO.get().IlO(surfaceHolder, i, i2, i3);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        WeakReference<IlO> weakReference = this.IlO;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.IlO.get().MY(surfaceHolder);
    }

    @Override // android.view.SurfaceView, android.view.View
    protected void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
    }

    public void setWindowVisibilityChangedListener(MY.IlO ilO) {
        this.tV = ilO;
    }
}
