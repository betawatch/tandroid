// default package

import android.R;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class ym8 extends fn8 {
    public final /* synthetic */ an8 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ym8(an8 an8Var, Context context, int i) {
        super(context, i, null, null);
        this.G = an8Var;
    }

    @Override // fn8
    public final void h(oz ozVar, ActionMode actionMode) {
        if (ozVar.isFocused() && ozVar.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(R.id.copy) != null) {
                bw1.E6(menu, this.G.d.f.h, false, true, true, true);
            }
        }
    }

    @Override // fn8
    public final void j(boolean z) {
        this.G.d.o0(this, z);
    }

    @Override // fn8
    public final void k(fn8 fn8Var) {
        this.G.d.p0(fn8Var);
    }
}
