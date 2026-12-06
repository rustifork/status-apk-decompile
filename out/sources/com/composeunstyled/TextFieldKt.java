package com.composeunstyled;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.text.BasicTextFieldKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.input.pointer.PointerIcon;
import androidx.compose.ui.input.pointer.PointerIconKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnit;
import androidx.profileinstaller.ProfileVerifier;
import com.facebook.react.uimanager.ViewProps;
import com.facebook.react.views.textinput.ReactTextInputShadowNode;
import com.google.android.exoplayer2.C;
import com.google.android.gms.auth.api.accounttransfer.AccountTransferStatusCodes;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: TextField.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000²\u0001\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\u001aÏ\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\u0015\b\u0002\u0010\f\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\r¢\u0006\u0002\b\u000e2\u0015\b\u0002\u0010\u000f\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\r¢\u0006\u0002\b\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00122\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\u001f2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010!2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010#2\b\b\u0002\u0010$\u001a\u00020\u00072\b\b\u0002\u0010%\u001a\u00020&2\b\b\u0002\u0010'\u001a\u00020&2\b\b\u0002\u0010(\u001a\u00020)2\b\b\u0002\u0010*\u001a\u00020+2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010-2\b\b\u0002\u0010.\u001a\u00020\u00162\b\b\u0002\u0010/\u001a\u0002002\b\b\u0002\u00101\u001a\u000202H\u0007¢\u0006\u0004\b3\u00104\u001a\u0083\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u00105\u001a\u0002062\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\b\b\u0002\u00107\u001a\u00020\u001f2\b\b\u0002\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u00108\u001a\u00020\u001f2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010!2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010#2\b\b\u0002\u0010$\u001a\u00020\u00072\b\b\u0002\u0010%\u001a\u00020&2\b\b\u0002\u0010'\u001a\u00020&2\b\b\u0002\u0010*\u001a\u00020+2\b\b\u0002\u0010(\u001a\u00020)2\b\b\u0002\u0010/\u001a\u0002002\n\b\u0002\u0010,\u001a\u0004\u0018\u00010-2\b\b\u0002\u00109\u001a\u00020\u00122\u001c\u0010:\u001a\u0018\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\u000e¢\u0006\u0002\b<H\u0007¢\u0006\u0004\b=\u0010>\u001a \u0001\u0010?\u001a\u00020\u0001*\u00020;2\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u0014\u001a\u00020\u00122\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\u0011\u001a\u00020\u00122\n\b\u0002\u0010@\u001a\u0004\u0018\u00010\u00032\u0015\b\u0002\u0010\u0010\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\r¢\u0006\u0002\b\u000e2\u0015\b\u0002\u0010A\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\r¢\u0006\u0002\b\u000e2\u0015\b\u0002\u0010B\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\r¢\u0006\u0002\b\u000e2\b\b\u0002\u00101\u001a\u000202H\u0007¢\u0006\u0004\bC\u0010D¨\u0006E²\u0006\n\u0010F\u001a\u00020\u0007X\u008a\u008e\u0002²\u0006\n\u0010G\u001a\u00020HX\u008a\u008e\u0002²\u0006\n\u0010I\u001a\u00020\u0007X\u008a\u008e\u0002²\u0006\n\u0010J\u001a\u00020KX\u008a\u0084\u0002²\u0006\n\u0010G\u001a\u00020HX\u008a\u008e\u0002²\u0006\n\u0010J\u001a\u00020KX\u008a\u0084\u0002"}, d2 = {"TextField", "", "value", "", "onValueChange", "Lkotlin/Function1;", "editable", "", "modifier", "Landroidx/compose/ui/Modifier;", "contentPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "leadingIcon", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "trailingIcon", ReactTextInputShadowNode.PROP_PLACEHOLDER, "contentColor", "Landroidx/compose/ui/graphics/Color;", "disabledColor", "backgroundColor", ViewProps.BORDER_WIDTH, "Landroidx/compose/ui/unit/Dp;", ViewProps.BORDER_COLOR, "shape", "Landroidx/compose/ui/graphics/Shape;", "textStyle", "Landroidx/compose/ui/text/TextStyle;", "textAlign", "Landroidx/compose/ui/text/style/TextAlign;", "fontSize", "Landroidx/compose/ui/unit/TextUnit;", "fontWeight", "Landroidx/compose/ui/text/font/FontWeight;", "fontFamily", "Landroidx/compose/ui/text/font/FontFamily;", "singleLine", "minLines", "", "maxLines", "keyboardOptions", "Landroidx/compose/foundation/text/KeyboardOptions;", "keyboardActions", "Landroidx/compose/foundation/text/KeyboardActions;", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "spacing", "visualTransformation", "Landroidx/compose/ui/text/input/VisualTransformation;", "verticalAlignment", "Landroidx/compose/ui/Alignment$Vertical;", "TextField-RM0IcR4", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;ZLandroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/PaddingValues;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Ljava/lang/String;JJJFJLandroidx/compose/ui/graphics/Shape;Landroidx/compose/ui/text/TextStyle;IJLandroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;ZIILandroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/KeyboardActions;Landroidx/compose/foundation/interaction/MutableInteractionSource;FLandroidx/compose/ui/text/input/VisualTransformation;Landroidx/compose/ui/Alignment$Vertical;Landroidx/compose/runtime/Composer;IIII)V", "cursorBrush", "Landroidx/compose/ui/graphics/Brush;", ViewProps.LINE_HEIGHT, ViewProps.LETTER_SPACING, "textColor", "content", "Lcom/composeunstyled/TextFieldScope;", "Lkotlin/ExtensionFunctionType;", "TextField-PNcJ320", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Brush;Landroidx/compose/ui/text/TextStyle;IJJJLandroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;ZIILandroidx/compose/foundation/text/KeyboardActions;Landroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/ui/text/input/VisualTransformation;Landroidx/compose/foundation/interaction/MutableInteractionSource;JLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;IIII)V", "TextInput", "label", "leading", "trailing", "TextInput-pfExLkk", "(Lcom/composeunstyled/TextFieldScope;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/Shape;JLandroidx/compose/foundation/layout/PaddingValues;JLjava/lang/String;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/Alignment$Vertical;Landroidx/compose/runtime/Composer;III)V", "core_release", "wasEditable", "textRange", "Landroidx/compose/ui/text/TextRange;", "isFocusedOnIcon", "textFieldValue", "Landroidx/compose/ui/text/input/TextFieldValue;"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class TextFieldKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TextField_PNcJ320$lambda$26(String str, Function1 function1, Modifier modifier, boolean z, Brush brush, TextStyle textStyle, int i, long j, long j2, long j3, FontWeight fontWeight, FontFamily fontFamily, boolean z2, int i2, int i3, KeyboardActions keyboardActions, KeyboardOptions keyboardOptions, VisualTransformation visualTransformation, MutableInteractionSource mutableInteractionSource, long j4, Function3 function3, int i4, int i5, int i6, int i7, Composer composer, int i8) {
        m9911TextFieldPNcJ320(str, function1, modifier, z, brush, textStyle, i, j, j2, j3, fontWeight, fontFamily, z2, i2, i3, keyboardActions, keyboardOptions, visualTransformation, mutableInteractionSource, j4, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i4 | 1), RecomposeScopeImplKt.updateChangedFlags(i5), RecomposeScopeImplKt.updateChangedFlags(i6), i7);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TextField_RM0IcR4$lambda$18(String str, Function1 function1, boolean z, Modifier modifier, PaddingValues paddingValues, Function2 function2, Function2 function22, String str2, long j, long j2, long j3, float f, long j4, Shape shape, TextStyle textStyle, int i, long j5, FontWeight fontWeight, FontFamily fontFamily, boolean z2, int i2, int i3, KeyboardOptions keyboardOptions, KeyboardActions keyboardActions, MutableInteractionSource mutableInteractionSource, float f2, VisualTransformation visualTransformation, Alignment.Vertical vertical, int i4, int i5, int i6, int i7, Composer composer, int i8) {
        m9912TextFieldRM0IcR4(str, function1, z, modifier, paddingValues, function2, function22, str2, j, j2, j3, f, j4, shape, textStyle, i, j5, fontWeight, fontFamily, z2, i2, i3, keyboardOptions, keyboardActions, mutableInteractionSource, f2, visualTransformation, vertical, composer, RecomposeScopeImplKt.updateChangedFlags(i4 | 1), RecomposeScopeImplKt.updateChangedFlags(i5), RecomposeScopeImplKt.updateChangedFlags(i6), i7);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TextInput_pfExLkk$lambda$31(TextFieldScope textFieldScope, Modifier modifier, Shape shape, long j, PaddingValues paddingValues, long j2, String str, Function2 function2, Function2 function22, Function2 function23, Alignment.Vertical vertical, int i, int i2, int i3, Composer composer, int i4) {
        m9913TextInputpfExLkk(textFieldScope, modifier, shape, j, paddingValues, j2, str, function2, function22, function23, vertical, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0376  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0395  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x03e3  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x0451  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x0453  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x0456  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x045d  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x0464  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x0467  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x046a  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x046d  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x0472  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x0492  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x0498  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x04be  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x04c4  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x04cb  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x04cf  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x04d5  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x04d9  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x04e0  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x04e4  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x04e9  */
    /* JADX WARN: Removed duplicated region for block: B:365:0x04ef  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x050e  */
    /* JADX WARN: Removed duplicated region for block: B:369:0x0518  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x0526  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x052a  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x0531  */
    /* JADX WARN: Removed duplicated region for block: B:375:0x0535  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x0537  */
    /* JADX WARN: Removed duplicated region for block: B:378:0x053b  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x053e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x0542  */
    /* JADX WARN: Removed duplicated region for block: B:382:0x0545  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x0549  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x054c  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x0554  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x055f  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x0563  */
    /* JADX WARN: Removed duplicated region for block: B:395:0x056a  */
    /* JADX WARN: Removed duplicated region for block: B:397:0x056e  */
    /* JADX WARN: Removed duplicated region for block: B:398:0x0575  */
    /* JADX WARN: Removed duplicated region for block: B:400:0x0579  */
    /* JADX WARN: Removed duplicated region for block: B:401:0x057c  */
    /* JADX WARN: Removed duplicated region for block: B:404:0x0582  */
    /* JADX WARN: Removed duplicated region for block: B:405:0x058a  */
    /* JADX WARN: Removed duplicated region for block: B:407:0x058e  */
    /* JADX WARN: Removed duplicated region for block: B:408:0x0595  */
    /* JADX WARN: Removed duplicated region for block: B:410:0x0599  */
    /* JADX WARN: Removed duplicated region for block: B:411:0x05a0  */
    /* JADX WARN: Removed duplicated region for block: B:415:0x05bc  */
    /* JADX WARN: Removed duplicated region for block: B:418:0x0615  */
    /* JADX WARN: Removed duplicated region for block: B:421:0x0639  */
    /* JADX WARN: Removed duplicated region for block: B:422:0x0655  */
    /* JADX WARN: Removed duplicated region for block: B:425:0x066e  */
    /* JADX WARN: Removed duplicated region for block: B:426:0x067e  */
    /* JADX WARN: Removed duplicated region for block: B:429:0x0697  */
    /* JADX WARN: Removed duplicated region for block: B:430:0x0699  */
    /* JADX WARN: Removed duplicated region for block: B:433:0x06a2  */
    /* JADX WARN: Removed duplicated region for block: B:434:0x06a4  */
    /* JADX WARN: Removed duplicated region for block: B:437:0x06b0  */
    /* JADX WARN: Removed duplicated region for block: B:441:0x06c3  */
    /* JADX WARN: Removed duplicated region for block: B:445:0x06f2  */
    /* JADX WARN: Removed duplicated region for block: B:463:0x0805  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:499:0x09f8  */
    /* JADX WARN: Removed duplicated region for block: B:503:0x0a2d  */
    /* JADX WARN: Removed duplicated region for block: B:506:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0128  */
    @Deprecated(message = "Use the overload of TextField that provides slots for better styling capabilities")
    /* JADX INFO: renamed from: TextField-RM0IcR4, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m9912TextFieldRM0IcR4(final String value, final Function1<? super String, Unit> onValueChange, boolean z, Modifier modifier, PaddingValues paddingValues, Function2<? super Composer, ? super Integer, Unit> function2, Function2<? super Composer, ? super Integer, Unit> function22, String str, long j, long j2, long j3, float f, long j4, Shape shape, TextStyle textStyle, int i, long j5, FontWeight fontWeight, FontFamily fontFamily, boolean z2, int i2, int i3, KeyboardOptions keyboardOptions, KeyboardActions keyboardActions, MutableInteractionSource mutableInteractionSource, float f2, VisualTransformation visualTransformation, Alignment.Vertical vertical, Composer composer, final int i4, final int i5, final int i6, final int i7) {
        int i8;
        boolean z3;
        int i9;
        Modifier modifier2;
        int i10;
        PaddingValues noPadding;
        int i11;
        Function2<? super Composer, ? super Integer, Unit> function23;
        int i12;
        Function2<? super Composer, ? super Integer, Unit> function24;
        int i13;
        String str2;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        int i34;
        int i35;
        int i36;
        int i37;
        int i38;
        long jM5186unboximpl;
        long j6;
        long jM5175copywmQWz5c$default;
        long jM5212getUnspecified0d7_KjU;
        float fM7925constructorimpl;
        long jM5212getUnspecified0d7_KjU2;
        Shape rectangleShape;
        String str3;
        TextStyle textStyle2;
        int iM7787getUnspecifiede0LSkKk;
        long jM8130getUnspecifiedXSAIIZE;
        FontFamily fontFamily2;
        final boolean z4;
        int i39;
        int i40;
        KeyboardOptions keyboardOptions2;
        KeyboardActions keyboardActions2;
        MutableInteractionSource mutableInteractionSource2;
        VisualTransformation none;
        Alignment.Vertical centerVertically;
        long j7;
        int i41;
        float f3;
        FontWeight fontWeight2;
        int i42;
        TextStyle textStyle3;
        int i43;
        int i44;
        Composer composer2;
        Object objRememberedValue;
        Object objRememberedValue2;
        MutableState mutableState;
        Object objRememberedValue3;
        MutableState mutableState2;
        boolean z5;
        TextStyle textStyle4;
        final String str4;
        final MutableState mutableState3;
        int i45;
        TextFieldKt$TextField$1$1 textFieldKt$TextField$1$1;
        String str5;
        FontWeight fontWeight3;
        Function2<? super Composer, ? super Integer, Unit> function25;
        boolean z6;
        float f4;
        Alignment.Vertical vertical2;
        long j8;
        Shape shape2;
        long j9;
        MutableInteractionSource mutableInteractionSource3;
        long j10;
        Function2<? super Composer, ? super Integer, Unit> function26;
        final FontWeight fontWeight4;
        final Alignment.Vertical vertical3;
        final Modifier modifier3;
        final PaddingValues paddingValues2;
        float f5;
        final long j11;
        final MutableInteractionSource mutableInteractionSource4;
        final VisualTransformation visualTransformation2;
        final KeyboardActions keyboardActions3;
        final FontFamily fontFamily3;
        final int i46;
        final long j12;
        final int i47;
        final KeyboardOptions keyboardOptions3;
        final TextStyle textStyle5;
        final int i48;
        final String str6;
        final float f6;
        final Shape shape3;
        final long j13;
        final long j14;
        final long j15;
        final Function2<? super Composer, ? super Integer, Unit> function27;
        final Function2<? super Composer, ? super Integer, Unit> function28;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(onValueChange, "onValueChange");
        Composer composerStartRestartGroup = composer.startRestartGroup(1028492947);
        if ((i7 & 1) != 0) {
            i8 = i4 | 6;
        } else if ((i4 & 6) == 0) {
            i8 = (composerStartRestartGroup.changed(value) ? 4 : 2) | i4;
        } else {
            i8 = i4;
        }
        if ((i7 & 2) != 0) {
            i8 |= 48;
        } else if ((i4 & 48) == 0) {
            i8 |= composerStartRestartGroup.changedInstance(onValueChange) ? 32 : 16;
        }
        int i49 = i7 & 4;
        if (i49 != 0) {
            i8 |= 384;
        } else {
            if ((i4 & 384) == 0) {
                z3 = z;
                i8 |= composerStartRestartGroup.changed(z3) ? 256 : 128;
            }
            i9 = i7 & 8;
            if (i9 == 0) {
                i8 |= 3072;
            } else {
                if ((i4 & 3072) == 0) {
                    modifier2 = modifier;
                    i8 |= composerStartRestartGroup.changed(modifier2) ? 2048 : 1024;
                }
                i10 = i7 & 16;
                if (i10 != 0) {
                    i8 |= 24576;
                } else {
                    if ((i4 & 24576) == 0) {
                        noPadding = paddingValues;
                        i8 |= composerStartRestartGroup.changed(noPadding) ? 16384 : 8192;
                    }
                    i11 = i7 & 32;
                    if (i11 == 0) {
                        i8 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                        function23 = function2;
                    } else {
                        function23 = function2;
                        if ((i4 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                            i8 |= composerStartRestartGroup.changedInstance(function23) ? 131072 : 65536;
                        }
                    }
                    i12 = i7 & 64;
                    if (i12 == 0) {
                        i8 |= 1572864;
                        function24 = function22;
                    } else {
                        function24 = function22;
                        if ((i4 & 1572864) == 0) {
                            i8 |= composerStartRestartGroup.changedInstance(function24) ? 1048576 : 524288;
                        }
                    }
                    i13 = i7 & 128;
                    if (i13 == 0) {
                        i8 |= 12582912;
                        str2 = str;
                    } else {
                        str2 = str;
                        if ((i4 & 12582912) == 0) {
                            i8 |= composerStartRestartGroup.changed(str2) ? 8388608 : 4194304;
                        }
                    }
                    if ((i4 & 100663296) == 0) {
                        i8 |= ((i7 & 256) == 0 && composerStartRestartGroup.changed(j)) ? 67108864 : 33554432;
                    }
                    if ((i4 & C.ENCODING_PCM_32BIT) == 0) {
                        i8 |= ((i7 & 512) == 0 && composerStartRestartGroup.changed(j2)) ? 536870912 : 268435456;
                    }
                    i14 = i7 & 1024;
                    if (i14 == 0) {
                        i15 = i14;
                        i16 = i5 | 6;
                    } else {
                        i15 = i14;
                        if ((i5 & 6) == 0) {
                            i16 = i5 | (composerStartRestartGroup.changed(j3) ? 4 : 2);
                        } else {
                            i16 = i5;
                        }
                    }
                    i17 = i7 & 2048;
                    if (i17 == 0) {
                        i16 |= 48;
                    } else {
                        if ((i5 & 48) == 0) {
                            i16 |= composerStartRestartGroup.changed(f) ? 32 : 16;
                        }
                        int i50 = i16;
                        i18 = i7 & 4096;
                        if (i18 != 0) {
                            i20 = i50 | 384;
                            i19 = i18;
                        } else {
                            int i51 = i50;
                            i19 = i18;
                            if ((i5 & 384) == 0) {
                                i51 |= composerStartRestartGroup.changed(j4) ? 256 : 128;
                            }
                            i20 = i51;
                        }
                        i21 = i7 & 8192;
                        if (i21 != 0) {
                            i22 = i20 | 3072;
                        } else {
                            i22 = i20;
                            if ((i5 & 3072) == 0) {
                                i22 |= composerStartRestartGroup.changed(shape) ? 2048 : 1024;
                            }
                            if ((i5 & 24576) == 0) {
                                i22 |= ((i7 & 16384) == 0 && composerStartRestartGroup.changed(textStyle)) ? 16384 : 8192;
                            }
                            if ((i5 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                                i22 |= ((i7 & 32768) == 0 && composerStartRestartGroup.changed(i)) ? 131072 : 65536;
                            }
                            i23 = i7 & 65536;
                            if (i23 == 0) {
                                i22 |= 1572864;
                            } else {
                                if ((i5 & 1572864) == 0) {
                                    i24 = i21;
                                    i22 |= composerStartRestartGroup.changed(j5) ? 1048576 : 524288;
                                }
                                i25 = i7 & 131072;
                                if (i25 != 0) {
                                    i22 |= 12582912;
                                } else if ((i5 & 12582912) == 0) {
                                    i22 |= composerStartRestartGroup.changed(fontWeight) ? 8388608 : 4194304;
                                }
                                i26 = 262144 & i7;
                                if (i26 != 0) {
                                    i22 |= 100663296;
                                } else if ((i5 & 100663296) == 0) {
                                    i22 |= composerStartRestartGroup.changed(fontFamily) ? 67108864 : 33554432;
                                }
                                i27 = i7 & 524288;
                                if (i27 != 0) {
                                    i22 |= C.ENCODING_PCM_32BIT;
                                } else if ((i5 & C.ENCODING_PCM_32BIT) == 0) {
                                    i22 |= composerStartRestartGroup.changed(z2) ? 536870912 : 268435456;
                                }
                                i28 = i7 & 1048576;
                                if (i28 != 0) {
                                    i29 = i6 | 6;
                                } else if ((i6 & 6) == 0) {
                                    i29 = i6 | (composerStartRestartGroup.changed(i2) ? 4 : 2);
                                } else {
                                    i29 = i6;
                                }
                                if ((i6 & 48) == 0) {
                                    i29 |= ((i7 & 2097152) == 0 && composerStartRestartGroup.changed(i3)) ? 32 : 16;
                                }
                                int i52 = i29;
                                i30 = i7 & 4194304;
                                if (i30 != 0) {
                                    i31 = i52 | 384;
                                } else if ((i6 & 384) == 0) {
                                    i31 = i52 | (composerStartRestartGroup.changed(keyboardOptions) ? 256 : 128);
                                } else {
                                    i31 = i52;
                                }
                                i32 = i7 & 8388608;
                                if (i32 != 0) {
                                    i33 = i31 | 3072;
                                } else {
                                    int i53 = i31;
                                    if ((i6 & 3072) == 0) {
                                        i33 = i53 | (composerStartRestartGroup.changed(keyboardActions) ? 2048 : 1024);
                                    } else {
                                        i33 = i53;
                                    }
                                }
                                i34 = i7 & 16777216;
                                if (i34 == 0) {
                                    i35 = i33;
                                    if ((i6 & 24576) == 0) {
                                        i35 |= composerStartRestartGroup.changed(mutableInteractionSource) ? 16384 : 8192;
                                    }
                                    i36 = i7 & 33554432;
                                    if (i36 == 0) {
                                        i35 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                                    } else if ((i6 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                                        i35 |= composerStartRestartGroup.changed(f2) ? 131072 : 65536;
                                    }
                                    i37 = i7 & 67108864;
                                    if (i37 == 0) {
                                        i35 |= 1572864;
                                    } else if ((i6 & 1572864) == 0) {
                                        i35 |= composerStartRestartGroup.changed(visualTransformation) ? 1048576 : 524288;
                                    }
                                    i38 = i7 & 134217728;
                                    if (i38 == 0) {
                                        i35 |= 12582912;
                                    } else if ((i6 & 12582912) == 0) {
                                        i35 |= composerStartRestartGroup.changed(vertical) ? 8388608 : 4194304;
                                    }
                                    if ((i8 & 306783379) == 306783378 || (i22 & 306783379) != 306783378 || (i35 & 4793491) != 4793490 || !composerStartRestartGroup.getSkipping()) {
                                        composerStartRestartGroup.startDefaults();
                                        if ((i4 & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                                            if (i49 != 0) {
                                                z3 = true;
                                            }
                                            if (i9 != 0) {
                                                modifier2 = Modifier.INSTANCE;
                                            }
                                            if (i10 != 0) {
                                                noPadding = UtilsKt.getNoPadding();
                                            }
                                            if (i11 != 0) {
                                                function23 = null;
                                            }
                                            if (i12 != 0) {
                                                function24 = null;
                                            }
                                            String str7 = i13 == 0 ? "" : str2;
                                            if ((i7 & 256) == 0) {
                                                ProvidableCompositionLocal<Color> localContentColor = UtilsKt.getLocalContentColor();
                                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                                                Object objConsume = composerStartRestartGroup.consume(localContentColor);
                                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                                jM5186unboximpl = ((Color) objConsume).m5186unboximpl();
                                                i8 &= -234881025;
                                            } else {
                                                jM5186unboximpl = j;
                                            }
                                            if ((i7 & 512) == 0) {
                                                long j16 = jM5186unboximpl;
                                                jM5175copywmQWz5c$default = Color.m5175copywmQWz5c$default(j16, 0.66f, 0.0f, 0.0f, 0.0f, 14, null);
                                                j6 = j16;
                                                i8 &= -1879048193;
                                            } else {
                                                j6 = jM5186unboximpl;
                                                jM5175copywmQWz5c$default = j2;
                                            }
                                            jM5212getUnspecified0d7_KjU = i15 == 0 ? Color.INSTANCE.m5212getUnspecified0d7_KjU() : j3;
                                            fM7925constructorimpl = i17 == 0 ? Dp.m7925constructorimpl(1) : f;
                                            jM5212getUnspecified0d7_KjU2 = i19 == 0 ? Color.INSTANCE.m5212getUnspecified0d7_KjU() : j4;
                                            rectangleShape = i24 == 0 ? RectangleShapeKt.getRectangleShape() : shape;
                                            if ((i7 & 16384) == 0) {
                                                ProvidableCompositionLocal<TextStyle> localTextStyle = UtilsKt.getLocalTextStyle();
                                                str3 = str7;
                                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                                                Object objConsume2 = composerStartRestartGroup.consume(localTextStyle);
                                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                                textStyle2 = (TextStyle) objConsume2;
                                                i22 &= -57345;
                                            } else {
                                                str3 = str7;
                                                textStyle2 = textStyle;
                                            }
                                            if ((32768 & i7) == 0) {
                                                iM7787getUnspecifiede0LSkKk = TextAlign.INSTANCE.m7787getUnspecifiede0LSkKk();
                                                i22 &= -458753;
                                            } else {
                                                iM7787getUnspecifiede0LSkKk = i;
                                            }
                                            jM8130getUnspecifiedXSAIIZE = i23 == 0 ? TextUnit.INSTANCE.m8130getUnspecifiedXSAIIZE() : j5;
                                            FontWeight fontWeight5 = i25 == 0 ? null : fontWeight;
                                            fontFamily2 = i26 == 0 ? null : fontFamily;
                                            z4 = i27 == 0 ? false : z2;
                                            i39 = i28 == 0 ? 1 : i2;
                                            if ((i7 & 2097152) == 0) {
                                                i40 = z4 ? 1 : Integer.MAX_VALUE;
                                                i35 &= -113;
                                            } else {
                                                i40 = i3;
                                            }
                                            keyboardOptions2 = i30 == 0 ? KeyboardOptions.INSTANCE.getDefault() : keyboardOptions;
                                            keyboardActions2 = i32 == 0 ? KeyboardActions.INSTANCE.getDefault() : keyboardActions;
                                            mutableInteractionSource2 = i34 == 0 ? null : mutableInteractionSource;
                                            TextStyle textStyle6 = textStyle2;
                                            float fM7925constructorimpl2 = i36 == 0 ? Dp.m7925constructorimpl(8) : f2;
                                            none = i37 == 0 ? VisualTransformation.INSTANCE.getNone() : visualTransformation;
                                            centerVertically = i38 == 0 ? Alignment.INSTANCE.getCenterVertically() : vertical;
                                            j7 = jM5175copywmQWz5c$default;
                                            i41 = i35;
                                            str2 = str3;
                                            f3 = fM7925constructorimpl2;
                                            fontWeight2 = fontWeight5;
                                            i42 = i8;
                                            textStyle3 = textStyle6;
                                            i43 = iM7787getUnspecifiede0LSkKk;
                                            i44 = i22;
                                        } else {
                                            composerStartRestartGroup.skipToGroupEnd();
                                            if ((i7 & 256) != 0) {
                                                i8 &= -234881025;
                                            }
                                            if ((i7 & 512) != 0) {
                                                i8 &= -1879048193;
                                            }
                                            if ((i7 & 16384) != 0) {
                                                i22 &= -57345;
                                            }
                                            if ((32768 & i7) != 0) {
                                                i22 &= -458753;
                                            }
                                            if ((2097152 & i7) != 0) {
                                                i35 &= -113;
                                            }
                                            j6 = j;
                                            jM5212getUnspecified0d7_KjU = j3;
                                            fM7925constructorimpl = f;
                                            jM5212getUnspecified0d7_KjU2 = j4;
                                            rectangleShape = shape;
                                            textStyle3 = textStyle;
                                            jM8130getUnspecifiedXSAIIZE = j5;
                                            fontWeight2 = fontWeight;
                                            fontFamily2 = fontFamily;
                                            z4 = z2;
                                            i39 = i2;
                                            i40 = i3;
                                            keyboardOptions2 = keyboardOptions;
                                            keyboardActions2 = keyboardActions;
                                            mutableInteractionSource2 = mutableInteractionSource;
                                            none = visualTransformation;
                                            centerVertically = vertical;
                                            i42 = i8;
                                            i41 = i35;
                                            i44 = i22;
                                            j7 = j2;
                                            i43 = i;
                                            f3 = f2;
                                        }
                                        composerStartRestartGroup.endDefaults();
                                        TextStyle textStyle7 = textStyle3;
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(1028492947, i42, i44, "com.composeunstyled.TextField (TextField.kt:115)");
                                        }
                                        int i54 = i42 >> 15;
                                        int i55 = i44;
                                        int i56 = i55 >> 9;
                                        TextStyle textStyleM9922mergeThemedUwpzLow = TextKt.m9922mergeThemedUwpzLow(textStyle7, i43, jM8130getUnspecifiedXSAIIZE, j6, fontWeight2, fontFamily2, 0L, 0L, composerStartRestartGroup, (i54 & 7168) | ((i44 >> 12) & 1022) | (i56 & 57344) | (i56 & 458752), 96);
                                        composer2 = composerStartRestartGroup;
                                        composer2.startReplaceGroup(1849434622);
                                        objRememberedValue = composer2.rememberedValue();
                                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                            objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(z3), null, 2, null);
                                            composer2.updateRememberedValue(objRememberedValue);
                                        }
                                        MutableState mutableState4 = (MutableState) objRememberedValue;
                                        composer2.endReplaceGroup();
                                        composer2.startReplaceGroup(1849434622);
                                        objRememberedValue2 = composer2.rememberedValue();
                                        if (objRememberedValue2 != Composer.INSTANCE.getEmpty()) {
                                            mutableState = mutableState4;
                                            objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(TextRange.m7340boximpl(TextRangeKt.TextRange(value.length(), value.length())), null, 2, null);
                                            composer2.updateRememberedValue(objRememberedValue2);
                                        } else {
                                            mutableState = mutableState4;
                                        }
                                        MutableState mutableState5 = (MutableState) objRememberedValue2;
                                        composer2.endReplaceGroup();
                                        composer2.startReplaceGroup(1849434622);
                                        objRememberedValue3 = composer2.rememberedValue();
                                        if (objRememberedValue3 != Composer.INSTANCE.getEmpty()) {
                                            mutableState2 = mutableState5;
                                            objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                                            composer2.updateRememberedValue(objRememberedValue3);
                                        } else {
                                            mutableState2 = mutableState5;
                                        }
                                        final MutableState mutableState6 = (MutableState) objRememberedValue3;
                                        composer2.endReplaceGroup();
                                        Boolean boolValueOf = Boolean.valueOf(z3);
                                        composer2.startReplaceGroup(-1224400529);
                                        int i57 = i42;
                                        int i58 = i57 & 14;
                                        z5 = ((i42 & 896) != 256) | (i58 != 4);
                                        Object objRememberedValue4 = composer2.rememberedValue();
                                        if (z5) {
                                            textStyle4 = textStyle7;
                                            if (objRememberedValue4 != Composer.INSTANCE.getEmpty()) {
                                                mutableState3 = mutableState2;
                                                i45 = i43;
                                                textFieldKt$TextField$1$1 = objRememberedValue4;
                                                str4 = value;
                                            }
                                            composer2.endReplaceGroup();
                                            Function2<? super Composer, ? super Integer, Unit> function29 = function24;
                                            EffectsKt.LaunchedEffect(boolValueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) textFieldKt$TextField$1$1, composer2, (i57 >> 6) & 14);
                                            if (z3) {
                                                composer2.startReplaceGroup(-461192129);
                                                composer2.startReplaceGroup(-1633490746);
                                                boolean z7 = i58 == 4;
                                                Object objRememberedValue5 = composer2.rememberedValue();
                                                if (z7 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                                                    objRememberedValue5 = new Function0() { // from class: com.composeunstyled.TextFieldKt$$ExternalSyntheticLambda2
                                                        @Override // kotlin.jvm.functions.Function0
                                                        public final Object invoke() {
                                                            return TextFieldKt.TextField_RM0IcR4$lambda$11$lambda$10(str4, mutableState3);
                                                        }
                                                    };
                                                    composer2.updateRememberedValue(objRememberedValue5);
                                                }
                                                composer2.endReplaceGroup();
                                                TextFieldValue textFieldValueTextField_RM0IcR4$lambda$12 = TextField_RM0IcR4$lambda$12(SnapshotStateKt.derivedStateOf((Function0) objRememberedValue5));
                                                composer2.startReplaceGroup(-1746271574);
                                                boolean z8 = (i57 & 112) == 32;
                                                Object objRememberedValue6 = composer2.rememberedValue();
                                                if (z8 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                                                    objRememberedValue6 = new Function1() { // from class: com.composeunstyled.TextFieldKt$$ExternalSyntheticLambda3
                                                        @Override // kotlin.jvm.functions.Function1
                                                        public final Object invoke(Object obj) {
                                                            return TextFieldKt.TextField_RM0IcR4$lambda$14$lambda$13(onValueChange, mutableState6, mutableState3, (TextFieldValue) obj);
                                                        }
                                                    };
                                                    composer2.updateRememberedValue(objRememberedValue6);
                                                }
                                                composer2.endReplaceGroup();
                                                String str8 = str2;
                                                Function2<? super Composer, ? super Integer, Unit> function210 = function23;
                                                Shape shape4 = rectangleShape;
                                                float f7 = f3;
                                                Alignment.Vertical vertical4 = centerVertically;
                                                long j17 = jM5212getUnspecified0d7_KjU2;
                                                long j18 = jM5212getUnspecified0d7_KjU;
                                                TextFieldKt$TextField$3 textFieldKt$TextField$3 = new TextFieldKt$TextField$3(f7, vertical4, fM7925constructorimpl, j17, shape4, j18, z3, noPadding, function210, function29, mutableState6, str4, textStyleM9922mergeThemedUwpzLow, str8, i39, i40);
                                                f4 = f7;
                                                vertical2 = vertical4;
                                                j8 = j17;
                                                function25 = function210;
                                                str5 = str8;
                                                fontWeight3 = fontWeight2;
                                                Modifier modifier4 = modifier2;
                                                z6 = z3;
                                                int i59 = i41 << 12;
                                                MutableInteractionSource mutableInteractionSource5 = mutableInteractionSource2;
                                                BasicTextFieldKt.BasicTextField(textFieldValueTextField_RM0IcR4$lambda$12, (Function1<? super TextFieldValue, Unit>) objRememberedValue6, modifier4, false, false, textStyleM9922mergeThemedUwpzLow, keyboardOptions2, keyboardActions2, z4, i40, i39, none, (Function1<? super TextLayoutResult, Unit>) null, mutableInteractionSource5, (Brush) null, (Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(-1016516949, true, textFieldKt$TextField$3, composer2, 54), composer2, ((i57 >> 3) & 896) | (3670016 & i59) | (i59 & 29360128) | (234881024 & (i55 >> 3)) | ((i41 << 24) & 1879048192), (i41 & 14) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE | ((i41 >> 15) & 112) | ((i41 >> 3) & 7168), AccountTransferStatusCodes.SESSION_INACTIVE);
                                                modifier2 = modifier4;
                                                composer2.endReplaceGroup();
                                                mutableInteractionSource3 = mutableInteractionSource5;
                                                shape2 = shape4;
                                                j9 = j18;
                                                function26 = function29;
                                                j10 = j7;
                                            } else {
                                                str5 = str2;
                                                fontWeight3 = fontWeight2;
                                                function25 = function23;
                                                z6 = z3;
                                                Shape shape5 = rectangleShape;
                                                MutableInteractionSource mutableInteractionSource6 = mutableInteractionSource2;
                                                f4 = f3;
                                                vertical2 = centerVertically;
                                                j8 = jM5212getUnspecified0d7_KjU2;
                                                long j19 = jM5212getUnspecified0d7_KjU;
                                                composer2.startReplaceGroup(-458831014);
                                                List listCreateListBuilder = CollectionsKt.createListBuilder();
                                                if (!Float.isNaN(fM7925constructorimpl) && Dp.m7924compareTo0680j_4(fM7925constructorimpl, Dp.m7925constructorimpl(0)) > 0 && j8 != 16) {
                                                    listCreateListBuilder.add(BorderKt.m605borderxT4_qwU(Modifier.INSTANCE, fM7925constructorimpl, j8, shape5));
                                                }
                                                listCreateListBuilder.add(BackgroundKt.m592backgroundbw27NRU(Modifier.INSTANCE, j19, shape5));
                                                List listBuild = CollectionsKt.build(listCreateListBuilder);
                                                Modifier.Companion companion = Modifier.INSTANCE;
                                                Intrinsics.checkNotNull(companion, "null cannot be cast to non-null type androidx.compose.ui.Modifier");
                                                Modifier.Companion companionThen = companion;
                                                Iterator it = listBuild.iterator();
                                                while (it.hasNext()) {
                                                    companionThen = companionThen.then((Modifier) it.next());
                                                }
                                                shape2 = shape5;
                                                j9 = j19;
                                                Modifier modifierThen = modifier2.then(PaddingKt.padding(FocusableKt.focusable$default(SizeKt.m1227widthInVpY3zN4$default(companionThen, Dp.m7925constructorimpl(2), 0.0f, 2, null), false, mutableInteractionSource6, 1, null), noPadding));
                                                Arrangement.HorizontalOrVertical horizontalOrVerticalM1027spacedBy0680j_4 = Arrangement.INSTANCE.m1027spacedBy0680j_4(f4);
                                                ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)99@5124L58,100@5187L130:Row.kt#2w3rfo");
                                                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM1027spacedBy0680j_4, vertical2, composer2, (((i41 >> 15) & 896) >> 3) & 112);
                                                ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                                                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                                CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                                                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierThen);
                                                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                                                mutableInteractionSource3 = mutableInteractionSource6;
                                                ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                                                if (!(composer2.getApplier() instanceof Applier)) {
                                                    ComposablesKt.invalidApplier();
                                                }
                                                composer2.startReusableNode();
                                                if (composer2.getInserting()) {
                                                    composer2.createNode(constructor);
                                                } else {
                                                    composer2.useNode();
                                                }
                                                Composer composerM4495constructorimpl = Updater.m4495constructorimpl(composer2);
                                                Updater.m4502setimpl(composerM4495constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                                Updater.m4502setimpl(composerM4495constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                                if (composerM4495constructorimpl.getInserting() || !Intrinsics.areEqual(composerM4495constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                                    composerM4495constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                                    composerM4495constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                                }
                                                Updater.m4502setimpl(composerM4495constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                                                ComposerKt.sourceInformationMarkerStart(composer2, -407735110, "C101@5232L9:Row.kt#2w3rfo");
                                                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                                                composer2.startReplaceGroup(876317921);
                                                if (function25 != null) {
                                                    function25.invoke(composer2, Integer.valueOf(i54 & 14));
                                                }
                                                composer2.endReplaceGroup();
                                                String str9 = value;
                                                if (StringsKt.isBlank(str9)) {
                                                    str9 = str5;
                                                }
                                                long j20 = j7;
                                                TextKt.m9920Text4CEPv18(str9, RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), textStyleM9922mergeThemedUwpzLow, 0, 0L, 0L, 0L, null, j20, null, false, i39, i40, 0, composer2, (i57 >> 3) & 234881024, (i41 << 3) & 1008, 9976);
                                                j10 = j20;
                                                composer2.startReplaceGroup(876329795);
                                                if (function29 != null) {
                                                    function26 = function29;
                                                    function26.invoke(composer2, Integer.valueOf((i57 >> 18) & 14));
                                                } else {
                                                    function26 = function29;
                                                }
                                                composer2.endReplaceGroup();
                                                ComposerKt.sourceInformationMarkerEnd(composer2);
                                                composer2.endNode();
                                                ComposerKt.sourceInformationMarkerEnd(composer2);
                                                ComposerKt.sourceInformationMarkerEnd(composer2);
                                                ComposerKt.sourceInformationMarkerEnd(composer2);
                                                composer2.endReplaceGroup();
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                            fontWeight4 = fontWeight3;
                                            z3 = z6;
                                            vertical3 = vertical2;
                                            modifier3 = modifier2;
                                            paddingValues2 = noPadding;
                                            f5 = fM7925constructorimpl;
                                            j11 = j9;
                                            mutableInteractionSource4 = mutableInteractionSource3;
                                            visualTransformation2 = none;
                                            keyboardActions3 = keyboardActions2;
                                            fontFamily3 = fontFamily2;
                                            i46 = i39;
                                            j12 = jM8130getUnspecifiedXSAIIZE;
                                            i47 = i40;
                                            keyboardOptions3 = keyboardOptions2;
                                            textStyle5 = textStyle4;
                                            i48 = i45;
                                            str6 = str5;
                                            f6 = f4;
                                            shape3 = shape2;
                                            j13 = j8;
                                            j14 = j10;
                                            j15 = j6;
                                            function27 = function26;
                                            function28 = function25;
                                        } else {
                                            textStyle4 = textStyle7;
                                        }
                                        str4 = value;
                                        mutableState3 = mutableState2;
                                        i45 = i43;
                                        textFieldKt$TextField$1$1 = new TextFieldKt$TextField$1$1(z3, value, mutableState, mutableState2, null);
                                        composer2.updateRememberedValue(textFieldKt$TextField$1$1);
                                        composer2.endReplaceGroup();
                                        Function2<? super Composer, ? super Integer, Unit> function292 = function24;
                                        EffectsKt.LaunchedEffect(boolValueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) textFieldKt$TextField$1$1, composer2, (i57 >> 6) & 14);
                                        if (z3) {
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                        }
                                        fontWeight4 = fontWeight3;
                                        z3 = z6;
                                        vertical3 = vertical2;
                                        modifier3 = modifier2;
                                        paddingValues2 = noPadding;
                                        f5 = fM7925constructorimpl;
                                        j11 = j9;
                                        mutableInteractionSource4 = mutableInteractionSource3;
                                        visualTransformation2 = none;
                                        keyboardActions3 = keyboardActions2;
                                        fontFamily3 = fontFamily2;
                                        i46 = i39;
                                        j12 = jM8130getUnspecifiedXSAIIZE;
                                        i47 = i40;
                                        keyboardOptions3 = keyboardOptions2;
                                        textStyle5 = textStyle4;
                                        i48 = i45;
                                        str6 = str5;
                                        f6 = f4;
                                        shape3 = shape2;
                                        j13 = j8;
                                        j14 = j10;
                                        j15 = j6;
                                        function27 = function26;
                                        function28 = function25;
                                    } else {
                                        composerStartRestartGroup.skipToGroupEnd();
                                        f5 = f;
                                        j13 = j4;
                                        shape3 = shape;
                                        textStyle5 = textStyle;
                                        i48 = i;
                                        j12 = j5;
                                        fontWeight4 = fontWeight;
                                        fontFamily3 = fontFamily;
                                        z4 = z2;
                                        i46 = i2;
                                        i47 = i3;
                                        keyboardOptions3 = keyboardOptions;
                                        keyboardActions3 = keyboardActions;
                                        mutableInteractionSource4 = mutableInteractionSource;
                                        f6 = f2;
                                        visualTransformation2 = visualTransformation;
                                        vertical3 = vertical;
                                        composer2 = composerStartRestartGroup;
                                        function27 = function24;
                                        str6 = str2;
                                        modifier3 = modifier2;
                                        function28 = function23;
                                        paddingValues2 = noPadding;
                                        j15 = j;
                                        j14 = j2;
                                        j11 = j3;
                                    }
                                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                                    if (scopeUpdateScopeEndRestartGroup == null) {
                                        final boolean z9 = z3;
                                        final float f8 = f5;
                                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.composeunstyled.TextFieldKt$$ExternalSyntheticLambda4
                                            @Override // kotlin.jvm.functions.Function2
                                            public final Object invoke(Object obj, Object obj2) {
                                                return TextFieldKt.TextField_RM0IcR4$lambda$18(value, onValueChange, z9, modifier3, paddingValues2, function28, function27, str6, j15, j14, j11, f8, j13, shape3, textStyle5, i48, j12, fontWeight4, fontFamily3, z4, i46, i47, keyboardOptions3, keyboardActions3, mutableInteractionSource4, f6, visualTransformation2, vertical3, i4, i5, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                                            }
                                        });
                                        return;
                                    }
                                    return;
                                }
                                i35 = i33 | 24576;
                                i36 = i7 & 33554432;
                                if (i36 == 0) {
                                }
                                i37 = i7 & 67108864;
                                if (i37 == 0) {
                                }
                                i38 = i7 & 134217728;
                                if (i38 == 0) {
                                }
                                if ((i8 & 306783379) == 306783378) {
                                    composerStartRestartGroup.startDefaults();
                                    if ((i4 & 1) != 0) {
                                        if (i49 != 0) {
                                        }
                                        if (i9 != 0) {
                                        }
                                        if (i10 != 0) {
                                        }
                                        if (i11 != 0) {
                                        }
                                        if (i12 != 0) {
                                        }
                                        if (i13 == 0) {
                                        }
                                        if ((i7 & 256) == 0) {
                                        }
                                        if ((i7 & 512) == 0) {
                                        }
                                        if (i15 == 0) {
                                        }
                                        if (i17 == 0) {
                                        }
                                        if (i19 == 0) {
                                        }
                                        if (i24 == 0) {
                                        }
                                        if ((i7 & 16384) == 0) {
                                        }
                                        if ((32768 & i7) == 0) {
                                        }
                                        if (i23 == 0) {
                                        }
                                        if (i25 == 0) {
                                        }
                                        if (i26 == 0) {
                                        }
                                        if (i27 == 0) {
                                        }
                                        if (i28 == 0) {
                                        }
                                        if ((i7 & 2097152) == 0) {
                                        }
                                        if (i30 == 0) {
                                        }
                                        if (i32 == 0) {
                                        }
                                        if (i34 == 0) {
                                        }
                                        TextStyle textStyle62 = textStyle2;
                                        if (i36 == 0) {
                                        }
                                        if (i37 == 0) {
                                        }
                                        if (i38 == 0) {
                                        }
                                        j7 = jM5175copywmQWz5c$default;
                                        i41 = i35;
                                        str2 = str3;
                                        f3 = fM7925constructorimpl2;
                                        fontWeight2 = fontWeight5;
                                        i42 = i8;
                                        textStyle3 = textStyle62;
                                        i43 = iM7787getUnspecifiede0LSkKk;
                                        i44 = i22;
                                        composerStartRestartGroup.endDefaults();
                                        TextStyle textStyle72 = textStyle3;
                                        if (ComposerKt.isTraceInProgress()) {
                                        }
                                        int i542 = i42 >> 15;
                                        int i552 = i44;
                                        int i562 = i552 >> 9;
                                        TextStyle textStyleM9922mergeThemedUwpzLow2 = TextKt.m9922mergeThemedUwpzLow(textStyle72, i43, jM8130getUnspecifiedXSAIIZE, j6, fontWeight2, fontFamily2, 0L, 0L, composerStartRestartGroup, (i542 & 7168) | ((i44 >> 12) & 1022) | (i562 & 57344) | (i562 & 458752), 96);
                                        composer2 = composerStartRestartGroup;
                                        composer2.startReplaceGroup(1849434622);
                                        objRememberedValue = composer2.rememberedValue();
                                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                        }
                                        MutableState mutableState42 = (MutableState) objRememberedValue;
                                        composer2.endReplaceGroup();
                                        composer2.startReplaceGroup(1849434622);
                                        objRememberedValue2 = composer2.rememberedValue();
                                        if (objRememberedValue2 != Composer.INSTANCE.getEmpty()) {
                                        }
                                        MutableState mutableState52 = (MutableState) objRememberedValue2;
                                        composer2.endReplaceGroup();
                                        composer2.startReplaceGroup(1849434622);
                                        objRememberedValue3 = composer2.rememberedValue();
                                        if (objRememberedValue3 != Composer.INSTANCE.getEmpty()) {
                                        }
                                        final MutableState mutableState62 = (MutableState) objRememberedValue3;
                                        composer2.endReplaceGroup();
                                        Boolean boolValueOf2 = Boolean.valueOf(z3);
                                        composer2.startReplaceGroup(-1224400529);
                                        int i572 = i42;
                                        int i582 = i572 & 14;
                                        z5 = ((i42 & 896) != 256) | (i582 != 4);
                                        Object objRememberedValue42 = composer2.rememberedValue();
                                        if (z5) {
                                        }
                                        str4 = value;
                                        mutableState3 = mutableState2;
                                        i45 = i43;
                                        textFieldKt$TextField$1$1 = new TextFieldKt$TextField$1$1(z3, value, mutableState, mutableState2, null);
                                        composer2.updateRememberedValue(textFieldKt$TextField$1$1);
                                        composer2.endReplaceGroup();
                                        Function2<? super Composer, ? super Integer, Unit> function2922 = function24;
                                        EffectsKt.LaunchedEffect(boolValueOf2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) textFieldKt$TextField$1$1, composer2, (i572 >> 6) & 14);
                                        if (z3) {
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                        }
                                        fontWeight4 = fontWeight3;
                                        z3 = z6;
                                        vertical3 = vertical2;
                                        modifier3 = modifier2;
                                        paddingValues2 = noPadding;
                                        f5 = fM7925constructorimpl;
                                        j11 = j9;
                                        mutableInteractionSource4 = mutableInteractionSource3;
                                        visualTransformation2 = none;
                                        keyboardActions3 = keyboardActions2;
                                        fontFamily3 = fontFamily2;
                                        i46 = i39;
                                        j12 = jM8130getUnspecifiedXSAIIZE;
                                        i47 = i40;
                                        keyboardOptions3 = keyboardOptions2;
                                        textStyle5 = textStyle4;
                                        i48 = i45;
                                        str6 = str5;
                                        f6 = f4;
                                        shape3 = shape2;
                                        j13 = j8;
                                        j14 = j10;
                                        j15 = j6;
                                        function27 = function26;
                                        function28 = function25;
                                    }
                                }
                                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                                if (scopeUpdateScopeEndRestartGroup == null) {
                                }
                            }
                            i24 = i21;
                            i25 = i7 & 131072;
                            if (i25 != 0) {
                            }
                            i26 = 262144 & i7;
                            if (i26 != 0) {
                            }
                            i27 = i7 & 524288;
                            if (i27 != 0) {
                            }
                            i28 = i7 & 1048576;
                            if (i28 != 0) {
                            }
                            if ((i6 & 48) == 0) {
                            }
                            int i522 = i29;
                            i30 = i7 & 4194304;
                            if (i30 != 0) {
                            }
                            i32 = i7 & 8388608;
                            if (i32 != 0) {
                            }
                            i34 = i7 & 16777216;
                            if (i34 == 0) {
                            }
                            i36 = i7 & 33554432;
                            if (i36 == 0) {
                            }
                            i37 = i7 & 67108864;
                            if (i37 == 0) {
                            }
                            i38 = i7 & 134217728;
                            if (i38 == 0) {
                            }
                            if ((i8 & 306783379) == 306783378) {
                            }
                            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup == null) {
                            }
                        }
                        if ((i5 & 24576) == 0) {
                        }
                        if ((i5 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                        }
                        i23 = i7 & 65536;
                        if (i23 == 0) {
                        }
                        i24 = i21;
                        i25 = i7 & 131072;
                        if (i25 != 0) {
                        }
                        i26 = 262144 & i7;
                        if (i26 != 0) {
                        }
                        i27 = i7 & 524288;
                        if (i27 != 0) {
                        }
                        i28 = i7 & 1048576;
                        if (i28 != 0) {
                        }
                        if ((i6 & 48) == 0) {
                        }
                        int i5222 = i29;
                        i30 = i7 & 4194304;
                        if (i30 != 0) {
                        }
                        i32 = i7 & 8388608;
                        if (i32 != 0) {
                        }
                        i34 = i7 & 16777216;
                        if (i34 == 0) {
                        }
                        i36 = i7 & 33554432;
                        if (i36 == 0) {
                        }
                        i37 = i7 & 67108864;
                        if (i37 == 0) {
                        }
                        i38 = i7 & 134217728;
                        if (i38 == 0) {
                        }
                        if ((i8 & 306783379) == 306783378) {
                        }
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup == null) {
                        }
                    }
                    int i502 = i16;
                    i18 = i7 & 4096;
                    if (i18 != 0) {
                    }
                    i21 = i7 & 8192;
                    if (i21 != 0) {
                    }
                    if ((i5 & 24576) == 0) {
                    }
                    if ((i5 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    }
                    i23 = i7 & 65536;
                    if (i23 == 0) {
                    }
                    i24 = i21;
                    i25 = i7 & 131072;
                    if (i25 != 0) {
                    }
                    i26 = 262144 & i7;
                    if (i26 != 0) {
                    }
                    i27 = i7 & 524288;
                    if (i27 != 0) {
                    }
                    i28 = i7 & 1048576;
                    if (i28 != 0) {
                    }
                    if ((i6 & 48) == 0) {
                    }
                    int i52222 = i29;
                    i30 = i7 & 4194304;
                    if (i30 != 0) {
                    }
                    i32 = i7 & 8388608;
                    if (i32 != 0) {
                    }
                    i34 = i7 & 16777216;
                    if (i34 == 0) {
                    }
                    i36 = i7 & 33554432;
                    if (i36 == 0) {
                    }
                    i37 = i7 & 67108864;
                    if (i37 == 0) {
                    }
                    i38 = i7 & 134217728;
                    if (i38 == 0) {
                    }
                    if ((i8 & 306783379) == 306783378) {
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                    }
                }
                noPadding = paddingValues;
                i11 = i7 & 32;
                if (i11 == 0) {
                }
                i12 = i7 & 64;
                if (i12 == 0) {
                }
                i13 = i7 & 128;
                if (i13 == 0) {
                }
                if ((i4 & 100663296) == 0) {
                }
                if ((i4 & C.ENCODING_PCM_32BIT) == 0) {
                }
                i14 = i7 & 1024;
                if (i14 == 0) {
                }
                i17 = i7 & 2048;
                if (i17 == 0) {
                }
                int i5022 = i16;
                i18 = i7 & 4096;
                if (i18 != 0) {
                }
                i21 = i7 & 8192;
                if (i21 != 0) {
                }
                if ((i5 & 24576) == 0) {
                }
                if ((i5 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                }
                i23 = i7 & 65536;
                if (i23 == 0) {
                }
                i24 = i21;
                i25 = i7 & 131072;
                if (i25 != 0) {
                }
                i26 = 262144 & i7;
                if (i26 != 0) {
                }
                i27 = i7 & 524288;
                if (i27 != 0) {
                }
                i28 = i7 & 1048576;
                if (i28 != 0) {
                }
                if ((i6 & 48) == 0) {
                }
                int i522222 = i29;
                i30 = i7 & 4194304;
                if (i30 != 0) {
                }
                i32 = i7 & 8388608;
                if (i32 != 0) {
                }
                i34 = i7 & 16777216;
                if (i34 == 0) {
                }
                i36 = i7 & 33554432;
                if (i36 == 0) {
                }
                i37 = i7 & 67108864;
                if (i37 == 0) {
                }
                i38 = i7 & 134217728;
                if (i38 == 0) {
                }
                if ((i8 & 306783379) == 306783378) {
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup == null) {
                }
            }
            modifier2 = modifier;
            i10 = i7 & 16;
            if (i10 != 0) {
            }
            noPadding = paddingValues;
            i11 = i7 & 32;
            if (i11 == 0) {
            }
            i12 = i7 & 64;
            if (i12 == 0) {
            }
            i13 = i7 & 128;
            if (i13 == 0) {
            }
            if ((i4 & 100663296) == 0) {
            }
            if ((i4 & C.ENCODING_PCM_32BIT) == 0) {
            }
            i14 = i7 & 1024;
            if (i14 == 0) {
            }
            i17 = i7 & 2048;
            if (i17 == 0) {
            }
            int i50222 = i16;
            i18 = i7 & 4096;
            if (i18 != 0) {
            }
            i21 = i7 & 8192;
            if (i21 != 0) {
            }
            if ((i5 & 24576) == 0) {
            }
            if ((i5 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            }
            i23 = i7 & 65536;
            if (i23 == 0) {
            }
            i24 = i21;
            i25 = i7 & 131072;
            if (i25 != 0) {
            }
            i26 = 262144 & i7;
            if (i26 != 0) {
            }
            i27 = i7 & 524288;
            if (i27 != 0) {
            }
            i28 = i7 & 1048576;
            if (i28 != 0) {
            }
            if ((i6 & 48) == 0) {
            }
            int i5222222 = i29;
            i30 = i7 & 4194304;
            if (i30 != 0) {
            }
            i32 = i7 & 8388608;
            if (i32 != 0) {
            }
            i34 = i7 & 16777216;
            if (i34 == 0) {
            }
            i36 = i7 & 33554432;
            if (i36 == 0) {
            }
            i37 = i7 & 67108864;
            if (i37 == 0) {
            }
            i38 = i7 & 134217728;
            if (i38 == 0) {
            }
            if ((i8 & 306783379) == 306783378) {
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
            }
        }
        z3 = z;
        i9 = i7 & 8;
        if (i9 == 0) {
        }
        modifier2 = modifier;
        i10 = i7 & 16;
        if (i10 != 0) {
        }
        noPadding = paddingValues;
        i11 = i7 & 32;
        if (i11 == 0) {
        }
        i12 = i7 & 64;
        if (i12 == 0) {
        }
        i13 = i7 & 128;
        if (i13 == 0) {
        }
        if ((i4 & 100663296) == 0) {
        }
        if ((i4 & C.ENCODING_PCM_32BIT) == 0) {
        }
        i14 = i7 & 1024;
        if (i14 == 0) {
        }
        i17 = i7 & 2048;
        if (i17 == 0) {
        }
        int i502222 = i16;
        i18 = i7 & 4096;
        if (i18 != 0) {
        }
        i21 = i7 & 8192;
        if (i21 != 0) {
        }
        if ((i5 & 24576) == 0) {
        }
        if ((i5 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
        }
        i23 = i7 & 65536;
        if (i23 == 0) {
        }
        i24 = i21;
        i25 = i7 & 131072;
        if (i25 != 0) {
        }
        i26 = 262144 & i7;
        if (i26 != 0) {
        }
        i27 = i7 & 524288;
        if (i27 != 0) {
        }
        i28 = i7 & 1048576;
        if (i28 != 0) {
        }
        if ((i6 & 48) == 0) {
        }
        int i52222222 = i29;
        i30 = i7 & 4194304;
        if (i30 != 0) {
        }
        i32 = i7 & 8388608;
        if (i32 != 0) {
        }
        i34 = i7 & 16777216;
        if (i34 == 0) {
        }
        i36 = i7 & 33554432;
        if (i36 == 0) {
        }
        i37 = i7 & 67108864;
        if (i37 == 0) {
        }
        i38 = i7 & 134217728;
        if (i38 == 0) {
        }
        if ((i8 & 306783379) == 306783378) {
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean TextField_RM0IcR4$lambda$1(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TextField_RM0IcR4$lambda$2(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final long TextField_RM0IcR4$lambda$4(MutableState<TextRange> mutableState) {
        return mutableState.getValue().getPackedValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TextField_RM0IcR4$lambda$5(MutableState<TextRange> mutableState, long j) {
        mutableState.setValue(TextRange.m7340boximpl(j));
    }

    private static final boolean TextField_RM0IcR4$lambda$7(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TextField_RM0IcR4$lambda$8(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextFieldValue TextField_RM0IcR4$lambda$11$lambda$10(String str, MutableState mutableState) {
        return new TextFieldValue(str, TextField_RM0IcR4$lambda$4(mutableState), (TextRange) null, 4, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TextField_RM0IcR4$lambda$14$lambda$13(Function1 function1, MutableState mutableState, MutableState mutableState2, TextFieldValue it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (!TextField_RM0IcR4$lambda$7(mutableState)) {
            function1.invoke(it.getText());
            TextField_RM0IcR4$lambda$5(mutableState2, it.getSelection());
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x034a  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0351  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0366  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0386  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0394  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x039e  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x03a5  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x03a9  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x03b0  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x03b4  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x03b6  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x03ba  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x03bc  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x03c0  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x03c3  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x03ca  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x03d0  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x03dd  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x03e1  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x03e8  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x03ec  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x03f3  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x03f7  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x03fe  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x0402  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0405  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x0409  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x0410  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0425  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x043f  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x04b7  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x04d3  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x04e5  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x04e7  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x04f6  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x0551  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x0575  */
    /* JADX WARN: Removed duplicated region for block: B:333:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0132  */
    /* JADX INFO: renamed from: TextField-PNcJ320, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m9911TextFieldPNcJ320(final String value, final Function1<? super String, Unit> onValueChange, Modifier modifier, boolean z, Brush brush, TextStyle textStyle, int i, long j, long j2, long j3, FontWeight fontWeight, FontFamily fontFamily, boolean z2, int i2, int i3, KeyboardActions keyboardActions, KeyboardOptions keyboardOptions, VisualTransformation visualTransformation, MutableInteractionSource mutableInteractionSource, long j4, final Function3<? super TextFieldScope, ? super Composer, ? super Integer, Unit> content, Composer composer, final int i4, final int i5, final int i6, final int i7) {
        int i8;
        Modifier modifier2;
        int i9;
        boolean z3;
        int i10;
        Brush solidColor;
        TextStyle textStyle2;
        int iM7787getUnspecifiede0LSkKk;
        int i11;
        int i12;
        long j5;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        long jM8130getUnspecifiedXSAIIZE;
        long jM8130getUnspecifiedXSAIIZE2;
        FontFamily fontFamily2;
        final boolean z4;
        int i34;
        KeyboardActions keyboardActions2;
        KeyboardOptions keyboardOptions2;
        VisualTransformation none;
        MutableInteractionSource mutableInteractionSource2;
        long jM5212getUnspecified0d7_KjU;
        FontWeight fontWeight2;
        long j6;
        int i35;
        int i36;
        int i37;
        int i38;
        Object objRememberedValue;
        Composer composer2;
        Object objRememberedValue2;
        TextFieldScope textFieldScope;
        final MutableState mutableState;
        boolean z5;
        Object objRememberedValue3;
        final KeyboardActions keyboardActions3;
        final int i39;
        FontFamily fontFamily3;
        final boolean z6;
        final TextStyle textStyle3;
        final int i40;
        final MutableInteractionSource mutableInteractionSource3;
        final FontWeight fontWeight3;
        final long j7;
        final Brush brush2;
        final VisualTransformation visualTransformation2;
        final long j8;
        final long j9;
        final long j10;
        final KeyboardOptions keyboardOptions3;
        final int i41;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(onValueChange, "onValueChange");
        Intrinsics.checkNotNullParameter(content, "content");
        Composer composerStartRestartGroup = composer.startRestartGroup(1476771151);
        if ((i7 & 1) != 0) {
            i8 = i4 | 6;
        } else if ((i4 & 6) == 0) {
            i8 = (composerStartRestartGroup.changed(value) ? 4 : 2) | i4;
        } else {
            i8 = i4;
        }
        if ((i7 & 2) != 0) {
            i8 |= 48;
        } else if ((i4 & 48) == 0) {
            i8 |= composerStartRestartGroup.changedInstance(onValueChange) ? 32 : 16;
        }
        int i42 = i7 & 4;
        if (i42 != 0) {
            i8 |= 384;
        } else {
            if ((i4 & 384) == 0) {
                modifier2 = modifier;
                i8 |= composerStartRestartGroup.changed(modifier2) ? 256 : 128;
            }
            i9 = i7 & 8;
            if (i9 == 0) {
                i8 |= 3072;
            } else {
                if ((i4 & 3072) == 0) {
                    z3 = z;
                    i8 |= composerStartRestartGroup.changed(z3) ? 2048 : 1024;
                }
                i10 = i7 & 16;
                int i43 = 8192;
                if (i10 != 0) {
                    i8 |= 24576;
                } else {
                    if ((i4 & 24576) == 0) {
                        solidColor = brush;
                        i8 |= composerStartRestartGroup.changed(solidColor) ? 16384 : 8192;
                    }
                    if ((i4 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                        textStyle2 = textStyle;
                        i8 |= ((i7 & 32) == 0 && composerStartRestartGroup.changed(textStyle2)) ? 131072 : 65536;
                    } else {
                        textStyle2 = textStyle;
                    }
                    if ((i4 & 1572864) != 0) {
                        iM7787getUnspecifiede0LSkKk = i;
                        i8 |= ((i7 & 64) == 0 && composerStartRestartGroup.changed(iM7787getUnspecifiede0LSkKk)) ? 1048576 : 524288;
                    } else {
                        iM7787getUnspecifiede0LSkKk = i;
                    }
                    i11 = i7 & 128;
                    if (i11 == 0) {
                        i8 |= 12582912;
                        i12 = i42;
                        j5 = j;
                    } else {
                        i12 = i42;
                        j5 = j;
                        if ((i4 & 12582912) == 0) {
                            i8 |= composerStartRestartGroup.changed(j5) ? 8388608 : 4194304;
                        }
                    }
                    i13 = i7 & 256;
                    if (i13 == 0) {
                        i8 |= 100663296;
                    } else {
                        if ((i4 & 100663296) == 0) {
                            i14 = i13;
                            i8 |= composerStartRestartGroup.changed(j2) ? 67108864 : 33554432;
                        }
                        i15 = i7 & 512;
                        if (i15 != 0) {
                            i8 |= C.ENCODING_PCM_32BIT;
                        } else {
                            if ((i4 & C.ENCODING_PCM_32BIT) == 0) {
                                i16 = 805306368;
                                i8 |= composerStartRestartGroup.changed(j3) ? 536870912 : 268435456;
                            }
                            i17 = i7 & 1024;
                            if (i17 == 0) {
                                i19 = i5 | 6;
                                i18 = i17;
                            } else if ((i5 & 6) == 0) {
                                i18 = i17;
                                i19 = i5 | (composerStartRestartGroup.changed(fontWeight) ? 4 : 2);
                            } else {
                                i18 = i17;
                                i19 = i5;
                            }
                            i20 = i7 & 2048;
                            if (i20 == 0) {
                                i19 |= 48;
                                i21 = i20;
                            } else if ((i5 & 48) == 0) {
                                i21 = i20;
                                i19 |= composerStartRestartGroup.changed(fontFamily) ? 32 : 16;
                            } else {
                                i21 = i20;
                            }
                            int i44 = i19;
                            i22 = i7 & 4096;
                            if (i22 == 0) {
                                i24 = i44 | 384;
                                i23 = i5;
                            } else {
                                i23 = i5;
                                int i45 = i44;
                                if ((i23 & 384) == 0) {
                                    i45 |= composerStartRestartGroup.changed(z2) ? 256 : 128;
                                }
                                i24 = i45;
                            }
                            i25 = i7 & 8192;
                            if (i25 == 0) {
                                i26 = i24 | 3072;
                            } else {
                                i26 = i24;
                                if ((i23 & 3072) == 0) {
                                    i26 |= composerStartRestartGroup.changed(i2) ? 2048 : 1024;
                                }
                                if ((i23 & 24576) == 0) {
                                    if ((i7 & 16384) == 0 && composerStartRestartGroup.changed(i3)) {
                                        i43 = 16384;
                                    }
                                    i26 |= i43;
                                }
                                i27 = i7 & 32768;
                                if (i27 != 0) {
                                    i26 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                                } else if ((i23 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                                    i26 |= composerStartRestartGroup.changed(keyboardActions) ? 131072 : 65536;
                                }
                                i28 = i7 & 65536;
                                if (i28 != 0) {
                                    i26 |= 1572864;
                                } else if ((i23 & 1572864) == 0) {
                                    i26 |= composerStartRestartGroup.changed(keyboardOptions) ? 1048576 : 524288;
                                }
                                i29 = i7 & 131072;
                                if (i29 != 0) {
                                    i26 |= 12582912;
                                } else if ((i23 & 12582912) == 0) {
                                    i26 |= composerStartRestartGroup.changed(visualTransformation) ? 8388608 : 4194304;
                                }
                                i30 = i7 & 262144;
                                if (i30 != 0) {
                                    i26 |= 100663296;
                                } else if ((i23 & 100663296) == 0) {
                                    i26 |= composerStartRestartGroup.changed(mutableInteractionSource) ? 67108864 : 33554432;
                                }
                                i31 = i7 & 524288;
                                if (i31 == 0) {
                                    if ((i23 & i16) == 0) {
                                        i32 = i25;
                                        i26 |= composerStartRestartGroup.changed(j4) ? 536870912 : 268435456;
                                    }
                                    if ((i7 & 1048576) == 0) {
                                        i33 = i6 | 6;
                                    } else if ((i6 & 6) == 0) {
                                        i33 = i6 | (composerStartRestartGroup.changedInstance(content) ? 4 : 2);
                                    } else {
                                        i33 = i6;
                                    }
                                    if ((i8 & 306783379) == 306783378 || (i26 & 306783379) != 306783378 || (i33 & 3) != 2 || !composerStartRestartGroup.getSkipping()) {
                                        composerStartRestartGroup.startDefaults();
                                        if ((i4 & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                                            if (i12 != 0) {
                                                modifier2 = Modifier.INSTANCE;
                                            }
                                            if (i9 != 0) {
                                                z3 = true;
                                            }
                                            if (i10 != 0) {
                                                solidColor = new SolidColor(Color.INSTANCE.m5202getBlack0d7_KjU(), null);
                                            }
                                            if ((i7 & 32) != 0) {
                                                ProvidableCompositionLocal<TextStyle> localTextStyle = UtilsKt.getLocalTextStyle();
                                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                                                Object objConsume = composerStartRestartGroup.consume(localTextStyle);
                                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                                i8 &= -458753;
                                                textStyle2 = (TextStyle) objConsume;
                                            }
                                            if ((i7 & 64) != 0) {
                                                iM7787getUnspecifiede0LSkKk = TextAlign.INSTANCE.m7787getUnspecifiede0LSkKk();
                                                i8 = (-3670017) & i8;
                                            }
                                            long jM8130getUnspecifiedXSAIIZE3 = i11 == 0 ? TextUnit.INSTANCE.m8130getUnspecifiedXSAIIZE() : j5;
                                            jM8130getUnspecifiedXSAIIZE = i14 == 0 ? TextUnit.INSTANCE.m8130getUnspecifiedXSAIIZE() : j2;
                                            jM8130getUnspecifiedXSAIIZE2 = i15 == 0 ? TextUnit.INSTANCE.m8130getUnspecifiedXSAIIZE() : j3;
                                            FontWeight fontWeight4 = i18 == 0 ? null : fontWeight;
                                            fontFamily2 = i21 == 0 ? null : fontFamily;
                                            z4 = i22 == 0 ? false : z2;
                                            int i46 = i32 == 0 ? 1 : i2;
                                            if ((i7 & 16384) == 0) {
                                                i34 = z4 ? 1 : Integer.MAX_VALUE;
                                                i26 &= -57345;
                                            } else {
                                                i34 = i3;
                                            }
                                            keyboardActions2 = i27 == 0 ? KeyboardActions.INSTANCE.getDefault() : keyboardActions;
                                            keyboardOptions2 = i28 == 0 ? KeyboardOptions.INSTANCE.getDefault() : keyboardOptions;
                                            none = i29 == 0 ? VisualTransformation.INSTANCE.getNone() : visualTransformation;
                                            mutableInteractionSource2 = i30 == 0 ? null : mutableInteractionSource;
                                            jM5212getUnspecified0d7_KjU = i31 == 0 ? Color.INSTANCE.m5212getUnspecified0d7_KjU() : j4;
                                            fontWeight2 = fontWeight4;
                                            j6 = jM8130getUnspecifiedXSAIIZE3;
                                            i35 = i8;
                                            i36 = i26;
                                            i37 = i34;
                                            i38 = i46;
                                        } else {
                                            composerStartRestartGroup.skipToGroupEnd();
                                            if ((i7 & 32) != 0) {
                                                i8 &= -458753;
                                            }
                                            if ((i7 & 64) != 0) {
                                                i8 &= -3670017;
                                            }
                                            if ((i7 & 16384) != 0) {
                                                i26 &= -57345;
                                            }
                                            jM8130getUnspecifiedXSAIIZE2 = j3;
                                            fontWeight2 = fontWeight;
                                            z4 = z2;
                                            i38 = i2;
                                            keyboardActions2 = keyboardActions;
                                            keyboardOptions2 = keyboardOptions;
                                            none = visualTransformation;
                                            mutableInteractionSource2 = mutableInteractionSource;
                                            jM5212getUnspecified0d7_KjU = j4;
                                            i35 = i8;
                                            i36 = i26;
                                            i37 = i3;
                                            fontFamily2 = fontFamily;
                                            jM8130getUnspecifiedXSAIIZE = j2;
                                            j6 = j5;
                                        }
                                        composerStartRestartGroup.endDefaults();
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(1476771151, i35, i36, "com.composeunstyled.TextField (TextField.kt:249)");
                                        }
                                        composerStartRestartGroup.startReplaceGroup(1849434622);
                                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                            objRememberedValue = new TextFieldScope();
                                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                        }
                                        TextFieldScope textFieldScope2 = (TextFieldScope) objRememberedValue;
                                        composerStartRestartGroup.endReplaceGroup();
                                        textFieldScope2.setText$core_release(value);
                                        textFieldScope2.setEditable$core_release(z3);
                                        int i47 = i35;
                                        int i48 = ((i47 >> 18) & 896) | ((i35 >> 15) & 126) | ((i36 >> 18) & 7168);
                                        int i49 = i36 << 12;
                                        TextStyle textStyleM9922mergeThemedUwpzLow = TextKt.m9922mergeThemedUwpzLow(textStyle2, iM7787getUnspecifiede0LSkKk, jM8130getUnspecifiedXSAIIZE, jM5212getUnspecified0d7_KjU, fontWeight2, fontFamily2, j6, jM8130getUnspecifiedXSAIIZE2, composerStartRestartGroup, i48 | (57344 & i49) | (i49 & 458752) | ((i47 >> 3) & 3670016) | (29360128 & (i47 >> 6)), 0);
                                        FontWeight fontWeight5 = fontWeight2;
                                        long j11 = j6;
                                        composer2 = composerStartRestartGroup;
                                        textFieldScope2.m9918setTextAlignmentaXe7zB0$core_release(textStyleM9922mergeThemedUwpzLow.m7393getTextAligne0LSkKk());
                                        textFieldScope2.setMinLines$core_release(i38);
                                        textFieldScope2.setMaxLines$core_release(i37);
                                        composer2.startReplaceGroup(1849434622);
                                        objRememberedValue2 = composer2.rememberedValue();
                                        int i50 = i38;
                                        if (objRememberedValue2 != Composer.INSTANCE.getEmpty()) {
                                            textFieldScope = textFieldScope2;
                                            objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(TextRange.m7340boximpl(TextRangeKt.TextRange(value.length(), value.length())), null, 2, null);
                                            composer2.updateRememberedValue(objRememberedValue2);
                                        } else {
                                            textFieldScope = textFieldScope2;
                                        }
                                        mutableState = (MutableState) objRememberedValue2;
                                        composer2.endReplaceGroup();
                                        composer2.startReplaceGroup(-1633490746);
                                        z5 = (i47 & 14) != 4;
                                        objRememberedValue3 = composer2.rememberedValue();
                                        if (!z5 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                            objRememberedValue3 = new Function0() { // from class: com.composeunstyled.TextFieldKt$$ExternalSyntheticLambda0
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    return TextFieldKt.TextField_PNcJ320$lambda$24$lambda$23(value, mutableState);
                                                }
                                            };
                                            composer2.updateRememberedValue(objRememberedValue3);
                                        }
                                        composer2.endReplaceGroup();
                                        int i51 = i37;
                                        CompositionLocalKt.CompositionLocalProvider(UtilsKt.getLocalTextStyle().provides(textStyleM9922mergeThemedUwpzLow), ComposableLambdaKt.rememberComposableLambda(1850143247, true, new TextFieldKt$TextField$7(z3, modifier2, textFieldScope, onValueChange, textStyleM9922mergeThemedUwpzLow, keyboardOptions2, keyboardActions2, z4, i51, i50, none, mutableInteractionSource2, solidColor, SnapshotStateKt.derivedStateOf((Function0) objRememberedValue3), mutableState, content), composer2, 54), composer2, ProvidedValue.$stable | 48);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                        keyboardActions3 = keyboardActions2;
                                        i39 = i50;
                                        fontFamily3 = fontFamily2;
                                        z6 = z3;
                                        textStyle3 = textStyle2;
                                        i40 = iM7787getUnspecifiede0LSkKk;
                                        mutableInteractionSource3 = mutableInteractionSource2;
                                        fontWeight3 = fontWeight5;
                                        j7 = jM8130getUnspecifiedXSAIIZE;
                                        brush2 = solidColor;
                                        visualTransformation2 = none;
                                        j8 = j11;
                                        j9 = jM5212getUnspecified0d7_KjU;
                                        j10 = jM8130getUnspecifiedXSAIIZE2;
                                        keyboardOptions3 = keyboardOptions2;
                                        i41 = i51;
                                    } else {
                                        composerStartRestartGroup.skipToGroupEnd();
                                        fontFamily3 = fontFamily;
                                        z4 = z2;
                                        i39 = i2;
                                        i41 = i3;
                                        keyboardActions3 = keyboardActions;
                                        keyboardOptions3 = keyboardOptions;
                                        visualTransformation2 = visualTransformation;
                                        mutableInteractionSource3 = mutableInteractionSource;
                                        j9 = j4;
                                        composer2 = composerStartRestartGroup;
                                        j8 = j5;
                                        z6 = z3;
                                        brush2 = solidColor;
                                        textStyle3 = textStyle2;
                                        i40 = iM7787getUnspecifiede0LSkKk;
                                        j7 = j2;
                                        j10 = j3;
                                        fontWeight3 = fontWeight;
                                    }
                                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                                    if (scopeUpdateScopeEndRestartGroup == null) {
                                        final Modifier modifier3 = modifier2;
                                        final FontFamily fontFamily4 = fontFamily3;
                                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.composeunstyled.TextFieldKt$$ExternalSyntheticLambda1
                                            @Override // kotlin.jvm.functions.Function2
                                            public final Object invoke(Object obj, Object obj2) {
                                                return TextFieldKt.TextField_PNcJ320$lambda$26(value, onValueChange, modifier3, z6, brush2, textStyle3, i40, j8, j7, j10, fontWeight3, fontFamily4, z4, i39, i41, keyboardActions3, keyboardOptions3, visualTransformation2, mutableInteractionSource3, j9, content, i4, i5, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                                            }
                                        });
                                        return;
                                    }
                                    return;
                                }
                                i26 |= i16;
                                i32 = i25;
                                if ((i7 & 1048576) == 0) {
                                }
                                if ((i8 & 306783379) == 306783378) {
                                    composerStartRestartGroup.startDefaults();
                                    if ((i4 & 1) != 0) {
                                        if (i12 != 0) {
                                        }
                                        if (i9 != 0) {
                                        }
                                        if (i10 != 0) {
                                        }
                                        if ((i7 & 32) != 0) {
                                        }
                                        if ((i7 & 64) != 0) {
                                        }
                                        if (i11 == 0) {
                                        }
                                        if (i14 == 0) {
                                        }
                                        if (i15 == 0) {
                                        }
                                        if (i18 == 0) {
                                        }
                                        if (i21 == 0) {
                                        }
                                        if (i22 == 0) {
                                        }
                                        if (i32 == 0) {
                                        }
                                        if ((i7 & 16384) == 0) {
                                        }
                                        if (i27 == 0) {
                                        }
                                        if (i28 == 0) {
                                        }
                                        if (i29 == 0) {
                                        }
                                        if (i30 == 0) {
                                        }
                                        if (i31 == 0) {
                                        }
                                        fontWeight2 = fontWeight4;
                                        j6 = jM8130getUnspecifiedXSAIIZE3;
                                        i35 = i8;
                                        i36 = i26;
                                        i37 = i34;
                                        i38 = i46;
                                        composerStartRestartGroup.endDefaults();
                                        if (ComposerKt.isTraceInProgress()) {
                                        }
                                        composerStartRestartGroup.startReplaceGroup(1849434622);
                                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                        }
                                        TextFieldScope textFieldScope22 = (TextFieldScope) objRememberedValue;
                                        composerStartRestartGroup.endReplaceGroup();
                                        textFieldScope22.setText$core_release(value);
                                        textFieldScope22.setEditable$core_release(z3);
                                        int i472 = i35;
                                        int i482 = ((i472 >> 18) & 896) | ((i35 >> 15) & 126) | ((i36 >> 18) & 7168);
                                        int i492 = i36 << 12;
                                        TextStyle textStyleM9922mergeThemedUwpzLow2 = TextKt.m9922mergeThemedUwpzLow(textStyle2, iM7787getUnspecifiede0LSkKk, jM8130getUnspecifiedXSAIIZE, jM5212getUnspecified0d7_KjU, fontWeight2, fontFamily2, j6, jM8130getUnspecifiedXSAIIZE2, composerStartRestartGroup, i482 | (57344 & i492) | (i492 & 458752) | ((i472 >> 3) & 3670016) | (29360128 & (i472 >> 6)), 0);
                                        FontWeight fontWeight52 = fontWeight2;
                                        long j112 = j6;
                                        composer2 = composerStartRestartGroup;
                                        textFieldScope22.m9918setTextAlignmentaXe7zB0$core_release(textStyleM9922mergeThemedUwpzLow2.m7393getTextAligne0LSkKk());
                                        textFieldScope22.setMinLines$core_release(i38);
                                        textFieldScope22.setMaxLines$core_release(i37);
                                        composer2.startReplaceGroup(1849434622);
                                        objRememberedValue2 = composer2.rememberedValue();
                                        int i502 = i38;
                                        if (objRememberedValue2 != Composer.INSTANCE.getEmpty()) {
                                        }
                                        mutableState = (MutableState) objRememberedValue2;
                                        composer2.endReplaceGroup();
                                        composer2.startReplaceGroup(-1633490746);
                                        if ((i472 & 14) != 4) {
                                        }
                                        objRememberedValue3 = composer2.rememberedValue();
                                        if (!z5) {
                                            objRememberedValue3 = new Function0() { // from class: com.composeunstyled.TextFieldKt$$ExternalSyntheticLambda0
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    return TextFieldKt.TextField_PNcJ320$lambda$24$lambda$23(value, mutableState);
                                                }
                                            };
                                            composer2.updateRememberedValue(objRememberedValue3);
                                            composer2.endReplaceGroup();
                                            int i512 = i37;
                                            CompositionLocalKt.CompositionLocalProvider(UtilsKt.getLocalTextStyle().provides(textStyleM9922mergeThemedUwpzLow2), ComposableLambdaKt.rememberComposableLambda(1850143247, true, new TextFieldKt$TextField$7(z3, modifier2, textFieldScope, onValueChange, textStyleM9922mergeThemedUwpzLow2, keyboardOptions2, keyboardActions2, z4, i512, i502, none, mutableInteractionSource2, solidColor, SnapshotStateKt.derivedStateOf((Function0) objRememberedValue3), mutableState, content), composer2, 54), composer2, ProvidedValue.$stable | 48);
                                            if (ComposerKt.isTraceInProgress()) {
                                            }
                                            keyboardActions3 = keyboardActions2;
                                            i39 = i502;
                                            fontFamily3 = fontFamily2;
                                            z6 = z3;
                                            textStyle3 = textStyle2;
                                            i40 = iM7787getUnspecifiede0LSkKk;
                                            mutableInteractionSource3 = mutableInteractionSource2;
                                            fontWeight3 = fontWeight52;
                                            j7 = jM8130getUnspecifiedXSAIIZE;
                                            brush2 = solidColor;
                                            visualTransformation2 = none;
                                            j8 = j112;
                                            j9 = jM5212getUnspecified0d7_KjU;
                                            j10 = jM8130getUnspecifiedXSAIIZE2;
                                            keyboardOptions3 = keyboardOptions2;
                                            i41 = i512;
                                        }
                                    }
                                }
                                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                                if (scopeUpdateScopeEndRestartGroup == null) {
                                }
                            }
                            if ((i23 & 24576) == 0) {
                            }
                            i27 = i7 & 32768;
                            if (i27 != 0) {
                            }
                            i28 = i7 & 65536;
                            if (i28 != 0) {
                            }
                            i29 = i7 & 131072;
                            if (i29 != 0) {
                            }
                            i30 = i7 & 262144;
                            if (i30 != 0) {
                            }
                            i31 = i7 & 524288;
                            if (i31 == 0) {
                            }
                            i32 = i25;
                            if ((i7 & 1048576) == 0) {
                            }
                            if ((i8 & 306783379) == 306783378) {
                            }
                            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup == null) {
                            }
                        }
                        i16 = 805306368;
                        i17 = i7 & 1024;
                        if (i17 == 0) {
                        }
                        i20 = i7 & 2048;
                        if (i20 == 0) {
                        }
                        int i442 = i19;
                        i22 = i7 & 4096;
                        if (i22 == 0) {
                        }
                        i25 = i7 & 8192;
                        if (i25 == 0) {
                        }
                        if ((i23 & 24576) == 0) {
                        }
                        i27 = i7 & 32768;
                        if (i27 != 0) {
                        }
                        i28 = i7 & 65536;
                        if (i28 != 0) {
                        }
                        i29 = i7 & 131072;
                        if (i29 != 0) {
                        }
                        i30 = i7 & 262144;
                        if (i30 != 0) {
                        }
                        i31 = i7 & 524288;
                        if (i31 == 0) {
                        }
                        i32 = i25;
                        if ((i7 & 1048576) == 0) {
                        }
                        if ((i8 & 306783379) == 306783378) {
                        }
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup == null) {
                        }
                    }
                    i14 = i13;
                    i15 = i7 & 512;
                    if (i15 != 0) {
                    }
                    i16 = 805306368;
                    i17 = i7 & 1024;
                    if (i17 == 0) {
                    }
                    i20 = i7 & 2048;
                    if (i20 == 0) {
                    }
                    int i4422 = i19;
                    i22 = i7 & 4096;
                    if (i22 == 0) {
                    }
                    i25 = i7 & 8192;
                    if (i25 == 0) {
                    }
                    if ((i23 & 24576) == 0) {
                    }
                    i27 = i7 & 32768;
                    if (i27 != 0) {
                    }
                    i28 = i7 & 65536;
                    if (i28 != 0) {
                    }
                    i29 = i7 & 131072;
                    if (i29 != 0) {
                    }
                    i30 = i7 & 262144;
                    if (i30 != 0) {
                    }
                    i31 = i7 & 524288;
                    if (i31 == 0) {
                    }
                    i32 = i25;
                    if ((i7 & 1048576) == 0) {
                    }
                    if ((i8 & 306783379) == 306783378) {
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                    }
                }
                solidColor = brush;
                if ((i4 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                }
                if ((i4 & 1572864) != 0) {
                }
                i11 = i7 & 128;
                if (i11 == 0) {
                }
                i13 = i7 & 256;
                if (i13 == 0) {
                }
                i14 = i13;
                i15 = i7 & 512;
                if (i15 != 0) {
                }
                i16 = 805306368;
                i17 = i7 & 1024;
                if (i17 == 0) {
                }
                i20 = i7 & 2048;
                if (i20 == 0) {
                }
                int i44222 = i19;
                i22 = i7 & 4096;
                if (i22 == 0) {
                }
                i25 = i7 & 8192;
                if (i25 == 0) {
                }
                if ((i23 & 24576) == 0) {
                }
                i27 = i7 & 32768;
                if (i27 != 0) {
                }
                i28 = i7 & 65536;
                if (i28 != 0) {
                }
                i29 = i7 & 131072;
                if (i29 != 0) {
                }
                i30 = i7 & 262144;
                if (i30 != 0) {
                }
                i31 = i7 & 524288;
                if (i31 == 0) {
                }
                i32 = i25;
                if ((i7 & 1048576) == 0) {
                }
                if ((i8 & 306783379) == 306783378) {
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup == null) {
                }
            }
            z3 = z;
            i10 = i7 & 16;
            int i432 = 8192;
            if (i10 != 0) {
            }
            solidColor = brush;
            if ((i4 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
            }
            if ((i4 & 1572864) != 0) {
            }
            i11 = i7 & 128;
            if (i11 == 0) {
            }
            i13 = i7 & 256;
            if (i13 == 0) {
            }
            i14 = i13;
            i15 = i7 & 512;
            if (i15 != 0) {
            }
            i16 = 805306368;
            i17 = i7 & 1024;
            if (i17 == 0) {
            }
            i20 = i7 & 2048;
            if (i20 == 0) {
            }
            int i442222 = i19;
            i22 = i7 & 4096;
            if (i22 == 0) {
            }
            i25 = i7 & 8192;
            if (i25 == 0) {
            }
            if ((i23 & 24576) == 0) {
            }
            i27 = i7 & 32768;
            if (i27 != 0) {
            }
            i28 = i7 & 65536;
            if (i28 != 0) {
            }
            i29 = i7 & 131072;
            if (i29 != 0) {
            }
            i30 = i7 & 262144;
            if (i30 != 0) {
            }
            i31 = i7 & 524288;
            if (i31 == 0) {
            }
            i32 = i25;
            if ((i7 & 1048576) == 0) {
            }
            if ((i8 & 306783379) == 306783378) {
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
            }
        }
        modifier2 = modifier;
        i9 = i7 & 8;
        if (i9 == 0) {
        }
        z3 = z;
        i10 = i7 & 16;
        int i4322 = 8192;
        if (i10 != 0) {
        }
        solidColor = brush;
        if ((i4 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
        }
        if ((i4 & 1572864) != 0) {
        }
        i11 = i7 & 128;
        if (i11 == 0) {
        }
        i13 = i7 & 256;
        if (i13 == 0) {
        }
        i14 = i13;
        i15 = i7 & 512;
        if (i15 != 0) {
        }
        i16 = 805306368;
        i17 = i7 & 1024;
        if (i17 == 0) {
        }
        i20 = i7 & 2048;
        if (i20 == 0) {
        }
        int i4422222 = i19;
        i22 = i7 & 4096;
        if (i22 == 0) {
        }
        i25 = i7 & 8192;
        if (i25 == 0) {
        }
        if ((i23 & 24576) == 0) {
        }
        i27 = i7 & 32768;
        if (i27 != 0) {
        }
        i28 = i7 & 65536;
        if (i28 != 0) {
        }
        i29 = i7 & 131072;
        if (i29 != 0) {
        }
        i30 = i7 & 262144;
        if (i30 != 0) {
        }
        i31 = i7 & 524288;
        if (i31 == 0) {
        }
        i32 = i25;
        if ((i7 & 1048576) == 0) {
        }
        if ((i8 & 306783379) == 306783378) {
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    private static final long TextField_PNcJ320$lambda$21(MutableState<TextRange> mutableState) {
        return mutableState.getValue().getPackedValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TextField_PNcJ320$lambda$22(MutableState<TextRange> mutableState, long j) {
        mutableState.setValue(TextRange.m7340boximpl(j));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextFieldValue TextField_PNcJ320$lambda$24$lambda$23(String str, MutableState mutableState) {
        return new TextFieldValue(str, TextField_PNcJ320$lambda$21(mutableState), (TextRange) null, 4, (DefaultConstructorMarker) null);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0287 A[LOOP:0: B:175:0x0281->B:177:0x0287, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:180:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x039d  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x03ba  */
    /* JADX WARN: Removed duplicated region for block: B:199:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0104  */
    /* JADX INFO: renamed from: TextInput-pfExLkk, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m9913TextInputpfExLkk(final TextFieldScope TextInput, Modifier modifier, Shape shape, long j, PaddingValues paddingValues, long j2, String str, Function2<? super Composer, ? super Integer, Unit> function2, Function2<? super Composer, ? super Integer, Unit> function22, Function2<? super Composer, ? super Integer, Unit> function23, Alignment.Vertical vertical, Composer composer, final int i, final int i2, final int i3) {
        int i4;
        Modifier modifier2;
        int i5;
        Shape shape2;
        int i6;
        long j3;
        int i7;
        PaddingValues paddingValuesM1161PaddingValues0680j_4;
        int i8;
        int i9;
        long jM5212getUnspecified0d7_KjU;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        final String str2;
        long j4;
        Iterator it;
        int currentCompositeKeyHash;
        Composer composerM4495constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        Composer composer2;
        final Alignment.Vertical vertical2;
        final Shape shape3;
        final long j5;
        final PaddingValues paddingValues2;
        final Function2<? super Composer, ? super Integer, Unit> function24;
        final Modifier modifier3;
        final Function2<? super Composer, ? super Integer, Unit> function25;
        final long j6;
        final Function2<? super Composer, ? super Integer, Unit> function26;
        final String str3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(TextInput, "$this$TextInput");
        Composer composerStartRestartGroup = composer.startRestartGroup(99038477);
        if ((Integer.MIN_VALUE & i3) != 0) {
            i4 = i | 6;
        } else if ((i & 6) == 0) {
            i4 = (composerStartRestartGroup.changedInstance(TextInput) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        int i19 = i3 & 1;
        if (i19 != 0) {
            i4 |= 48;
        } else {
            if ((i & 48) == 0) {
                modifier2 = modifier;
                i4 |= composerStartRestartGroup.changed(modifier2) ? 32 : 16;
            }
            i5 = i3 & 2;
            if (i5 == 0) {
                i4 |= 384;
            } else {
                if ((i & 384) == 0) {
                    shape2 = shape;
                    i4 |= composerStartRestartGroup.changed(shape2) ? 256 : 128;
                }
                i6 = i3 & 4;
                if (i6 != 0) {
                    i4 |= 3072;
                } else {
                    if ((i & 3072) == 0) {
                        j3 = j;
                        i4 |= composerStartRestartGroup.changed(j3) ? 2048 : 1024;
                    }
                    i7 = i3 & 8;
                    if (i7 == 0) {
                        i4 |= 24576;
                    } else {
                        if ((i & 24576) == 0) {
                            paddingValuesM1161PaddingValues0680j_4 = paddingValues;
                            i4 |= composerStartRestartGroup.changed(paddingValuesM1161PaddingValues0680j_4) ? 16384 : 8192;
                        }
                        i8 = i3 & 16;
                        if (i8 != 0) {
                            i4 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                            i9 = i19;
                            jM5212getUnspecified0d7_KjU = j2;
                        } else {
                            i9 = i19;
                            jM5212getUnspecified0d7_KjU = j2;
                            if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                                i4 |= composerStartRestartGroup.changed(jM5212getUnspecified0d7_KjU) ? 131072 : 65536;
                            }
                        }
                        i10 = i3 & 32;
                        if (i10 != 0) {
                            i4 |= 1572864;
                        } else if ((i & 1572864) == 0) {
                            i4 |= composerStartRestartGroup.changed(str) ? 1048576 : 524288;
                        }
                        i11 = i3 & 64;
                        if (i11 != 0) {
                            i4 |= 12582912;
                        } else if ((i & 12582912) == 0) {
                            i4 |= composerStartRestartGroup.changedInstance(function2) ? 8388608 : 4194304;
                        }
                        i12 = i3 & 128;
                        if (i12 != 0) {
                            i4 |= 100663296;
                        } else {
                            if ((i & 100663296) == 0) {
                                i13 = i12;
                                i4 |= composerStartRestartGroup.changedInstance(function22) ? 67108864 : 33554432;
                            }
                            i14 = i3 & 256;
                            if (i14 == 0) {
                                i4 |= C.ENCODING_PCM_32BIT;
                            } else {
                                if ((i & C.ENCODING_PCM_32BIT) == 0) {
                                    i15 = i14;
                                    i4 |= composerStartRestartGroup.changedInstance(function23) ? 536870912 : 268435456;
                                }
                                i16 = i3 & 512;
                                if (i16 != 0) {
                                    i18 = i2 | 6;
                                } else {
                                    if ((i2 & 6) != 0) {
                                        i17 = i2;
                                        if ((i4 & 306783379) == 306783378 || (i17 & 3) != 2 || !composerStartRestartGroup.getSkipping()) {
                                            Modifier.Companion companion = i9 == 0 ? Modifier.INSTANCE : modifier2;
                                            Shape rectangleShape = i5 == 0 ? RectangleShapeKt.getRectangleShape() : shape2;
                                            long jM5212getUnspecified0d7_KjU2 = i6 == 0 ? Color.INSTANCE.m5212getUnspecified0d7_KjU() : j3;
                                            if (i7 != 0) {
                                                paddingValuesM1161PaddingValues0680j_4 = PaddingKt.m1161PaddingValues0680j_4(Dp.m7925constructorimpl(0));
                                            }
                                            if (i8 != 0) {
                                                jM5212getUnspecified0d7_KjU = Color.INSTANCE.m5212getUnspecified0d7_KjU();
                                            }
                                            str2 = i10 == 0 ? null : str;
                                            Function2<? super Composer, ? super Integer, Unit> function27 = i11 == 0 ? null : function2;
                                            Function2<? super Composer, ? super Integer, Unit> function28 = i13 == 0 ? null : function22;
                                            Function2<? super Composer, ? super Integer, Unit> function29 = i15 == 0 ? null : function23;
                                            Alignment.Vertical centerVertically = i16 == 0 ? Alignment.INSTANCE.getCenterVertically() : vertical;
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(99038477, i4, i17, "com.composeunstyled.TextInput (TextField.kt:339)");
                                            }
                                            long j7 = jM5212getUnspecified0d7_KjU2;
                                            int i20 = i17;
                                            Modifier modifier4 = companion;
                                            Shape shape4 = rectangleShape;
                                            Modifier modifierPointerHoverIcon$default = PointerIconKt.pointerHoverIcon$default(BackgroundKt.m593backgroundbw27NRU$default(ClipKt.clip(companion, rectangleShape), j7, null, 2, null), PointerIcon.INSTANCE.getText(), false, 2, null);
                                            composerStartRestartGroup.startReplaceGroup(686717340);
                                            List listCreateListBuilder = CollectionsKt.createListBuilder();
                                            composerStartRestartGroup.startReplaceGroup(686718198);
                                            if (str2 == null) {
                                                Modifier.Companion companion2 = Modifier.INSTANCE;
                                                composerStartRestartGroup.startReplaceGroup(5004770);
                                                boolean z = (i4 & 3670016) == 1048576;
                                                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                                                if (z || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                                    objRememberedValue = new Function1() { // from class: com.composeunstyled.TextFieldKt$$ExternalSyntheticLambda5
                                                        @Override // kotlin.jvm.functions.Function1
                                                        public final Object invoke(Object obj) {
                                                            return TextFieldKt.TextInput_pfExLkk$lambda$29$lambda$28$lambda$27(str2, (SemanticsPropertyReceiver) obj);
                                                        }
                                                    };
                                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                                }
                                                composerStartRestartGroup.endReplaceGroup();
                                                j4 = jM5212getUnspecified0d7_KjU;
                                                listCreateListBuilder.add(SemanticsModifierKt.semantics$default(companion2, false, (Function1) objRememberedValue, 1, null));
                                            } else {
                                                j4 = jM5212getUnspecified0d7_KjU;
                                            }
                                            composerStartRestartGroup.endReplaceGroup();
                                            List listBuild = CollectionsKt.build(listCreateListBuilder);
                                            Modifier.Companion companion3 = Modifier.INSTANCE;
                                            Intrinsics.checkNotNull(companion3, "null cannot be cast to non-null type androidx.compose.ui.Modifier");
                                            Modifier.Companion companionThen = companion3;
                                            it = listBuild.iterator();
                                            while (it.hasNext()) {
                                                companionThen = companionThen.then((Modifier) it.next());
                                            }
                                            composerStartRestartGroup.endReplaceGroup();
                                            Modifier modifierThen = modifierPointerHoverIcon$default.then(PaddingKt.padding(companionThen, paddingValuesM1161PaddingValues0680j_4));
                                            Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
                                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5124L58,100@5187L130:Row.kt#2w3rfo");
                                            Alignment.Vertical vertical3 = centerVertically;
                                            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, vertical3, composerStartRestartGroup, 6 | (((((i20 << 6) & 896) | 48) >> 3) & 112));
                                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                                            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                                            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                                            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierThen);
                                            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                                            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                                                ComposablesKt.invalidApplier();
                                            }
                                            composerStartRestartGroup.startReusableNode();
                                            if (!composerStartRestartGroup.getInserting()) {
                                                composerStartRestartGroup.createNode(constructor);
                                            } else {
                                                composerStartRestartGroup.useNode();
                                            }
                                            composerM4495constructorimpl = Updater.m4495constructorimpl(composerStartRestartGroup);
                                            Updater.m4502setimpl(composerM4495constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                            Updater.m4502setimpl(composerM4495constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                            setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                            if (!composerM4495constructorimpl.getInserting() || !Intrinsics.areEqual(composerM4495constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                                composerM4495constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                                composerM4495constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                            }
                                            Updater.m4502setimpl(composerM4495constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407735110, "C101@5232L9:Row.kt#2w3rfo");
                                            Function2<? super Composer, ? super Integer, Unit> function210 = function27;
                                            Function2<? super Composer, ? super Integer, Unit> function211 = function28;
                                            Function2<? super Composer, ? super Integer, Unit> function212 = function29;
                                            CompositionLocalKt.CompositionLocalProvider(UtilsKt.getLocalContentColor().provides(Color.m5166boximpl(j4)), ComposableLambdaKt.rememberComposableLambda(-1847335063, true, new TextFieldKt$TextInput$2$1(function211, TextInput, RowScopeInstance.INSTANCE, function212, function210), composerStartRestartGroup, 54), composerStartRestartGroup, ProvidedValue.$stable | 48);
                                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                            composerStartRestartGroup.endNode();
                                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                            composer2 = composerStartRestartGroup;
                                            vertical2 = vertical3;
                                            shape3 = shape4;
                                            j5 = j4;
                                            paddingValues2 = paddingValuesM1161PaddingValues0680j_4;
                                            function24 = function211;
                                            modifier3 = modifier4;
                                            String str4 = str2;
                                            function25 = function212;
                                            j6 = j7;
                                            function26 = function210;
                                            str3 = str4;
                                        } else {
                                            composerStartRestartGroup.skipToGroupEnd();
                                            str3 = str;
                                            function24 = function22;
                                            composer2 = composerStartRestartGroup;
                                            modifier3 = modifier2;
                                            shape3 = shape2;
                                            function26 = function2;
                                            j5 = jM5212getUnspecified0d7_KjU;
                                            paddingValues2 = paddingValuesM1161PaddingValues0680j_4;
                                            j6 = j3;
                                            function25 = function23;
                                            vertical2 = vertical;
                                        }
                                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                                        if (scopeUpdateScopeEndRestartGroup == null) {
                                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.composeunstyled.TextFieldKt$$ExternalSyntheticLambda6
                                                @Override // kotlin.jvm.functions.Function2
                                                public final Object invoke(Object obj, Object obj2) {
                                                    return TextFieldKt.TextInput_pfExLkk$lambda$31(TextInput, modifier3, shape3, j6, paddingValues2, j5, str3, function26, function24, function25, vertical2, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                                                }
                                            });
                                            return;
                                        }
                                        return;
                                    }
                                    i18 = i2 | (composerStartRestartGroup.changed(vertical) ? 4 : 2);
                                }
                                i17 = i18;
                                if ((i4 & 306783379) == 306783378) {
                                    if (i9 == 0) {
                                    }
                                    if (i5 == 0) {
                                    }
                                    if (i6 == 0) {
                                    }
                                    if (i7 != 0) {
                                    }
                                    if (i8 != 0) {
                                    }
                                    if (i10 == 0) {
                                    }
                                    if (i11 == 0) {
                                    }
                                    if (i13 == 0) {
                                    }
                                    if (i15 == 0) {
                                    }
                                    if (i16 == 0) {
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                    }
                                    long j72 = jM5212getUnspecified0d7_KjU2;
                                    int i202 = i17;
                                    Modifier modifier42 = companion;
                                    Shape shape42 = rectangleShape;
                                    Modifier modifierPointerHoverIcon$default2 = PointerIconKt.pointerHoverIcon$default(BackgroundKt.m593backgroundbw27NRU$default(ClipKt.clip(companion, rectangleShape), j72, null, 2, null), PointerIcon.INSTANCE.getText(), false, 2, null);
                                    composerStartRestartGroup.startReplaceGroup(686717340);
                                    List listCreateListBuilder2 = CollectionsKt.createListBuilder();
                                    composerStartRestartGroup.startReplaceGroup(686718198);
                                    if (str2 == null) {
                                    }
                                    composerStartRestartGroup.endReplaceGroup();
                                    List listBuild2 = CollectionsKt.build(listCreateListBuilder2);
                                    Modifier.Companion companion32 = Modifier.INSTANCE;
                                    Intrinsics.checkNotNull(companion32, "null cannot be cast to non-null type androidx.compose.ui.Modifier");
                                    Modifier.Companion companionThen2 = companion32;
                                    it = listBuild2.iterator();
                                    while (it.hasNext()) {
                                    }
                                    composerStartRestartGroup.endReplaceGroup();
                                    Modifier modifierThen2 = modifierPointerHoverIcon$default2.then(PaddingKt.padding(companionThen2, paddingValuesM1161PaddingValues0680j_4));
                                    Arrangement.HorizontalOrVertical spaceBetween2 = Arrangement.INSTANCE.getSpaceBetween();
                                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5124L58,100@5187L130:Row.kt#2w3rfo");
                                    Alignment.Vertical vertical32 = centerVertically;
                                    MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(spaceBetween2, vertical32, composerStartRestartGroup, 6 | (((((i202 << 6) & 896) | 48) >> 3) & 112));
                                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                                    CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                                    Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierThen2);
                                    Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                                    }
                                    composerStartRestartGroup.startReusableNode();
                                    if (!composerStartRestartGroup.getInserting()) {
                                    }
                                    composerM4495constructorimpl = Updater.m4495constructorimpl(composerStartRestartGroup);
                                    Updater.m4502setimpl(composerM4495constructorimpl, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                    Updater.m4502setimpl(composerM4495constructorimpl, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                    setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                    if (!composerM4495constructorimpl.getInserting()) {
                                        composerM4495constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                        composerM4495constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                        Updater.m4502setimpl(composerM4495constructorimpl, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407735110, "C101@5232L9:Row.kt#2w3rfo");
                                        Function2<? super Composer, ? super Integer, Unit> function2102 = function27;
                                        Function2<? super Composer, ? super Integer, Unit> function2112 = function28;
                                        Function2<? super Composer, ? super Integer, Unit> function2122 = function29;
                                        CompositionLocalKt.CompositionLocalProvider(UtilsKt.getLocalContentColor().provides(Color.m5166boximpl(j4)), ComposableLambdaKt.rememberComposableLambda(-1847335063, true, new TextFieldKt$TextInput$2$1(function2112, TextInput, RowScopeInstance.INSTANCE, function2122, function2102), composerStartRestartGroup, 54), composerStartRestartGroup, ProvidedValue.$stable | 48);
                                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                        composerStartRestartGroup.endNode();
                                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                        if (ComposerKt.isTraceInProgress()) {
                                        }
                                        composer2 = composerStartRestartGroup;
                                        vertical2 = vertical32;
                                        shape3 = shape42;
                                        j5 = j4;
                                        paddingValues2 = paddingValuesM1161PaddingValues0680j_4;
                                        function24 = function2112;
                                        modifier3 = modifier42;
                                        String str42 = str2;
                                        function25 = function2122;
                                        j6 = j72;
                                        function26 = function2102;
                                        str3 = str42;
                                    }
                                }
                                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                                if (scopeUpdateScopeEndRestartGroup == null) {
                                }
                            }
                            i15 = i14;
                            i16 = i3 & 512;
                            if (i16 != 0) {
                            }
                            i17 = i18;
                            if ((i4 & 306783379) == 306783378) {
                            }
                            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup == null) {
                            }
                        }
                        i13 = i12;
                        i14 = i3 & 256;
                        if (i14 == 0) {
                        }
                        i15 = i14;
                        i16 = i3 & 512;
                        if (i16 != 0) {
                        }
                        i17 = i18;
                        if ((i4 & 306783379) == 306783378) {
                        }
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup == null) {
                        }
                    }
                    paddingValuesM1161PaddingValues0680j_4 = paddingValues;
                    i8 = i3 & 16;
                    if (i8 != 0) {
                    }
                    i10 = i3 & 32;
                    if (i10 != 0) {
                    }
                    i11 = i3 & 64;
                    if (i11 != 0) {
                    }
                    i12 = i3 & 128;
                    if (i12 != 0) {
                    }
                    i13 = i12;
                    i14 = i3 & 256;
                    if (i14 == 0) {
                    }
                    i15 = i14;
                    i16 = i3 & 512;
                    if (i16 != 0) {
                    }
                    i17 = i18;
                    if ((i4 & 306783379) == 306783378) {
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                    }
                }
                j3 = j;
                i7 = i3 & 8;
                if (i7 == 0) {
                }
                paddingValuesM1161PaddingValues0680j_4 = paddingValues;
                i8 = i3 & 16;
                if (i8 != 0) {
                }
                i10 = i3 & 32;
                if (i10 != 0) {
                }
                i11 = i3 & 64;
                if (i11 != 0) {
                }
                i12 = i3 & 128;
                if (i12 != 0) {
                }
                i13 = i12;
                i14 = i3 & 256;
                if (i14 == 0) {
                }
                i15 = i14;
                i16 = i3 & 512;
                if (i16 != 0) {
                }
                i17 = i18;
                if ((i4 & 306783379) == 306783378) {
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup == null) {
                }
            }
            shape2 = shape;
            i6 = i3 & 4;
            if (i6 != 0) {
            }
            j3 = j;
            i7 = i3 & 8;
            if (i7 == 0) {
            }
            paddingValuesM1161PaddingValues0680j_4 = paddingValues;
            i8 = i3 & 16;
            if (i8 != 0) {
            }
            i10 = i3 & 32;
            if (i10 != 0) {
            }
            i11 = i3 & 64;
            if (i11 != 0) {
            }
            i12 = i3 & 128;
            if (i12 != 0) {
            }
            i13 = i12;
            i14 = i3 & 256;
            if (i14 == 0) {
            }
            i15 = i14;
            i16 = i3 & 512;
            if (i16 != 0) {
            }
            i17 = i18;
            if ((i4 & 306783379) == 306783378) {
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
            }
        }
        modifier2 = modifier;
        i5 = i3 & 2;
        if (i5 == 0) {
        }
        shape2 = shape;
        i6 = i3 & 4;
        if (i6 != 0) {
        }
        j3 = j;
        i7 = i3 & 8;
        if (i7 == 0) {
        }
        paddingValuesM1161PaddingValues0680j_4 = paddingValues;
        i8 = i3 & 16;
        if (i8 != 0) {
        }
        i10 = i3 & 32;
        if (i10 != 0) {
        }
        i11 = i3 & 64;
        if (i11 != 0) {
        }
        i12 = i3 & 128;
        if (i12 != 0) {
        }
        i13 = i12;
        i14 = i3 & 256;
        if (i14 == 0) {
        }
        i15 = i14;
        i16 = i3 & 512;
        if (i16 != 0) {
        }
        i17 = i18;
        if ((i4 & 306783379) == 306783378) {
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TextInput_pfExLkk$lambda$29$lambda$28$lambda$27(String str, SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.setContentDescription(semantics, str);
        return Unit.INSTANCE;
    }

    private static final TextFieldValue TextField_RM0IcR4$lambda$12(State<TextFieldValue> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextFieldValue TextField_PNcJ320$lambda$25(State<TextFieldValue> state) {
        return state.getValue();
    }
}
