package io.bidmachine.util;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.widget.TextView;
import com.facebook.react.uimanager.ViewProps;
import io.ktor.sse.ServerSentEventKt;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AutoSizeTextView.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004B\u001b\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B#\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nB+\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0002\u0010\fJ&\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\tH\u0002J'\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\t2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u000e0\"H\u0082\bJ \u0010#\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\tH\u0002J\u0010\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*H\u0014J0\u0010+\u001a\u00020(2\u0006\u0010,\u001a\u00020\u00112\u0006\u0010-\u001a\u00020\t2\u0006\u0010.\u001a\u00020\t2\u0006\u0010/\u001a\u00020\t2\u0006\u00100\u001a\u00020\tH\u0014J*\u00101\u001a\u00020(2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u00102\u001a\u00020\t2\u0006\u00103\u001a\u00020\t2\u0006\u00104\u001a\u00020\tH\u0014J\u0018\u00105\u001a\u00020(2\u0006\u0010&\u001a\u00020\t2\u0006\u00106\u001a\u00020\tH\u0002J\u0010\u00107\u001a\u00020(2\u0006\u00108\u001a\u00020\tH\u0016J\u0012\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018*\u000209H\u0002J\u0012\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018*\u000209H\u0002R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006;"}, d2 = {"Lio/bidmachine/util/AutoSizeTextView;", "Landroid/widget/TextView;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "defStyleRes", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "autoTextScaleXStepDelta", "", "autoTextSizeStepPx", "isBalanceText", "", "isStretchingTextByHeight", "isStretchingTextByWidth", "staticLayouts", "", "Landroid/text/StaticLayout;", "balanceTextLines", "", "", "text", "", "paint", "Landroid/graphics/Paint;", "lineCount", "calculateTextScaleX", "width", "lineWidthAction", "Lkotlin/Function0;", "createStaticLayout", "textPaint", "Landroid/text/TextPaint;", "viewWidth", "onDraw", "", "canvas", "Landroid/graphics/Canvas;", "onLayout", "changed", "left", "top", "right", ViewProps.BOTTOM, "onTextChanged", "start", "lengthBefore", "lengthAfter", "resizeText", "viewHeight", "setTextColor", "color", "Landroid/text/Layout;", "getOptimalTextLines", "bidmachine-android-sdk_bd_3_7_1"}, k = 1, mv = {1, 7, 1}, xi = 48)
public class AutoSizeTextView extends TextView {
    private float autoTextScaleXStepDelta;
    private float autoTextSizeStepPx;
    private boolean isBalanceText;
    private boolean isStretchingTextByHeight;
    private boolean isStretchingTextByWidth;
    private final List<StaticLayout> staticLayouts;

    public AutoSizeTextView(Context context) {
        super(context);
        this.staticLayouts = new CopyOnWriteArrayList();
        this.isStretchingTextByHeight = true;
        this.isStretchingTextByWidth = true;
        this.isBalanceText = true;
        this.autoTextSizeStepPx = 2.0f;
        this.autoTextScaleXStepDelta = 0.02f;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "context");
        this.autoTextSizeStepPx = DeviceUtilsKt.getScreenDensity(context2);
        getPaint().setColor(getCurrentTextColor());
        getPaint().setAntiAlias(true);
        getPaint().setSubpixelText(true);
    }

    public AutoSizeTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.staticLayouts = new CopyOnWriteArrayList();
        this.isStretchingTextByHeight = true;
        this.isStretchingTextByWidth = true;
        this.isBalanceText = true;
        this.autoTextSizeStepPx = 2.0f;
        this.autoTextScaleXStepDelta = 0.02f;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "context");
        this.autoTextSizeStepPx = DeviceUtilsKt.getScreenDensity(context2);
        getPaint().setColor(getCurrentTextColor());
        getPaint().setAntiAlias(true);
        getPaint().setSubpixelText(true);
    }

    public AutoSizeTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.staticLayouts = new CopyOnWriteArrayList();
        this.isStretchingTextByHeight = true;
        this.isStretchingTextByWidth = true;
        this.isBalanceText = true;
        this.autoTextSizeStepPx = 2.0f;
        this.autoTextScaleXStepDelta = 0.02f;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "context");
        this.autoTextSizeStepPx = DeviceUtilsKt.getScreenDensity(context2);
        getPaint().setColor(getCurrentTextColor());
        getPaint().setAntiAlias(true);
        getPaint().setSubpixelText(true);
    }

    public AutoSizeTextView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.staticLayouts = new CopyOnWriteArrayList();
        this.isStretchingTextByHeight = true;
        this.isStretchingTextByWidth = true;
        this.isBalanceText = true;
        this.autoTextSizeStepPx = 2.0f;
        this.autoTextScaleXStepDelta = 0.02f;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "context");
        this.autoTextSizeStepPx = DeviceUtilsKt.getScreenDensity(context2);
        getPaint().setColor(getCurrentTextColor());
        getPaint().setAntiAlias(true);
        getPaint().setSubpixelText(true);
    }

    @Override // android.widget.TextView
    public void setTextColor(int color) {
        super.setTextColor(color);
        getPaint().setColor(color);
    }

    @Override // android.widget.TextView
    protected void onTextChanged(CharSequence text, int start, int lengthBefore, int lengthAfter) {
        super.onTextChanged(text, start, lengthBefore, lengthAfter);
        resizeText((getWidth() - getPaddingLeft()) - getPaddingRight(), (getHeight() - getPaddingBottom()) - getPaddingTop());
    }

    @Override // android.widget.TextView, android.view.View
    protected void onLayout(boolean changed, int left, int top, int right, int bottom) {
        if (changed) {
            resizeText(((right - left) - getPaddingLeft()) - getPaddingRight(), ((bottom - top) - getPaddingBottom()) - getPaddingTop());
        }
        super.onLayout(changed, left, top, right, bottom);
    }

    private final void resizeText(int viewWidth, int viewHeight) {
        if (viewWidth <= 0 || viewHeight <= 0) {
            return;
        }
        CharSequence text = getText();
        Intrinsics.checkNotNullExpressionValue(text, "text");
        TextPaint paint = getPaint();
        paint.setTextScaleX(1.0f);
        Intrinsics.checkNotNullExpressionValue(paint, "paint.apply {\n          …xtScaleX = 1.0F\n        }");
        TextPaint textPaint = paint;
        TextPaint textPaint2 = new TextPaint(textPaint);
        float f = viewHeight;
        StaticLayout staticLayoutCreateStaticLayout = null;
        while (f > 0.0f) {
            textPaint2.setTextSize(f);
            staticLayoutCreateStaticLayout = createStaticLayout(text, textPaint2, viewWidth);
            if (staticLayoutCreateStaticLayout.getHeight() <= viewHeight) {
                break;
            } else {
                f -= this.autoTextSizeStepPx;
            }
        }
        if (staticLayoutCreateStaticLayout == null) {
            return;
        }
        if (this.isStretchingTextByHeight) {
            if (staticLayoutCreateStaticLayout.getLineCount() == 0) {
                return;
            }
            float height = ((viewHeight - staticLayoutCreateStaticLayout.getHeight()) / r2) + f;
            if (height == 0.0f) {
                return;
            }
            paint.setTextScaleX(f / height);
            f = height;
        }
        paint.setTextSize(f);
        this.staticLayouts.clear();
        for (String str : getOptimalTextLines(createStaticLayout(text, paint, viewWidth))) {
            TextPaint textPaint3 = new TextPaint(textPaint);
            if (this.isStretchingTextByWidth) {
                TextPaint textPaint4 = textPaint3;
                float textScaleX = textPaint4.getTextScaleX();
                float f2 = viewWidth;
                float fMeasureText = f2 / textPaint3.measureText(str);
                float f3 = this.autoTextScaleXStepDelta * fMeasureText;
                textPaint4.setTextScaleX(fMeasureText);
                while (textPaint3.measureText(str) > f2) {
                    fMeasureText -= f3;
                    textPaint4.setTextScaleX(fMeasureText);
                }
                textPaint4.setTextScaleX(textScaleX);
                textPaint3.setTextScaleX(fMeasureText);
            }
            this.staticLayouts.add(createStaticLayout(str, textPaint3, viewWidth));
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.staticLayouts.isEmpty()) {
            super.onDraw(canvas);
            return;
        }
        int iSave = canvas.save();
        try {
            for (StaticLayout staticLayout : this.staticLayouts) {
                float maxLineWidth = ViewUtilsKt.getMaxLineWidth(staticLayout);
                float width = maxLineWidth < ((float) staticLayout.getWidth()) ? (staticLayout.getWidth() - maxLineWidth) / 2 : 0.0f;
                canvas.translate(width, 0.0f);
                staticLayout.draw(canvas);
                canvas.translate(-width, staticLayout.getHeight());
            }
        } finally {
            canvas.restoreToCount(iSave);
        }
    }

    private final StaticLayout createStaticLayout(CharSequence text, TextPaint textPaint, int viewWidth) {
        StaticLayout staticLayoutBuild = StaticLayout.Builder.obtain(text, 0, text.length(), textPaint, viewWidth).setAlignment(Layout.Alignment.ALIGN_NORMAL).setLineSpacing(getLineSpacingExtra(), getLineSpacingMultiplier()).setIncludePad(false).build();
        Intrinsics.checkNotNullExpressionValue(staticLayoutBuild, "{\n            StaticLayo…       .build()\n        }");
        return staticLayoutBuild;
    }

    private final List<String> getOptimalTextLines(Layout layout) {
        if (this.isBalanceText) {
            List<String> listBalanceTextLines = balanceTextLines(layout);
            if (listBalanceTextLines.size() == layout.getLineCount()) {
                return listBalanceTextLines;
            }
        }
        return ViewUtilsKt.getTextList(layout);
    }

    private final List<String> balanceTextLines(Layout layout) {
        CharSequence text = layout.getText();
        Intrinsics.checkNotNullExpressionValue(text, "text");
        TextPaint paint = layout.getPaint();
        Intrinsics.checkNotNullExpressionValue(paint, "paint");
        return balanceTextLines(text, paint, layout.getLineCount());
    }

    private final List<String> balanceTextLines(CharSequence text, Paint paint, int lineCount) {
        if (lineCount <= 1) {
            return CollectionsKt.listOf(text.toString());
        }
        List<String> listSplit$default = StringsKt.split$default(text, new String[]{ServerSentEventKt.SPACE}, false, 0, 6, (Object) null);
        if (listSplit$default.size() <= lineCount) {
            return listSplit$default;
        }
        float fMeasureText = ViewUtilsKt.measureText(paint, text) / lineCount;
        float fMeasureText2 = paint.measureText(ServerSentEventKt.SPACE);
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        float f = 0.0f;
        for (String str : listSplit$default) {
            float fMeasureText3 = paint.measureText(str);
            StringBuilder sb2 = sb;
            if (sb2.length() > 0 && f + fMeasureText2 + fMeasureText3 > fMeasureText && arrayList.size() < lineCount - 1) {
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "currentLine.toString()");
                arrayList.add(string);
                sb = new StringBuilder(str);
                f = fMeasureText3;
            } else {
                if (sb2.length() > 0) {
                    sb.append(' ');
                    f += fMeasureText2;
                }
                sb.append(str);
                f += fMeasureText3;
            }
        }
        if (sb.length() > 0) {
            String string2 = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "currentLine.toString()");
            arrayList.add(string2);
        }
        return arrayList;
    }

    private final float calculateTextScaleX(Paint paint, int width, Function0<Float> lineWidthAction) {
        float textScaleX = paint.getTextScaleX();
        float f = width;
        float fFloatValue = f / lineWidthAction.invoke().floatValue();
        float f2 = this.autoTextScaleXStepDelta * fFloatValue;
        paint.setTextScaleX(fFloatValue);
        while (lineWidthAction.invoke().floatValue() > f) {
            fFloatValue -= f2;
            paint.setTextScaleX(fFloatValue);
        }
        paint.setTextScaleX(textScaleX);
        return fFloatValue;
    }
}
