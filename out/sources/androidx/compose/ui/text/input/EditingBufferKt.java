package androidx.compose.ui.text.input;

import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import kotlin.Metadata;

/* JADX INFO: compiled from: EditingBuffer.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001f\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"updateRangeAfterDelete", "Landroidx/compose/ui/text/TextRange;", TypedValues.AttributesType.S_TARGET, "deleted", "updateRangeAfterDelete-pWDy79M", "(JJ)J", "ui-text"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class EditingBufferKt {
    /* JADX INFO: renamed from: updateRangeAfterDelete-pWDy79M, reason: not valid java name */
    public static final long m7524updateRangeAfterDeletepWDy79M(long j, long j2) {
        int iM7348getLengthimpl;
        int iM7350getMinimpl = TextRange.m7350getMinimpl(j);
        int iM7349getMaximpl = TextRange.m7349getMaximpl(j);
        if (TextRange.m7354intersects5zctL8(j2, j)) {
            if (TextRange.m7342contains5zctL8(j2, j)) {
                iM7350getMinimpl = TextRange.m7350getMinimpl(j2);
                iM7349getMaximpl = iM7350getMinimpl;
            } else {
                if (TextRange.m7342contains5zctL8(j, j2)) {
                    iM7348getLengthimpl = TextRange.m7348getLengthimpl(j2);
                } else if (TextRange.m7343containsimpl(j2, iM7350getMinimpl)) {
                    iM7350getMinimpl = TextRange.m7350getMinimpl(j2);
                    iM7348getLengthimpl = TextRange.m7348getLengthimpl(j2);
                } else {
                    iM7349getMaximpl = TextRange.m7350getMinimpl(j2);
                }
                iM7349getMaximpl -= iM7348getLengthimpl;
            }
        } else if (iM7349getMaximpl > TextRange.m7350getMinimpl(j2)) {
            iM7350getMinimpl -= TextRange.m7348getLengthimpl(j2);
            iM7348getLengthimpl = TextRange.m7348getLengthimpl(j2);
            iM7349getMaximpl -= iM7348getLengthimpl;
        }
        return TextRangeKt.TextRange(iM7350getMinimpl, iM7349getMaximpl);
    }
}
