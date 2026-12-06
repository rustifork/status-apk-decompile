package com.bykv.vk.openvk.IlO.IlO.IlO.vCE;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.util.AttributeSet;
import android.view.SurfaceHolder;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import com.bykv.vk.openvk.IlO.IlO.IlO.vCE.MY;

/* JADX INFO: loaded from: classes9.dex */
public class tV extends TextureView implements TextureView.SurfaceTextureListener, MY {
    private IlO IlO;
    private MY.IlO MY;

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.vCE.MY
    public SurfaceHolder getHolder() {
        return null;
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.vCE.MY
    public View getView() {
        return this;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    public tV(Context context) {
        this(context, null);
    }

    public tV(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.vCE.MY
    public void IlO(IlO ilO) {
        this.IlO = ilO;
        setSurfaceTextureListener(this);
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.vCE.MY
    public void IlO(int i, int i2) {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.height = i2;
        layoutParams.width = i;
        setLayoutParams(layoutParams);
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        try {
            super.onDetachedFromWindow();
        } catch (Throwable unused) {
        }
    }

    @Override // android.view.TextureView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // android.view.TextureView, android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        IlO ilO = this.IlO;
        if (ilO != null) {
            ilO.IlO(surfaceTexture, i, i2);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        IlO ilO = this.IlO;
        if (ilO != null) {
            return ilO.IlO(surfaceTexture);
        }
        return false;
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
    }

    public void setWindowVisibilityChangedListener(MY.IlO ilO) {
        this.MY = ilO;
    }
}
