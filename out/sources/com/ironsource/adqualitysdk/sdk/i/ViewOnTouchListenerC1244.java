package com.ironsource.adqualitysdk.sdk.i;

import android.view.MotionEvent;
import android.view.View;
import com.ironsource.adqualitysdk.sdk.StringFog;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ﯧ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class ViewOnTouchListenerC1244 extends AbstractC1237 implements View.OnTouchListener {

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static final String f3829 = StringFog.decrypt("+1CKc9Ge/CDdTap5ypjmKNFdsW7Fifse\n", "tD7eHKT9lGw=\n");

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final InterfaceC1248 f3830;

    public ViewOnTouchListenerC1244(View.OnTouchListener onTouchListener, InterfaceC1248 interfaceC1248) {
        super(onTouchListener);
        this.f3830 = interfaceC1248;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        try {
            this.f3830.mo10871(this, view, motionEvent);
        } catch (Throwable th) {
            AbstractC1303.m11318(f3829, StringFog.decrypt("xK75Z8pLstuhsd9q9AKoweSy7nqYBLXh7qnoYA==\n", "gdyLCLhr27U=\n"), th, false);
        }
        Object obj = this.f3814;
        if (obj != null) {
            return ((View.OnTouchListener) obj).onTouch(view, motionEvent);
        }
        return false;
    }
}
