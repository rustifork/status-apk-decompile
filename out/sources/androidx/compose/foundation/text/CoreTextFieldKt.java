package androidx.compose.foundation.text;

import androidx.compose.foundation.ComposeFoundationFlags;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.relocation.BringIntoViewRequester;
import androidx.compose.foundation.relocation.BringIntoViewRequesterKt;
import androidx.compose.foundation.text.CoreTextFieldKt;
import androidx.compose.foundation.text.handwriting.StylusHandwritingKt;
import androidx.compose.foundation.text.input.internal.CoreTextFieldSemanticsModifier;
import androidx.compose.foundation.text.input.internal.LegacyAdaptingPlatformTextInputModifierNodeKt;
import androidx.compose.foundation.text.input.internal.LegacyPlatformTextInputServiceAdapter;
import androidx.compose.foundation.text.input.internal.LegacyPlatformTextInputServiceAdapter_androidKt;
import androidx.compose.foundation.text.selection.OffsetProvider;
import androidx.compose.foundation.text.selection.PlatformSelectionBehaviors_androidKt;
import androidx.compose.foundation.text.selection.SelectedTextType;
import androidx.compose.foundation.text.selection.SelectionGesturesKt;
import androidx.compose.foundation.text.selection.SelectionHandleAnchor;
import androidx.compose.foundation.text.selection.SelectionHandleInfo;
import androidx.compose.foundation.text.selection.SelectionHandlesKt;
import androidx.compose.foundation.text.selection.SimpleLayoutKt;
import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import androidx.compose.foundation.text.selection.TextFieldSelectionManagerKt;
import androidx.compose.foundation.text.selection.TextFieldSelectionManager_androidKt;
import androidx.compose.foundation.text.selection.TextSelectionColors;
import androidx.compose.foundation.text.selection.TextSelectionColorsKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScope;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.focus.FocusManager;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.focus.FocusState;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.compose.ui.input.key.KeyEvent;
import androidx.compose.ui.input.key.KeyInputModifierKt;
import androidx.compose.ui.input.pointer.PointerIcon;
import androidx.compose.ui.input.pointer.PointerIconKt;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.AlignmentLineKt;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.OnGloballyPositionedModifierKt;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.Clipboard;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.SoftwareKeyboardController;
import androidx.compose.ui.platform.TextToolbar;
import androidx.compose.ui.platform.WindowInfo;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.input.ImeOptions;
import androidx.compose.ui.text.input.KeyboardType;
import androidx.compose.ui.text.input.OffsetMapping;
import androidx.compose.ui.text.input.PasswordVisualTransformation;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.input.TextInputService;
import androidx.compose.ui.text.input.TextInputSession;
import androidx.compose.ui.text.input.TransformedText;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import androidx.compose.ui.unit.Density;
import androidx.profileinstaller.ProfileVerifier;
import com.google.android.exoplayer2.C;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import org.bouncycastle.asn1.cmc.BodyPartID;
import org.bouncycastle.crypto.CryptoServicesPermission;

/* JADX INFO: compiled from: CoreTextField.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000¨\u0001\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aú\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u00132\b\b\u0002\u0010\u001c\u001a\u00020\u001323\b\u0002\u0010\u001d\u001a-\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\u00010\u001e¢\u0006\u0002\b\u001f¢\u0006\f\b \u0012\b\b!\u0012\u0004\b\b(\"\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\u001f2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010$H\u0001¢\u0006\u0002\u0010%\u001a0\u0010&\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010'\u001a\u00020(2\u0011\u0010)\u001a\r\u0012\u0004\u0012\u00020\u00010\u001e¢\u0006\u0002\b\u001fH\u0003¢\u0006\u0002\u0010*\u001a\u001c\u0010+\u001a\u00020\u0007*\u00020\u00072\u0006\u0010,\u001a\u00020-2\u0006\u0010'\u001a\u00020(H\u0002\u001a \u0010.\u001a\u00020\u00012\u0006\u0010,\u001a\u00020-2\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u00020\u0013H\u0000\u001a0\u00102\u001a\u00020\u00012\u0006\u00103\u001a\u0002042\u0006\u0010,\u001a\u00020-2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u00105\u001a\u000206H\u0002\u001a\u0010\u00107\u001a\u00020\u00012\u0006\u0010,\u001a\u00020-H\u0002\u001a2\u00108\u001a\u00020\u0001*\u0002092\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020\r2\u0006\u00105\u001a\u000206H\u0080@¢\u0006\u0002\u0010=\u001a\u001d\u0010>\u001a\u00020\u00012\u0006\u0010'\u001a\u00020(2\u0006\u0010?\u001a\u00020\u0013H\u0003¢\u0006\u0002\u0010@\u001a\u0015\u0010A\u001a\u00020\u00012\u0006\u0010'\u001a\u00020(H\u0001¢\u0006\u0002\u0010B\u001a \u0010C\u001a\u00020\u00012\u0006\u0010,\u001a\u00020-2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u00105\u001a\u000206H\u0002\u001a\u001c\u0010D\u001a\u00020\u0007*\u00020\u00072\u0006\u0010E\u001a\u00020(2\u0006\u0010F\u001a\u00020GH\u0002¨\u0006H²\u0006\n\u0010I\u001a\u00020\u0013X\u008a\u0084\u0002"}, d2 = {"CoreTextField", "", "value", "Landroidx/compose/ui/text/input/TextFieldValue;", "onValueChange", "Lkotlin/Function1;", "modifier", "Landroidx/compose/ui/Modifier;", "textStyle", "Landroidx/compose/ui/text/TextStyle;", "visualTransformation", "Landroidx/compose/ui/text/input/VisualTransformation;", "onTextLayout", "Landroidx/compose/ui/text/TextLayoutResult;", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "cursorBrush", "Landroidx/compose/ui/graphics/Brush;", "softWrap", "", "maxLines", "", "minLines", "imeOptions", "Landroidx/compose/ui/text/input/ImeOptions;", "keyboardActions", "Landroidx/compose/foundation/text/KeyboardActions;", "enabled", "readOnly", "decorationBox", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ParameterName;", "name", "innerTextField", "textScrollerPosition", "Landroidx/compose/foundation/text/TextFieldScrollerPosition;", "(Landroidx/compose/ui/text/input/TextFieldValue;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/input/VisualTransformation;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Brush;ZIILandroidx/compose/ui/text/input/ImeOptions;Landroidx/compose/foundation/text/KeyboardActions;ZZLkotlin/jvm/functions/Function3;Landroidx/compose/foundation/text/TextFieldScrollerPosition;Landroidx/compose/runtime/Composer;III)V", "CoreTextFieldRootBox", "manager", "Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;", "content", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "previewKeyEventToDeselectOnBack", "state", "Landroidx/compose/foundation/text/LegacyTextFieldState;", "tapToFocus", "focusRequester", "Landroidx/compose/ui/focus/FocusRequester;", "allowKeyboard", "startInputSession", "textInputService", "Landroidx/compose/ui/text/input/TextInputService;", "offsetMapping", "Landroidx/compose/ui/text/input/OffsetMapping;", "endInputSession", "bringSelectionEndIntoView", "Landroidx/compose/foundation/relocation/BringIntoViewRequester;", "textDelegate", "Landroidx/compose/foundation/text/TextDelegate;", "textLayoutResult", "(Landroidx/compose/foundation/relocation/BringIntoViewRequester;Landroidx/compose/ui/text/input/TextFieldValue;Landroidx/compose/foundation/text/TextDelegate;Landroidx/compose/ui/text/TextLayoutResult;Landroidx/compose/ui/text/input/OffsetMapping;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "SelectionToolbarAndHandles", "show", "(Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;ZLandroidx/compose/runtime/Composer;I)V", "TextFieldCursorHandle", "(Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;Landroidx/compose/runtime/Composer;I)V", "notifyFocusedRect", "addContextMenuComponents", "textFieldSelectionManager", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "foundation_release", "writeable"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class CoreTextFieldKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CoreTextField$lambda$41(TextFieldValue textFieldValue, Function1 function1, Modifier modifier, TextStyle textStyle, VisualTransformation visualTransformation, Function1 function12, MutableInteractionSource mutableInteractionSource, Brush brush, boolean z, int i, int i2, ImeOptions imeOptions, KeyboardActions keyboardActions, boolean z2, boolean z3, Function3 function3, TextFieldScrollerPosition textFieldScrollerPosition, int i3, int i4, int i5, Composer composer, int i6) {
        CoreTextField(textFieldValue, function1, modifier, textStyle, visualTransformation, function12, mutableInteractionSource, brush, z, i, i2, imeOptions, keyboardActions, z2, z3, function3, textFieldScrollerPosition, composer, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), RecomposeScopeImplKt.updateChangedFlags(i4), i5);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CoreTextFieldRootBox$lambda$43(Modifier modifier, TextFieldSelectionManager textFieldSelectionManager, Function2 function2, int i, Composer composer, int i2) {
        CoreTextFieldRootBox(modifier, textFieldSelectionManager, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SelectionToolbarAndHandles$lambda$49(TextFieldSelectionManager textFieldSelectionManager, boolean z, int i, Composer composer, int i2) {
        SelectionToolbarAndHandles(textFieldSelectionManager, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TextFieldCursorHandle$lambda$55(TextFieldSelectionManager textFieldSelectionManager, int i, Composer composer, int i2) {
        TextFieldCursorHandle(textFieldSelectionManager, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CoreTextField$lambda$1$lambda$0(TextLayoutResult textLayoutResult) {
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x077e  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x079e  */
    /* JADX WARN: Removed duplicated region for block: B:365:0x07d9 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:367:0x07dd  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x0819  */
    /* JADX WARN: Removed duplicated region for block: B:377:0x0821  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:380:0x082a  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x0836  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x0878  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x0897  */
    /* JADX WARN: Removed duplicated region for block: B:393:0x0899  */
    /* JADX WARN: Removed duplicated region for block: B:396:0x089f  */
    /* JADX WARN: Removed duplicated region for block: B:397:0x08a1  */
    /* JADX WARN: Removed duplicated region for block: B:404:0x08c1  */
    /* JADX WARN: Removed duplicated region for block: B:407:0x0916  */
    /* JADX WARN: Removed duplicated region for block: B:408:0x0918  */
    /* JADX WARN: Removed duplicated region for block: B:415:0x0931  */
    /* JADX WARN: Removed duplicated region for block: B:418:0x0958  */
    /* JADX WARN: Removed duplicated region for block: B:419:0x095a  */
    /* JADX WARN: Removed duplicated region for block: B:422:0x096b  */
    /* JADX WARN: Removed duplicated region for block: B:423:0x096d  */
    /* JADX WARN: Removed duplicated region for block: B:430:0x0988  */
    /* JADX WARN: Removed duplicated region for block: B:439:0x09df  */
    /* JADX WARN: Removed duplicated region for block: B:442:0x0a13  */
    /* JADX WARN: Removed duplicated region for block: B:445:0x0a1e  */
    /* JADX WARN: Removed duplicated region for block: B:449:0x0a44  */
    /* JADX WARN: Removed duplicated region for block: B:450:0x0a46  */
    /* JADX WARN: Removed duplicated region for block: B:453:0x0a4d  */
    /* JADX WARN: Removed duplicated region for block: B:455:0x0a53  */
    /* JADX WARN: Removed duplicated region for block: B:461:0x0a62  */
    /* JADX WARN: Removed duplicated region for block: B:463:0x0a6a  */
    /* JADX WARN: Removed duplicated region for block: B:466:0x0a8d  */
    /* JADX WARN: Removed duplicated region for block: B:467:0x0a90  */
    /* JADX WARN: Removed duplicated region for block: B:473:0x0ad2  */
    /* JADX WARN: Removed duplicated region for block: B:476:0x0af7  */
    /* JADX WARN: Removed duplicated region for block: B:479:0x0b02  */
    /* JADX WARN: Removed duplicated region for block: B:483:0x0b49  */
    /* JADX WARN: Removed duplicated region for block: B:485:0x0b51  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:495:0x0bba  */
    /* JADX WARN: Removed duplicated region for block: B:497:0x0bbd  */
    /* JADX WARN: Removed duplicated region for block: B:498:0x0bc6  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:501:0x0c15  */
    /* JADX WARN: Removed duplicated region for block: B:503:0x0c38  */
    /* JADX WARN: Removed duplicated region for block: B:506:0x0c5d  */
    /* JADX WARN: Removed duplicated region for block: B:508:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0104  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void CoreTextField(final TextFieldValue textFieldValue, final Function1<? super TextFieldValue, Unit> function1, Modifier modifier, TextStyle textStyle, VisualTransformation visualTransformation, Function1<? super TextLayoutResult, Unit> function12, MutableInteractionSource mutableInteractionSource, Brush brush, boolean z, int i, int i2, ImeOptions imeOptions, KeyboardActions keyboardActions, boolean z2, boolean z3, Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> function3, TextFieldScrollerPosition textFieldScrollerPosition, Composer composer, final int i3, final int i4, final int i5) {
        int i6;
        int i7;
        Modifier modifier2;
        int i8;
        TextStyle textStyle2;
        int i9;
        int i10;
        Function1<? super TextLayoutResult, Unit> function13;
        int i11;
        MutableInteractionSource mutableInteractionSource2;
        int i12;
        SolidColor solidColor;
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
        final int i28;
        final KeyboardActions keyboardActions2;
        final boolean z4;
        final Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> function32;
        final TextFieldScrollerPosition textFieldScrollerPosition2;
        Composer composer2;
        final Brush brush2;
        final MutableInteractionSource mutableInteractionSource3;
        final Function1<? super TextLayoutResult, Unit> function14;
        final TextStyle textStyle3;
        final Modifier modifier3;
        final VisualTransformation visualTransformation2;
        final boolean z5;
        final int i29;
        final ImeOptions imeOptions2;
        final boolean z6;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        MutableInteractionSource mutableInteractionSource4;
        ImeOptions imeOptions3;
        KeyboardActions keyboardActions3;
        Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> lambda$559628295$foundation_release;
        TextFieldScrollerPosition textFieldScrollerPosition3;
        boolean z7;
        boolean z8;
        int i30;
        final Function1<? super TextLayoutResult, Unit> function15;
        boolean z9;
        VisualTransformation visualTransformation3;
        Modifier modifier4;
        ImeOptions imeOptions4;
        int i31;
        int i32;
        Brush brush3;
        MutableInteractionSource mutableInteractionSource5;
        Brush brush4;
        LegacyPlatformTextInputServiceAdapter legacyPlatformTextInputServiceAdapter;
        WindowInfo windowInfo;
        int i33;
        TextFieldScrollerPosition textFieldScrollerPosition4;
        TextFieldScrollerPosition textFieldScrollerPosition5;
        AnnotatedString annotatedString;
        TextStyle textStyle4;
        boolean z10;
        FontFamily.Resolver resolver;
        FocusManager focusManager;
        final LegacyTextFieldState legacyTextFieldState;
        boolean z11;
        boolean zChangedInstance;
        final TextFieldSelectionManager textFieldSelectionManager;
        final LegacyTextFieldState legacyTextFieldState2;
        boolean z12;
        final TextInputService textInputService;
        ImeOptions imeOptions5;
        final OffsetMapping offsetMapping;
        CoroutineScope coroutineScope;
        BringIntoViewRequester bringIntoViewRequester;
        VisualTransformation visualTransformation4;
        String str;
        boolean z13;
        final TextFieldSelectionManager textFieldSelectionManager2;
        boolean zChanged;
        boolean z14;
        boolean z15;
        boolean z16;
        CoreTextFieldKt$CoreTextField$2$1 coreTextFieldKt$CoreTextField$2$1RememberedValue;
        State state;
        boolean zChangedInstance2;
        Object objRememberedValue;
        boolean zChangedInstance3;
        Object objRememberedValue2;
        FocusRequester focusRequester;
        boolean z17;
        final boolean z18;
        boolean zChangedInstance4;
        Object objRememberedValue3;
        final TextFieldValue textFieldValue2;
        final WindowInfo windowInfo2;
        boolean zChangedInstance5;
        Object objRememberedValue4;
        boolean z19;
        WindowInfo windowInfo3;
        boolean zChangedInstance6;
        Modifier modifier5;
        boolean zChangedInstance7;
        Object objRememberedValue5;
        boolean zChanged2;
        int i34;
        final long jM5186unboximpl;
        boolean zChangedInstance8;
        Object objRememberedValue6;
        final boolean z20;
        Modifier.Companion companionTextFieldMagnifier;
        String str2;
        Composer composerStartRestartGroup = composer.startRestartGroup(31062401);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(CoreTextField)N(value,onValueChange,modifier,textStyle,visualTransformation,onTextLayout,interactionSource,cursorBrush,softWrap,maxLines,minLines,imeOptions,keyboardActions,enabled,readOnly,decorationBox,textScrollerPosition)212@12013L29,213@12083L58,214@12187L72,219@12317L7,220@12378L7,221@12446L7,222@12511L7,223@12556L7,224@12625L7,245@13467L277,257@14049L21,259@14095L453,288@14948L26,291@15041L24,292@15099L37,294@15156L51,300@15445L7,302@15540L7,303@15597L7,319@16182L1514,354@17803L42,355@17871L971,355@17850L992,381@18912L28,382@19008L992,411@20291L577,429@20939L1606,482@23157L48,482@23131L74,484@23240L503,484@23211L532,516@24417L987,533@25467L7,535@25536L151,567@26896L5409,567@26843L5462:CoreTextField.kt#423gt5");
        if ((i5 & 1) != 0) {
            i6 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i6 = (composerStartRestartGroup.changed(textFieldValue) ? 4 : 2) | i3;
        } else {
            i6 = i3;
        }
        if ((i5 & 2) != 0) {
            i6 |= 48;
        } else {
            if ((i3 & 48) == 0) {
                i6 |= composerStartRestartGroup.changedInstance(function1) ? 32 : 16;
            }
            i7 = i5 & 4;
            if (i7 == 0) {
                i6 |= 384;
            } else {
                if ((i3 & 384) == 0) {
                    modifier2 = modifier;
                    i6 |= composerStartRestartGroup.changed(modifier2) ? 256 : 128;
                }
                i8 = i5 & 8;
                if (i8 != 0) {
                    i6 |= 3072;
                } else {
                    if ((i3 & 3072) == 0) {
                        textStyle2 = textStyle;
                        i6 |= composerStartRestartGroup.changed(textStyle2) ? 2048 : 1024;
                    }
                    i9 = i5 & 16;
                    if (i9 == 0) {
                        i6 |= 24576;
                    } else {
                        if ((i3 & 24576) == 0) {
                            i6 |= composerStartRestartGroup.changed(visualTransformation) ? 16384 : 8192;
                        }
                        i10 = i5 & 32;
                        if (i10 != 0) {
                            i6 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                            function13 = function12;
                        } else {
                            function13 = function12;
                            if ((i3 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                                i6 |= composerStartRestartGroup.changedInstance(function13) ? 131072 : 65536;
                            }
                        }
                        i11 = i5 & 64;
                        if (i11 != 0) {
                            i6 |= 1572864;
                            mutableInteractionSource2 = mutableInteractionSource;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                            if ((i3 & 1572864) == 0) {
                                i6 |= composerStartRestartGroup.changed(mutableInteractionSource2) ? 1048576 : 524288;
                            }
                        }
                        i12 = i5 & 128;
                        if (i12 != 0) {
                            i6 |= 12582912;
                            solidColor = brush;
                        } else {
                            solidColor = brush;
                            if ((i3 & 12582912) == 0) {
                                i6 |= composerStartRestartGroup.changed(solidColor) ? 8388608 : 4194304;
                            }
                        }
                        i13 = i5 & 256;
                        if (i13 != 0) {
                            i6 |= 100663296;
                        } else {
                            if ((i3 & 100663296) == 0) {
                                i14 = i13;
                                i6 |= composerStartRestartGroup.changed(z) ? 67108864 : 33554432;
                            }
                            i15 = i5 & 512;
                            if (i15 == 0) {
                                i6 |= C.ENCODING_PCM_32BIT;
                            } else {
                                if ((i3 & C.ENCODING_PCM_32BIT) == 0) {
                                    i16 = i15;
                                    i6 |= composerStartRestartGroup.changed(i) ? 536870912 : 268435456;
                                }
                                i17 = i5 & 1024;
                                if (i17 != 0) {
                                    i19 = i4 | 6;
                                    i18 = i17;
                                } else if ((i4 & 6) == 0) {
                                    i18 = i17;
                                    i19 = i4 | (composerStartRestartGroup.changed(i2) ? 4 : 2);
                                } else {
                                    i18 = i17;
                                    i19 = i4;
                                }
                                if ((i4 & 48) == 0) {
                                    i19 |= ((i5 & 2048) == 0 && composerStartRestartGroup.changed(imeOptions)) ? 32 : 16;
                                }
                                int i35 = i19;
                                i20 = i5 & 4096;
                                if (i20 != 0) {
                                    i21 = i35 | 384;
                                } else if ((i4 & 384) == 0) {
                                    i21 = i35 | (composerStartRestartGroup.changed(keyboardActions) ? 256 : 128);
                                } else {
                                    i21 = i35;
                                }
                                i22 = i5 & 8192;
                                if (i22 != 0) {
                                    i23 = i21 | 3072;
                                } else {
                                    int i36 = i21;
                                    if ((i4 & 3072) == 0) {
                                        i23 = i36 | (composerStartRestartGroup.changed(z2) ? 2048 : 1024);
                                    } else {
                                        i23 = i36;
                                    }
                                }
                                i24 = i5 & 16384;
                                if (i24 == 0) {
                                    i25 = i23;
                                    if ((i4 & 24576) == 0) {
                                        i25 |= composerStartRestartGroup.changed(z3) ? 16384 : 8192;
                                    }
                                    i26 = i5 & 32768;
                                    if (i26 == 0) {
                                        i25 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                                    } else if ((i4 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                                        i25 |= composerStartRestartGroup.changedInstance(function3) ? 131072 : 65536;
                                    }
                                    i27 = i5 & 65536;
                                    if (i27 == 0) {
                                        i25 |= 1572864;
                                    } else if ((i4 & 1572864) == 0) {
                                        i25 |= composerStartRestartGroup.changed(textFieldScrollerPosition) ? 1048576 : 524288;
                                    }
                                    if (!composerStartRestartGroup.shouldExecute((i6 & 306783379) == 306783378 || (i25 & 599187) != 599186, i6 & 1)) {
                                        composerStartRestartGroup.startDefaults();
                                        ComposerKt.sourceInformation(composerStartRestartGroup, "197@11338L2");
                                        if ((i3 & 1) != 0 && !composerStartRestartGroup.getDefaultsInvalid()) {
                                            composerStartRestartGroup.skipToGroupEnd();
                                            if ((i5 & 2048) != 0) {
                                                i25 &= -113;
                                            }
                                            MutableInteractionSource mutableInteractionSource6 = mutableInteractionSource2;
                                            brush3 = solidColor;
                                            mutableInteractionSource5 = mutableInteractionSource6;
                                            visualTransformation3 = visualTransformation;
                                            i32 = i;
                                            i31 = i2;
                                            keyboardActions3 = keyboardActions;
                                            z7 = z2;
                                            z8 = z3;
                                            lambda$559628295$foundation_release = function3;
                                            textFieldScrollerPosition3 = textFieldScrollerPosition;
                                            function15 = function13;
                                            modifier4 = modifier2;
                                            i30 = i25;
                                            z9 = z;
                                            imeOptions4 = imeOptions;
                                        } else {
                                            if (i7 != 0) {
                                                modifier2 = Modifier.INSTANCE;
                                            }
                                            if (i8 != 0) {
                                                textStyle2 = TextStyle.INSTANCE.getDefault();
                                            }
                                            VisualTransformation none = i9 != 0 ? VisualTransformation.INSTANCE.getNone() : visualTransformation;
                                            if (i10 != 0) {
                                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -213793597, "CC(remember):CoreTextField.kt#9igjgp");
                                                Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                                                if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                                                    objRememberedValue7 = new Function1() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$$ExternalSyntheticLambda7
                                                        @Override // kotlin.jvm.functions.Function1
                                                        public final Object invoke(Object obj) {
                                                            return CoreTextFieldKt.CoreTextField$lambda$1$lambda$0((TextLayoutResult) obj);
                                                        }
                                                    };
                                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                                                }
                                                function13 = (Function1) objRememberedValue7;
                                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                            }
                                            if (i11 != 0) {
                                                mutableInteractionSource2 = null;
                                            }
                                            if (i12 != 0) {
                                                mutableInteractionSource4 = mutableInteractionSource2;
                                                solidColor = new SolidColor(Color.INSTANCE.m5212getUnspecified0d7_KjU(), null);
                                            } else {
                                                mutableInteractionSource4 = mutableInteractionSource2;
                                            }
                                            boolean z21 = i14 != 0 ? true : z;
                                            int i37 = i16 != 0 ? Integer.MAX_VALUE : i;
                                            int i38 = i18 != 0 ? 1 : i2;
                                            if ((i5 & 2048) != 0) {
                                                imeOptions3 = ImeOptions.INSTANCE.getDefault();
                                                i25 &= -113;
                                            } else {
                                                imeOptions3 = imeOptions;
                                            }
                                            keyboardActions3 = i20 != 0 ? KeyboardActions.INSTANCE.getDefault() : keyboardActions;
                                            boolean z22 = i22 != 0 ? true : z2;
                                            boolean z23 = i24 != 0 ? false : z3;
                                            lambda$559628295$foundation_release = i26 != 0 ? ComposableSingletons$CoreTextFieldKt.INSTANCE.getLambda$559628295$foundation_release() : function3;
                                            textFieldScrollerPosition3 = i27 != 0 ? null : textFieldScrollerPosition;
                                            z7 = z22;
                                            z8 = z23;
                                            i30 = i25;
                                            function15 = function13;
                                            z9 = z21;
                                            visualTransformation3 = none;
                                            modifier4 = modifier2;
                                            imeOptions4 = imeOptions3;
                                            i31 = i38;
                                            i32 = i37;
                                            brush3 = solidColor;
                                            mutableInteractionSource5 = mutableInteractionSource4;
                                        }
                                        composerStartRestartGroup.endDefaults();
                                        if (ComposerKt.isTraceInProgress()) {
                                            brush4 = brush3;
                                            ComposerKt.traceEventStart(31062401, i6, i30, "androidx.compose.foundation.text.CoreTextField (CoreTextField.kt:211)");
                                        } else {
                                            brush4 = brush3;
                                        }
                                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -213771970, "CC(remember):CoreTextField.kt#9igjgp");
                                        Object objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                                        if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                                            objRememberedValue8 = new FocusRequester();
                                            composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                                        }
                                        final FocusRequester focusRequester2 = (FocusRequester) objRememberedValue8;
                                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -213769701, "CC(remember):CoreTextField.kt#9igjgp");
                                        Object objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                                        int i39 = i6;
                                        if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                                            objRememberedValue9 = LegacyPlatformTextInputServiceAdapter_androidKt.createLegacyPlatformTextInputServiceAdapter();
                                            composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                                        }
                                        LegacyPlatformTextInputServiceAdapter legacyPlatformTextInputServiceAdapter2 = (LegacyPlatformTextInputServiceAdapter) objRememberedValue9;
                                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -213766359, "CC(remember):CoreTextField.kt#9igjgp");
                                        Object objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                                        boolean z24 = z9;
                                        if (objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                                            objRememberedValue10 = new TextInputService(legacyPlatformTextInputServiceAdapter2);
                                            composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                                        }
                                        final TextInputService textInputService2 = (TextInputService) objRememberedValue10;
                                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                        ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
                                        TextStyle textStyle5 = textStyle2;
                                        final int i40 = i31;
                                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                                        Object objConsume = composerStartRestartGroup.consume(localDensity);
                                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                        final Density density = (Density) objConsume;
                                        ProvidableCompositionLocal<FontFamily.Resolver> localFontFamilyResolver = CompositionLocalsKt.getLocalFontFamilyResolver();
                                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                                        Object objConsume2 = composerStartRestartGroup.consume(localFontFamilyResolver);
                                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                        FontFamily.Resolver resolver2 = (FontFamily.Resolver) objConsume2;
                                        ProvidableCompositionLocal<TextSelectionColors> localTextSelectionColors = TextSelectionColorsKt.getLocalTextSelectionColors();
                                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                                        Object objConsume3 = composerStartRestartGroup.consume(localTextSelectionColors);
                                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                        long backgroundColor = ((TextSelectionColors) objConsume3).getBackgroundColor();
                                        ProvidableCompositionLocal<FocusManager> localFocusManager = CompositionLocalsKt.getLocalFocusManager();
                                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                                        Object objConsume4 = composerStartRestartGroup.consume(localFocusManager);
                                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                        FocusManager focusManager2 = (FocusManager) objConsume4;
                                        ProvidableCompositionLocal<WindowInfo> localWindowInfo = CompositionLocalsKt.getLocalWindowInfo();
                                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                                        Object objConsume5 = composerStartRestartGroup.consume(localWindowInfo);
                                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                        WindowInfo windowInfo4 = (WindowInfo) objConsume5;
                                        KeyboardActions keyboardActions4 = keyboardActions3;
                                        ProvidableCompositionLocal<SoftwareKeyboardController> localSoftwareKeyboardController = CompositionLocalsKt.getLocalSoftwareKeyboardController();
                                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                                        Object objConsume6 = composerStartRestartGroup.consume(localSoftwareKeyboardController);
                                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                        SoftwareKeyboardController softwareKeyboardController = (SoftwareKeyboardController) objConsume6;
                                        final Orientation orientation = (i32 == 1 && !z24 && imeOptions4.getSingleLine()) ? Orientation.Horizontal : Orientation.Vertical;
                                        Modifier modifier6 = modifier4;
                                        if (textFieldScrollerPosition3 != null) {
                                            legacyPlatformTextInputServiceAdapter = legacyPlatformTextInputServiceAdapter2;
                                            windowInfo = windowInfo4;
                                            i33 = i32;
                                            composerStartRestartGroup.startReplaceGroup(-213745070);
                                            composerStartRestartGroup.endReplaceGroup();
                                            textFieldScrollerPosition4 = textFieldScrollerPosition3;
                                        } else {
                                            composerStartRestartGroup.startReplaceGroup(-213743954);
                                            ComposerKt.sourceInformation(composerStartRestartGroup, "231@12956L70,231@12885L141");
                                            Object[] objArr = {orientation};
                                            legacyPlatformTextInputServiceAdapter = legacyPlatformTextInputServiceAdapter2;
                                            Saver<TextFieldScrollerPosition, Object> saver = TextFieldScrollerPosition.INSTANCE.getSaver();
                                            i33 = i32;
                                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -213741753, "CC(remember):CoreTextField.kt#9igjgp");
                                            boolean zChanged3 = composerStartRestartGroup.changed(orientation.ordinal());
                                            Object objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                                            if (zChanged3) {
                                                windowInfo = windowInfo4;
                                            } else {
                                                windowInfo = windowInfo4;
                                                if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                                                }
                                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                                textFieldScrollerPosition4 = (TextFieldScrollerPosition) RememberSaveableKt.m4622rememberSaveable(objArr, (Saver) saver, (Function0) objRememberedValue11, composerStartRestartGroup, 0);
                                                composerStartRestartGroup.endReplaceGroup();
                                            }
                                            objRememberedValue11 = new Function0() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$$ExternalSyntheticLambda10
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    return CoreTextFieldKt.CoreTextField$lambda$6$lambda$5(orientation);
                                                }
                                            };
                                            composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                            textFieldScrollerPosition4 = (TextFieldScrollerPosition) RememberSaveableKt.m4622rememberSaveable(objArr, (Saver) saver, (Function0) objRememberedValue11, composerStartRestartGroup, 0);
                                            composerStartRestartGroup.endReplaceGroup();
                                        }
                                        if (textFieldScrollerPosition4.getOrientation() != orientation) {
                                            if (orientation == Orientation.Vertical) {
                                                str2 = "only single-line, non-wrap text fields can scroll horizontally";
                                            } else {
                                                str2 = "single-line, non-wrap text fields can only scroll horizontally";
                                            }
                                            throw new IllegalArgumentException("Mismatching scroller orientation; ".concat(str2));
                                        }
                                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -213725194, "CC(remember):CoreTextField.kt#9igjgp");
                                        int i41 = i39 & 14;
                                        boolean z25 = (i41 == 4) | ((i39 & 57344) == 16384);
                                        Object objRememberedValue12 = composerStartRestartGroup.rememberedValue();
                                        if (z25 || objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                                            TransformedText transformedTextFilterWithValidation = ValidatingOffsetMappingKt.filterWithValidation(visualTransformation3, textFieldValue.getAnnotatedString());
                                            TextRange composition = textFieldValue.getComposition();
                                            if (composition != null) {
                                                textFieldScrollerPosition5 = textFieldScrollerPosition4;
                                                TransformedText transformedTextM1683applyCompositionDecoration72CqOWE = TextFieldDelegate.INSTANCE.m1683applyCompositionDecoration72CqOWE(composition.getPackedValue(), transformedTextFilterWithValidation);
                                                if (transformedTextM1683applyCompositionDecoration72CqOWE != null) {
                                                    objRememberedValue12 = transformedTextM1683applyCompositionDecoration72CqOWE;
                                                }
                                                composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
                                            } else {
                                                textFieldScrollerPosition5 = textFieldScrollerPosition4;
                                            }
                                            objRememberedValue12 = transformedTextFilterWithValidation;
                                            composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
                                        } else {
                                            textFieldScrollerPosition5 = textFieldScrollerPosition4;
                                        }
                                        TransformedText transformedText = (TransformedText) objRememberedValue12;
                                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                        AnnotatedString text = transformedText.getText();
                                        final OffsetMapping offsetMapping2 = transformedText.getOffsetMapping();
                                        RecomposeScope currentRecomposeScope = ComposablesKt.getCurrentRecomposeScope(composerStartRestartGroup, 0);
                                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -213704922, "CC(remember):CoreTextField.kt#9igjgp");
                                        boolean zChanged4 = composerStartRestartGroup.changed(softwareKeyboardController);
                                        Object objRememberedValue13 = composerStartRestartGroup.rememberedValue();
                                        if (zChanged4 || objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                                            annotatedString = text;
                                            textStyle4 = textStyle5;
                                            z10 = z24;
                                            resolver = resolver2;
                                            objRememberedValue13 = new LegacyTextFieldState(new TextDelegate(text, textStyle5, 0, 0, z24, 0, density, resolver2, null, 300, null), currentRecomposeScope, softwareKeyboardController);
                                            composerStartRestartGroup.updateRememberedValue(objRememberedValue13);
                                        } else {
                                            annotatedString = text;
                                            textStyle4 = textStyle5;
                                            z10 = z24;
                                            resolver = resolver2;
                                        }
                                        LegacyTextFieldState legacyTextFieldState3 = (LegacyTextFieldState) objRememberedValue13;
                                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                        legacyTextFieldState3.m1620updatefnh65Uc(textFieldValue.getAnnotatedString(), annotatedString, textStyle4, z10, density, resolver, function1, keyboardActions4, focusManager2, backgroundColor);
                                        legacyTextFieldState3.getProcessor().reset(textFieldValue, legacyTextFieldState3.getInputSession());
                                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -213678053, "CC(remember):CoreTextField.kt#9igjgp");
                                        Object objRememberedValue14 = composerStartRestartGroup.rememberedValue();
                                        if (objRememberedValue14 == Composer.INSTANCE.getEmpty()) {
                                            focusManager = focusManager2;
                                            objRememberedValue14 = new UndoManager(0, 1, null);
                                            composerStartRestartGroup.updateRememberedValue(objRememberedValue14);
                                        } else {
                                            focusManager = focusManager2;
                                        }
                                        UndoManager undoManager = (UndoManager) objRememberedValue14;
                                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                        UndoManager.snapshotIfNeeded$default(undoManager, textFieldValue, 0L, 2, null);
                                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
                                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683737348, "CC(remember):Effects.kt#9igjgp");
                                        Object objRememberedValue15 = composerStartRestartGroup.rememberedValue();
                                        if (objRememberedValue15 == Composer.INSTANCE.getEmpty()) {
                                            objRememberedValue15 = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                                            composerStartRestartGroup.updateRememberedValue(objRememberedValue15);
                                        }
                                        final CoroutineScope coroutineScope2 = (CoroutineScope) objRememberedValue15;
                                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -213673210, "CC(remember):CoreTextField.kt#9igjgp");
                                        Object objRememberedValue16 = composerStartRestartGroup.rememberedValue();
                                        MutableInteractionSource mutableInteractionSource7 = mutableInteractionSource5;
                                        if (objRememberedValue16 == Composer.INSTANCE.getEmpty()) {
                                            objRememberedValue16 = BringIntoViewRequesterKt.BringIntoViewRequester();
                                            composerStartRestartGroup.updateRememberedValue(objRememberedValue16);
                                        }
                                        final BringIntoViewRequester bringIntoViewRequester2 = (BringIntoViewRequester) objRememberedValue16;
                                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -213671372, "CC(remember):CoreTextField.kt#9igjgp");
                                        Object objRememberedValue17 = composerStartRestartGroup.rememberedValue();
                                        if (objRememberedValue17 == Composer.INSTANCE.getEmpty()) {
                                            objRememberedValue17 = new TextFieldSelectionManager(undoManager);
                                            composerStartRestartGroup.updateRememberedValue(objRememberedValue17);
                                        }
                                        TextFieldSelectionManager textFieldSelectionManager3 = (TextFieldSelectionManager) objRememberedValue17;
                                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                        textFieldSelectionManager3.setOffsetMapping$foundation_release(offsetMapping2);
                                        textFieldSelectionManager3.setVisualTransformation$foundation_release(visualTransformation3);
                                        textFieldSelectionManager3.setOnValueChange$foundation_release(legacyTextFieldState3.getOnValueChange());
                                        textFieldSelectionManager3.setState$foundation_release(legacyTextFieldState3);
                                        textFieldSelectionManager3.setValue$foundation_release(textFieldValue);
                                        ProvidableCompositionLocal<Clipboard> localClipboard = CompositionLocalsKt.getLocalClipboard();
                                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                                        Object objConsume7 = composerStartRestartGroup.consume(localClipboard);
                                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                        textFieldSelectionManager3.setClipboard$foundation_release((Clipboard) objConsume7);
                                        textFieldSelectionManager3.setCoroutineScope$foundation_release(coroutineScope2);
                                        ProvidableCompositionLocal<TextToolbar> localTextToolbar = CompositionLocalsKt.getLocalTextToolbar();
                                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                                        Object objConsume8 = composerStartRestartGroup.consume(localTextToolbar);
                                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                        textFieldSelectionManager3.setTextToolbar((TextToolbar) objConsume8);
                                        ProvidableCompositionLocal<HapticFeedback> localHapticFeedback = CompositionLocalsKt.getLocalHapticFeedback();
                                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                                        Object objConsume9 = composerStartRestartGroup.consume(localHapticFeedback);
                                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                        textFieldSelectionManager3.setHapticFeedBack((HapticFeedback) objConsume9);
                                        textFieldSelectionManager3.setFocusRequester(focusRequester2);
                                        textFieldSelectionManager3.setEditable(!z8);
                                        final boolean z26 = z7;
                                        textFieldSelectionManager3.setEnabled(z26);
                                        if (ComposeFoundationFlags.isSmartSelectionEnabled) {
                                            composerStartRestartGroup.startReplaceGroup(1966776937);
                                            ComposerKt.sourceInformation(composerStartRestartGroup, "310@15872L87");
                                            textFieldSelectionManager3.setPlatformSelectionBehaviors$foundation_release(PlatformSelectionBehaviors_androidKt.rememberPlatformSelectionBehaviors(SelectedTextType.EditableText, textStyle4.getLocaleList(), composerStartRestartGroup, 6));
                                            composerStartRestartGroup.endReplaceGroup();
                                        } else {
                                            composerStartRestartGroup.startReplaceGroup(1966923009);
                                            composerStartRestartGroup.endReplaceGroup();
                                        }
                                        Modifier.Companion companion = Modifier.INSTANCE;
                                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -213637077, "CC(remember):CoreTextField.kt#9igjgp");
                                        int i42 = i30 & 7168;
                                        int i43 = i30;
                                        int i44 = i43 & 57344;
                                        boolean zChangedInstance9 = (i42 == 2048) | composerStartRestartGroup.changedInstance(legacyTextFieldState3) | (i44 == 16384) | composerStartRestartGroup.changedInstance(textInputService2) | (i41 == 4);
                                        int i45 = (i43 & 112) ^ 48;
                                        if (i45 <= 32 || !composerStartRestartGroup.changed(imeOptions4)) {
                                            legacyTextFieldState = legacyTextFieldState3;
                                            if ((i43 & 48) != 32) {
                                                z11 = false;
                                            }
                                            zChangedInstance = zChangedInstance9 | z11 | composerStartRestartGroup.changedInstance(offsetMapping2) | composerStartRestartGroup.changedInstance(coroutineScope2) | composerStartRestartGroup.changedInstance(bringIntoViewRequester2) | composerStartRestartGroup.changedInstance(textFieldSelectionManager3);
                                            Object objRememberedValue18 = composerStartRestartGroup.rememberedValue();
                                            if (zChangedInstance) {
                                                textFieldSelectionManager = textFieldSelectionManager3;
                                                if (objRememberedValue18 != Composer.INSTANCE.getEmpty()) {
                                                    visualTransformation4 = visualTransformation3;
                                                    coroutineScope = coroutineScope2;
                                                    str = "CC(<get-current>):CompositionLocal.kt#9igjgp";
                                                    imeOptions5 = imeOptions4;
                                                    z12 = z8;
                                                    legacyTextFieldState2 = legacyTextFieldState;
                                                    z13 = z26;
                                                    textFieldSelectionManager2 = textFieldSelectionManager;
                                                    bringIntoViewRequester = bringIntoViewRequester2;
                                                    offsetMapping = offsetMapping2;
                                                    textInputService = textInputService2;
                                                }
                                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                                Modifier modifierTextFieldFocusModifier = TextFieldGestureModifiersKt.textFieldFocusModifier(companion, z13, focusRequester2, mutableInteractionSource7, (Function1) objRememberedValue18);
                                                State stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(Boolean.valueOf(z13 && !z12), composerStartRestartGroup, 0);
                                                Unit unit = Unit.INSTANCE;
                                                final boolean z27 = z13;
                                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -213583572, "CC(remember):CoreTextField.kt#9igjgp");
                                                zChanged = composerStartRestartGroup.changed(stateRememberUpdatedState) | composerStartRestartGroup.changedInstance(legacyTextFieldState2) | composerStartRestartGroup.changedInstance(textInputService) | composerStartRestartGroup.changedInstance(textFieldSelectionManager2);
                                                if (i45 > 32 || !composerStartRestartGroup.changed(imeOptions5)) {
                                                    z14 = zChanged;
                                                    if ((i43 & 48) != 32) {
                                                        z15 = false;
                                                    }
                                                    z16 = z14 | z15;
                                                    coreTextFieldKt$CoreTextField$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                                                    if (z16 || coreTextFieldKt$CoreTextField$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                                        CoreTextFieldKt$CoreTextField$2$1 coreTextFieldKt$CoreTextField$2$1 = new CoreTextFieldKt$CoreTextField$2$1(legacyTextFieldState2, stateRememberUpdatedState, textInputService, textFieldSelectionManager2, imeOptions5, null);
                                                        state = stateRememberUpdatedState;
                                                        coreTextFieldKt$CoreTextField$2$1RememberedValue = coreTextFieldKt$CoreTextField$2$1;
                                                        composerStartRestartGroup.updateRememberedValue(coreTextFieldKt$CoreTextField$2$1RememberedValue);
                                                    } else {
                                                        state = stateRememberUpdatedState;
                                                    }
                                                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                                    State state2 = state;
                                                    EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) coreTextFieldKt$CoreTextField$2$1RememberedValue, composerStartRestartGroup, 6);
                                                    Modifier.Companion companion2 = Modifier.INSTANCE;
                                                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -213551203, "CC(remember):CoreTextField.kt#9igjgp");
                                                    zChangedInstance2 = composerStartRestartGroup.changedInstance(legacyTextFieldState2);
                                                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                                                    if (!zChangedInstance2 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                                        objRememberedValue = new Function1() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$$ExternalSyntheticLambda12
                                                            @Override // kotlin.jvm.functions.Function1
                                                            public final Object invoke(Object obj) {
                                                                return CoreTextFieldKt.CoreTextField$lambda$19$lambda$18(legacyTextFieldState2, ((Boolean) obj).booleanValue());
                                                            }
                                                        };
                                                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                                    }
                                                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                                    Modifier modifierUpdateSelectionTouchMode = SelectionGesturesKt.updateSelectionTouchMode(companion2, (Function1) objRememberedValue);
                                                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -213547167, "CC(remember):CoreTextField.kt#9igjgp");
                                                    zChangedInstance3 = composerStartRestartGroup.changedInstance(legacyTextFieldState2) | (i44 != 16384) | (i42 != 2048) | composerStartRestartGroup.changedInstance(offsetMapping) | composerStartRestartGroup.changedInstance(textFieldSelectionManager2);
                                                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                                                    if (!zChangedInstance3 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                                        final OffsetMapping offsetMapping3 = offsetMapping;
                                                        final TextFieldSelectionManager textFieldSelectionManager4 = textFieldSelectionManager2;
                                                        final LegacyTextFieldState legacyTextFieldState4 = legacyTextFieldState2;
                                                        final boolean z28 = z12;
                                                        objRememberedValue2 = new Function1() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$$ExternalSyntheticLambda13
                                                            @Override // kotlin.jvm.functions.Function1
                                                            public final Object invoke(Object obj) {
                                                                return CoreTextFieldKt.CoreTextField$lambda$22$lambda$21(legacyTextFieldState4, focusRequester2, z28, z27, textFieldSelectionManager4, offsetMapping3, (Offset) obj);
                                                            }
                                                        };
                                                        focusRequester = focusRequester2;
                                                        z17 = z27;
                                                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                                                    } else {
                                                        focusRequester = focusRequester2;
                                                        z17 = z27;
                                                    }
                                                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                                    FocusRequester focusRequester3 = focusRequester;
                                                    final ImeOptions imeOptions6 = imeOptions5;
                                                    z18 = z17;
                                                    Modifier modifierPointerHoverIcon$default = PointerIconKt.pointerHoverIcon$default(SelectionGesturesKt.selectionGestureInput(TextFieldPressGestureFilterKt.tapPressTextFieldModifier(modifierUpdateSelectionTouchMode, mutableInteractionSource7, z17, (Function1) objRememberedValue2), textFieldSelectionManager2.getMouseSelectionObserver(), textFieldSelectionManager2.getTouchSelectionObserver()), PointerIcon.INSTANCE.getText(), false, 2, null);
                                                    Modifier.Companion companion3 = Modifier.INSTANCE;
                                                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -213506526, "CC(remember):CoreTextField.kt#9igjgp");
                                                    zChangedInstance4 = composerStartRestartGroup.changedInstance(legacyTextFieldState2) | (i41 != 4) | composerStartRestartGroup.changedInstance(offsetMapping);
                                                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                                                    if (!zChangedInstance4 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                                        textFieldValue2 = textFieldValue;
                                                        objRememberedValue3 = new Function1() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$$ExternalSyntheticLambda14
                                                            @Override // kotlin.jvm.functions.Function1
                                                            public final Object invoke(Object obj) {
                                                                return CoreTextFieldKt.CoreTextField$lambda$26$lambda$25(legacyTextFieldState2, textFieldValue2, offsetMapping, (DrawScope) obj);
                                                            }
                                                        };
                                                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                                                    } else {
                                                        textFieldValue2 = textFieldValue;
                                                    }
                                                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                                    final Modifier modifierDrawBehind = DrawModifierKt.drawBehind(companion3, (Function1) objRememberedValue3);
                                                    Modifier.Companion companion4 = Modifier.INSTANCE;
                                                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -213484761, "CC(remember):CoreTextField.kt#9igjgp");
                                                    windowInfo2 = windowInfo;
                                                    zChangedInstance5 = (i42 != 2048) | composerStartRestartGroup.changedInstance(legacyTextFieldState2) | composerStartRestartGroup.changed(windowInfo2) | composerStartRestartGroup.changedInstance(textFieldSelectionManager2) | (i41 != 4) | composerStartRestartGroup.changedInstance(offsetMapping);
                                                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                                                    if (!zChangedInstance5 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                                                        final TextFieldValue textFieldValue3 = textFieldValue2;
                                                        final OffsetMapping offsetMapping4 = offsetMapping;
                                                        final TextFieldSelectionManager textFieldSelectionManager5 = textFieldSelectionManager2;
                                                        final LegacyTextFieldState legacyTextFieldState5 = legacyTextFieldState2;
                                                        objRememberedValue4 = new Function1() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$$ExternalSyntheticLambda15
                                                            @Override // kotlin.jvm.functions.Function1
                                                            public final Object invoke(Object obj) {
                                                                return CoreTextFieldKt.CoreTextField$lambda$30$lambda$29(legacyTextFieldState5, z18, windowInfo2, textFieldSelectionManager5, textFieldValue3, offsetMapping4, (LayoutCoordinates) obj);
                                                            }
                                                        };
                                                        z19 = z18;
                                                        windowInfo3 = windowInfo2;
                                                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                                                    } else {
                                                        z19 = z18;
                                                        windowInfo3 = windowInfo2;
                                                    }
                                                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                                    final Modifier modifierOnGloballyPositioned = OnGloballyPositionedModifierKt.onGloballyPositioned(companion4, (Function1) objRememberedValue4);
                                                    final VisualTransformation visualTransformation5 = visualTransformation4;
                                                    boolean z29 = z19;
                                                    CoreTextFieldSemanticsModifier coreTextFieldSemanticsModifier = new CoreTextFieldSemanticsModifier(transformedText, textFieldValue, legacyTextFieldState2, z12, z29, visualTransformation5 instanceof PasswordVisualTransformation, offsetMapping, textFieldSelectionManager2, imeOptions6, focusRequester3);
                                                    Brush brush5 = brush4;
                                                    final OffsetMapping offsetMapping5 = offsetMapping;
                                                    final LegacyTextFieldState legacyTextFieldState6 = legacyTextFieldState2;
                                                    Modifier modifierCursor = TextFieldCursorKt.cursor(Modifier.INSTANCE, legacyTextFieldState6, textFieldValue, offsetMapping5, brush5, (z29 || z12 || !windowInfo3.isWindowFocused() || legacyTextFieldState2.hasHighlight()) ? false : true);
                                                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -213415343, "CC(remember):CoreTextField.kt#9igjgp");
                                                    zChangedInstance6 = composerStartRestartGroup.changedInstance(textFieldSelectionManager2);
                                                    Object objRememberedValue19 = composerStartRestartGroup.rememberedValue();
                                                    if (zChangedInstance6) {
                                                        modifier5 = modifierCursor;
                                                        if (objRememberedValue19 == Composer.INSTANCE.getEmpty()) {
                                                        }
                                                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                                        EffectsKt.DisposableEffect(textFieldSelectionManager2, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) objRememberedValue19, composerStartRestartGroup, 0);
                                                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -213412232, "CC(remember):CoreTextField.kt#9igjgp");
                                                        zChangedInstance7 = composerStartRestartGroup.changedInstance(legacyTextFieldState6) | composerStartRestartGroup.changedInstance(textInputService) | (i41 == 4) | ((i45 > 32 && composerStartRestartGroup.changed(imeOptions6)) || (i43 & 48) == 32);
                                                        objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                                                        if (zChangedInstance7 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                                                            objRememberedValue5 = new Function1() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$$ExternalSyntheticLambda2
                                                                @Override // kotlin.jvm.functions.Function1
                                                                public final Object invoke(Object obj) {
                                                                    return CoreTextFieldKt.CoreTextField$lambda$36$lambda$35(legacyTextFieldState6, textInputService, textFieldValue, imeOptions6, (DisposableEffectScope) obj);
                                                                }
                                                            };
                                                            composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                                                        }
                                                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                                        EffectsKt.DisposableEffect(imeOptions6, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) objRememberedValue5, composerStartRestartGroup, (i43 >> 3) & 14);
                                                        int i46 = i33;
                                                        Modifier modifierM1698textFieldKeyInput2WJ9YEU = TextFieldKeyInputKt.m1698textFieldKeyInput2WJ9YEU(Modifier.INSTANCE, legacyTextFieldState6, textFieldSelectionManager2, textFieldValue, legacyTextFieldState6.getOnValueChange(), !z12, i46 != 1, offsetMapping5, undoManager, imeOptions6.getImeAction());
                                                        final boolean z30 = KeyboardType.m7581equalsimpl0(imeOptions6.getKeyboardType(), KeyboardType.INSTANCE.m7600getPasswordPjHm6EE()) && !KeyboardType.m7581equalsimpl0(imeOptions6.getKeyboardType(), KeyboardType.INSTANCE.m7599getNumberPasswordPjHm6EE());
                                                        Modifier.Companion companion5 = Modifier.INSTANCE;
                                                        boolean zCoreTextField$lambda$16 = CoreTextField$lambda$16(state2);
                                                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -213374084, "CC(remember):CoreTextField.kt#9igjgp");
                                                        final LegacyPlatformTextInputServiceAdapter legacyPlatformTextInputServiceAdapter3 = legacyPlatformTextInputServiceAdapter;
                                                        zChanged2 = composerStartRestartGroup.changed(z30) | composerStartRestartGroup.changedInstance(legacyPlatformTextInputServiceAdapter3);
                                                        Object objRememberedValue20 = composerStartRestartGroup.rememberedValue();
                                                        if (zChanged2) {
                                                            i34 = i46;
                                                            if (objRememberedValue20 == Composer.INSTANCE.getEmpty()) {
                                                            }
                                                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                                            Modifier modifierStylusHandwriting = StylusHandwritingKt.stylusHandwriting(companion5, zCoreTextField$lambda$16, z30, (Function0) objRememberedValue20);
                                                            ProvidableCompositionLocal<Color> localAutofillHighlightColor = AutofillHighlightKt.getLocalAutofillHighlightColor();
                                                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, str);
                                                            Object objConsume10 = composerStartRestartGroup.consume(localAutofillHighlightColor);
                                                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                                            jM5186unboximpl = ((Color) objConsume10).m5186unboximpl();
                                                            Modifier.Companion companion6 = Modifier.INSTANCE;
                                                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -213339112, "CC(remember):CoreTextField.kt#9igjgp");
                                                            zChangedInstance8 = composerStartRestartGroup.changedInstance(legacyTextFieldState6) | composerStartRestartGroup.changed(jM5186unboximpl);
                                                            objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                                                            if (zChangedInstance8 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                                                                objRememberedValue6 = new Function1() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$$ExternalSyntheticLambda8
                                                                    @Override // kotlin.jvm.functions.Function1
                                                                    public final Object invoke(Object obj) {
                                                                        return CoreTextFieldKt.CoreTextField$lambda$40$lambda$39(legacyTextFieldState6, jM5186unboximpl, (DrawScope) obj);
                                                                    }
                                                                };
                                                                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                                                            }
                                                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                                            final TextFieldScrollerPosition textFieldScrollerPosition6 = textFieldScrollerPosition5;
                                                            Modifier modifierAddContextMenuComponents = addContextMenuComponents(OnGloballyPositionedModifierKt.onGloballyPositioned(TextFieldScrollKt.textFieldScrollable(previewKeyEventToDeselectOnBack(TextFieldFocusModifier_androidKt.interceptDPadAndMoveFocus(LegacyAdaptingPlatformTextInputModifierNodeKt.legacyTextInputAdapter(modifier6.then(DrawModifierKt.drawBehind(companion6, (Function1) objRememberedValue6)), legacyPlatformTextInputServiceAdapter3, legacyTextFieldState6, textFieldSelectionManager2).then(modifierStylusHandwriting).then(modifierTextFieldFocusModifier), legacyTextFieldState6, focusManager), legacyTextFieldState6, textFieldSelectionManager2).then(modifierM1698textFieldKeyInput2WJ9YEU), textFieldScrollerPosition6, mutableInteractionSource7, z29).then(modifierPointerHoverIcon$default).then(coreTextFieldSemanticsModifier), new Function1<LayoutCoordinates, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$decorationBoxModifier$1
                                                                @Override // kotlin.jvm.functions.Function1
                                                                public /* bridge */ /* synthetic */ Unit invoke(LayoutCoordinates layoutCoordinates) {
                                                                    invoke2(layoutCoordinates);
                                                                    return Unit.INSTANCE;
                                                                }

                                                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                                                public final void invoke2(LayoutCoordinates layoutCoordinates) {
                                                                    TextLayoutResultProxy layoutResult = legacyTextFieldState6.getLayoutResult();
                                                                    if (layoutResult != null) {
                                                                        layoutResult.setDecorationBoxCoordinates(layoutCoordinates);
                                                                    }
                                                                }
                                                            }), textFieldSelectionManager2, coroutineScope);
                                                            z20 = !z29 && legacyTextFieldState6.getHasFocus() && legacyTextFieldState6.isInTouchMode() && windowInfo3.isWindowFocused();
                                                            if (!z20) {
                                                                companionTextFieldMagnifier = TextFieldSelectionManager_androidKt.textFieldMagnifier(Modifier.INSTANCE, textFieldSelectionManager2);
                                                            } else {
                                                                companionTextFieldMagnifier = Modifier.INSTANCE;
                                                            }
                                                            final Modifier modifier7 = companionTextFieldMagnifier;
                                                            final Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> function33 = lambda$559628295$foundation_release;
                                                            final int i47 = i34;
                                                            final TextStyle textStyle6 = textStyle4;
                                                            final Modifier modifier8 = modifier5;
                                                            final TextFieldSelectionManager textFieldSelectionManager6 = textFieldSelectionManager2;
                                                            final BringIntoViewRequester bringIntoViewRequester3 = bringIntoViewRequester;
                                                            final boolean z31 = z12;
                                                            CoreTextFieldRootBox(modifierAddContextMenuComponents, textFieldSelectionManager6, ComposableLambdaKt.rememberComposableLambda(-814563849, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt.CoreTextField.5

                                                                /* JADX INFO: renamed from: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$5$1, reason: invalid class name */
                                                                /* JADX INFO: compiled from: CoreTextField.kt */
                                                                @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
                                                                static final class AnonymousClass1 implements Function2<Composer, Integer, Unit> {
                                                                    final /* synthetic */ BringIntoViewRequester $bringIntoViewRequester;
                                                                    final /* synthetic */ Modifier $cursorModifier;
                                                                    final /* synthetic */ Density $density;
                                                                    final /* synthetic */ Modifier $drawModifier;
                                                                    final /* synthetic */ Modifier $magnifierModifier;
                                                                    final /* synthetic */ TextFieldSelectionManager $manager;
                                                                    final /* synthetic */ int $maxLines;
                                                                    final /* synthetic */ int $minLines;
                                                                    final /* synthetic */ OffsetMapping $offsetMapping;
                                                                    final /* synthetic */ Modifier $onPositionedModifier;
                                                                    final /* synthetic */ Function1<TextLayoutResult, Unit> $onTextLayout;
                                                                    final /* synthetic */ boolean $readOnly;
                                                                    final /* synthetic */ TextFieldScrollerPosition $scrollerPosition;
                                                                    final /* synthetic */ boolean $showHandleAndMagnifier;
                                                                    final /* synthetic */ LegacyTextFieldState $state;
                                                                    final /* synthetic */ TextStyle $textStyle;
                                                                    final /* synthetic */ TextFieldValue $value;
                                                                    final /* synthetic */ VisualTransformation $visualTransformation;

                                                                    /* JADX WARN: Multi-variable type inference failed */
                                                                    AnonymousClass1(LegacyTextFieldState legacyTextFieldState, TextStyle textStyle, int i, int i2, TextFieldScrollerPosition textFieldScrollerPosition, TextFieldValue textFieldValue, VisualTransformation visualTransformation, Modifier modifier, Modifier modifier2, Modifier modifier3, Modifier modifier4, BringIntoViewRequester bringIntoViewRequester, TextFieldSelectionManager textFieldSelectionManager, boolean z, boolean z2, Function1<? super TextLayoutResult, Unit> function1, OffsetMapping offsetMapping, Density density) {
                                                                        this.$state = legacyTextFieldState;
                                                                        this.$textStyle = textStyle;
                                                                        this.$minLines = i;
                                                                        this.$maxLines = i2;
                                                                        this.$scrollerPosition = textFieldScrollerPosition;
                                                                        this.$value = textFieldValue;
                                                                        this.$visualTransformation = visualTransformation;
                                                                        this.$cursorModifier = modifier;
                                                                        this.$drawModifier = modifier2;
                                                                        this.$onPositionedModifier = modifier3;
                                                                        this.$magnifierModifier = modifier4;
                                                                        this.$bringIntoViewRequester = bringIntoViewRequester;
                                                                        this.$manager = textFieldSelectionManager;
                                                                        this.$showHandleAndMagnifier = z;
                                                                        this.$readOnly = z2;
                                                                        this.$onTextLayout = function1;
                                                                        this.$offsetMapping = offsetMapping;
                                                                        this.$density = density;
                                                                    }

                                                                    @Override // kotlin.jvm.functions.Function2
                                                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                                                        invoke(composer, num.intValue());
                                                                        return Unit.INSTANCE;
                                                                    }

                                                                    public final void invoke(Composer composer, int i) {
                                                                        ComposerKt.sourceInformation(composer, "C582@27771L22,591@28158L4131,591@28122L4167:CoreTextField.kt#423gt5");
                                                                        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
                                                                            composer.skipToGroupEnd();
                                                                            return;
                                                                        }
                                                                        if (ComposerKt.isTraceInProgress()) {
                                                                            ComposerKt.traceEventStart(-44346382, i, -1, "androidx.compose.foundation.text.CoreTextField.<anonymous>.<anonymous> (CoreTextField.kt:571)");
                                                                        }
                                                                        Modifier modifierHeightInLines = HeightInLinesModifierKt.heightInLines(SizeKt.m1208heightInVpY3zN4$default(Modifier.INSTANCE, this.$state.m1613getMinHeightForSingleLineFieldD9Ej5fM(), 0.0f, 2, null), this.$textStyle, this.$minLines, this.$maxLines);
                                                                        TextFieldScrollerPosition textFieldScrollerPosition = this.$scrollerPosition;
                                                                        TextFieldValue textFieldValue = this.$value;
                                                                        VisualTransformation visualTransformation = this.$visualTransformation;
                                                                        ComposerKt.sourceInformationMarkerStart(composer, 332827112, "CC(remember):CoreTextField.kt#9igjgp");
                                                                        boolean zChangedInstance = composer.changedInstance(this.$state);
                                                                        final LegacyTextFieldState legacyTextFieldState = this.$state;
                                                                        Object objRememberedValue = composer.rememberedValue();
                                                                        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                                                            objRememberedValue = new Function0() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$5$1$$ExternalSyntheticLambda0
                                                                                @Override // kotlin.jvm.functions.Function0
                                                                                public final Object invoke() {
                                                                                    return legacyTextFieldState.getLayoutResult();
                                                                                }
                                                                            };
                                                                            composer.updateRememberedValue(objRememberedValue);
                                                                        }
                                                                        ComposerKt.sourceInformationMarkerEnd(composer);
                                                                        Modifier modifierBringIntoViewRequester = BringIntoViewRequesterKt.bringIntoViewRequester(TextFieldSizeKt.textFieldMinSize(TextFieldScroll_androidKt.textFieldScroll(modifierHeightInLines, textFieldScrollerPosition, textFieldValue, visualTransformation, (Function0) objRememberedValue).then(this.$cursorModifier).then(this.$drawModifier), this.$textStyle).then(this.$onPositionedModifier).then(this.$magnifierModifier), this.$bringIntoViewRequester);
                                                                        final TextFieldSelectionManager textFieldSelectionManager = this.$manager;
                                                                        final LegacyTextFieldState legacyTextFieldState2 = this.$state;
                                                                        final boolean z = this.$showHandleAndMagnifier;
                                                                        final boolean z2 = this.$readOnly;
                                                                        final Function1<TextLayoutResult, Unit> function1 = this.$onTextLayout;
                                                                        final TextFieldValue textFieldValue2 = this.$value;
                                                                        final OffsetMapping offsetMapping = this.$offsetMapping;
                                                                        final Density density = this.$density;
                                                                        final int i2 = this.$maxLines;
                                                                        SimpleLayoutKt.SimpleLayout(modifierBringIntoViewRequester, ComposableLambdaKt.rememberComposableLambda(1412697320, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt.CoreTextField.5.1.1
                                                                            @Override // kotlin.jvm.functions.Function2
                                                                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                                                                                invoke(composer2, num.intValue());
                                                                                return Unit.INSTANCE;
                                                                            }

                                                                            /* JADX INFO: renamed from: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$5$1$1$2, reason: invalid class name */
                                                                            /* JADX INFO: compiled from: CoreTextField.kt */
                                                                            @Metadata(d1 = {"\u00007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J)\u0010\u0002\u001a\u00020\u0003*\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\"\u0010\f\u001a\u00020\r*\u00020\u000e2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00062\u0006\u0010\u0010\u001a\u00020\rH\u0016¨\u0006\u0011"}, d2 = {"androidx/compose/foundation/text/CoreTextFieldKt$CoreTextField$5$1$1$2", "Landroidx/compose/ui/layout/MeasurePolicy;", "measure", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "measurables", "", "Landroidx/compose/ui/layout/Measurable;", CryptoServicesPermission.CONSTRAINTS, "Landroidx/compose/ui/unit/Constraints;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Ljava/util/List;J)Landroidx/compose/ui/layout/MeasureResult;", "maxIntrinsicWidth", "", "Landroidx/compose/ui/layout/IntrinsicMeasureScope;", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "height", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
                                                                            public static final class AnonymousClass2 implements MeasurePolicy {
                                                                                final /* synthetic */ Density $density;
                                                                                final /* synthetic */ int $maxLines;
                                                                                final /* synthetic */ OffsetMapping $offsetMapping;
                                                                                final /* synthetic */ Function1<TextLayoutResult, Unit> $onTextLayout;
                                                                                final /* synthetic */ LegacyTextFieldState $state;
                                                                                final /* synthetic */ TextFieldValue $value;

                                                                                /* JADX WARN: Multi-variable type inference failed */
                                                                                AnonymousClass2(LegacyTextFieldState legacyTextFieldState, Function1<? super TextLayoutResult, Unit> function1, TextFieldValue textFieldValue, OffsetMapping offsetMapping, Density density, int i) {
                                                                                    this.$state = legacyTextFieldState;
                                                                                    this.$onTextLayout = function1;
                                                                                    this.$value = textFieldValue;
                                                                                    this.$offsetMapping = offsetMapping;
                                                                                    this.$density = density;
                                                                                    this.$maxLines = i;
                                                                                }

                                                                                @Override // androidx.compose.ui.layout.MeasurePolicy
                                                                                /* JADX INFO: renamed from: measure-3p2s80s */
                                                                                public MeasureResult mo378measure3p2s80s(MeasureScope measureScope, List<? extends Measurable> list, long j) {
                                                                                    Snapshot.Companion companion = Snapshot.INSTANCE;
                                                                                    LegacyTextFieldState legacyTextFieldState = this.$state;
                                                                                    Snapshot currentThreadSnapshot = companion.getCurrentThreadSnapshot();
                                                                                    Function1<Object, Unit> readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
                                                                                    Snapshot snapshotMakeCurrentNonObservable = companion.makeCurrentNonObservable(currentThreadSnapshot);
                                                                                    try {
                                                                                        TextLayoutResultProxy layoutResult = legacyTextFieldState.getLayoutResult();
                                                                                        TextLayoutResult value = layoutResult != null ? layoutResult.getValue() : null;
                                                                                        Triple<Integer, Integer, TextLayoutResult> tripleM1685layout_EkL_Y$foundation_release = TextFieldDelegate.INSTANCE.m1685layout_EkL_Y$foundation_release(this.$state.getTextDelegate(), j, measureScope.getLayoutDirection(), value);
                                                                                        int iIntValue = tripleM1685layout_EkL_Y$foundation_release.component1().intValue();
                                                                                        int iIntValue2 = tripleM1685layout_EkL_Y$foundation_release.component2().intValue();
                                                                                        TextLayoutResult textLayoutResultComponent3 = tripleM1685layout_EkL_Y$foundation_release.component3();
                                                                                        if (!Intrinsics.areEqual(value, textLayoutResultComponent3)) {
                                                                                            this.$state.setLayoutResult(new TextLayoutResultProxy(textLayoutResultComponent3, null, layoutResult != null ? layoutResult.getDecorationBoxCoordinates() : null, 2, null));
                                                                                            this.$onTextLayout.invoke(textLayoutResultComponent3);
                                                                                            CoreTextFieldKt.notifyFocusedRect(this.$state, this.$value, this.$offsetMapping);
                                                                                        }
                                                                                        this.$state.m1617setMinHeightForSingleLineField0680j_4(this.$density.mo752toDpu2uoSUM(this.$maxLines == 1 ? TextDelegateKt.ceilToIntPx(textLayoutResultComponent3.getLineBottom(0)) : 0));
                                                                                        return measureScope.layout(iIntValue, iIntValue2, MapsKt.mapOf(TuplesKt.to(AlignmentLineKt.getFirstBaseline(), Integer.valueOf(Math.round(textLayoutResultComponent3.getFirstBaseline()))), TuplesKt.to(AlignmentLineKt.getLastBaseline(), Integer.valueOf(Math.round(textLayoutResultComponent3.getLastBaseline())))), new Function1() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$5$1$1$2$$ExternalSyntheticLambda0
                                                                                            @Override // kotlin.jvm.functions.Function1
                                                                                            public final Object invoke(Object obj) {
                                                                                                return CoreTextFieldKt.AnonymousClass5.AnonymousClass1.C00311.AnonymousClass2.measure_3p2s80s$lambda$2((Placeable.PlacementScope) obj);
                                                                                            }
                                                                                        });
                                                                                    } finally {
                                                                                        companion.restoreNonObservable(currentThreadSnapshot, snapshotMakeCurrentNonObservable, readObserver);
                                                                                    }
                                                                                }

                                                                                /* JADX INFO: Access modifiers changed from: private */
                                                                                public static final Unit measure_3p2s80s$lambda$2(Placeable.PlacementScope placementScope) {
                                                                                    return Unit.INSTANCE;
                                                                                }

                                                                                @Override // androidx.compose.ui.layout.MeasurePolicy
                                                                                public int maxIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i) {
                                                                                    this.$state.getTextDelegate().layoutIntrinsics(intrinsicMeasureScope.getLayoutDirection());
                                                                                    return this.$state.getTextDelegate().getMaxIntrinsicWidth();
                                                                                }
                                                                            }

                                                                            /* JADX WARN: Removed duplicated region for block: B:32:0x0101  */
                                                                            /*
                                                                                Code decompiled incorrectly, please refer to instructions dump.
                                                                            */
                                                                            public final void invoke(Composer composer2, int i3) {
                                                                                ComposerKt.sourceInformation(composer2, "C592@28176L3502,657@31696L359:CoreTextField.kt#423gt5");
                                                                                boolean z3 = true;
                                                                                if (!composer2.shouldExecute((i3 & 3) != 2, i3 & 1)) {
                                                                                    composer2.skipToGroupEnd();
                                                                                    return;
                                                                                }
                                                                                if (ComposerKt.isTraceInProgress()) {
                                                                                    ComposerKt.traceEventStart(1412697320, i3, -1, "androidx.compose.foundation.text.CoreTextField.<anonymous>.<anonymous>.<anonymous> (CoreTextField.kt:592)");
                                                                                }
                                                                                AnonymousClass2 anonymousClass2 = new AnonymousClass2(legacyTextFieldState2, function1, textFieldValue2, offsetMapping, density, i2);
                                                                                ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                                                                Modifier.Companion companion = Modifier.INSTANCE;
                                                                                int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                                                                                CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                                                                                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, companion);
                                                                                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                                                                                ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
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
                                                                                Updater.m4502setimpl(composerM4495constructorimpl, anonymousClass2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                                                                Updater.m4502setimpl(composerM4495constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                                                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                                                                if (composerM4495constructorimpl.getInserting() || !Intrinsics.areEqual(composerM4495constructorimpl.rememberedValue(), Integer.valueOf(iHashCode))) {
                                                                                    composerM4495constructorimpl.updateRememberedValue(Integer.valueOf(iHashCode));
                                                                                    composerM4495constructorimpl.apply(Integer.valueOf(iHashCode), setCompositeKeyHash);
                                                                                }
                                                                                Updater.m4502setimpl(composerM4495constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                                                                                ComposerKt.sourceInformationMarkerStart(composer2, 1613409842, "C:CoreTextField.kt#423gt5");
                                                                                ComposerKt.sourceInformationMarkerEnd(composer2);
                                                                                composer2.endNode();
                                                                                ComposerKt.sourceInformationMarkerEnd(composer2);
                                                                                ComposerKt.sourceInformationMarkerEnd(composer2);
                                                                                TextFieldSelectionManager textFieldSelectionManager2 = textFieldSelectionManager;
                                                                                if (legacyTextFieldState2.getHandleState() == HandleState.None || legacyTextFieldState2.getLayoutCoordinates() == null) {
                                                                                    z3 = false;
                                                                                } else {
                                                                                    LayoutCoordinates layoutCoordinates = legacyTextFieldState2.getLayoutCoordinates();
                                                                                    Intrinsics.checkNotNull(layoutCoordinates);
                                                                                    if (!layoutCoordinates.isAttached() || !z) {
                                                                                    }
                                                                                }
                                                                                CoreTextFieldKt.SelectionToolbarAndHandles(textFieldSelectionManager2, z3, composer2, 0);
                                                                                if (legacyTextFieldState2.getHandleState() == HandleState.Cursor && !z2 && z) {
                                                                                    composer2.startReplaceGroup(-714666198);
                                                                                    ComposerKt.sourceInformation(composer2, "669@32217L40");
                                                                                    CoreTextFieldKt.TextFieldCursorHandle(textFieldSelectionManager, composer2, 0);
                                                                                    composer2.endReplaceGroup();
                                                                                } else {
                                                                                    composer2.startReplaceGroup(-714589318);
                                                                                    composer2.endReplaceGroup();
                                                                                }
                                                                                if (ComposerKt.isTraceInProgress()) {
                                                                                    ComposerKt.traceEventEnd();
                                                                                }
                                                                            }
                                                                        }, composer, 54), composer, 48, 0);
                                                                        if (ComposerKt.isTraceInProgress()) {
                                                                            ComposerKt.traceEventEnd();
                                                                        }
                                                                    }
                                                                }

                                                                @Override // kotlin.jvm.functions.Function2
                                                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                                                    invoke(composer3, num.intValue());
                                                                    return Unit.INSTANCE;
                                                                }

                                                                public final void invoke(Composer composer3, int i48) {
                                                                    ComposerKt.sourceInformation(composer3, "C568@26920L5379,568@26906L5393:CoreTextField.kt#423gt5");
                                                                    if (!composer3.shouldExecute((i48 & 3) != 2, i48 & 1)) {
                                                                        composer3.skipToGroupEnd();
                                                                        return;
                                                                    }
                                                                    if (ComposerKt.isTraceInProgress()) {
                                                                        ComposerKt.traceEventStart(-814563849, i48, -1, "androidx.compose.foundation.text.CoreTextField.<anonymous> (CoreTextField.kt:568)");
                                                                    }
                                                                    function33.invoke(ComposableLambdaKt.rememberComposableLambda(-44346382, true, new AnonymousClass1(legacyTextFieldState6, textStyle6, i40, i47, textFieldScrollerPosition6, textFieldValue, visualTransformation5, modifier8, modifierDrawBehind, modifierOnGloballyPositioned, modifier7, bringIntoViewRequester3, textFieldSelectionManager6, z20, z31, function15, offsetMapping5, density), composer3, 54), composer3, 6);
                                                                    if (ComposerKt.isTraceInProgress()) {
                                                                        ComposerKt.traceEventEnd();
                                                                    }
                                                                }
                                                            }, composerStartRestartGroup, 54), composerStartRestartGroup, 384);
                                                            if (ComposerKt.isTraceInProgress()) {
                                                                ComposerKt.traceEventEnd();
                                                            }
                                                            function32 = function33;
                                                            i28 = i40;
                                                            composer2 = composerStartRestartGroup;
                                                            function14 = function15;
                                                            imeOptions2 = imeOptions6;
                                                            textFieldScrollerPosition2 = textFieldScrollerPosition3;
                                                            mutableInteractionSource3 = mutableInteractionSource7;
                                                            keyboardActions2 = keyboardActions4;
                                                            brush2 = brush5;
                                                            z6 = z29;
                                                            modifier3 = modifier6;
                                                            i29 = i34;
                                                            z5 = z10;
                                                            textStyle3 = textStyle4;
                                                            z4 = z12;
                                                            visualTransformation2 = visualTransformation5;
                                                        } else {
                                                            i34 = i46;
                                                        }
                                                        objRememberedValue20 = new Function0() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$$ExternalSyntheticLambda3
                                                            @Override // kotlin.jvm.functions.Function0
                                                            public final Object invoke() {
                                                                return CoreTextFieldKt.CoreTextField$lambda$38$lambda$37(z30, legacyPlatformTextInputServiceAdapter3);
                                                            }
                                                        };
                                                        composerStartRestartGroup.updateRememberedValue(objRememberedValue20);
                                                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                                        Modifier modifierStylusHandwriting2 = StylusHandwritingKt.stylusHandwriting(companion5, zCoreTextField$lambda$16, z30, (Function0) objRememberedValue20);
                                                        ProvidableCompositionLocal<Color> localAutofillHighlightColor2 = AutofillHighlightKt.getLocalAutofillHighlightColor();
                                                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, str);
                                                        Object objConsume102 = composerStartRestartGroup.consume(localAutofillHighlightColor2);
                                                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                                        jM5186unboximpl = ((Color) objConsume102).m5186unboximpl();
                                                        Modifier.Companion companion62 = Modifier.INSTANCE;
                                                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -213339112, "CC(remember):CoreTextField.kt#9igjgp");
                                                        zChangedInstance8 = composerStartRestartGroup.changedInstance(legacyTextFieldState6) | composerStartRestartGroup.changed(jM5186unboximpl);
                                                        objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                                                        if (zChangedInstance8) {
                                                            objRememberedValue6 = new Function1() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$$ExternalSyntheticLambda8
                                                                @Override // kotlin.jvm.functions.Function1
                                                                public final Object invoke(Object obj) {
                                                                    return CoreTextFieldKt.CoreTextField$lambda$40$lambda$39(legacyTextFieldState6, jM5186unboximpl, (DrawScope) obj);
                                                                }
                                                            };
                                                            composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                                                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                                            final TextFieldScrollerPosition textFieldScrollerPosition62 = textFieldScrollerPosition5;
                                                            Modifier modifierAddContextMenuComponents2 = addContextMenuComponents(OnGloballyPositionedModifierKt.onGloballyPositioned(TextFieldScrollKt.textFieldScrollable(previewKeyEventToDeselectOnBack(TextFieldFocusModifier_androidKt.interceptDPadAndMoveFocus(LegacyAdaptingPlatformTextInputModifierNodeKt.legacyTextInputAdapter(modifier6.then(DrawModifierKt.drawBehind(companion62, (Function1) objRememberedValue6)), legacyPlatformTextInputServiceAdapter3, legacyTextFieldState6, textFieldSelectionManager2).then(modifierStylusHandwriting2).then(modifierTextFieldFocusModifier), legacyTextFieldState6, focusManager), legacyTextFieldState6, textFieldSelectionManager2).then(modifierM1698textFieldKeyInput2WJ9YEU), textFieldScrollerPosition62, mutableInteractionSource7, z29).then(modifierPointerHoverIcon$default).then(coreTextFieldSemanticsModifier), new Function1<LayoutCoordinates, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$decorationBoxModifier$1
                                                                @Override // kotlin.jvm.functions.Function1
                                                                public /* bridge */ /* synthetic */ Unit invoke(LayoutCoordinates layoutCoordinates) {
                                                                    invoke2(layoutCoordinates);
                                                                    return Unit.INSTANCE;
                                                                }

                                                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                                                public final void invoke2(LayoutCoordinates layoutCoordinates) {
                                                                    TextLayoutResultProxy layoutResult = legacyTextFieldState6.getLayoutResult();
                                                                    if (layoutResult != null) {
                                                                        layoutResult.setDecorationBoxCoordinates(layoutCoordinates);
                                                                    }
                                                                }
                                                            }), textFieldSelectionManager2, coroutineScope);
                                                            if (z29) {
                                                                if (!z20) {
                                                                }
                                                                final Modifier modifier72 = companionTextFieldMagnifier;
                                                                final Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> function332 = lambda$559628295$foundation_release;
                                                                final int i472 = i34;
                                                                final TextStyle textStyle62 = textStyle4;
                                                                final Modifier modifier82 = modifier5;
                                                                final TextFieldSelectionManager textFieldSelectionManager62 = textFieldSelectionManager2;
                                                                final BringIntoViewRequester bringIntoViewRequester32 = bringIntoViewRequester;
                                                                final boolean z312 = z12;
                                                                CoreTextFieldRootBox(modifierAddContextMenuComponents2, textFieldSelectionManager62, ComposableLambdaKt.rememberComposableLambda(-814563849, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt.CoreTextField.5

                                                                    /* JADX INFO: renamed from: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$5$1, reason: invalid class name */
                                                                    /* JADX INFO: compiled from: CoreTextField.kt */
                                                                    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
                                                                    static final class AnonymousClass1 implements Function2<Composer, Integer, Unit> {
                                                                        final /* synthetic */ BringIntoViewRequester $bringIntoViewRequester;
                                                                        final /* synthetic */ Modifier $cursorModifier;
                                                                        final /* synthetic */ Density $density;
                                                                        final /* synthetic */ Modifier $drawModifier;
                                                                        final /* synthetic */ Modifier $magnifierModifier;
                                                                        final /* synthetic */ TextFieldSelectionManager $manager;
                                                                        final /* synthetic */ int $maxLines;
                                                                        final /* synthetic */ int $minLines;
                                                                        final /* synthetic */ OffsetMapping $offsetMapping;
                                                                        final /* synthetic */ Modifier $onPositionedModifier;
                                                                        final /* synthetic */ Function1<TextLayoutResult, Unit> $onTextLayout;
                                                                        final /* synthetic */ boolean $readOnly;
                                                                        final /* synthetic */ TextFieldScrollerPosition $scrollerPosition;
                                                                        final /* synthetic */ boolean $showHandleAndMagnifier;
                                                                        final /* synthetic */ LegacyTextFieldState $state;
                                                                        final /* synthetic */ TextStyle $textStyle;
                                                                        final /* synthetic */ TextFieldValue $value;
                                                                        final /* synthetic */ VisualTransformation $visualTransformation;

                                                                        /* JADX WARN: Multi-variable type inference failed */
                                                                        AnonymousClass1(LegacyTextFieldState legacyTextFieldState, TextStyle textStyle, int i, int i2, TextFieldScrollerPosition textFieldScrollerPosition, TextFieldValue textFieldValue, VisualTransformation visualTransformation, Modifier modifier, Modifier modifier2, Modifier modifier3, Modifier modifier4, BringIntoViewRequester bringIntoViewRequester, TextFieldSelectionManager textFieldSelectionManager, boolean z, boolean z2, Function1<? super TextLayoutResult, Unit> function1, OffsetMapping offsetMapping, Density density) {
                                                                            this.$state = legacyTextFieldState;
                                                                            this.$textStyle = textStyle;
                                                                            this.$minLines = i;
                                                                            this.$maxLines = i2;
                                                                            this.$scrollerPosition = textFieldScrollerPosition;
                                                                            this.$value = textFieldValue;
                                                                            this.$visualTransformation = visualTransformation;
                                                                            this.$cursorModifier = modifier;
                                                                            this.$drawModifier = modifier2;
                                                                            this.$onPositionedModifier = modifier3;
                                                                            this.$magnifierModifier = modifier4;
                                                                            this.$bringIntoViewRequester = bringIntoViewRequester;
                                                                            this.$manager = textFieldSelectionManager;
                                                                            this.$showHandleAndMagnifier = z;
                                                                            this.$readOnly = z2;
                                                                            this.$onTextLayout = function1;
                                                                            this.$offsetMapping = offsetMapping;
                                                                            this.$density = density;
                                                                        }

                                                                        @Override // kotlin.jvm.functions.Function2
                                                                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                                                            invoke(composer, num.intValue());
                                                                            return Unit.INSTANCE;
                                                                        }

                                                                        public final void invoke(Composer composer, int i) {
                                                                            ComposerKt.sourceInformation(composer, "C582@27771L22,591@28158L4131,591@28122L4167:CoreTextField.kt#423gt5");
                                                                            if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
                                                                                composer.skipToGroupEnd();
                                                                                return;
                                                                            }
                                                                            if (ComposerKt.isTraceInProgress()) {
                                                                                ComposerKt.traceEventStart(-44346382, i, -1, "androidx.compose.foundation.text.CoreTextField.<anonymous>.<anonymous> (CoreTextField.kt:571)");
                                                                            }
                                                                            Modifier modifierHeightInLines = HeightInLinesModifierKt.heightInLines(SizeKt.m1208heightInVpY3zN4$default(Modifier.INSTANCE, this.$state.m1613getMinHeightForSingleLineFieldD9Ej5fM(), 0.0f, 2, null), this.$textStyle, this.$minLines, this.$maxLines);
                                                                            TextFieldScrollerPosition textFieldScrollerPosition = this.$scrollerPosition;
                                                                            TextFieldValue textFieldValue = this.$value;
                                                                            VisualTransformation visualTransformation = this.$visualTransformation;
                                                                            ComposerKt.sourceInformationMarkerStart(composer, 332827112, "CC(remember):CoreTextField.kt#9igjgp");
                                                                            boolean zChangedInstance = composer.changedInstance(this.$state);
                                                                            final LegacyTextFieldState legacyTextFieldState = this.$state;
                                                                            Object objRememberedValue = composer.rememberedValue();
                                                                            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                                                                objRememberedValue = new Function0() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$5$1$$ExternalSyntheticLambda0
                                                                                    @Override // kotlin.jvm.functions.Function0
                                                                                    public final Object invoke() {
                                                                                        return legacyTextFieldState.getLayoutResult();
                                                                                    }
                                                                                };
                                                                                composer.updateRememberedValue(objRememberedValue);
                                                                            }
                                                                            ComposerKt.sourceInformationMarkerEnd(composer);
                                                                            Modifier modifierBringIntoViewRequester = BringIntoViewRequesterKt.bringIntoViewRequester(TextFieldSizeKt.textFieldMinSize(TextFieldScroll_androidKt.textFieldScroll(modifierHeightInLines, textFieldScrollerPosition, textFieldValue, visualTransformation, (Function0) objRememberedValue).then(this.$cursorModifier).then(this.$drawModifier), this.$textStyle).then(this.$onPositionedModifier).then(this.$magnifierModifier), this.$bringIntoViewRequester);
                                                                            final TextFieldSelectionManager textFieldSelectionManager = this.$manager;
                                                                            final LegacyTextFieldState legacyTextFieldState2 = this.$state;
                                                                            final boolean z = this.$showHandleAndMagnifier;
                                                                            final boolean z2 = this.$readOnly;
                                                                            final Function1<? super TextLayoutResult, Unit> function1 = this.$onTextLayout;
                                                                            final TextFieldValue textFieldValue2 = this.$value;
                                                                            final OffsetMapping offsetMapping = this.$offsetMapping;
                                                                            final Density density = this.$density;
                                                                            final int i2 = this.$maxLines;
                                                                            SimpleLayoutKt.SimpleLayout(modifierBringIntoViewRequester, ComposableLambdaKt.rememberComposableLambda(1412697320, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt.CoreTextField.5.1.1
                                                                                @Override // kotlin.jvm.functions.Function2
                                                                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                                                                                    invoke(composer2, num.intValue());
                                                                                    return Unit.INSTANCE;
                                                                                }

                                                                                /* JADX INFO: renamed from: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$5$1$1$2, reason: invalid class name */
                                                                                /* JADX INFO: compiled from: CoreTextField.kt */
                                                                                @Metadata(d1 = {"\u00007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J)\u0010\u0002\u001a\u00020\u0003*\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\"\u0010\f\u001a\u00020\r*\u00020\u000e2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00062\u0006\u0010\u0010\u001a\u00020\rH\u0016¨\u0006\u0011"}, d2 = {"androidx/compose/foundation/text/CoreTextFieldKt$CoreTextField$5$1$1$2", "Landroidx/compose/ui/layout/MeasurePolicy;", "measure", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "measurables", "", "Landroidx/compose/ui/layout/Measurable;", CryptoServicesPermission.CONSTRAINTS, "Landroidx/compose/ui/unit/Constraints;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Ljava/util/List;J)Landroidx/compose/ui/layout/MeasureResult;", "maxIntrinsicWidth", "", "Landroidx/compose/ui/layout/IntrinsicMeasureScope;", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "height", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
                                                                                public static final class AnonymousClass2 implements MeasurePolicy {
                                                                                    final /* synthetic */ Density $density;
                                                                                    final /* synthetic */ int $maxLines;
                                                                                    final /* synthetic */ OffsetMapping $offsetMapping;
                                                                                    final /* synthetic */ Function1<TextLayoutResult, Unit> $onTextLayout;
                                                                                    final /* synthetic */ LegacyTextFieldState $state;
                                                                                    final /* synthetic */ TextFieldValue $value;

                                                                                    /* JADX WARN: Multi-variable type inference failed */
                                                                                    AnonymousClass2(LegacyTextFieldState legacyTextFieldState, Function1<? super TextLayoutResult, Unit> function1, TextFieldValue textFieldValue, OffsetMapping offsetMapping, Density density, int i) {
                                                                                        this.$state = legacyTextFieldState;
                                                                                        this.$onTextLayout = function1;
                                                                                        this.$value = textFieldValue;
                                                                                        this.$offsetMapping = offsetMapping;
                                                                                        this.$density = density;
                                                                                        this.$maxLines = i;
                                                                                    }

                                                                                    @Override // androidx.compose.ui.layout.MeasurePolicy
                                                                                    /* JADX INFO: renamed from: measure-3p2s80s */
                                                                                    public MeasureResult mo378measure3p2s80s(MeasureScope measureScope, List<? extends Measurable> list, long j) {
                                                                                        Snapshot.Companion companion = Snapshot.INSTANCE;
                                                                                        LegacyTextFieldState legacyTextFieldState = this.$state;
                                                                                        Snapshot currentThreadSnapshot = companion.getCurrentThreadSnapshot();
                                                                                        Function1<Object, Unit> readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
                                                                                        Snapshot snapshotMakeCurrentNonObservable = companion.makeCurrentNonObservable(currentThreadSnapshot);
                                                                                        try {
                                                                                            TextLayoutResultProxy layoutResult = legacyTextFieldState.getLayoutResult();
                                                                                            TextLayoutResult value = layoutResult != null ? layoutResult.getValue() : null;
                                                                                            Triple<Integer, Integer, TextLayoutResult> tripleM1685layout_EkL_Y$foundation_release = TextFieldDelegate.INSTANCE.m1685layout_EkL_Y$foundation_release(this.$state.getTextDelegate(), j, measureScope.getLayoutDirection(), value);
                                                                                            int iIntValue = tripleM1685layout_EkL_Y$foundation_release.component1().intValue();
                                                                                            int iIntValue2 = tripleM1685layout_EkL_Y$foundation_release.component2().intValue();
                                                                                            TextLayoutResult textLayoutResultComponent3 = tripleM1685layout_EkL_Y$foundation_release.component3();
                                                                                            if (!Intrinsics.areEqual(value, textLayoutResultComponent3)) {
                                                                                                this.$state.setLayoutResult(new TextLayoutResultProxy(textLayoutResultComponent3, null, layoutResult != null ? layoutResult.getDecorationBoxCoordinates() : null, 2, null));
                                                                                                this.$onTextLayout.invoke(textLayoutResultComponent3);
                                                                                                CoreTextFieldKt.notifyFocusedRect(this.$state, this.$value, this.$offsetMapping);
                                                                                            }
                                                                                            this.$state.m1617setMinHeightForSingleLineField0680j_4(this.$density.mo752toDpu2uoSUM(this.$maxLines == 1 ? TextDelegateKt.ceilToIntPx(textLayoutResultComponent3.getLineBottom(0)) : 0));
                                                                                            return measureScope.layout(iIntValue, iIntValue2, MapsKt.mapOf(TuplesKt.to(AlignmentLineKt.getFirstBaseline(), Integer.valueOf(Math.round(textLayoutResultComponent3.getFirstBaseline()))), TuplesKt.to(AlignmentLineKt.getLastBaseline(), Integer.valueOf(Math.round(textLayoutResultComponent3.getLastBaseline())))), new Function1() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$5$1$1$2$$ExternalSyntheticLambda0
                                                                                                @Override // kotlin.jvm.functions.Function1
                                                                                                public final Object invoke(Object obj) {
                                                                                                    return CoreTextFieldKt.AnonymousClass5.AnonymousClass1.C00311.AnonymousClass2.measure_3p2s80s$lambda$2((Placeable.PlacementScope) obj);
                                                                                                }
                                                                                            });
                                                                                        } finally {
                                                                                            companion.restoreNonObservable(currentThreadSnapshot, snapshotMakeCurrentNonObservable, readObserver);
                                                                                        }
                                                                                    }

                                                                                    /* JADX INFO: Access modifiers changed from: private */
                                                                                    public static final Unit measure_3p2s80s$lambda$2(Placeable.PlacementScope placementScope) {
                                                                                        return Unit.INSTANCE;
                                                                                    }

                                                                                    @Override // androidx.compose.ui.layout.MeasurePolicy
                                                                                    public int maxIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i) {
                                                                                        this.$state.getTextDelegate().layoutIntrinsics(intrinsicMeasureScope.getLayoutDirection());
                                                                                        return this.$state.getTextDelegate().getMaxIntrinsicWidth();
                                                                                    }
                                                                                }

                                                                                /* JADX WARN: Removed duplicated region for block: B:32:0x0101  */
                                                                                /*
                                                                                    Code decompiled incorrectly, please refer to instructions dump.
                                                                                */
                                                                                public final void invoke(Composer composer2, int i3) {
                                                                                    ComposerKt.sourceInformation(composer2, "C592@28176L3502,657@31696L359:CoreTextField.kt#423gt5");
                                                                                    boolean z3 = true;
                                                                                    if (!composer2.shouldExecute((i3 & 3) != 2, i3 & 1)) {
                                                                                        composer2.skipToGroupEnd();
                                                                                        return;
                                                                                    }
                                                                                    if (ComposerKt.isTraceInProgress()) {
                                                                                        ComposerKt.traceEventStart(1412697320, i3, -1, "androidx.compose.foundation.text.CoreTextField.<anonymous>.<anonymous>.<anonymous> (CoreTextField.kt:592)");
                                                                                    }
                                                                                    AnonymousClass2 anonymousClass2 = new AnonymousClass2(legacyTextFieldState2, function1, textFieldValue2, offsetMapping, density, i2);
                                                                                    ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                                                                    Modifier.Companion companion = Modifier.INSTANCE;
                                                                                    int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                                                                                    CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                                                                                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, companion);
                                                                                    Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                                                                                    ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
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
                                                                                    Updater.m4502setimpl(composerM4495constructorimpl, anonymousClass2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                                                                    Updater.m4502setimpl(composerM4495constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                                                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                                                                    if (composerM4495constructorimpl.getInserting() || !Intrinsics.areEqual(composerM4495constructorimpl.rememberedValue(), Integer.valueOf(iHashCode))) {
                                                                                        composerM4495constructorimpl.updateRememberedValue(Integer.valueOf(iHashCode));
                                                                                        composerM4495constructorimpl.apply(Integer.valueOf(iHashCode), setCompositeKeyHash);
                                                                                    }
                                                                                    Updater.m4502setimpl(composerM4495constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                                                                                    ComposerKt.sourceInformationMarkerStart(composer2, 1613409842, "C:CoreTextField.kt#423gt5");
                                                                                    ComposerKt.sourceInformationMarkerEnd(composer2);
                                                                                    composer2.endNode();
                                                                                    ComposerKt.sourceInformationMarkerEnd(composer2);
                                                                                    ComposerKt.sourceInformationMarkerEnd(composer2);
                                                                                    TextFieldSelectionManager textFieldSelectionManager2 = textFieldSelectionManager;
                                                                                    if (legacyTextFieldState2.getHandleState() == HandleState.None || legacyTextFieldState2.getLayoutCoordinates() == null) {
                                                                                        z3 = false;
                                                                                    } else {
                                                                                        LayoutCoordinates layoutCoordinates = legacyTextFieldState2.getLayoutCoordinates();
                                                                                        Intrinsics.checkNotNull(layoutCoordinates);
                                                                                        if (!layoutCoordinates.isAttached() || !z) {
                                                                                        }
                                                                                    }
                                                                                    CoreTextFieldKt.SelectionToolbarAndHandles(textFieldSelectionManager2, z3, composer2, 0);
                                                                                    if (legacyTextFieldState2.getHandleState() == HandleState.Cursor && !z2 && z) {
                                                                                        composer2.startReplaceGroup(-714666198);
                                                                                        ComposerKt.sourceInformation(composer2, "669@32217L40");
                                                                                        CoreTextFieldKt.TextFieldCursorHandle(textFieldSelectionManager, composer2, 0);
                                                                                        composer2.endReplaceGroup();
                                                                                    } else {
                                                                                        composer2.startReplaceGroup(-714589318);
                                                                                        composer2.endReplaceGroup();
                                                                                    }
                                                                                    if (ComposerKt.isTraceInProgress()) {
                                                                                        ComposerKt.traceEventEnd();
                                                                                    }
                                                                                }
                                                                            }, composer, 54), composer, 48, 0);
                                                                            if (ComposerKt.isTraceInProgress()) {
                                                                                ComposerKt.traceEventEnd();
                                                                            }
                                                                        }
                                                                    }

                                                                    @Override // kotlin.jvm.functions.Function2
                                                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                                                        invoke(composer3, num.intValue());
                                                                        return Unit.INSTANCE;
                                                                    }

                                                                    public final void invoke(Composer composer3, int i48) {
                                                                        ComposerKt.sourceInformation(composer3, "C568@26920L5379,568@26906L5393:CoreTextField.kt#423gt5");
                                                                        if (!composer3.shouldExecute((i48 & 3) != 2, i48 & 1)) {
                                                                            composer3.skipToGroupEnd();
                                                                            return;
                                                                        }
                                                                        if (ComposerKt.isTraceInProgress()) {
                                                                            ComposerKt.traceEventStart(-814563849, i48, -1, "androidx.compose.foundation.text.CoreTextField.<anonymous> (CoreTextField.kt:568)");
                                                                        }
                                                                        function332.invoke(ComposableLambdaKt.rememberComposableLambda(-44346382, true, new AnonymousClass1(legacyTextFieldState6, textStyle62, i40, i472, textFieldScrollerPosition62, textFieldValue, visualTransformation5, modifier82, modifierDrawBehind, modifierOnGloballyPositioned, modifier72, bringIntoViewRequester32, textFieldSelectionManager62, z20, z312, function15, offsetMapping5, density), composer3, 54), composer3, 6);
                                                                        if (ComposerKt.isTraceInProgress()) {
                                                                            ComposerKt.traceEventEnd();
                                                                        }
                                                                    }
                                                                }, composerStartRestartGroup, 54), composerStartRestartGroup, 384);
                                                                if (ComposerKt.isTraceInProgress()) {
                                                                }
                                                                function32 = function332;
                                                                i28 = i40;
                                                                composer2 = composerStartRestartGroup;
                                                                function14 = function15;
                                                                imeOptions2 = imeOptions6;
                                                                textFieldScrollerPosition2 = textFieldScrollerPosition3;
                                                                mutableInteractionSource3 = mutableInteractionSource7;
                                                                keyboardActions2 = keyboardActions4;
                                                                brush2 = brush5;
                                                                z6 = z29;
                                                                modifier3 = modifier6;
                                                                i29 = i34;
                                                                z5 = z10;
                                                                textStyle3 = textStyle4;
                                                                z4 = z12;
                                                                visualTransformation2 = visualTransformation5;
                                                            }
                                                        }
                                                    } else {
                                                        modifier5 = modifierCursor;
                                                    }
                                                    objRememberedValue19 = new Function1() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$$ExternalSyntheticLambda1
                                                        @Override // kotlin.jvm.functions.Function1
                                                        public final Object invoke(Object obj) {
                                                            return CoreTextFieldKt.CoreTextField$lambda$33$lambda$32(textFieldSelectionManager2, (DisposableEffectScope) obj);
                                                        }
                                                    };
                                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue19);
                                                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                                    EffectsKt.DisposableEffect(textFieldSelectionManager2, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) objRememberedValue19, composerStartRestartGroup, 0);
                                                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -213412232, "CC(remember):CoreTextField.kt#9igjgp");
                                                    if (i45 > 32) {
                                                        zChangedInstance7 = composerStartRestartGroup.changedInstance(legacyTextFieldState6) | composerStartRestartGroup.changedInstance(textInputService) | (i41 == 4) | ((i45 > 32 && composerStartRestartGroup.changed(imeOptions6)) || (i43 & 48) == 32);
                                                        objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                                                        if (zChangedInstance7) {
                                                            objRememberedValue5 = new Function1() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$$ExternalSyntheticLambda2
                                                                @Override // kotlin.jvm.functions.Function1
                                                                public final Object invoke(Object obj) {
                                                                    return CoreTextFieldKt.CoreTextField$lambda$36$lambda$35(legacyTextFieldState6, textInputService, textFieldValue, imeOptions6, (DisposableEffectScope) obj);
                                                                }
                                                            };
                                                            composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                                                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                                            EffectsKt.DisposableEffect(imeOptions6, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) objRememberedValue5, composerStartRestartGroup, (i43 >> 3) & 14);
                                                            int i462 = i33;
                                                            Modifier modifierM1698textFieldKeyInput2WJ9YEU2 = TextFieldKeyInputKt.m1698textFieldKeyInput2WJ9YEU(Modifier.INSTANCE, legacyTextFieldState6, textFieldSelectionManager2, textFieldValue, legacyTextFieldState6.getOnValueChange(), !z12, i462 != 1, offsetMapping5, undoManager, imeOptions6.getImeAction());
                                                            if (KeyboardType.m7581equalsimpl0(imeOptions6.getKeyboardType(), KeyboardType.INSTANCE.m7600getPasswordPjHm6EE())) {
                                                                Modifier.Companion companion52 = Modifier.INSTANCE;
                                                                boolean zCoreTextField$lambda$162 = CoreTextField$lambda$16(state2);
                                                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -213374084, "CC(remember):CoreTextField.kt#9igjgp");
                                                                final LegacyPlatformTextInputServiceAdapter legacyPlatformTextInputServiceAdapter32 = legacyPlatformTextInputServiceAdapter;
                                                                zChanged2 = composerStartRestartGroup.changed(z30) | composerStartRestartGroup.changedInstance(legacyPlatformTextInputServiceAdapter32);
                                                                Object objRememberedValue202 = composerStartRestartGroup.rememberedValue();
                                                                if (zChanged2) {
                                                                }
                                                                objRememberedValue202 = new Function0() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$$ExternalSyntheticLambda3
                                                                    @Override // kotlin.jvm.functions.Function0
                                                                    public final Object invoke() {
                                                                        return CoreTextFieldKt.CoreTextField$lambda$38$lambda$37(z30, legacyPlatformTextInputServiceAdapter32);
                                                                    }
                                                                };
                                                                composerStartRestartGroup.updateRememberedValue(objRememberedValue202);
                                                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                                                Modifier modifierStylusHandwriting22 = StylusHandwritingKt.stylusHandwriting(companion52, zCoreTextField$lambda$162, z30, (Function0) objRememberedValue202);
                                                                ProvidableCompositionLocal<Color> localAutofillHighlightColor22 = AutofillHighlightKt.getLocalAutofillHighlightColor();
                                                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, str);
                                                                Object objConsume1022 = composerStartRestartGroup.consume(localAutofillHighlightColor22);
                                                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                                                jM5186unboximpl = ((Color) objConsume1022).m5186unboximpl();
                                                                Modifier.Companion companion622 = Modifier.INSTANCE;
                                                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -213339112, "CC(remember):CoreTextField.kt#9igjgp");
                                                                zChangedInstance8 = composerStartRestartGroup.changedInstance(legacyTextFieldState6) | composerStartRestartGroup.changed(jM5186unboximpl);
                                                                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                                                                if (zChangedInstance8) {
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        zChangedInstance7 = composerStartRestartGroup.changedInstance(legacyTextFieldState6) | composerStartRestartGroup.changedInstance(textInputService) | (i41 == 4) | ((i45 > 32 && composerStartRestartGroup.changed(imeOptions6)) || (i43 & 48) == 32);
                                                        objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                                                        if (zChangedInstance7) {
                                                        }
                                                    }
                                                } else {
                                                    z14 = zChanged;
                                                }
                                                z15 = true;
                                                z16 = z14 | z15;
                                                coreTextFieldKt$CoreTextField$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                                                if (z16) {
                                                    CoreTextFieldKt$CoreTextField$2$1 coreTextFieldKt$CoreTextField$2$12 = new CoreTextFieldKt$CoreTextField$2$1(legacyTextFieldState2, stateRememberUpdatedState, textInputService, textFieldSelectionManager2, imeOptions5, null);
                                                    state = stateRememberUpdatedState;
                                                    coreTextFieldKt$CoreTextField$2$1RememberedValue = coreTextFieldKt$CoreTextField$2$12;
                                                    composerStartRestartGroup.updateRememberedValue(coreTextFieldKt$CoreTextField$2$1RememberedValue);
                                                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                                    State state22 = state;
                                                    EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) coreTextFieldKt$CoreTextField$2$1RememberedValue, composerStartRestartGroup, 6);
                                                    Modifier.Companion companion22 = Modifier.INSTANCE;
                                                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -213551203, "CC(remember):CoreTextField.kt#9igjgp");
                                                    zChangedInstance2 = composerStartRestartGroup.changedInstance(legacyTextFieldState2);
                                                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                                                    if (!zChangedInstance2) {
                                                        objRememberedValue = new Function1() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$$ExternalSyntheticLambda12
                                                            @Override // kotlin.jvm.functions.Function1
                                                            public final Object invoke(Object obj) {
                                                                return CoreTextFieldKt.CoreTextField$lambda$19$lambda$18(legacyTextFieldState2, ((Boolean) obj).booleanValue());
                                                            }
                                                        };
                                                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                                        Modifier modifierUpdateSelectionTouchMode2 = SelectionGesturesKt.updateSelectionTouchMode(companion22, (Function1) objRememberedValue);
                                                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -213547167, "CC(remember):CoreTextField.kt#9igjgp");
                                                        zChangedInstance3 = composerStartRestartGroup.changedInstance(legacyTextFieldState2) | (i44 != 16384) | (i42 != 2048) | composerStartRestartGroup.changedInstance(offsetMapping) | composerStartRestartGroup.changedInstance(textFieldSelectionManager2);
                                                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                                                        if (zChangedInstance3) {
                                                            final OffsetMapping offsetMapping32 = offsetMapping;
                                                            final TextFieldSelectionManager textFieldSelectionManager42 = textFieldSelectionManager2;
                                                            final LegacyTextFieldState legacyTextFieldState42 = legacyTextFieldState2;
                                                            final boolean z282 = z12;
                                                            objRememberedValue2 = new Function1() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$$ExternalSyntheticLambda13
                                                                @Override // kotlin.jvm.functions.Function1
                                                                public final Object invoke(Object obj) {
                                                                    return CoreTextFieldKt.CoreTextField$lambda$22$lambda$21(legacyTextFieldState42, focusRequester2, z282, z27, textFieldSelectionManager42, offsetMapping32, (Offset) obj);
                                                                }
                                                            };
                                                            focusRequester = focusRequester2;
                                                            z17 = z27;
                                                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                                                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                                            FocusRequester focusRequester32 = focusRequester;
                                                            final ImeOptions imeOptions62 = imeOptions5;
                                                            z18 = z17;
                                                            Modifier modifierPointerHoverIcon$default2 = PointerIconKt.pointerHoverIcon$default(SelectionGesturesKt.selectionGestureInput(TextFieldPressGestureFilterKt.tapPressTextFieldModifier(modifierUpdateSelectionTouchMode2, mutableInteractionSource7, z17, (Function1) objRememberedValue2), textFieldSelectionManager2.getMouseSelectionObserver(), textFieldSelectionManager2.getTouchSelectionObserver()), PointerIcon.INSTANCE.getText(), false, 2, null);
                                                            Modifier.Companion companion32 = Modifier.INSTANCE;
                                                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -213506526, "CC(remember):CoreTextField.kt#9igjgp");
                                                            zChangedInstance4 = composerStartRestartGroup.changedInstance(legacyTextFieldState2) | (i41 != 4) | composerStartRestartGroup.changedInstance(offsetMapping);
                                                            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                                                            if (zChangedInstance4) {
                                                                textFieldValue2 = textFieldValue;
                                                                objRememberedValue3 = new Function1() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$$ExternalSyntheticLambda14
                                                                    @Override // kotlin.jvm.functions.Function1
                                                                    public final Object invoke(Object obj) {
                                                                        return CoreTextFieldKt.CoreTextField$lambda$26$lambda$25(legacyTextFieldState2, textFieldValue2, offsetMapping, (DrawScope) obj);
                                                                    }
                                                                };
                                                                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                                                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                                                final Modifier modifierDrawBehind2 = DrawModifierKt.drawBehind(companion32, (Function1) objRememberedValue3);
                                                                Modifier.Companion companion42 = Modifier.INSTANCE;
                                                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -213484761, "CC(remember):CoreTextField.kt#9igjgp");
                                                                windowInfo2 = windowInfo;
                                                                zChangedInstance5 = (i42 != 2048) | composerStartRestartGroup.changedInstance(legacyTextFieldState2) | composerStartRestartGroup.changed(windowInfo2) | composerStartRestartGroup.changedInstance(textFieldSelectionManager2) | (i41 != 4) | composerStartRestartGroup.changedInstance(offsetMapping);
                                                                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                                                                if (zChangedInstance5) {
                                                                    final TextFieldValue textFieldValue32 = textFieldValue2;
                                                                    final OffsetMapping offsetMapping42 = offsetMapping;
                                                                    final TextFieldSelectionManager textFieldSelectionManager52 = textFieldSelectionManager2;
                                                                    final LegacyTextFieldState legacyTextFieldState52 = legacyTextFieldState2;
                                                                    objRememberedValue4 = new Function1() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$$ExternalSyntheticLambda15
                                                                        @Override // kotlin.jvm.functions.Function1
                                                                        public final Object invoke(Object obj) {
                                                                            return CoreTextFieldKt.CoreTextField$lambda$30$lambda$29(legacyTextFieldState52, z18, windowInfo2, textFieldSelectionManager52, textFieldValue32, offsetMapping42, (LayoutCoordinates) obj);
                                                                        }
                                                                    };
                                                                    z19 = z18;
                                                                    windowInfo3 = windowInfo2;
                                                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                                                                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                                                    final Modifier modifierOnGloballyPositioned2 = OnGloballyPositionedModifierKt.onGloballyPositioned(companion42, (Function1) objRememberedValue4);
                                                                    final VisualTransformation visualTransformation52 = visualTransformation4;
                                                                    boolean z292 = z19;
                                                                    CoreTextFieldSemanticsModifier coreTextFieldSemanticsModifier2 = new CoreTextFieldSemanticsModifier(transformedText, textFieldValue, legacyTextFieldState2, z12, z292, visualTransformation52 instanceof PasswordVisualTransformation, offsetMapping, textFieldSelectionManager2, imeOptions62, focusRequester32);
                                                                    if (z292) {
                                                                        Brush brush52 = brush4;
                                                                        final OffsetMapping offsetMapping52 = offsetMapping;
                                                                        final LegacyTextFieldState legacyTextFieldState62 = legacyTextFieldState2;
                                                                        Modifier modifierCursor2 = TextFieldCursorKt.cursor(Modifier.INSTANCE, legacyTextFieldState62, textFieldValue, offsetMapping52, brush52, (z292 || z12 || !windowInfo3.isWindowFocused() || legacyTextFieldState2.hasHighlight()) ? false : true);
                                                                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -213415343, "CC(remember):CoreTextField.kt#9igjgp");
                                                                        zChangedInstance6 = composerStartRestartGroup.changedInstance(textFieldSelectionManager2);
                                                                        Object objRememberedValue192 = composerStartRestartGroup.rememberedValue();
                                                                        if (zChangedInstance6) {
                                                                        }
                                                                        objRememberedValue192 = new Function1() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$$ExternalSyntheticLambda1
                                                                            @Override // kotlin.jvm.functions.Function1
                                                                            public final Object invoke(Object obj) {
                                                                                return CoreTextFieldKt.CoreTextField$lambda$33$lambda$32(textFieldSelectionManager2, (DisposableEffectScope) obj);
                                                                            }
                                                                        };
                                                                        composerStartRestartGroup.updateRememberedValue(objRememberedValue192);
                                                                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                                                        EffectsKt.DisposableEffect(textFieldSelectionManager2, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) objRememberedValue192, composerStartRestartGroup, 0);
                                                                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -213412232, "CC(remember):CoreTextField.kt#9igjgp");
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            } else {
                                                textFieldSelectionManager = textFieldSelectionManager3;
                                            }
                                            final ImeOptions imeOptions7 = imeOptions4;
                                            final boolean z32 = z8;
                                            objRememberedValue18 = new Function1() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$$ExternalSyntheticLambda11
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj) {
                                                    return CoreTextFieldKt.CoreTextField$lambda$15$lambda$14(legacyTextFieldState, z26, z32, textInputService2, textFieldValue, imeOptions7, offsetMapping2, textFieldSelectionManager, coroutineScope2, bringIntoViewRequester2, (FocusState) obj);
                                                }
                                            };
                                            legacyTextFieldState2 = legacyTextFieldState;
                                            z12 = z32;
                                            textInputService = textInputService2;
                                            imeOptions5 = imeOptions7;
                                            offsetMapping = offsetMapping2;
                                            coroutineScope = coroutineScope2;
                                            bringIntoViewRequester = bringIntoViewRequester2;
                                            visualTransformation4 = visualTransformation3;
                                            str = "CC(<get-current>):CompositionLocal.kt#9igjgp";
                                            z13 = z26;
                                            textFieldSelectionManager2 = textFieldSelectionManager;
                                            composerStartRestartGroup.updateRememberedValue(objRememberedValue18);
                                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                            Modifier modifierTextFieldFocusModifier2 = TextFieldGestureModifiersKt.textFieldFocusModifier(companion, z13, focusRequester2, mutableInteractionSource7, (Function1) objRememberedValue18);
                                            if (z13) {
                                                State stateRememberUpdatedState2 = SnapshotStateKt.rememberUpdatedState(Boolean.valueOf(z13 && !z12), composerStartRestartGroup, 0);
                                                Unit unit2 = Unit.INSTANCE;
                                                final boolean z272 = z13;
                                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -213583572, "CC(remember):CoreTextField.kt#9igjgp");
                                                zChanged = composerStartRestartGroup.changed(stateRememberUpdatedState2) | composerStartRestartGroup.changedInstance(legacyTextFieldState2) | composerStartRestartGroup.changedInstance(textInputService) | composerStartRestartGroup.changedInstance(textFieldSelectionManager2);
                                                if (i45 > 32) {
                                                    z14 = zChanged;
                                                    if ((i43 & 48) != 32) {
                                                        z15 = true;
                                                    }
                                                    z16 = z14 | z15;
                                                    coreTextFieldKt$CoreTextField$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                                                    if (z16) {
                                                    }
                                                }
                                            }
                                        } else {
                                            legacyTextFieldState = legacyTextFieldState3;
                                        }
                                        z11 = true;
                                        zChangedInstance = zChangedInstance9 | z11 | composerStartRestartGroup.changedInstance(offsetMapping2) | composerStartRestartGroup.changedInstance(coroutineScope2) | composerStartRestartGroup.changedInstance(bringIntoViewRequester2) | composerStartRestartGroup.changedInstance(textFieldSelectionManager3);
                                        Object objRememberedValue182 = composerStartRestartGroup.rememberedValue();
                                        if (zChangedInstance) {
                                        }
                                        final ImeOptions imeOptions72 = imeOptions4;
                                        final boolean z322 = z8;
                                        objRememberedValue182 = new Function1() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$$ExternalSyntheticLambda11
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return CoreTextFieldKt.CoreTextField$lambda$15$lambda$14(legacyTextFieldState, z26, z322, textInputService2, textFieldValue, imeOptions72, offsetMapping2, textFieldSelectionManager, coroutineScope2, bringIntoViewRequester2, (FocusState) obj);
                                            }
                                        };
                                        legacyTextFieldState2 = legacyTextFieldState;
                                        z12 = z322;
                                        textInputService = textInputService2;
                                        imeOptions5 = imeOptions72;
                                        offsetMapping = offsetMapping2;
                                        coroutineScope = coroutineScope2;
                                        bringIntoViewRequester = bringIntoViewRequester2;
                                        visualTransformation4 = visualTransformation3;
                                        str = "CC(<get-current>):CompositionLocal.kt#9igjgp";
                                        z13 = z26;
                                        textFieldSelectionManager2 = textFieldSelectionManager;
                                        composerStartRestartGroup.updateRememberedValue(objRememberedValue182);
                                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                        Modifier modifierTextFieldFocusModifier22 = TextFieldGestureModifiersKt.textFieldFocusModifier(companion, z13, focusRequester2, mutableInteractionSource7, (Function1) objRememberedValue182);
                                    } else {
                                        composerStartRestartGroup.skipToGroupEnd();
                                        i28 = i2;
                                        keyboardActions2 = keyboardActions;
                                        z4 = z3;
                                        function32 = function3;
                                        textFieldScrollerPosition2 = textFieldScrollerPosition;
                                        composer2 = composerStartRestartGroup;
                                        brush2 = solidColor;
                                        mutableInteractionSource3 = mutableInteractionSource2;
                                        function14 = function13;
                                        textStyle3 = textStyle2;
                                        modifier3 = modifier2;
                                        visualTransformation2 = visualTransformation;
                                        z5 = z;
                                        i29 = i;
                                        imeOptions2 = imeOptions;
                                        z6 = z2;
                                    }
                                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                                    if (scopeUpdateScopeEndRestartGroup == null) {
                                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$$ExternalSyntheticLambda9
                                            @Override // kotlin.jvm.functions.Function2
                                            public final Object invoke(Object obj, Object obj2) {
                                                return CoreTextFieldKt.CoreTextField$lambda$41(textFieldValue, function1, modifier3, textStyle3, visualTransformation2, function14, mutableInteractionSource3, brush2, z5, i29, i28, imeOptions2, keyboardActions2, z6, z4, function32, textFieldScrollerPosition2, i3, i4, i5, (Composer) obj, ((Integer) obj2).intValue());
                                            }
                                        });
                                        return;
                                    }
                                    return;
                                }
                                i25 = i23 | 24576;
                                i26 = i5 & 32768;
                                if (i26 == 0) {
                                }
                                i27 = i5 & 65536;
                                if (i27 == 0) {
                                }
                                if (!composerStartRestartGroup.shouldExecute((i6 & 306783379) == 306783378 || (i25 & 599187) != 599186, i6 & 1)) {
                                }
                                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                                if (scopeUpdateScopeEndRestartGroup == null) {
                                }
                            }
                            i16 = i15;
                            i17 = i5 & 1024;
                            if (i17 != 0) {
                            }
                            if ((i4 & 48) == 0) {
                            }
                            int i352 = i19;
                            i20 = i5 & 4096;
                            if (i20 != 0) {
                            }
                            i22 = i5 & 8192;
                            if (i22 != 0) {
                            }
                            i24 = i5 & 16384;
                            if (i24 == 0) {
                            }
                            i26 = i5 & 32768;
                            if (i26 == 0) {
                            }
                            i27 = i5 & 65536;
                            if (i27 == 0) {
                            }
                            if (!composerStartRestartGroup.shouldExecute((i6 & 306783379) == 306783378 || (i25 & 599187) != 599186, i6 & 1)) {
                            }
                            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup == null) {
                            }
                        }
                        i14 = i13;
                        i15 = i5 & 512;
                        if (i15 == 0) {
                        }
                        i16 = i15;
                        i17 = i5 & 1024;
                        if (i17 != 0) {
                        }
                        if ((i4 & 48) == 0) {
                        }
                        int i3522 = i19;
                        i20 = i5 & 4096;
                        if (i20 != 0) {
                        }
                        i22 = i5 & 8192;
                        if (i22 != 0) {
                        }
                        i24 = i5 & 16384;
                        if (i24 == 0) {
                        }
                        i26 = i5 & 32768;
                        if (i26 == 0) {
                        }
                        i27 = i5 & 65536;
                        if (i27 == 0) {
                        }
                        if (!composerStartRestartGroup.shouldExecute((i6 & 306783379) == 306783378 || (i25 & 599187) != 599186, i6 & 1)) {
                        }
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup == null) {
                        }
                    }
                    i10 = i5 & 32;
                    if (i10 != 0) {
                    }
                    i11 = i5 & 64;
                    if (i11 != 0) {
                    }
                    i12 = i5 & 128;
                    if (i12 != 0) {
                    }
                    i13 = i5 & 256;
                    if (i13 != 0) {
                    }
                    i14 = i13;
                    i15 = i5 & 512;
                    if (i15 == 0) {
                    }
                    i16 = i15;
                    i17 = i5 & 1024;
                    if (i17 != 0) {
                    }
                    if ((i4 & 48) == 0) {
                    }
                    int i35222 = i19;
                    i20 = i5 & 4096;
                    if (i20 != 0) {
                    }
                    i22 = i5 & 8192;
                    if (i22 != 0) {
                    }
                    i24 = i5 & 16384;
                    if (i24 == 0) {
                    }
                    i26 = i5 & 32768;
                    if (i26 == 0) {
                    }
                    i27 = i5 & 65536;
                    if (i27 == 0) {
                    }
                    if (!composerStartRestartGroup.shouldExecute((i6 & 306783379) == 306783378 || (i25 & 599187) != 599186, i6 & 1)) {
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                    }
                }
                textStyle2 = textStyle;
                i9 = i5 & 16;
                if (i9 == 0) {
                }
                i10 = i5 & 32;
                if (i10 != 0) {
                }
                i11 = i5 & 64;
                if (i11 != 0) {
                }
                i12 = i5 & 128;
                if (i12 != 0) {
                }
                i13 = i5 & 256;
                if (i13 != 0) {
                }
                i14 = i13;
                i15 = i5 & 512;
                if (i15 == 0) {
                }
                i16 = i15;
                i17 = i5 & 1024;
                if (i17 != 0) {
                }
                if ((i4 & 48) == 0) {
                }
                int i352222 = i19;
                i20 = i5 & 4096;
                if (i20 != 0) {
                }
                i22 = i5 & 8192;
                if (i22 != 0) {
                }
                i24 = i5 & 16384;
                if (i24 == 0) {
                }
                i26 = i5 & 32768;
                if (i26 == 0) {
                }
                i27 = i5 & 65536;
                if (i27 == 0) {
                }
                if (!composerStartRestartGroup.shouldExecute((i6 & 306783379) == 306783378 || (i25 & 599187) != 599186, i6 & 1)) {
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup == null) {
                }
            }
            modifier2 = modifier;
            i8 = i5 & 8;
            if (i8 != 0) {
            }
            textStyle2 = textStyle;
            i9 = i5 & 16;
            if (i9 == 0) {
            }
            i10 = i5 & 32;
            if (i10 != 0) {
            }
            i11 = i5 & 64;
            if (i11 != 0) {
            }
            i12 = i5 & 128;
            if (i12 != 0) {
            }
            i13 = i5 & 256;
            if (i13 != 0) {
            }
            i14 = i13;
            i15 = i5 & 512;
            if (i15 == 0) {
            }
            i16 = i15;
            i17 = i5 & 1024;
            if (i17 != 0) {
            }
            if ((i4 & 48) == 0) {
            }
            int i3522222 = i19;
            i20 = i5 & 4096;
            if (i20 != 0) {
            }
            i22 = i5 & 8192;
            if (i22 != 0) {
            }
            i24 = i5 & 16384;
            if (i24 == 0) {
            }
            i26 = i5 & 32768;
            if (i26 == 0) {
            }
            i27 = i5 & 65536;
            if (i27 == 0) {
            }
            if (!composerStartRestartGroup.shouldExecute((i6 & 306783379) == 306783378 || (i25 & 599187) != 599186, i6 & 1)) {
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
            }
        }
        i7 = i5 & 4;
        if (i7 == 0) {
        }
        modifier2 = modifier;
        i8 = i5 & 8;
        if (i8 != 0) {
        }
        textStyle2 = textStyle;
        i9 = i5 & 16;
        if (i9 == 0) {
        }
        i10 = i5 & 32;
        if (i10 != 0) {
        }
        i11 = i5 & 64;
        if (i11 != 0) {
        }
        i12 = i5 & 128;
        if (i12 != 0) {
        }
        i13 = i5 & 256;
        if (i13 != 0) {
        }
        i14 = i13;
        i15 = i5 & 512;
        if (i15 == 0) {
        }
        i16 = i15;
        i17 = i5 & 1024;
        if (i17 != 0) {
        }
        if ((i4 & 48) == 0) {
        }
        int i35222222 = i19;
        i20 = i5 & 4096;
        if (i20 != 0) {
        }
        i22 = i5 & 8192;
        if (i22 != 0) {
        }
        i24 = i5 & 16384;
        if (i24 == 0) {
        }
        i26 = i5 & 32768;
        if (i26 == 0) {
        }
        i27 = i5 & 65536;
        if (i27 == 0) {
        }
        if (!composerStartRestartGroup.shouldExecute((i6 & 306783379) == 306783378 || (i25 & 599187) != 599186, i6 & 1)) {
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextFieldScrollerPosition CoreTextField$lambda$6$lambda$5(Orientation orientation) {
        return new TextFieldScrollerPosition(orientation, 0.0f, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CoreTextField$lambda$15$lambda$14(LegacyTextFieldState legacyTextFieldState, boolean z, boolean z2, TextInputService textInputService, TextFieldValue textFieldValue, ImeOptions imeOptions, OffsetMapping offsetMapping, TextFieldSelectionManager textFieldSelectionManager, CoroutineScope coroutineScope, BringIntoViewRequester bringIntoViewRequester, FocusState focusState) {
        TextLayoutResultProxy layoutResult;
        if (legacyTextFieldState.getHasFocus() == focusState.isFocused()) {
            return Unit.INSTANCE;
        }
        legacyTextFieldState.setHasFocus(focusState.isFocused());
        if (legacyTextFieldState.getHasFocus() && z && !z2) {
            startInputSession(textInputService, legacyTextFieldState, textFieldValue, imeOptions, offsetMapping);
        } else {
            endInputSession(legacyTextFieldState);
        }
        if (focusState.isFocused() && (layoutResult = legacyTextFieldState.getLayoutResult()) != null) {
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new CoreTextFieldKt$CoreTextField$focusModifier$1$1$1$1(bringIntoViewRequester, textFieldValue, legacyTextFieldState, layoutResult, offsetMapping, null), 3, null);
        }
        if (!focusState.isFocused()) {
            TextFieldSelectionManager.m2152deselect_kEHs6E$foundation_release$default(textFieldSelectionManager, null, 1, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CoreTextField$lambda$19$lambda$18(LegacyTextFieldState legacyTextFieldState, boolean z) {
        legacyTextFieldState.setInTouchMode(z);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CoreTextField$lambda$22$lambda$21(LegacyTextFieldState legacyTextFieldState, FocusRequester focusRequester, boolean z, boolean z2, TextFieldSelectionManager textFieldSelectionManager, OffsetMapping offsetMapping, Offset offset) {
        tapToFocus(legacyTextFieldState, focusRequester, !z);
        if (legacyTextFieldState.getHasFocus() && z2) {
            if (legacyTextFieldState.getHandleState() != HandleState.Selection) {
                TextLayoutResultProxy layoutResult = legacyTextFieldState.getLayoutResult();
                if (layoutResult != null) {
                    TextFieldDelegate.INSTANCE.m1686setCursorOffsetULxng0E$foundation_release(offset.m4942unboximpl(), layoutResult, legacyTextFieldState.getProcessor(), offsetMapping, legacyTextFieldState.getOnValueChange());
                    if (legacyTextFieldState.getTextDelegate().getText().length() > 0) {
                        legacyTextFieldState.setHandleState(HandleState.Cursor);
                    }
                }
            } else {
                textFieldSelectionManager.m2156deselect_kEHs6E$foundation_release(offset);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CoreTextField$lambda$26$lambda$25(LegacyTextFieldState legacyTextFieldState, TextFieldValue textFieldValue, OffsetMapping offsetMapping, DrawScope drawScope) {
        TextLayoutResultProxy layoutResult = legacyTextFieldState.getLayoutResult();
        if (layoutResult != null) {
            TextFieldDelegate.INSTANCE.m1684drawQ1vqE60$foundation_release(drawScope.getDrawContext().getCanvas(), textFieldValue, legacyTextFieldState.m1615getSelectionPreviewHighlightRanged9O1mEE(), legacyTextFieldState.m1612getDeletionPreviewHighlightRanged9O1mEE(), offsetMapping, layoutResult.getValue(), legacyTextFieldState.getHighlightPaint(), legacyTextFieldState.getSelectionBackgroundColor());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CoreTextField$lambda$30$lambda$29(LegacyTextFieldState legacyTextFieldState, boolean z, WindowInfo windowInfo, TextFieldSelectionManager textFieldSelectionManager, TextFieldValue textFieldValue, OffsetMapping offsetMapping, LayoutCoordinates layoutCoordinates) {
        TextInputSession inputSession;
        legacyTextFieldState.setLayoutCoordinates(layoutCoordinates);
        TextLayoutResultProxy layoutResult = legacyTextFieldState.getLayoutResult();
        if (layoutResult != null) {
            layoutResult.setInnerTextFieldCoordinates(layoutCoordinates);
        }
        if (z) {
            if (legacyTextFieldState.getHandleState() == HandleState.Selection) {
                if (legacyTextFieldState.getShowFloatingToolbar() && windowInfo.isWindowFocused()) {
                    textFieldSelectionManager.showSelectionToolbar$foundation_release();
                } else {
                    textFieldSelectionManager.hideSelectionToolbar$foundation_release();
                }
                legacyTextFieldState.setShowSelectionHandleStart(TextFieldSelectionManagerKt.isSelectionHandleInVisibleBound(textFieldSelectionManager, true));
                legacyTextFieldState.setShowSelectionHandleEnd(TextFieldSelectionManagerKt.isSelectionHandleInVisibleBound(textFieldSelectionManager, false));
                legacyTextFieldState.setShowCursorHandle(TextRange.m7346getCollapsedimpl(textFieldValue.getSelection()));
            } else if (legacyTextFieldState.getHandleState() == HandleState.Cursor) {
                legacyTextFieldState.setShowCursorHandle(TextFieldSelectionManagerKt.isSelectionHandleInVisibleBound(textFieldSelectionManager, true));
            }
            notifyFocusedRect(legacyTextFieldState, textFieldValue, offsetMapping);
            TextLayoutResultProxy layoutResult2 = legacyTextFieldState.getLayoutResult();
            if (layoutResult2 != null && (inputSession = legacyTextFieldState.getInputSession()) != null && legacyTextFieldState.getHasFocus()) {
                TextFieldDelegate.INSTANCE.updateTextLayoutResult$foundation_release(inputSession, textFieldValue, offsetMapping, layoutResult2);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult CoreTextField$lambda$36$lambda$35(LegacyTextFieldState legacyTextFieldState, TextInputService textInputService, TextFieldValue textFieldValue, ImeOptions imeOptions, DisposableEffectScope disposableEffectScope) {
        if (legacyTextFieldState.getHasFocus()) {
            legacyTextFieldState.setInputSession(TextFieldDelegate.INSTANCE.restartInput$foundation_release(textInputService, textFieldValue, legacyTextFieldState.getProcessor(), imeOptions, legacyTextFieldState.getOnValueChange(), legacyTextFieldState.getOnImeActionPerformed()));
        }
        return new DisposableEffectResult() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$lambda$36$lambda$35$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CoreTextField$lambda$38$lambda$37(boolean z, LegacyPlatformTextInputServiceAdapter legacyPlatformTextInputServiceAdapter) {
        if (z) {
            legacyPlatformTextInputServiceAdapter.startStylusHandwriting();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CoreTextField$lambda$40$lambda$39(LegacyTextFieldState legacyTextFieldState, long j, DrawScope drawScope) {
        if (legacyTextFieldState.getAutofillHighlightOn() || legacyTextFieldState.getJustAutofilled()) {
            DrawScope.m5749drawRectnJ9OG0$default(drawScope, j, 0L, 0L, 0.0f, null, null, 0, 126, null);
        }
        return Unit.INSTANCE;
    }

    private static final void CoreTextFieldRootBox(final Modifier modifier, final TextFieldSelectionManager textFieldSelectionManager, final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(2036174316);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(CoreTextFieldRootBox)N(modifier,manager,content)682@32464L83:CoreTextField.kt#423gt5");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(textFieldSelectionManager) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function2) ? 256 : 128;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2036174316, i2, -1, "androidx.compose.foundation.text.CoreTextFieldRootBox (CoreTextField.kt:681)");
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), true);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM4495constructorimpl = Updater.m4495constructorimpl(composerStartRestartGroup);
            Updater.m4502setimpl(composerM4495constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4502setimpl(composerM4495constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM4495constructorimpl.getInserting() || !Intrinsics.areEqual(composerM4495constructorimpl.rememberedValue(), Integer.valueOf(iHashCode))) {
                composerM4495constructorimpl.updateRememberedValue(Integer.valueOf(iHashCode));
                composerM4495constructorimpl.apply(Integer.valueOf(iHashCode), setCompositeKeyHash);
            }
            Updater.m4502setimpl(composerM4495constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1799443472, "C682@32512L33:CoreTextField.kt#423gt5");
            ContextMenu_androidKt.ContextMenuArea(textFieldSelectionManager, function2, composerStartRestartGroup, (i2 >> 3) & 126);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CoreTextFieldKt.CoreTextFieldRootBox$lambda$43(modifier, textFieldSelectionManager, function2, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final Modifier previewKeyEventToDeselectOnBack(Modifier modifier, final LegacyTextFieldState legacyTextFieldState, final TextFieldSelectionManager textFieldSelectionManager) {
        return KeyInputModifierKt.onPreviewKeyEvent(modifier, new Function1<KeyEvent, Boolean>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt.previewKeyEventToDeselectOnBack.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(KeyEvent keyEvent) {
                return m1590invokeZmokQxo(keyEvent.m6310unboximpl());
            }

            /* JADX INFO: renamed from: invoke-ZmokQxo, reason: not valid java name */
            public final Boolean m1590invokeZmokQxo(android.view.KeyEvent keyEvent) {
                boolean z;
                if (legacyTextFieldState.getHandleState() == HandleState.Selection && KeyEventHelpers_androidKt.m1593cancelsTextSelectionZmokQxo(keyEvent)) {
                    z = true;
                    TextFieldSelectionManager.m2152deselect_kEHs6E$foundation_release$default(textFieldSelectionManager, null, 1, null);
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        });
    }

    public static final void tapToFocus(LegacyTextFieldState legacyTextFieldState, FocusRequester focusRequester, boolean z) {
        SoftwareKeyboardController keyboardController;
        if (!legacyTextFieldState.getHasFocus()) {
            FocusRequester.m4839requestFocus3ESFkO8$default(focusRequester, 0, 1, null);
        } else {
            if (!z || (keyboardController = legacyTextFieldState.getKeyboardController()) == null) {
                return;
            }
            keyboardController.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startInputSession(TextInputService textInputService, LegacyTextFieldState legacyTextFieldState, TextFieldValue textFieldValue, ImeOptions imeOptions, OffsetMapping offsetMapping) {
        legacyTextFieldState.setInputSession(TextFieldDelegate.INSTANCE.onFocus$foundation_release(textInputService, textFieldValue, legacyTextFieldState.getProcessor(), imeOptions, legacyTextFieldState.getOnValueChange(), legacyTextFieldState.getOnImeActionPerformed()));
        notifyFocusedRect(legacyTextFieldState, textFieldValue, offsetMapping);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void endInputSession(LegacyTextFieldState legacyTextFieldState) {
        TextInputSession inputSession = legacyTextFieldState.getInputSession();
        if (inputSession != null) {
            TextFieldDelegate.INSTANCE.onBlur$foundation_release(inputSession, legacyTextFieldState.getProcessor(), legacyTextFieldState.getOnValueChange());
        }
        legacyTextFieldState.setInputSession(null);
    }

    public static final Object bringSelectionEndIntoView(BringIntoViewRequester bringIntoViewRequester, TextFieldValue textFieldValue, TextDelegate textDelegate, TextLayoutResult textLayoutResult, OffsetMapping offsetMapping, Continuation<? super Unit> continuation) {
        Rect rect;
        int iOriginalToTransformed = offsetMapping.originalToTransformed(TextRange.m7349getMaximpl(textFieldValue.getSelection()));
        if (iOriginalToTransformed < textLayoutResult.getLayoutInput().getText().length()) {
            rect = textLayoutResult.getBoundingBox(iOriginalToTransformed);
        } else if (iOriginalToTransformed != 0) {
            rect = textLayoutResult.getBoundingBox(iOriginalToTransformed - 1);
        } else {
            rect = new Rect(0.0f, 0.0f, 1.0f, (int) (TextFieldDelegateKt.computeSizeForDefaultText$default(textDelegate.getStyle(), textDelegate.getDensity(), textDelegate.getFontFamilyResolver(), null, 0, 24, null) & BodyPartID.bodyIdMax));
        }
        Object objBringIntoView = bringIntoViewRequester.bringIntoView(rect, continuation);
        return objBringIntoView == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objBringIntoView : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SelectionToolbarAndHandles(final TextFieldSelectionManager textFieldSelectionManager, final boolean z, Composer composer, final int i) {
        int i2;
        TextLayoutResultProxy layoutResult;
        TextLayoutResult value;
        Composer composerStartRestartGroup = composer.startRestartGroup(626339208);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(SelectionToolbarAndHandles)N(manager,show):CoreTextField.kt#423gt5");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(textFieldSelectionManager) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(626339208, i2, -1, "androidx.compose.foundation.text.SelectionToolbarAndHandles (CoreTextField.kt:1034)");
            }
            if (z) {
                composerStartRestartGroup.startReplaceGroup(1529773841);
                ComposerKt.sourceInformation(composerStartRestartGroup, "");
                LegacyTextFieldState state = textFieldSelectionManager.getState();
                TextLayoutResult textLayoutResult = null;
                if (state != null && (layoutResult = state.getLayoutResult()) != null && (value = layoutResult.getValue()) != null) {
                    LegacyTextFieldState state2 = textFieldSelectionManager.getState();
                    if (!(state2 != null ? state2.getIsLayoutResultStale() : true)) {
                        textLayoutResult = value;
                    }
                }
                if (textLayoutResult == null) {
                    composerStartRestartGroup.startReplaceGroup(1530097387);
                } else {
                    composerStartRestartGroup.startReplaceGroup(1530097388);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "");
                    if (!TextRange.m7346getCollapsedimpl(textFieldSelectionManager.getValue$foundation_release().getSelection())) {
                        composerStartRestartGroup.startReplaceGroup(2109807302);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "");
                        int iOriginalToTransformed = textFieldSelectionManager.getOffsetMapping().originalToTransformed(TextRange.m7352getStartimpl(textFieldSelectionManager.getValue$foundation_release().getSelection()));
                        int iOriginalToTransformed2 = textFieldSelectionManager.getOffsetMapping().originalToTransformed(TextRange.m7347getEndimpl(textFieldSelectionManager.getValue$foundation_release().getSelection()));
                        ResolvedTextDirection bidiRunDirection = textLayoutResult.getBidiRunDirection(iOriginalToTransformed);
                        ResolvedTextDirection bidiRunDirection2 = textLayoutResult.getBidiRunDirection(Math.max(iOriginalToTransformed2 - 1, 0));
                        LegacyTextFieldState state3 = textFieldSelectionManager.getState();
                        if (state3 != null && state3.getShowSelectionHandleStart()) {
                            composerStartRestartGroup.startReplaceGroup(2110225306);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "1050@47759L220");
                            TextFieldSelectionManagerKt.TextFieldSelectionHandle(true, bidiRunDirection, textFieldSelectionManager, composerStartRestartGroup, ((i2 << 6) & 896) | 6);
                            composerStartRestartGroup.endReplaceGroup();
                        } else {
                            composerStartRestartGroup.startReplaceGroup(2110490542);
                            composerStartRestartGroup.endReplaceGroup();
                        }
                        LegacyTextFieldState state4 = textFieldSelectionManager.getState();
                        if (state4 != null && state4.getShowSelectionHandleEnd()) {
                            composerStartRestartGroup.startReplaceGroup(2110574459);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "1057@48111L219");
                            TextFieldSelectionManagerKt.TextFieldSelectionHandle(false, bidiRunDirection2, textFieldSelectionManager, composerStartRestartGroup, ((i2 << 6) & 896) | 6);
                            composerStartRestartGroup.endReplaceGroup();
                        } else {
                            composerStartRestartGroup.startReplaceGroup(2110838734);
                            composerStartRestartGroup.endReplaceGroup();
                        }
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(2110860558);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    LegacyTextFieldState state5 = textFieldSelectionManager.getState();
                    if (state5 != null) {
                        if (textFieldSelectionManager.isTextChanged$foundation_release()) {
                            state5.setShowFloatingToolbar(false);
                        }
                        if (state5.getHasFocus()) {
                            if (state5.getShowFloatingToolbar()) {
                                textFieldSelectionManager.showSelectionToolbar$foundation_release();
                            } else {
                                textFieldSelectionManager.hideSelectionToolbar$foundation_release();
                            }
                        }
                        Unit unit = Unit.INSTANCE;
                    }
                }
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(1989076778);
                composerStartRestartGroup.endReplaceGroup();
                textFieldSelectionManager.hideSelectionToolbar$foundation_release();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CoreTextFieldKt.SelectionToolbarAndHandles$lambda$49(textFieldSelectionManager, z, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void TextFieldCursorHandle(final TextFieldSelectionManager textFieldSelectionManager, Composer composer, final int i) {
        int i2;
        AnnotatedString transformedText$foundation_release;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1436003720);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(TextFieldCursorHandle)N(manager):CoreTextField.kt#423gt5");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(textFieldSelectionManager) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1436003720, i2, -1, "androidx.compose.foundation.text.TextFieldCursorHandle (CoreTextField.kt:1081)");
            }
            LegacyTextFieldState state = textFieldSelectionManager.getState();
            if (state != null && state.getShowCursorHandle() && (transformedText$foundation_release = textFieldSelectionManager.getTransformedText$foundation_release()) != null && transformedText$foundation_release.length() > 0) {
                composerStartRestartGroup.startReplaceGroup(-2112330600);
                ComposerKt.sourceInformation(composerStartRestartGroup, "1083@49274L50,1084@49387L7,1086@49447L12,1088@49532L645,1100@50209L385,1085@49404L1201");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1315066198, "CC(remember):CoreTextField.kt#9igjgp");
                boolean zChanged = composerStartRestartGroup.changed(textFieldSelectionManager);
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = textFieldSelectionManager.cursorDragObserver$foundation_release();
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                final TextDragObserver textDragObserver = (TextDragObserver) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume = composerStartRestartGroup.consume(localDensity);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                final long jM2158getCursorPositiontuRUvjQ$foundation_release = textFieldSelectionManager.m2158getCursorPositiontuRUvjQ$foundation_release((Density) objConsume);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1315060700, "CC(remember):CoreTextField.kt#9igjgp");
                boolean zChanged2 = composerStartRestartGroup.changed(jM2158getCursorPositiontuRUvjQ$foundation_release);
                OffsetProvider offsetProviderRememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChanged2 || offsetProviderRememberedValue == Composer.INSTANCE.getEmpty()) {
                    offsetProviderRememberedValue = new OffsetProvider() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$TextFieldCursorHandle$1$1
                        @Override // androidx.compose.foundation.text.selection.OffsetProvider
                        /* JADX INFO: renamed from: provide-F1C5BW0 */
                        public final long mo1555provideF1C5BW0() {
                            return jM2158getCursorPositiontuRUvjQ$foundation_release;
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(offsetProviderRememberedValue);
                }
                OffsetProvider offsetProvider = (OffsetProvider) offsetProviderRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Modifier.Companion companion = Modifier.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1315057347, "CC(remember):CoreTextField.kt#9igjgp");
                boolean zChangedInstance = composerStartRestartGroup.changedInstance(textDragObserver) | composerStartRestartGroup.changedInstance(textFieldSelectionManager);
                PointerInputEventHandler pointerInputEventHandlerRememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance || pointerInputEventHandlerRememberedValue == Composer.INSTANCE.getEmpty()) {
                    pointerInputEventHandlerRememberedValue = new PointerInputEventHandler() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$TextFieldCursorHandle$2$1

                        /* JADX INFO: renamed from: androidx.compose.foundation.text.CoreTextFieldKt$TextFieldCursorHandle$2$1$1, reason: invalid class name */
                        /* JADX INFO: compiled from: CoreTextField.kt */
                        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
                        @DebugMetadata(c = "androidx.compose.foundation.text.CoreTextFieldKt$TextFieldCursorHandle$2$1$1", f = "CoreTextField.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                            final /* synthetic */ TextFieldSelectionManager $manager;
                            final /* synthetic */ TextDragObserver $observer;
                            final /* synthetic */ PointerInputScope $this_pointerInput;
                            private /* synthetic */ Object L$0;
                            int label;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            AnonymousClass1(PointerInputScope pointerInputScope, TextDragObserver textDragObserver, TextFieldSelectionManager textFieldSelectionManager, Continuation<? super AnonymousClass1> continuation) {
                                super(2, continuation);
                                this.$this_pointerInput = pointerInputScope;
                                this.$observer = textDragObserver;
                                this.$manager = textFieldSelectionManager;
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$this_pointerInput, this.$observer, this.$manager, continuation);
                                anonymousClass1.L$0 = obj;
                                return anonymousClass1;
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) {
                                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                if (this.label == 0) {
                                    ResultKt.throwOnFailure(obj);
                                    CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                                    BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, CoroutineStart.UNDISPATCHED, new C00321(this.$this_pointerInput, this.$observer, null), 1, null);
                                    BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, CoroutineStart.UNDISPATCHED, new AnonymousClass2(this.$this_pointerInput, this.$manager, null), 1, null);
                                    return Unit.INSTANCE;
                                }
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }

                            /* JADX INFO: renamed from: androidx.compose.foundation.text.CoreTextFieldKt$TextFieldCursorHandle$2$1$1$1, reason: invalid class name and collision with other inner class name */
                            /* JADX INFO: compiled from: CoreTextField.kt */
                            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
                            @DebugMetadata(c = "androidx.compose.foundation.text.CoreTextFieldKt$TextFieldCursorHandle$2$1$1$1", f = "CoreTextField.kt", i = {}, l = {1094}, m = "invokeSuspend", n = {}, s = {})
                            static final class C00321 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                                final /* synthetic */ TextDragObserver $observer;
                                final /* synthetic */ PointerInputScope $this_pointerInput;
                                int label;

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                C00321(PointerInputScope pointerInputScope, TextDragObserver textDragObserver, Continuation<? super C00321> continuation) {
                                    super(2, continuation);
                                    this.$this_pointerInput = pointerInputScope;
                                    this.$observer = textDragObserver;
                                }

                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                    return new C00321(this.$this_pointerInput, this.$observer, continuation);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                                    return ((C00321) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                                }

                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object obj) {
                                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                    int i = this.label;
                                    if (i == 0) {
                                        ResultKt.throwOnFailure(obj);
                                        this.label = 1;
                                        if (LongPressTextDragObserverKt.detectDownAndDragGesturesWithObserver(this.$this_pointerInput, this.$observer, this) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                    } else {
                                        if (i != 1) {
                                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                        }
                                        ResultKt.throwOnFailure(obj);
                                    }
                                    return Unit.INSTANCE;
                                }
                            }

                            /* JADX INFO: renamed from: androidx.compose.foundation.text.CoreTextFieldKt$TextFieldCursorHandle$2$1$1$2, reason: invalid class name */
                            /* JADX INFO: compiled from: CoreTextField.kt */
                            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
                            @DebugMetadata(c = "androidx.compose.foundation.text.CoreTextFieldKt$TextFieldCursorHandle$2$1$1$2", f = "CoreTextField.kt", i = {}, l = {1097}, m = "invokeSuspend", n = {}, s = {})
                            static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                                final /* synthetic */ TextFieldSelectionManager $manager;
                                final /* synthetic */ PointerInputScope $this_pointerInput;
                                int label;

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                AnonymousClass2(PointerInputScope pointerInputScope, TextFieldSelectionManager textFieldSelectionManager, Continuation<? super AnonymousClass2> continuation) {
                                    super(2, continuation);
                                    this.$this_pointerInput = pointerInputScope;
                                    this.$manager = textFieldSelectionManager;
                                }

                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                    return new AnonymousClass2(this.$this_pointerInput, this.$manager, continuation);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                                    return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                                }

                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object obj) {
                                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                    int i = this.label;
                                    if (i == 0) {
                                        ResultKt.throwOnFailure(obj);
                                        PointerInputScope pointerInputScope = this.$this_pointerInput;
                                        final TextFieldSelectionManager textFieldSelectionManager = this.$manager;
                                        this.label = 1;
                                        if (TapGestureDetectorKt.detectTapGestures$default(pointerInputScope, null, null, null, 
                                        /*  JADX ERROR: Method code generation error
                                            jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: androidx.compose.foundation.text.CoreTextFieldKt$TextFieldCursorHandle$2$1$1$2$$ExternalSyntheticLambda0, state: NOT_LOADED
                                            	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:306)
                                            	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                            	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                            	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
                                            	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
                                            	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
                                            	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:1143)
                                            	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:910)
                                            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:422)
                                            	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
                                            	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
                                            	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
                                            	at jadx.core.codegen.ConditionGen.addCompare(ConditionGen.java:129)
                                            	at jadx.core.codegen.ConditionGen.add(ConditionGen.java:57)
                                            	at jadx.core.codegen.ConditionGen.add(ConditionGen.java:46)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:115)
                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:305)
                                            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:284)
                                            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:412)
                                            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:337)
                                            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:303)
                                            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                                            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                                            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                                            */
                                        /*
                                            this = this;
                                            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                                            int r1 = r9.label
                                            r2 = 1
                                            if (r1 == 0) goto L17
                                            if (r1 != r2) goto Lf
                                            kotlin.ResultKt.throwOnFailure(r10)
                                            goto L34
                                        Lf:
                                            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                                            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                                            r10.<init>(r0)
                                            throw r10
                                        L17:
                                            kotlin.ResultKt.throwOnFailure(r10)
                                            androidx.compose.ui.input.pointer.PointerInputScope r1 = r9.$this_pointerInput
                                            androidx.compose.foundation.text.selection.TextFieldSelectionManager r10 = r9.$manager
                                            androidx.compose.foundation.text.CoreTextFieldKt$TextFieldCursorHandle$2$1$1$2$$ExternalSyntheticLambda0 r5 = new androidx.compose.foundation.text.CoreTextFieldKt$TextFieldCursorHandle$2$1$1$2$$ExternalSyntheticLambda0
                                            r5.<init>(r10)
                                            r6 = r9
                                            kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
                                            r9.label = r2
                                            r2 = 0
                                            r3 = 0
                                            r4 = 0
                                            r7 = 7
                                            r8 = 0
                                            java.lang.Object r10 = androidx.compose.foundation.gestures.TapGestureDetectorKt.detectTapGestures$default(r1, r2, r3, r4, r5, r6, r7, r8)
                                            if (r10 != r0) goto L34
                                            return r0
                                        L34:
                                            kotlin.Unit r10 = kotlin.Unit.INSTANCE
                                            return r10
                                        */
                                        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.CoreTextFieldKt$TextFieldCursorHandle$2$1.AnonymousClass1.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
                                    }

                                    /* JADX INFO: Access modifiers changed from: private */
                                    public static final Unit invokeSuspend$lambda$0(TextFieldSelectionManager textFieldSelectionManager, Offset offset) {
                                        textFieldSelectionManager.showSelectionToolbar$foundation_release();
                                        return Unit.INSTANCE;
                                    }
                                }
                            }

                            @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
                            public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
                                Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new AnonymousClass1(pointerInputScope, textDragObserver, textFieldSelectionManager, null), continuation);
                                return objCoroutineScope == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(pointerInputEventHandlerRememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    Modifier modifierPointerInput = SuspendingPointerInputFilterKt.pointerInput(companion, textDragObserver, (PointerInputEventHandler) pointerInputEventHandlerRememberedValue);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1315035943, "CC(remember):CoreTextField.kt#9igjgp");
                    boolean zChanged3 = composerStartRestartGroup.changed(jM2158getCursorPositiontuRUvjQ$foundation_release);
                    Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (zChanged3 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function1() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return CoreTextFieldKt.TextFieldCursorHandle$lambda$54$lambda$53(jM2158getCursorPositiontuRUvjQ$foundation_release, (SemanticsPropertyReceiver) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    AndroidCursorHandle_androidKt.m1537CursorHandleUSBMPiE(offsetProvider, SemanticsModifierKt.semantics$default(modifierPointerInput, false, (Function1) objRememberedValue2, 1, null), 0L, composerStartRestartGroup, 0, 4);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(-2111021718);
                    composerStartRestartGroup.endReplaceGroup();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CoreTextFieldKt.TextFieldCursorHandle$lambda$55(textFieldSelectionManager, i, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit TextFieldCursorHandle$lambda$54$lambda$53(long j, SemanticsPropertyReceiver semanticsPropertyReceiver) {
            semanticsPropertyReceiver.set(SelectionHandlesKt.getSelectionHandleInfoKey(), new SelectionHandleInfo(Handle.Cursor, j, SelectionHandleAnchor.Middle, true, null));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void notifyFocusedRect(LegacyTextFieldState legacyTextFieldState, TextFieldValue textFieldValue, OffsetMapping offsetMapping) {
            Snapshot.Companion companion = Snapshot.INSTANCE;
            Snapshot currentThreadSnapshot = companion.getCurrentThreadSnapshot();
            Function1<Object, Unit> readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
            Snapshot snapshotMakeCurrentNonObservable = companion.makeCurrentNonObservable(currentThreadSnapshot);
            try {
                TextLayoutResultProxy layoutResult = legacyTextFieldState.getLayoutResult();
                if (layoutResult == null) {
                    return;
                }
                TextInputSession inputSession = legacyTextFieldState.getInputSession();
                if (inputSession == null) {
                    return;
                }
                LayoutCoordinates layoutCoordinates = legacyTextFieldState.getLayoutCoordinates();
                if (layoutCoordinates == null) {
                    return;
                }
                TextFieldDelegate.INSTANCE.notifyFocusedRect$foundation_release(textFieldValue, legacyTextFieldState.getTextDelegate(), layoutResult.getValue(), layoutCoordinates, inputSession, legacyTextFieldState.getHasFocus(), offsetMapping);
                Unit unit = Unit.INSTANCE;
            } finally {
                companion.restoreNonObservable(currentThreadSnapshot, snapshotMakeCurrentNonObservable, readObserver);
            }
        }

        private static final Modifier addContextMenuComponents(Modifier modifier, TextFieldSelectionManager textFieldSelectionManager, CoroutineScope coroutineScope) {
            return ComposeFoundationFlags.isNewContextMenuEnabled ? TextFieldSelectionManager_androidKt.addBasicTextFieldTextContextMenuComponents(modifier, textFieldSelectionManager, coroutineScope) : modifier;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean CoreTextField$lambda$16(State<Boolean> state) {
            return state.getValue().booleanValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final DisposableEffectResult CoreTextField$lambda$33$lambda$32(final TextFieldSelectionManager textFieldSelectionManager, DisposableEffectScope disposableEffectScope) {
            return new DisposableEffectResult() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$lambda$33$lambda$32$$inlined$onDispose$1
                @Override // androidx.compose.runtime.DisposableEffectResult
                public void dispose() {
                    textFieldSelectionManager.hideSelectionToolbar$foundation_release();
                }
            };
        }
    }
