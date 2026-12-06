package com.superwall.sdk.models.internal;

import com.facebook.devicerequests.internal.DeviceRequestsHelper;
import java.lang.annotation.Annotation;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.EnumsKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: WebRedemption.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0087\u0081\u0002\u0018\u0000 \u00062\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0006B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0007"}, d2 = {"Lcom/superwall/sdk/models/internal/RedemptionOwnershipType;", "", "<init>", "(Ljava/lang/String;I)V", "Device", "AppUser", "Companion", "superwall_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Serializable
public final class RedemptionOwnershipType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ RedemptionOwnershipType[] $VALUES;
    private static final Lazy<KSerializer<Object>> $cachedSerializer$delegate;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;

    @SerialName(DeviceRequestsHelper.DEVICE_INFO_DEVICE)
    public static final RedemptionOwnershipType Device = new RedemptionOwnershipType("Device", 0);

    @SerialName("app_user")
    public static final RedemptionOwnershipType AppUser = new RedemptionOwnershipType("AppUser", 1);

    private static final /* synthetic */ RedemptionOwnershipType[] $values() {
        return new RedemptionOwnershipType[]{Device, AppUser};
    }

    public static EnumEntries<RedemptionOwnershipType> getEntries() {
        return $ENTRIES;
    }

    /* JADX INFO: compiled from: WebRedemption.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/superwall/sdk/models/internal/RedemptionOwnershipType$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/superwall/sdk/models/internal/RedemptionOwnershipType;", "superwall_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final /* synthetic */ KSerializer get$cachedSerializer() {
            return (KSerializer) RedemptionOwnershipType.$cachedSerializer$delegate.getValue();
        }

        public final KSerializer<RedemptionOwnershipType> serializer() {
            return get$cachedSerializer();
        }
    }

    private RedemptionOwnershipType(String str, int i) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _init_$_anonymous_() {
        return EnumsKt.createAnnotatedEnumSerializer("com.superwall.sdk.models.internal.RedemptionOwnershipType", values(), new String[]{DeviceRequestsHelper.DEVICE_INFO_DEVICE, "app_user"}, new Annotation[][]{null, null}, null);
    }

    static {
        RedemptionOwnershipType[] redemptionOwnershipTypeArr$values = $values();
        $VALUES = redemptionOwnershipTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(redemptionOwnershipTypeArr$values);
        INSTANCE = new Companion(null);
        $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.superwall.sdk.models.internal.RedemptionOwnershipType$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RedemptionOwnershipType._init_$_anonymous_();
            }
        });
    }

    public static RedemptionOwnershipType valueOf(String str) {
        return (RedemptionOwnershipType) Enum.valueOf(RedemptionOwnershipType.class, str);
    }

    public static RedemptionOwnershipType[] values() {
        return (RedemptionOwnershipType[]) $VALUES.clone();
    }
}
