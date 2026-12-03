// default package

import android.app.Activity;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
