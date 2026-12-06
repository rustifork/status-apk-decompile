package com.mbridge.msdk.out;

import androidx.recyclerview.widget.ItemTouchHelper;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.tools.m0;
import org.bouncycastle.pqc.crypto.crystals.dilithium.DilithiumEngine;

/* JADX INFO: loaded from: classes12.dex */
public class BannerSize {
    public static final int DEV_SET_TYPE = 5;
    public static final int LARGE_TYPE = 1;
    public static final int MEDIUM_TYPE = 2;
    public static final int SMART_TYPE = 3;
    public static final int STANDARD_TYPE = 4;
    private int height;
    private int width;

    public BannerSize(int i, int i2, int i3) {
        if (i == 1) {
            this.height = 90;
            this.width = DilithiumEngine.DilithiumPolyT1PackedBytes;
            return;
        }
        if (i == 2) {
            this.height = ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION;
            this.width = 300;
            return;
        }
        if (i == 3) {
            setSmartMode();
            return;
        }
        if (i == 4) {
            this.height = 50;
            this.width = DilithiumEngine.DilithiumPolyT1PackedBytes;
        } else {
            if (i != 5) {
                return;
            }
            this.height = i3;
            this.width = i2;
        }
    }

    private void setSmartMode() {
        if (m0.m(c.n().d()) < 720) {
            this.height = 50;
            this.width = DilithiumEngine.DilithiumPolyT1PackedBytes;
        } else {
            this.height = 90;
            this.width = 728;
        }
    }

    public int getHeight() {
        return this.height;
    }

    public int getWidth() {
        return this.width;
    }
}
