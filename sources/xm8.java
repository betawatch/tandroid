// default package

import android.R;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class xm8 extends en8 {
    public final /* synthetic */ zm8 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xm8(zm8 zm8Var, Context context, int i) {
        super(context, i, null, null);
        this.G = zm8Var;
    }

    @Override // en8
    public final void h(oz ozVar, ActionMode actionMode) {
        if (ozVar.isFocused() && ozVar.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(R.id.copy) != null) {
                bw1.E6(menu, this.G.d.f.h, false, true, true, true);
            }
        }
    }

    @Override // en8
    public final void j(boolean z) {
        this.G.d.o0(this, z);
    }

    @Override // en8
    public final void k(en8 en8Var) {
        this.G.d.p0(en8Var);
    }
}
