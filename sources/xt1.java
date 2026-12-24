// default package

import android.app.Activity;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class xt1 extends e45 {
    public final /* synthetic */ zv1 i1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xt1(zv1 zv1Var, Activity activity, e eVar) {
        super(activity, eVar);
        this.i1 = zv1Var;
    }

    @Override // e45
    public final void A0() {
        zv1 zv1Var = this.i1;
        zv1Var.getMessagesController().Q(zv1Var.getParentActivity(), zv1Var.e, zv1Var, new bf1(this, (byte) 9));
    }

    @Override // e45
    public final void z0() {
        zv1 zv1Var = this.i1;
        zv1Var.h6();
        UndoView undoView = zv1Var.O3;
        if (undoView == null) {
            return;
        }
        undoView.j(75, 0L, null);
        zv1Var.getMessagesController().y4(zv1Var.m6, "CONVERT_GIGAGROUP");
    }
}
