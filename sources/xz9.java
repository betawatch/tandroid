// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class xz9 extends tna {
    public final /* synthetic */ c0a Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xz9(c0a c0aVar, Context context, String str, String str2) {
        super(context, null, str, null, false, str2, null, true);
        this.Q2 = c0aVar;
    }

    @Override // tna
    public final void G0(to6 to6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            int m = to6Var.m();
            UndoView undoView = this.Q2.J;
            if (m == 1) {
                undoView.m(((TLRPC.Dialog) to6Var.n(0)).id, Integer.valueOf(i), 41);
            } else {
                undoView.k(0L, 41, Integer.valueOf(i), Integer.valueOf(to6Var.m()), null, null);
            }
        }
    }
}
