package com.inmobi.media;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Build;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.j2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4569j2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f6501a;
    public boolean b;
    public WeakReference c;
    public final AudioAttributes d;
    public AudioFocusRequest e;
    public AudioManager.OnAudioFocusChangeListener f;

    public C4569j2(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        this.f6501a = applicationContext;
        AudioAttributes audioAttributesBuild = new AudioAttributes.Builder().setUsage(1).setContentType(2).setLegacyStreamType(3).build();
        Intrinsics.checkNotNullExpressionValue(audioAttributesBuild, "build(...)");
        this.d = audioAttributesBuild;
    }

    public final void a() {
        this.b = false;
        try {
            Object systemService = this.f6501a.getSystemService("audio");
            AudioManager audioManager = systemService instanceof AudioManager ? (AudioManager) systemService : null;
            if (audioManager != null) {
                if (Build.VERSION.SDK_INT >= 26) {
                    AudioFocusRequest audioFocusRequest = this.e;
                    if (audioFocusRequest != null) {
                        audioManager.abandonAudioFocusRequest(audioFocusRequest);
                        return;
                    }
                    return;
                }
                AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener = this.f;
                if (onAudioFocusChangeListener != null) {
                    audioManager.abandonAudioFocus(onAudioFocusChangeListener);
                }
            }
        } catch (Throwable unused) {
        }
    }

    public final AudioManager.OnAudioFocusChangeListener b() {
        return new AudioManager.OnAudioFocusChangeListener() { // from class: com.inmobi.media.j2$$ExternalSyntheticLambda0
            @Override // android.media.AudioManager.OnAudioFocusChangeListener
            public final void onAudioFocusChange(int i) {
                C4569j2.a(this.f$0, i);
            }
        };
    }

    public final AudioFocusRequest c() {
        AudioFocusRequest.Builder audioAttributes = new AudioFocusRequest.Builder(2).setAudioAttributes(this.d);
        AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener = this.f;
        Intrinsics.checkNotNull(onAudioFocusChangeListener);
        Lazy lazy = P6.f6090a;
        AudioFocusRequest audioFocusRequestBuild = audioAttributes.setOnAudioFocusChangeListener(onAudioFocusChangeListener, ((Wc) P6.e.getValue()).f6248a).build();
        Intrinsics.checkNotNullExpressionValue(audioFocusRequestBuild, "build(...)");
        return audioFocusRequestBuild;
    }

    public final void d() {
        WeakReference weakReference = this.c;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.c = null;
        a();
        if (Build.VERSION.SDK_INT >= 26) {
            this.e = null;
        }
        this.f = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0043 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean e() {
        int iRequestAudioFocus;
        try {
            Object systemService = this.f6501a.getSystemService("audio");
            AudioManager audioManager = systemService instanceof AudioManager ? (AudioManager) systemService : null;
            if (audioManager == null) {
                iRequestAudioFocus = 0;
                if (iRequestAudioFocus != 1) {
                    return true;
                }
            } else {
                if (this.f == null) {
                    this.f = b();
                }
                if (Build.VERSION.SDK_INT >= 26) {
                    if (this.e == null) {
                        this.e = c();
                    }
                    AudioFocusRequest audioFocusRequest = this.e;
                    if (audioFocusRequest != null) {
                        iRequestAudioFocus = audioManager.requestAudioFocus(audioFocusRequest);
                    }
                } else {
                    iRequestAudioFocus = audioManager.requestAudioFocus(this.f, 3, 2);
                }
                if (iRequestAudioFocus != 1) {
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public static final void a(C4569j2 c4569j2, int i) {
        InterfaceC4542i2 interfaceC4542i2;
        InterfaceC4542i2 interfaceC4542i22;
        WeakReference weakReference;
        InterfaceC4542i2 interfaceC4542i23;
        if (i == -2) {
            c4569j2.b = true;
            WeakReference weakReference2 = c4569j2.c;
            if (weakReference2 == null || (interfaceC4542i2 = (InterfaceC4542i2) weakReference2.get()) == null) {
                return;
            }
            interfaceC4542i2.a();
            return;
        }
        if (i == -1) {
            c4569j2.b = false;
            WeakReference weakReference3 = c4569j2.c;
            if (weakReference3 == null || (interfaceC4542i22 = (InterfaceC4542i2) weakReference3.get()) == null) {
                return;
            }
            interfaceC4542i22.a();
            return;
        }
        if (i != 1) {
            return;
        }
        if (c4569j2.b && (weakReference = c4569j2.c) != null && (interfaceC4542i23 = (InterfaceC4542i2) weakReference.get()) != null) {
            interfaceC4542i23.b();
        }
        c4569j2.b = false;
    }
}
