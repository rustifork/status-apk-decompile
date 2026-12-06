package com.superwall.sdk.permissions;

import expo.modules.interfaces.permissions.PermissionsResponse;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: PermissionStatus.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\f"}, d2 = {"Lcom/superwall/sdk/permissions/PermissionStatus;", "", "rawValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getRawValue", "()Ljava/lang/String;", "GRANTED", "DENIED", "UNSUPPORTED", "Companion", "superwall_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PermissionStatus {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PermissionStatus[] $VALUES;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private final String rawValue;
    public static final PermissionStatus GRANTED = new PermissionStatus("GRANTED", 0, PermissionsResponse.GRANTED_KEY);
    public static final PermissionStatus DENIED = new PermissionStatus("DENIED", 1, "denied");
    public static final PermissionStatus UNSUPPORTED = new PermissionStatus("UNSUPPORTED", 2, "unsupported");

    private static final /* synthetic */ PermissionStatus[] $values() {
        return new PermissionStatus[]{GRANTED, DENIED, UNSUPPORTED};
    }

    public static EnumEntries<PermissionStatus> getEntries() {
        return $ENTRIES;
    }

    private PermissionStatus(String str, int i, String str2) {
        this.rawValue = str2;
    }

    public final String getRawValue() {
        return this.rawValue;
    }

    static {
        PermissionStatus[] permissionStatusArr$values = $values();
        $VALUES = permissionStatusArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(permissionStatusArr$values);
        INSTANCE = new Companion(null);
    }

    /* JADX INFO: compiled from: PermissionStatus.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/superwall/sdk/permissions/PermissionStatus$Companion;", "", "<init>", "()V", "fromRaw", "Lcom/superwall/sdk/permissions/PermissionStatus;", "raw", "", "superwall_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final PermissionStatus fromRaw(String raw) {
            Intrinsics.checkNotNullParameter(raw, "raw");
            for (PermissionStatus permissionStatus : PermissionStatus.values()) {
                if (Intrinsics.areEqual(permissionStatus.getRawValue(), raw)) {
                    return permissionStatus;
                }
            }
            return null;
        }
    }

    public static PermissionStatus valueOf(String str) {
        return (PermissionStatus) Enum.valueOf(PermissionStatus.class, str);
    }

    public static PermissionStatus[] values() {
        return (PermissionStatus[]) $VALUES.clone();
    }
}
