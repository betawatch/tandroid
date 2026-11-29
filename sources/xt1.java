// default package

import android.app.Activity;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class xt1 extends uz4 {
    public final /* synthetic */ zv1 m1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xt1(zv1 zv1Var, Activity activity, e eVar) {
        super(activity, eVar);
        this.m1 = zv1Var;
    }

    @Override // uz4
    public final void E0() {
        zv1 zv1Var = this.m1;
        zv1Var.i6();
        UndoView undoView = zv1Var.N3;
        if (undoView == null) {
            return;
        }
        undoView.j(75, 0L, null);
        zv1Var.getMessagesController().w4(zv1Var.l6, "CONVERT_GIGAGROUP");
    }

    @Override // uz4
    public final void F0() {
        zv1 zv1Var = this.m1;
        zv1Var.getMessagesController().Q(zv1Var.getParentActivity(), zv1Var.e, zv1Var, new yc1(this, (byte) 12));
    }
}
