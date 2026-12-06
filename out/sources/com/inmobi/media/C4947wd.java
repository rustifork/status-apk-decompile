package com.inmobi.media;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.media.AudioManager;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.core.view.ViewCompat;
import com.inmobi.media.core.config.models.AdConfig;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.wd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4947wd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ej f6795a;
    public final Y9 b;
    public C4524hd c;
    public C4327ad d;
    public C4327ad e;
    public C4327ad f;

    public C4947wd(Ej ej, Y9 y9) {
        this.f6795a = ej;
        this.b = y9;
    }

    public static final boolean a(View view, MotionEvent motionEvent) {
        return true;
    }

    public static boolean b() {
        Context context = AbstractC4674mk.f6581a;
        if (context == null) {
            return false;
        }
        AudioManager audioManager = null;
        try {
            Object systemService = context.getSystemService("audio");
            if (!(systemService instanceof AudioManager)) {
                systemService = null;
            }
            audioManager = (AudioManager) systemService;
        } catch (Throwable unused) {
        }
        return audioManager != null && audioManager.isWiredHeadsetOn();
    }

    public final void a(Activity activity, String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Y9 y9 = this.b;
        if (y9 != null) {
            ((Z9) y9).c("MraidMediaProcessor", "doPlayMedia");
        }
        C4524hd c4524hd = new C4524hd(activity, this.b);
        this.c = c4524hd;
        c4524hd.setPlaybackData(url);
        ViewGroup viewGroup = (ViewGroup) activity.findViewById(R.id.content);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13);
        C4524hd c4524hd2 = this.c;
        if (c4524hd2 != null) {
            c4524hd2.setLayoutParams(layoutParams);
        }
        C4553id c4553id = new C4553id(activity);
        c4553id.setOnTouchListener(new View.OnTouchListener() { // from class: com.inmobi.media.wd$$ExternalSyntheticLambda0
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return C4947wd.a(view, motionEvent);
            }
        });
        c4553id.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        c4553id.addView(this.c);
        Y9 y92 = this.b;
        if (y92 != null) {
            ((Z9) y92).a("MraidMediaProcessor", "adding media view on top");
        }
        viewGroup.addView(c4553id, new ViewGroup.LayoutParams(-1, -1));
        C4524hd c4524hd3 = this.c;
        if (c4524hd3 != null) {
            c4524hd3.setViewContainer(c4553id);
        }
        C4524hd c4524hd4 = this.c;
        if (c4524hd4 != null) {
            c4524hd4.requestFocus();
        }
        C4524hd c4524hd5 = this.c;
        if (c4524hd5 != null) {
            c4524hd5.setOnKeyListener(new View.OnKeyListener() { // from class: com.inmobi.media.wd$$ExternalSyntheticLambda1
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view, int i, KeyEvent keyEvent) {
                    return C4947wd.a(this.f$0, view, i, keyEvent);
                }
            });
        }
        C4524hd c4524hd6 = this.c;
        if (c4524hd6 != null) {
            c4524hd6.setListener(new C4920vd(this));
        }
        C4524hd c4524hd7 = this.c;
        if (c4524hd7 != null) {
            c4524hd7.a();
        }
    }

    public static final boolean a(C4947wd c4947wd, View view, int i, KeyEvent keyEvent) {
        if (4 != i || keyEvent.getAction() != 0) {
            return false;
        }
        C4524hd c4524hd = c4947wd.c;
        if (c4524hd == null) {
            return true;
        }
        c4524hd.b();
        return true;
    }

    public final int a() {
        AdConfig.RenderingConfig renderingConfig;
        Y9 y9 = this.b;
        if (y9 != null) {
            ((Z9) y9).c("MraidMediaProcessor", "deviceVolume");
        }
        Context context = AbstractC4674mk.f6581a;
        if (context == null) {
            return -1;
        }
        Ej ej = this.f6795a;
        if (((ej == null || (renderingConfig = ej.getRenderingConfig()) == null) ? false : renderingConfig.getEnablePubMuteControl()) && AbstractC4674mk.g) {
            return 0;
        }
        AudioManager audioManager = null;
        try {
            Object systemService = context.getSystemService("audio");
            if (!(systemService instanceof AudioManager)) {
                systemService = null;
            }
            audioManager = (AudioManager) systemService;
        } catch (Throwable unused) {
        }
        if (audioManager != null) {
            return audioManager.getStreamVolume(3);
        }
        return -1;
    }

    public final void b(String str, boolean z) {
        Y9 y9 = this.b;
        if (y9 != null) {
            ((Z9) y9).c("MraidMediaProcessor", "fireHeadphonePluggedEvent");
        }
        Ej ej = this.f6795a;
        if (ej != null) {
            ej.a(str, "fireHeadphonePluggedEvent(" + z + ");");
        }
    }

    public final void a(String str, boolean z) {
        Y9 y9 = this.b;
        if (y9 != null) {
            ((Z9) y9).c("MraidMediaProcessor", "fireDeviceMuteChangeEvent");
        }
        Ej ej = this.f6795a;
        if (ej != null) {
            ej.a(str, "fireDeviceMuteChangeEvent(" + z + ");");
        }
    }

    public final void a(String str, int i) {
        Y9 y9 = this.b;
        if (y9 != null) {
            ((Z9) y9).c("MraidMediaProcessor", "fireDeviceVolumeChangeEvent");
        }
        Ej ej = this.f6795a;
        if (ej != null) {
            ej.a(str, "fireDeviceVolumeChangeEvent(" + i + ");");
        }
    }
}
