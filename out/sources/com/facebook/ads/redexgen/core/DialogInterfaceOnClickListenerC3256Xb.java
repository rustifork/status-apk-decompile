package com.facebook.ads.redexgen.core;

import android.content.DialogInterface;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Xb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class DialogInterfaceOnClickListenerC3256Xb implements DialogInterface.OnClickListener {
    public final /* synthetic */ C3038Om A00;

    public DialogInterfaceOnClickListenerC3256Xb(C3038Om c3038Om) {
        this.A00 = c3038Om;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        dialogInterface.cancel();
    }
}
