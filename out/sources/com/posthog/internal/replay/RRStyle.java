package com.posthog.internal.replay;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.facebook.react.uimanager.ViewProps;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RRStyle.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\bJ\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BÓ\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u000b\u0010>\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010A\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010 J\u0010\u0010B\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010 J\u000b\u0010C\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010D\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010 J\u000b\u0010E\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010H\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010 J\u0010\u0010I\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010 J\u0010\u0010J\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010 J\u0010\u0010K\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010 J\u000b\u0010L\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\u0003HÆ\u0003JÚ\u0001\u0010O\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010PJ\u0013\u0010Q\u001a\u00020R2\b\u0010S\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010T\u001a\u00020\u0007HÖ\u0001J\t\u0010U\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0018\"\u0004\b\u001c\u0010\u001aR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0018\"\u0004\b\u001e\u0010\u001aR\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u0010\n\u0002\u0010#\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001e\u0010\b\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u0010\n\u0002\u0010#\u001a\u0004\b$\u0010 \"\u0004\b%\u0010\"R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0018\"\u0004\b'\u0010\u001aR\u001e\u0010\n\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u0010\n\u0002\u0010#\u001a\u0004\b(\u0010 \"\u0004\b)\u0010\"R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u0018\"\u0004\b+\u0010\u001aR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0018\"\u0004\b-\u0010\u001aR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u0018\"\u0004\b/\u0010\u001aR\u001e\u0010\u000e\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u0010\n\u0002\u0010#\u001a\u0004\b0\u0010 \"\u0004\b1\u0010\"R\u001e\u0010\u000f\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u0010\n\u0002\u0010#\u001a\u0004\b2\u0010 \"\u0004\b3\u0010\"R\u001e\u0010\u0010\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u0010\n\u0002\u0010#\u001a\u0004\b4\u0010 \"\u0004\b5\u0010\"R\u001e\u0010\u0011\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u0010\n\u0002\u0010#\u001a\u0004\b6\u0010 \"\u0004\b7\u0010\"R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010\u0018\"\u0004\b9\u0010\u001aR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010\u0018\"\u0004\b;\u0010\u001aR\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010\u0018\"\u0004\b=\u0010\u001a¨\u0006V"}, d2 = {"Lcom/posthog/internal/replay/RRStyle;", "", "color", "", "backgroundColor", "backgroundImage", ViewProps.BORDER_WIDTH, "", ViewProps.BORDER_RADIUS, ViewProps.BORDER_COLOR, "fontSize", "fontFamily", "horizontalAlign", "verticalAlign", ViewProps.PADDING_TOP, ViewProps.PADDING_BOTTOM, ViewProps.PADDING_LEFT, ViewProps.PADDING_RIGHT, "bar", "iconLeft", "iconRight", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getColor", "()Ljava/lang/String;", "setColor", "(Ljava/lang/String;)V", "getBackgroundColor", "setBackgroundColor", "getBackgroundImage", "setBackgroundImage", "getBorderWidth", "()Ljava/lang/Integer;", "setBorderWidth", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getBorderRadius", "setBorderRadius", "getBorderColor", "setBorderColor", "getFontSize", "setFontSize", "getFontFamily", "setFontFamily", "getHorizontalAlign", "setHorizontalAlign", "getVerticalAlign", "setVerticalAlign", "getPaddingTop", "setPaddingTop", "getPaddingBottom", "setPaddingBottom", "getPaddingLeft", "setPaddingLeft", "getPaddingRight", "setPaddingRight", "getBar", "setBar", "getIconLeft", "setIconLeft", "getIconRight", "setIconRight", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/posthog/internal/replay/RRStyle;", "equals", "", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class RRStyle {
    private String backgroundColor;
    private String backgroundImage;
    private String bar;
    private String borderColor;
    private Integer borderRadius;
    private Integer borderWidth;
    private String color;
    private String fontFamily;
    private Integer fontSize;
    private String horizontalAlign;
    private String iconLeft;
    private String iconRight;
    private Integer paddingBottom;
    private Integer paddingLeft;
    private Integer paddingRight;
    private Integer paddingTop;
    private String verticalAlign;

    public RRStyle() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 131071, null);
    }

    public static /* synthetic */ RRStyle copy$default(RRStyle rRStyle, String str, String str2, String str3, Integer num, Integer num2, String str4, Integer num3, String str5, String str6, String str7, Integer num4, Integer num5, Integer num6, Integer num7, String str8, String str9, String str10, int i, Object obj) {
        String str11;
        String str12;
        String str13;
        RRStyle rRStyle2;
        String str14;
        String str15;
        String str16;
        Integer num8;
        Integer num9;
        String str17;
        Integer num10;
        String str18;
        String str19;
        String str20;
        Integer num11;
        Integer num12;
        Integer num13;
        Integer num14;
        String str21 = (i & 1) != 0 ? rRStyle.color : str;
        String str22 = (i & 2) != 0 ? rRStyle.backgroundColor : str2;
        String str23 = (i & 4) != 0 ? rRStyle.backgroundImage : str3;
        Integer num15 = (i & 8) != 0 ? rRStyle.borderWidth : num;
        Integer num16 = (i & 16) != 0 ? rRStyle.borderRadius : num2;
        String str24 = (i & 32) != 0 ? rRStyle.borderColor : str4;
        Integer num17 = (i & 64) != 0 ? rRStyle.fontSize : num3;
        String str25 = (i & 128) != 0 ? rRStyle.fontFamily : str5;
        String str26 = (i & 256) != 0 ? rRStyle.horizontalAlign : str6;
        String str27 = (i & 512) != 0 ? rRStyle.verticalAlign : str7;
        Integer num18 = (i & 1024) != 0 ? rRStyle.paddingTop : num4;
        Integer num19 = (i & 2048) != 0 ? rRStyle.paddingBottom : num5;
        Integer num20 = (i & 4096) != 0 ? rRStyle.paddingLeft : num6;
        Integer num21 = (i & 8192) != 0 ? rRStyle.paddingRight : num7;
        String str28 = str21;
        String str29 = (i & 16384) != 0 ? rRStyle.bar : str8;
        String str30 = (i & 32768) != 0 ? rRStyle.iconLeft : str9;
        if ((i & 65536) != 0) {
            str12 = str30;
            str11 = rRStyle.iconRight;
            str14 = str29;
            str15 = str22;
            str16 = str23;
            num8 = num15;
            num9 = num16;
            str17 = str24;
            num10 = num17;
            str18 = str25;
            str19 = str26;
            str20 = str27;
            num11 = num18;
            num12 = num19;
            num13 = num20;
            num14 = num21;
            str13 = str28;
            rRStyle2 = rRStyle;
        } else {
            str11 = str10;
            str12 = str30;
            str13 = str28;
            rRStyle2 = rRStyle;
            str14 = str29;
            str15 = str22;
            str16 = str23;
            num8 = num15;
            num9 = num16;
            str17 = str24;
            num10 = num17;
            str18 = str25;
            str19 = str26;
            str20 = str27;
            num11 = num18;
            num12 = num19;
            num13 = num20;
            num14 = num21;
        }
        return rRStyle2.copy(str13, str15, str16, num8, num9, str17, num10, str18, str19, str20, num11, num12, num13, num14, str14, str12, str11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getColor() {
        return this.color;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getVerticalAlign() {
        return this.verticalAlign;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Integer getPaddingTop() {
        return this.paddingTop;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Integer getPaddingBottom() {
        return this.paddingBottom;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Integer getPaddingLeft() {
        return this.paddingLeft;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Integer getPaddingRight() {
        return this.paddingRight;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getBar() {
        return this.bar;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getIconLeft() {
        return this.iconLeft;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getIconRight() {
        return this.iconRight;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBackgroundImage() {
        return this.backgroundImage;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getBorderWidth() {
        return this.borderWidth;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getBorderRadius() {
        return this.borderRadius;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getBorderColor() {
        return this.borderColor;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Integer getFontSize() {
        return this.fontSize;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getFontFamily() {
        return this.fontFamily;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getHorizontalAlign() {
        return this.horizontalAlign;
    }

    public final RRStyle copy(String color, String backgroundColor, String backgroundImage, Integer borderWidth, Integer borderRadius, String borderColor, Integer fontSize, String fontFamily, String horizontalAlign, String verticalAlign, Integer paddingTop, Integer paddingBottom, Integer paddingLeft, Integer paddingRight, String bar, String iconLeft, String iconRight) {
        return new RRStyle(color, backgroundColor, backgroundImage, borderWidth, borderRadius, borderColor, fontSize, fontFamily, horizontalAlign, verticalAlign, paddingTop, paddingBottom, paddingLeft, paddingRight, bar, iconLeft, iconRight);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RRStyle)) {
            return false;
        }
        RRStyle rRStyle = (RRStyle) other;
        return Intrinsics.areEqual(this.color, rRStyle.color) && Intrinsics.areEqual(this.backgroundColor, rRStyle.backgroundColor) && Intrinsics.areEqual(this.backgroundImage, rRStyle.backgroundImage) && Intrinsics.areEqual(this.borderWidth, rRStyle.borderWidth) && Intrinsics.areEqual(this.borderRadius, rRStyle.borderRadius) && Intrinsics.areEqual(this.borderColor, rRStyle.borderColor) && Intrinsics.areEqual(this.fontSize, rRStyle.fontSize) && Intrinsics.areEqual(this.fontFamily, rRStyle.fontFamily) && Intrinsics.areEqual(this.horizontalAlign, rRStyle.horizontalAlign) && Intrinsics.areEqual(this.verticalAlign, rRStyle.verticalAlign) && Intrinsics.areEqual(this.paddingTop, rRStyle.paddingTop) && Intrinsics.areEqual(this.paddingBottom, rRStyle.paddingBottom) && Intrinsics.areEqual(this.paddingLeft, rRStyle.paddingLeft) && Intrinsics.areEqual(this.paddingRight, rRStyle.paddingRight) && Intrinsics.areEqual(this.bar, rRStyle.bar) && Intrinsics.areEqual(this.iconLeft, rRStyle.iconLeft) && Intrinsics.areEqual(this.iconRight, rRStyle.iconRight);
    }

    public int hashCode() {
        String str = this.color;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.backgroundColor;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.backgroundImage;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.borderWidth;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.borderRadius;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str4 = this.borderColor;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num3 = this.fontSize;
        int iHashCode7 = (iHashCode6 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str5 = this.fontFamily;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.horizontalAlign;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.verticalAlign;
        int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Integer num4 = this.paddingTop;
        int iHashCode11 = (iHashCode10 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.paddingBottom;
        int iHashCode12 = (iHashCode11 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.paddingLeft;
        int iHashCode13 = (iHashCode12 + (num6 == null ? 0 : num6.hashCode())) * 31;
        Integer num7 = this.paddingRight;
        int iHashCode14 = (iHashCode13 + (num7 == null ? 0 : num7.hashCode())) * 31;
        String str8 = this.bar;
        int iHashCode15 = (iHashCode14 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.iconLeft;
        int iHashCode16 = (iHashCode15 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.iconRight;
        return iHashCode16 + (str10 != null ? str10.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("RRStyle(color=");
        sb.append(this.color).append(", backgroundColor=").append(this.backgroundColor).append(", backgroundImage=").append(this.backgroundImage).append(", borderWidth=").append(this.borderWidth).append(", borderRadius=").append(this.borderRadius).append(", borderColor=").append(this.borderColor).append(", fontSize=").append(this.fontSize).append(", fontFamily=").append(this.fontFamily).append(", horizontalAlign=").append(this.horizontalAlign).append(", verticalAlign=").append(this.verticalAlign).append(", paddingTop=").append(this.paddingTop).append(", paddingBottom=");
        sb.append(this.paddingBottom).append(", paddingLeft=").append(this.paddingLeft).append(", paddingRight=").append(this.paddingRight).append(", bar=").append(this.bar).append(", iconLeft=").append(this.iconLeft).append(", iconRight=").append(this.iconRight).append(')');
        return sb.toString();
    }

    public RRStyle(String str, String str2, String str3, Integer num, Integer num2, String str4, Integer num3, String str5, String str6, String str7, Integer num4, Integer num5, Integer num6, Integer num7, String str8, String str9, String str10) {
        this.color = str;
        this.backgroundColor = str2;
        this.backgroundImage = str3;
        this.borderWidth = num;
        this.borderRadius = num2;
        this.borderColor = str4;
        this.fontSize = num3;
        this.fontFamily = str5;
        this.horizontalAlign = str6;
        this.verticalAlign = str7;
        this.paddingTop = num4;
        this.paddingBottom = num5;
        this.paddingLeft = num6;
        this.paddingRight = num7;
        this.bar = str8;
        this.iconLeft = str9;
        this.iconRight = str10;
    }

    public /* synthetic */ RRStyle(String str, String str2, String str3, Integer num, Integer num2, String str4, Integer num3, String str5, String str6, String str7, Integer num4, Integer num5, Integer num6, Integer num7, String str8, String str9, String str10, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : num, (i & 16) != 0 ? null : num2, (i & 32) != 0 ? null : str4, (i & 64) != 0 ? null : num3, (i & 128) != 0 ? null : str5, (i & 256) != 0 ? null : str6, (i & 512) != 0 ? null : str7, (i & 1024) != 0 ? null : num4, (i & 2048) != 0 ? null : num5, (i & 4096) != 0 ? null : num6, (i & 8192) != 0 ? null : num7, (i & 16384) != 0 ? null : str8, (i & 32768) != 0 ? null : str9, (i & 65536) != 0 ? null : str10);
    }

    public final String getColor() {
        return this.color;
    }

    public final void setColor(String str) {
        this.color = str;
    }

    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    public final void setBackgroundColor(String str) {
        this.backgroundColor = str;
    }

    public final String getBackgroundImage() {
        return this.backgroundImage;
    }

    public final void setBackgroundImage(String str) {
        this.backgroundImage = str;
    }

    public final Integer getBorderWidth() {
        return this.borderWidth;
    }

    public final void setBorderWidth(Integer num) {
        this.borderWidth = num;
    }

    public final Integer getBorderRadius() {
        return this.borderRadius;
    }

    public final void setBorderRadius(Integer num) {
        this.borderRadius = num;
    }

    public final String getBorderColor() {
        return this.borderColor;
    }

    public final void setBorderColor(String str) {
        this.borderColor = str;
    }

    public final Integer getFontSize() {
        return this.fontSize;
    }

    public final void setFontSize(Integer num) {
        this.fontSize = num;
    }

    public final String getFontFamily() {
        return this.fontFamily;
    }

    public final void setFontFamily(String str) {
        this.fontFamily = str;
    }

    public final String getHorizontalAlign() {
        return this.horizontalAlign;
    }

    public final void setHorizontalAlign(String str) {
        this.horizontalAlign = str;
    }

    public final String getVerticalAlign() {
        return this.verticalAlign;
    }

    public final void setVerticalAlign(String str) {
        this.verticalAlign = str;
    }

    public final Integer getPaddingTop() {
        return this.paddingTop;
    }

    public final void setPaddingTop(Integer num) {
        this.paddingTop = num;
    }

    public final Integer getPaddingBottom() {
        return this.paddingBottom;
    }

    public final void setPaddingBottom(Integer num) {
        this.paddingBottom = num;
    }

    public final Integer getPaddingLeft() {
        return this.paddingLeft;
    }

    public final void setPaddingLeft(Integer num) {
        this.paddingLeft = num;
    }

    public final Integer getPaddingRight() {
        return this.paddingRight;
    }

    public final void setPaddingRight(Integer num) {
        this.paddingRight = num;
    }

    public final String getBar() {
        return this.bar;
    }

    public final void setBar(String str) {
        this.bar = str;
    }

    public final String getIconLeft() {
        return this.iconLeft;
    }

    public final void setIconLeft(String str) {
        this.iconLeft = str;
    }

    public final String getIconRight() {
        return this.iconRight;
    }

    public final void setIconRight(String str) {
        this.iconRight = str;
    }
}
