package expo.modules.superwallexpo.json;

import com.superwall.sdk.models.paywall.LocalNotificationType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LocalNotificationType.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"toJson", "", "Lcom/superwall/sdk/models/paywall/LocalNotificationType;", "expo-superwall_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class LocalNotificationTypeKt {
    public static final String toJson(LocalNotificationType localNotificationType) {
        Intrinsics.checkNotNullParameter(localNotificationType, "<this>");
        return Intrinsics.areEqual(localNotificationType, LocalNotificationType.TrialStarted.INSTANCE) ? "trialStarted" : "";
    }
}
