// default package

import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class z03 extends o8 {
    public final /* synthetic */ c13 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z03(c13 c13Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.p = c13Var;
    }

    @Override // o8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        g13 g13Var = this.p.a;
        g13Var.k = null;
        g13Var.K = false;
        if (g13Var.R) {
            g13Var.b();
        }
        View view = g13Var.h;
        if (view != null) {
            if (view instanceof glb) {
                ((glb) view).setScaled(false);
            } else if (view instanceof dlb) {
                ((dlb) view).setScaled(false);
            } else if (view instanceof k13) {
                ((k13) view).setScaled(false);
            }
            g13Var.h = null;
        }
    }
}
