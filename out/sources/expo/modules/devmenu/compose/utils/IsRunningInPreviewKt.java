package expo.modules.devmenu.compose.utils;

import android.os.Build;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IsRunningInPreview.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\"\u0014\u0010\u0000\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"IsRunningInPreview", "", "getIsRunningInPreview", "()Z", "expo-dev-menu_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class IsRunningInPreviewKt {
    private static final boolean IsRunningInPreview = Intrinsics.areEqual(Build.DEVICE, "layoutlib");

    public static final boolean getIsRunningInPreview() {
        return IsRunningInPreview;
    }
}
