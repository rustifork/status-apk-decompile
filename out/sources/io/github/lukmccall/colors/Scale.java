package io.github.lukmccall.colors;

import androidx.exifinterface.media.ExifInterface;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: Scale.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, d2 = {"Lio/github/lukmccall/colors/Scale;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "1", "2", ExifInterface.GPS_MEASUREMENT_3D, "4", CampaignEx.CLICKMODE_ON, "6", "7", "8", "9", "10", "11", "12", "library_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Scale {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ Scale[] $VALUES;
    private final int value;

    /* JADX INFO: renamed from: 1, reason: not valid java name */
    public static final Scale f42021 = new Scale("1", 0, 0);

    /* JADX INFO: renamed from: 2, reason: not valid java name */
    public static final Scale f42062 = new Scale("2", 1, 1);

    /* JADX INFO: renamed from: 3, reason: not valid java name */
    public static final Scale f42073 = new Scale(ExifInterface.GPS_MEASUREMENT_3D, 2, 2);

    /* JADX INFO: renamed from: 4, reason: not valid java name */
    public static final Scale f42084 = new Scale("4", 3, 3);

    /* JADX INFO: renamed from: 5, reason: not valid java name */
    public static final Scale f42095 = new Scale(CampaignEx.CLICKMODE_ON, 4, 4);

    /* JADX INFO: renamed from: 6, reason: not valid java name */
    public static final Scale f42106 = new Scale("6", 5, 5);

    /* JADX INFO: renamed from: 7, reason: not valid java name */
    public static final Scale f42117 = new Scale("7", 6, 6);

    /* JADX INFO: renamed from: 8, reason: not valid java name */
    public static final Scale f42128 = new Scale("8", 7, 7);

    /* JADX INFO: renamed from: 9, reason: not valid java name */
    public static final Scale f42139 = new Scale("9", 8, 8);

    /* JADX INFO: renamed from: 10, reason: not valid java name */
    public static final Scale f420310 = new Scale("10", 9, 9);

    /* JADX INFO: renamed from: 11, reason: not valid java name */
    public static final Scale f420411 = new Scale("11", 10, 10);

    /* JADX INFO: renamed from: 12, reason: not valid java name */
    public static final Scale f420512 = new Scale("12", 11, 11);

    private static final /* synthetic */ Scale[] $values() {
        return new Scale[]{f42021, f42062, f42073, f42084, f42095, f42106, f42117, f42128, f42139, f420310, f420411, f420512};
    }

    public static EnumEntries<Scale> getEntries() {
        return $ENTRIES;
    }

    private Scale(String str, int i, int i2) {
        this.value = i2;
    }

    public final int getValue() {
        return this.value;
    }

    static {
        Scale[] scaleArr$values = $values();
        $VALUES = scaleArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(scaleArr$values);
    }

    public static Scale valueOf(String str) {
        return (Scale) Enum.valueOf(Scale.class, str);
    }

    public static Scale[] values() {
        return (Scale[]) $VALUES.clone();
    }
}
