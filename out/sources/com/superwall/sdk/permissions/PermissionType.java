package com.superwall.sdk.permissions;

import android.os.Build;
import com.google.android.gms.stats.CodePackage;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: PermissionType.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \u00112\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0011B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0012"}, d2 = {"Lcom/superwall/sdk/permissions/PermissionType;", "", "rawValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getRawValue", "()Ljava/lang/String;", "NOTIFICATION", CodePackage.LOCATION, "BACKGROUND_LOCATION", "READ_IMAGES", "CONTACTS", "READ_VIDEO", "CAMERA", "MICROPHONE", "toManifestPermission", "Companion", "superwall_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PermissionType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PermissionType[] $VALUES;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private final String rawValue;
    public static final PermissionType NOTIFICATION = new PermissionType("NOTIFICATION", 0, "notification");
    public static final PermissionType LOCATION = new PermissionType(CodePackage.LOCATION, 1, FirebaseAnalytics.Param.LOCATION);
    public static final PermissionType BACKGROUND_LOCATION = new PermissionType("BACKGROUND_LOCATION", 2, "background_location");
    public static final PermissionType READ_IMAGES = new PermissionType("READ_IMAGES", 3, "read_images");
    public static final PermissionType CONTACTS = new PermissionType("CONTACTS", 4, "contacts");
    public static final PermissionType READ_VIDEO = new PermissionType("READ_VIDEO", 5, "read_video");
    public static final PermissionType CAMERA = new PermissionType("CAMERA", 6, "camera");
    public static final PermissionType MICROPHONE = new PermissionType("MICROPHONE", 7, "microphone");

    /* JADX INFO: compiled from: PermissionType.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PermissionType.values().length];
            try {
                iArr[PermissionType.NOTIFICATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PermissionType.LOCATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PermissionType.BACKGROUND_LOCATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PermissionType.READ_IMAGES.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PermissionType.CONTACTS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[PermissionType.READ_VIDEO.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[PermissionType.CAMERA.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[PermissionType.MICROPHONE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private static final /* synthetic */ PermissionType[] $values() {
        return new PermissionType[]{NOTIFICATION, LOCATION, BACKGROUND_LOCATION, READ_IMAGES, CONTACTS, READ_VIDEO, CAMERA, MICROPHONE};
    }

    public static EnumEntries<PermissionType> getEntries() {
        return $ENTRIES;
    }

    private PermissionType(String str, int i, String str2) {
        this.rawValue = str2;
    }

    public final String getRawValue() {
        return this.rawValue;
    }

    static {
        PermissionType[] permissionTypeArr$values = $values();
        $VALUES = permissionTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(permissionTypeArr$values);
        INSTANCE = new Companion(null);
    }

    public final String toManifestPermission() {
        switch (WhenMappings.$EnumSwitchMapping$0[ordinal()]) {
            case 1:
                if (Build.VERSION.SDK_INT >= 33) {
                    return "android.permission.POST_NOTIFICATIONS";
                }
                return null;
            case 2:
                return "android.permission.ACCESS_FINE_LOCATION";
            case 3:
                if (Build.VERSION.SDK_INT >= 29) {
                    return "android.permission.ACCESS_BACKGROUND_LOCATION";
                }
                return null;
            case 4:
                return Build.VERSION.SDK_INT >= 33 ? "android.permission.READ_MEDIA_IMAGES" : "android.permission.READ_EXTERNAL_STORAGE";
            case 5:
                return "android.permission.READ_CONTACTS";
            case 6:
                return Build.VERSION.SDK_INT >= 33 ? "android.permission.READ_MEDIA_VIDEO" : "android.permission.READ_EXTERNAL_STORAGE";
            case 7:
                return "android.permission.CAMERA";
            case 8:
                return "android.permission.RECORD_AUDIO";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: compiled from: PermissionType.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/superwall/sdk/permissions/PermissionType$Companion;", "", "<init>", "()V", "fromRaw", "Lcom/superwall/sdk/permissions/PermissionType;", "raw", "", "superwall_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final PermissionType fromRaw(String raw) {
            Intrinsics.checkNotNullParameter(raw, "raw");
            for (PermissionType permissionType : PermissionType.values()) {
                if (Intrinsics.areEqual(permissionType.getRawValue(), raw)) {
                    return permissionType;
                }
            }
            return null;
        }
    }

    public static PermissionType valueOf(String str) {
        return (PermissionType) Enum.valueOf(PermissionType.class, str);
    }

    public static PermissionType[] values() {
        return (PermissionType[]) $VALUES.clone();
    }
}
