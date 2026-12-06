package com.facebook.ads.redexgen.core;

import android.os.Looper;
import com.facebook.ads.androidx.media3.common.Timeline;
import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;
import java.io.IOException;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.nF, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public interface InterfaceC4117nF extends InterfaceC24922s, CX, ET, C9Q {

    @MetaExoPlayerCustomization(type = {"TEMPORARY"}, value = "Temporary Noop Implementation until we completely migrate")
    public static final InterfaceC4117nF A00 = new InterfaceC4117nF() { // from class: com.facebook.ads.redexgen.X.9S
        @Override // com.facebook.ads.redexgen.core.InterfaceC24922s
        public final /* synthetic */ void ACv(C4163o0 c4163o0) {
        }

        @Override // com.facebook.ads.redexgen.core.InterfaceC24922s
        public final /* synthetic */ void ACw(List list) {
        }

        @Override // com.facebook.ads.redexgen.core.CX
        public final /* synthetic */ void AD6(int i, C4061mL c4061mL, CG cg) {
        }

        @Override // com.facebook.ads.redexgen.core.CX
        public final /* synthetic */ void ADw(int i, C4061mL c4061mL, CE ce, CG cg) {
        }

        @Override // com.facebook.ads.redexgen.core.CX
        public final /* synthetic */ void ADy(int i, C4061mL c4061mL, CE ce, CG cg, Object obj, Object obj2) {
        }

        @Override // com.facebook.ads.redexgen.core.CX
        public final /* synthetic */ void AE1(int i, C4061mL c4061mL, CE ce, CG cg, IOException iOException, boolean z) {
        }

        @Override // com.facebook.ads.redexgen.core.InterfaceC24922s
        public final /* synthetic */ void AEb(C4198ob c4198ob) {
        }

        @Override // com.facebook.ads.redexgen.core.InterfaceC24922s
        public final /* synthetic */ void AEd(C4200od c4200od) {
        }

        @Override // com.facebook.ads.redexgen.core.InterfaceC24922s
        public final /* synthetic */ void AEf(boolean z, int i) {
        }

        @Override // com.facebook.ads.redexgen.core.InterfaceC24922s
        public final /* synthetic */ void AFB() {
        }

        @Override // com.facebook.ads.redexgen.core.InterfaceC24922s
        public final /* synthetic */ void AFQ(Timeline timeline, int i) {
            AbstractC24912r.A00(this, timeline, i);
        }

        @Override // com.facebook.ads.redexgen.core.InterfaceC24922s
        public final /* synthetic */ void AFU(C4169o6 c4169o6) {
        }

        @Override // com.facebook.ads.redexgen.core.InterfaceC4117nF
        public final void AC5() {
        }

        @Override // com.facebook.ads.redexgen.core.InterfaceC4117nF
        public final void AIv(InterfaceC24992z interfaceC24992z, Looper looper) {
        }
    };

    void AC5();

    void AIv(InterfaceC24992z interfaceC24992z, Looper looper);
}
