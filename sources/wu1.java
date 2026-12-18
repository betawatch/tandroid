// default package

import android.app.Activity;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class wu1 extends x75 {
    public final /* synthetic */ zw1 l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wu1(zw1 zw1Var, Activity activity, e eVar) {
        super(activity, eVar);
        this.l1 = zw1Var;
    }

    @Override // x75
    public final void x0() {
        zw1 zw1Var = this.l1;
        zw1Var.o6();
        UndoView undoView = zw1Var.Q3;
        if (undoView == null) {
            return;
        }
        undoView.j(75, 0L, null);
        zw1Var.getMessagesController().w4(zw1Var.o6, "CONVERT_GIGAGROUP");
    }

    @Override // x75
    public final void y0() {
        zw1 zw1Var = this.l1;
        zw1Var.getMessagesController().Q(zw1Var.getParentActivity(), zw1Var.e, zw1Var, new wf1(this, (byte) 9));
    }
}
