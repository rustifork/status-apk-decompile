package com.bytedance.adsdk.ugeno.tV.tV;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;

/* JADX INFO: loaded from: classes9.dex */
public class EO extends IlO {
    private float EV;
    private String bWL;
    private int hp;
    private float rp;

    public EO(Context context) {
        super(context);
        this.hp = 0;
        this.bWL = "up";
    }

    @Override // com.bytedance.adsdk.ugeno.tV.tV.IlO
    public boolean IlO(Object... objArr) {
        if (objArr == null || objArr.length <= 0) {
            return false;
        }
        if (this.Cc != null) {
            this.bWL = TextUtils.isEmpty(this.Cc.get("direction")) ? "all" : this.Cc.get("direction");
            this.hp = com.bytedance.adsdk.ugeno.Bc.EO.IlO(this.Cc.get("distance"), 0);
        }
        return IlO(this.MY, (MotionEvent) objArr[0]);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:32:0x007c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean IlO(com.bytedance.adsdk.ugeno.MY.EO eo, MotionEvent motionEvent) {
        byte b;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.EV = motionEvent.getX();
            this.rp = motionEvent.getY();
        } else if (action == 1 || action == 3) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (this.hp == 0 && this.IlO != null) {
                this.IlO.IlO(eo, this.vCE, this.EO.MY());
                return true;
            }
            int iMY = com.bytedance.adsdk.ugeno.Bc.lEW.MY(this.NV, x - this.EV);
            int iMY2 = com.bytedance.adsdk.ugeno.Bc.lEW.MY(this.NV, y - this.rp);
            String str = this.bWL;
            switch (str.hashCode()) {
                case 3739:
                    b = !str.equals("up") ? (byte) -1 : (byte) 0;
                    break;
                case 96673:
                    if (str.equals("all")) {
                        b = 4;
                        break;
                    }
                    break;
                case 3089570:
                    if (str.equals("down")) {
                        b = 1;
                        break;
                    }
                    break;
                case 3317767:
                    if (str.equals("left")) {
                        b = 2;
                        break;
                    }
                    break;
                case 108511772:
                    if (str.equals("right")) {
                        b = 3;
                        break;
                    }
                    break;
            }
            if (b == 0) {
                iMY = -iMY2;
            } else if (b == 1) {
                iMY = iMY2;
            } else if (b == 2) {
                iMY = -iMY;
            } else if (b != 3) {
                iMY = (int) Math.abs(Math.sqrt(Math.pow(iMY, 2.0d) + Math.pow(iMY2, 2.0d)));
            }
            if (iMY < this.hp) {
                return false;
            }
            if (this.IlO != null) {
                this.EV = 0.0f;
                this.rp = 0.0f;
                this.IlO.IlO(eo, this.vCE, this.EO.MY());
                return true;
            }
        }
        return true;
    }
}
