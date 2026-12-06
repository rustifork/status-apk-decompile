package io.bidmachine.rendering.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.View;
import androidx.core.view.ViewCompat;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.bidmachine.rendering.model.WatermarkParams;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\f\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0011\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ/\u0010\u0007\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0007\u0010\u000fJ/\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u0014¢\u0006\u0004\b\u001d\u0010\u001cJ\u0017\u0010 \u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u001eH\u0014¢\u0006\u0004\b \u0010!R\u0018\u0010#\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\"R\u0014\u0010'\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R*\u0010/\u001a\u00020\u000b2\u0006\u0010(\u001a\u00020\u000b8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R*\u00107\u001a\u0002002\u0006\u0010(\u001a\u0002008\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R`\u0010C\u001a\u001d\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b9\u0012\b\b:\u0012\u0004\b\b(;\u0012\u0004\u0012\u00020<082!\u0010(\u001a\u001d\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b9\u0012\b\b:\u0012\u0004\b\b(;\u0012\u0004\u0012\u00020<088\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010B¨\u0006D"}, d2 = {"Lio/bidmachine/rendering/view/SdkWatermarkView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/graphics/Bitmap;", "a", "()Landroid/graphics/Bitmap;", "", "ch", "", "baseR", "baseG", "baseB", "(CIII)I", "w", "h", "oldw", "oldh", "", "onSizeChanged", "(IIII)V", "changedView", "visibility", "onVisibilityChanged", "(Landroid/view/View;I)V", "clearCache", "()V", "invalidateWatermark", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "Landroid/graphics/Bitmap;", "watermarkBitmap", "Landroid/graphics/Paint;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroid/graphics/Paint;", "paint", "value", "c", "I", "getBaseColor", "()I", "setBaseColor", "(I)V", "baseColor", "Lio/bidmachine/rendering/model/WatermarkParams$Location;", "d", "Lio/bidmachine/rendering/model/WatermarkParams$Location;", "getLocation", "()Lio/bidmachine/rendering/model/WatermarkParams$Location;", "setLocation", "(Lio/bidmachine/rendering/model/WatermarkParams$Location;)V", FirebaseAnalytics.Param.LOCATION, "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "maxLength", "", "e", "Lkotlin/jvm/functions/Function1;", "getPayloadProvider", "()Lkotlin/jvm/functions/Function1;", "setPayloadProvider", "(Lkotlin/jvm/functions/Function1;)V", "payloadProvider", "bidmachine-android-sdk_bb_3_7_1"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SdkWatermarkView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private Bitmap watermarkBitmap;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Paint paint;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private int baseColor;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private WatermarkParams.Location location;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private Function1 payloadProvider;

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[WatermarkParams.Location.values().length];
            try {
                iArr[WatermarkParams.Location.TOP_LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WatermarkParams.Location.TOP_CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[WatermarkParams.Location.TOP_RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[WatermarkParams.Location.BOTTOM_LEFT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[WatermarkParams.Location.BOTTOM_CENTER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[WatermarkParams.Location.BOTTOM_RIGHT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static final class a extends Lambda implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f11281a = new a();

        a() {
            super(1);
        }

        public final String a(int i) {
            return "";
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return a(((Number) obj).intValue());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SdkWatermarkView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint();
        paint.setColor(ViewCompat.MEASURED_STATE_MASK);
        this.paint = paint;
        this.baseColor = ViewCompat.MEASURED_STATE_MASK;
        this.location = WatermarkParams.Location.TOP_LEFT;
        this.payloadProvider = a.f11281a;
        setClickable(false);
        setFocusable(false);
    }

    private final Bitmap a() {
        Bitmap bitmap = this.watermarkBitmap;
        if (bitmap != null) {
            return bitmap;
        }
        int measuredWidth = getMeasuredWidth() - 8;
        if (measuredWidth < 0) {
            this.watermarkBitmap = null;
            return null;
        }
        String string = (String) this.payloadProvider.invoke(Integer.valueOf(measuredWidth));
        if (string.length() > measuredWidth) {
            string = StringsKt.reversed((CharSequence) StringsKt.take(StringsKt.reversed((CharSequence) string).toString(), measuredWidth)).toString();
        }
        String str = "bmc:" + string + ":cmb";
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(str.length(), 1, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(watermark.l… Bitmap.Config.ARGB_8888)");
        int iRed = Color.red(this.baseColor);
        int iGreen = Color.green(this.baseColor);
        int iBlue = Color.blue(this.baseColor);
        int length = str.length();
        for (int i = 0; i < length; i++) {
            bitmapCreateBitmap.setPixel(i, 0, a(str.charAt(i), iRed, iGreen, iBlue));
        }
        this.watermarkBitmap = bitmapCreateBitmap;
        return bitmapCreateBitmap;
    }

    public final void clearCache() {
        this.watermarkBitmap = null;
    }

    public final int getBaseColor() {
        return this.baseColor;
    }

    public final WatermarkParams.Location getLocation() {
        return this.location;
    }

    public final Function1<Integer, String> getPayloadProvider() {
        return this.payloadProvider;
    }

    public final void invalidateWatermark() {
        clearCache();
        invalidate();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        Bitmap bitmapA = a();
        if (bitmapA == null) {
            return;
        }
        canvas.save();
        int i = WhenMappings.$EnumSwitchMapping$0[this.location.ordinal()];
        if (i == 2) {
            canvas.translate((canvas.getWidth() - bitmapA.getWidth()) / 2, 0.0f);
        } else if (i == 3) {
            canvas.translate(canvas.getWidth() - bitmapA.getWidth(), 0.0f);
        } else if (i == 4) {
            canvas.translate(0.0f, getMeasuredHeight() - 1);
        } else if (i == 5) {
            canvas.translate((canvas.getWidth() - bitmapA.getWidth()) / 2, getMeasuredHeight() - 1);
        } else if (i == 6) {
            canvas.translate(canvas.getWidth() - bitmapA.getWidth(), getMeasuredHeight() - 1);
        }
        canvas.drawBitmap(bitmapA, 0.0f, 0.0f, (Paint) null);
        canvas.restore();
    }

    @Override // android.view.View
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        if (w != oldw) {
            invalidateWatermark();
        }
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View changedView, int visibility) {
        Intrinsics.checkNotNullParameter(changedView, "changedView");
        if (visibility != 0) {
            clearCache();
        }
    }

    public final void setBaseColor(int i) {
        int iRgb = Color.rgb(RangesKt.coerceIn(Color.red(i), 0, 245), RangesKt.coerceIn(Color.green(i), 0, 245), RangesKt.coerceIn(Color.blue(i), 0, 245));
        if (this.baseColor != iRgb) {
            invalidateWatermark();
        }
        this.paint.setColor(iRgb);
        this.baseColor = iRgb;
    }

    public final void setLocation(WatermarkParams.Location value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.location = value;
        invalidate();
    }

    public final void setPayloadProvider(Function1<? super Integer, String> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (!Intrinsics.areEqual(this.payloadProvider, value)) {
            invalidateWatermark();
        }
        this.payloadProvider = value;
    }

    private final int a(char ch, int baseR, int baseG, int baseB) {
        return (ch < 0 || ch >= 256) ? ViewCompat.MEASURED_STATE_MASK : Color.rgb(baseR + (ch % 9), baseG + ((ch / 9) % 9), baseB + ((ch / 81) % 9));
    }
}
