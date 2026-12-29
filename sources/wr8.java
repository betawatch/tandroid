// default package

import android.R;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class wr8 extends ds8 {
    public final /* synthetic */ yr8 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wr8(yr8 yr8Var, Context context, int i) {
        super(context, i, null, null);
        this.J = yr8Var;
    }

    @Override // ds8
    public final void h(p00 p00Var, ActionMode actionMode) {
        if (p00Var.isFocused() && p00Var.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(R.id.copy) != null) {
                yv1.M6(menu, this.J.d.f.h, false, true, true, true);
            }
        }
    }

    @Override // ds8
    public final void j(boolean z) {
        this.J.d.w0(this, z);
    }

    @Override // ds8
    public final void k(ds8 ds8Var) {
        this.J.d.x0(ds8Var);
    }
}
