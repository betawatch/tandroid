// default package

import android.R;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class y72 extends pm8 {
    public final /* synthetic */ c30 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y72(c30 c30Var, Context context, int i) {
        super(context, i, null, null);
        this.G = c30Var;
    }

    @Override // pm8
    public final void h(bz bzVar, ActionMode actionMode) {
        if (bzVar.isFocused() && bzVar.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(R.id.copy) != null) {
                ov1.E6(menu, ((ov1) ((b82) this.G.e).d.k1).h, false, true, true, true);
            }
        }
    }

    @Override // pm8
    public final void j(boolean z) {
        b82 b82Var = (b82) this.G.e;
        q53 q53Var = b82.E1;
        b82Var.p0(this, z);
    }

    @Override // pm8
    public final void k(pm8 pm8Var) {
        b82 b82Var = (b82) this.G.e;
        q53 q53Var = b82.E1;
        b82Var.q0(pm8Var);
    }

    @Override // pm8
    public final void l(bz bzVar) {
        ((b82) this.G.e).d.A0(bzVar, true);
    }
}
