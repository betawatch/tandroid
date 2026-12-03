// default package

import android.app.Activity;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class yt1 extends j15 {
    public final /* synthetic */ bw1 i1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yt1(bw1 bw1Var, Activity activity, e eVar) {
        super(activity, eVar);
        this.i1 = bw1Var;
    }

    @Override // j15
    public final void y0() {
        bw1 bw1Var = this.i1;
        bw1Var.i6();
        UndoView undoView = bw1Var.N3;
        if (undoView == null) {
            return;
        }
        undoView.j(75, 0L, null);
        bw1Var.getMessagesController().u4(bw1Var.l6, "CONVERT_GIGAGROUP");
    }

    @Override // j15
    public final void z0() {
        bw1 bw1Var = this.i1;
        bw1Var.getMessagesController().Q(bw1Var.getParentActivity(), bw1Var.e, bw1Var, new re1(this, (byte) 10));
    }
}
