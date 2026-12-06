package com.posthog.internal.replay;

import com.applovin.sdk.AppLovinMediationProvider;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import fr.greweb.reactnativeviewshot.ViewShot;
import io.bidmachine.iab.vast.tags.VastAttributes;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RRWireframe.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b:\b\u0087\b\u0018\u00002\u00020\u0001B×\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0001\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\t\u00106\u001a\u00020\u0003HÆ\u0003J\t\u00107\u001a\u00020\u0003HÆ\u0003J\t\u00108\u001a\u00020\u0003HÆ\u0003J\t\u00109\u001a\u00020\u0003HÆ\u0003J\t\u0010:\u001a\u00020\u0003HÆ\u0003J\u0011\u0010;\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\tHÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\u0010\u0010C\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0002\u0010.J\u0010\u0010D\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0002\u0010.J\u0011\u0010E\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\tHÆ\u0003J\u0010\u0010F\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u00103J\u0010\u0010G\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u00103Jè\u0001\u0010H\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010IJ\u0013\u0010J\u001a\u00020\u00142\b\u0010K\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010L\u001a\u00020\u0003HÖ\u0001J\t\u0010M\u001a\u00020\u000bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001cR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001cR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001cR\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0013\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b%\u0010$R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b&\u0010$R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b'\u0010$R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b*\u0010$R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0015\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\n\n\u0002\u0010/\u001a\u0004\b-\u0010.R\u0015\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\n\n\u0002\u0010/\u001a\u0004\b0\u0010.R\u0019\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\"R\u0015\u0010\u0017\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u00104\u001a\u0004\b2\u00103R\u0015\u0010\u0018\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u00104\u001a\u0004\b5\u00103¨\u0006N"}, d2 = {"Lcom/posthog/internal/replay/RRWireframe;", "", "id", "", VastAttributes.HORIZONTAL_POSITION, VastAttributes.VERTICAL_POSITION, "width", "height", "childWireframes", "", "type", "", "inputType", "text", "label", "value", ViewShot.Results.BASE_64, "style", "Lcom/posthog/internal/replay/RRStyle;", "disabled", "", "checked", SDKConstants.PARAM_GAME_REQUESTS_OPTIONS, "parentId", AppLovinMediationProvider.MAX, "<init>", "(IIIIILjava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/String;Lcom/posthog/internal/replay/RRStyle;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getId", "()I", "getX", "getY", "getWidth", "getHeight", "getChildWireframes", "()Ljava/util/List;", "getType", "()Ljava/lang/String;", "getInputType", "getText", "getLabel", "getValue", "()Ljava/lang/Object;", "getBase64", "getStyle", "()Lcom/posthog/internal/replay/RRStyle;", "getDisabled", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getChecked", "getOptions", "getParentId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getMax", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "copy", "(IIIIILjava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/String;Lcom/posthog/internal/replay/RRStyle;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/posthog/internal/replay/RRWireframe;", "equals", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class RRWireframe {
    private final String base64;
    private final Boolean checked;
    private final List<RRWireframe> childWireframes;
    private final Boolean disabled;
    private final int height;
    private final int id;
    private final String inputType;
    private final String label;
    private final Integer max;
    private final List<String> options;
    private final transient Integer parentId;
    private final RRStyle style;
    private final String text;
    private final String type;
    private final Object value;
    private final int width;
    private final int x;
    private final int y;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RRWireframe copy$default(RRWireframe rRWireframe, int i, int i2, int i3, int i4, int i5, List list, String str, String str2, String str3, String str4, Object obj, String str5, RRStyle rRStyle, Boolean bool, Boolean bool2, List list2, Integer num, Integer num2, int i6, Object obj2) {
        Integer num3;
        Integer num4;
        int i7 = (i6 & 1) != 0 ? rRWireframe.id : i;
        int i8 = (i6 & 2) != 0 ? rRWireframe.x : i2;
        int i9 = (i6 & 4) != 0 ? rRWireframe.y : i3;
        int i10 = (i6 & 8) != 0 ? rRWireframe.width : i4;
        int i11 = (i6 & 16) != 0 ? rRWireframe.height : i5;
        List list3 = (i6 & 32) != 0 ? rRWireframe.childWireframes : list;
        String str6 = (i6 & 64) != 0 ? rRWireframe.type : str;
        String str7 = (i6 & 128) != 0 ? rRWireframe.inputType : str2;
        String str8 = (i6 & 256) != 0 ? rRWireframe.text : str3;
        String str9 = (i6 & 512) != 0 ? rRWireframe.label : str4;
        Object obj3 = (i6 & 1024) != 0 ? rRWireframe.value : obj;
        String str10 = (i6 & 2048) != 0 ? rRWireframe.base64 : str5;
        RRStyle rRStyle2 = (i6 & 4096) != 0 ? rRWireframe.style : rRStyle;
        Boolean bool3 = (i6 & 8192) != 0 ? rRWireframe.disabled : bool;
        int i12 = i7;
        Boolean bool4 = (i6 & 16384) != 0 ? rRWireframe.checked : bool2;
        List list4 = (i6 & 32768) != 0 ? rRWireframe.options : list2;
        Integer num5 = (i6 & 65536) != 0 ? rRWireframe.parentId : num;
        if ((i6 & 131072) != 0) {
            num4 = num5;
            num3 = rRWireframe.max;
        } else {
            num3 = num2;
            num4 = num5;
        }
        return rRWireframe.copy(i12, i8, i9, i10, i11, list3, str6, str7, str8, str9, obj3, str10, rRStyle2, bool3, bool4, list4, num4, num3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Object getValue() {
        return this.value;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getBase64() {
        return this.base64;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final RRStyle getStyle() {
        return this.style;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Boolean getDisabled() {
        return this.disabled;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final Boolean getChecked() {
        return this.checked;
    }

    public final List<String> component16() {
        return this.options;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final Integer getParentId() {
        return this.parentId;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final Integer getMax() {
        return this.max;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getX() {
        return this.x;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getY() {
        return this.y;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getWidth() {
        return this.width;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getHeight() {
        return this.height;
    }

    public final List<RRWireframe> component6() {
        return this.childWireframes;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getInputType() {
        return this.inputType;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public final RRWireframe copy(int id, int x, int y, int width, int height, List<RRWireframe> childWireframes, String type, String inputType, String text, String label, Object value, String base64, RRStyle style, Boolean disabled, Boolean checked, List<String> options, Integer parentId, Integer max) {
        return new RRWireframe(id, x, y, width, height, childWireframes, type, inputType, text, label, value, base64, style, disabled, checked, options, parentId, max);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RRWireframe)) {
            return false;
        }
        RRWireframe rRWireframe = (RRWireframe) other;
        return this.id == rRWireframe.id && this.x == rRWireframe.x && this.y == rRWireframe.y && this.width == rRWireframe.width && this.height == rRWireframe.height && Intrinsics.areEqual(this.childWireframes, rRWireframe.childWireframes) && Intrinsics.areEqual(this.type, rRWireframe.type) && Intrinsics.areEqual(this.inputType, rRWireframe.inputType) && Intrinsics.areEqual(this.text, rRWireframe.text) && Intrinsics.areEqual(this.label, rRWireframe.label) && Intrinsics.areEqual(this.value, rRWireframe.value) && Intrinsics.areEqual(this.base64, rRWireframe.base64) && Intrinsics.areEqual(this.style, rRWireframe.style) && Intrinsics.areEqual(this.disabled, rRWireframe.disabled) && Intrinsics.areEqual(this.checked, rRWireframe.checked) && Intrinsics.areEqual(this.options, rRWireframe.options) && Intrinsics.areEqual(this.parentId, rRWireframe.parentId) && Intrinsics.areEqual(this.max, rRWireframe.max);
    }

    public int hashCode() {
        int iHashCode = ((((((((Integer.hashCode(this.id) * 31) + Integer.hashCode(this.x)) * 31) + Integer.hashCode(this.y)) * 31) + Integer.hashCode(this.width)) * 31) + Integer.hashCode(this.height)) * 31;
        List<RRWireframe> list = this.childWireframes;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.type;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.inputType;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.text;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.label;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Object obj = this.value;
        int iHashCode7 = (iHashCode6 + (obj == null ? 0 : obj.hashCode())) * 31;
        String str5 = this.base64;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        RRStyle rRStyle = this.style;
        int iHashCode9 = (iHashCode8 + (rRStyle == null ? 0 : rRStyle.hashCode())) * 31;
        Boolean bool = this.disabled;
        int iHashCode10 = (iHashCode9 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.checked;
        int iHashCode11 = (iHashCode10 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        List<String> list2 = this.options;
        int iHashCode12 = (iHashCode11 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Integer num = this.parentId;
        int iHashCode13 = (iHashCode12 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.max;
        return iHashCode13 + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("RRWireframe(id=");
        sb.append(this.id).append(", x=").append(this.x).append(", y=").append(this.y).append(", width=").append(this.width).append(", height=").append(this.height).append(", childWireframes=").append(this.childWireframes).append(", type=").append(this.type).append(", inputType=").append(this.inputType).append(", text=").append(this.text).append(", label=").append(this.label).append(", value=").append(this.value).append(", base64=");
        sb.append(this.base64).append(", style=").append(this.style).append(", disabled=").append(this.disabled).append(", checked=").append(this.checked).append(", options=").append(this.options).append(", parentId=").append(this.parentId).append(", max=").append(this.max).append(')');
        return sb.toString();
    }

    public RRWireframe(int i, int i2, int i3, int i4, int i5, List<RRWireframe> list, String str, String str2, String str3, String str4, Object obj, String str5, RRStyle rRStyle, Boolean bool, Boolean bool2, List<String> list2, Integer num, Integer num2) {
        this.id = i;
        this.x = i2;
        this.y = i3;
        this.width = i4;
        this.height = i5;
        this.childWireframes = list;
        this.type = str;
        this.inputType = str2;
        this.text = str3;
        this.label = str4;
        this.value = obj;
        this.base64 = str5;
        this.style = rRStyle;
        this.disabled = bool;
        this.checked = bool2;
        this.options = list2;
        this.parentId = num;
        this.max = num2;
    }

    public /* synthetic */ RRWireframe(int i, int i2, int i3, int i4, int i5, List list, String str, String str2, String str3, String str4, Object obj, String str5, RRStyle rRStyle, Boolean bool, Boolean bool2, List list2, Integer num, Integer num2, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, i3, i4, i5, (i6 & 32) != 0 ? null : list, (i6 & 64) != 0 ? null : str, (i6 & 128) != 0 ? null : str2, (i6 & 256) != 0 ? null : str3, (i6 & 512) != 0 ? null : str4, (i6 & 1024) != 0 ? null : obj, (i6 & 2048) != 0 ? null : str5, (i6 & 4096) != 0 ? null : rRStyle, (i6 & 8192) != 0 ? null : bool, (i6 & 16384) != 0 ? null : bool2, (32768 & i6) != 0 ? null : list2, (65536 & i6) != 0 ? null : num, (i6 & 131072) != 0 ? null : num2);
    }

    public final int getId() {
        return this.id;
    }

    public final int getX() {
        return this.x;
    }

    public final int getY() {
        return this.y;
    }

    public final int getWidth() {
        return this.width;
    }

    public final int getHeight() {
        return this.height;
    }

    public final List<RRWireframe> getChildWireframes() {
        return this.childWireframes;
    }

    public final String getType() {
        return this.type;
    }

    public final String getInputType() {
        return this.inputType;
    }

    public final String getText() {
        return this.text;
    }

    public final String getLabel() {
        return this.label;
    }

    public final Object getValue() {
        return this.value;
    }

    public final String getBase64() {
        return this.base64;
    }

    public final RRStyle getStyle() {
        return this.style;
    }

    public final Boolean getDisabled() {
        return this.disabled;
    }

    public final Boolean getChecked() {
        return this.checked;
    }

    public final List<String> getOptions() {
        return this.options;
    }

    public final Integer getParentId() {
        return this.parentId;
    }

    public final Integer getMax() {
        return this.max;
    }
}
