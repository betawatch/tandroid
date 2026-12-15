// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class yz9 extends una {
    public final /* synthetic */ d0a Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yz9(d0a d0aVar, Context context, String str, String str2) {
        super(context, null, str, null, false, str2, null, true);
        this.Q2 = d0aVar;
    }

    @Override // una
    public final void G0(uo6 uo6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            int m = uo6Var.m();
            UndoView undoView = this.Q2.J;
            if (m == 1) {
                undoView.m(((TLRPC.Dialog) uo6Var.n(0)).id, Integer.valueOf(i), 41);
            } else {
                undoView.k(0L, 41, Integer.valueOf(i), Integer.valueOf(uo6Var.m()), null, null);
            }
        }
    }
}
