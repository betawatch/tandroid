// default package

import android.app.Activity;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class zt1 extends l15 {
    public final /* synthetic */ cw1 i1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zt1(cw1 cw1Var, Activity activity, e eVar) {
        super(activity, eVar);
        this.i1 = cw1Var;
    }

    @Override // l15
    public final void y0() {
        cw1 cw1Var = this.i1;
        cw1Var.i6();
        UndoView undoView = cw1Var.N3;
        if (undoView == null) {
            return;
        }
        undoView.j(75, 0L, null);
        cw1Var.getMessagesController().w4(cw1Var.l6, "CONVERT_GIGAGROUP");
    }

    @Override // l15
    public final void z0() {
        cw1 cw1Var = this.i1;
        cw1Var.getMessagesController().Q(cw1Var.getParentActivity(), cw1Var.e, cw1Var, new se1(this, (byte) 10));
    }
}
