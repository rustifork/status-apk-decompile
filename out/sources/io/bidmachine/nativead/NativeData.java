package io.bidmachine.nativead;

import io.bidmachine.LabelData;
import io.bidmachine.PrivacySheetData;
import io.bidmachine.internal.C6216k;

/* JADX INFO: loaded from: classes4.dex */
public interface NativeData extends NativePublicData {
    LabelData getAdLabelData();

    String getClickUrl();

    C6216k getDisclaimerData();

    PrivacySheetData getPrivacySheetData();

    String getVideoAdm();

    String getVideoUrl();
}
