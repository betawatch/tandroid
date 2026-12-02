// default package

import android.app.Activity;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class yt1 extends k15 {
    public final /* synthetic */ bw1 i1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yt1(bw1 bw1Var, Activity activity, e eVar) {
        super(activity, eVar);
        this.i1 = bw1Var;
    }

    @Override // k15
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

    @Override // k15
    public final void z0() {
        bw1 bw1Var = this.i1;
        bw1Var.getMessagesController().Q(bw1Var.getParentActivity(), bw1Var.e, bw1Var, new re1(this, (byte) 10));
    }
}
