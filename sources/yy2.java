// default package

import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class yy2 extends o8 {
    public final /* synthetic */ bz2 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yy2(bz2 bz2Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.p = bz2Var;
    }

    @Override // o8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        fz2 fz2Var = this.p.a;
        fz2Var.k = null;
        fz2Var.K = false;
        if (fz2Var.R) {
            fz2Var.b();
        }
        View view = fz2Var.h;
        if (view != null) {
            if (view instanceof reb) {
                ((reb) view).setScaled(false);
            } else if (view instanceof oeb) {
                ((oeb) view).setScaled(false);
            } else if (view instanceof jz2) {
                ((jz2) view).setScaled(false);
            }
            fz2Var.h = null;
        }
    }
}
