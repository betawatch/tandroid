// default package

import android.app.Activity;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class yt1 extends t15 {
    public final /* synthetic */ bw1 i1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yt1(bw1 bw1Var, Activity activity, e eVar) {
        super(activity, eVar);
        this.i1 = bw1Var;
    }

    @Override // t15
    public final void y0() {
        bw1 bw1Var = this.i1;
        bw1Var.i6();
        UndoView undoView = bw1Var.N3;
        if (undoView == null) {
            return;
        }
        undoView.j(75, 0L, null);
        bw1Var.getMessagesController().w4(bw1Var.l6, "CONVERT_GIGAGROUP");
    }

    @Override // t15
    public final void z0() {
        bw1 bw1Var = this.i1;
        bw1Var.getMessagesController().Q(bw1Var.getParentActivity(), bw1Var.e, bw1Var, new se1(this, (byte) 10));
    }
}
