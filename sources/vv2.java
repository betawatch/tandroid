// default package

import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class vv2 extends o8 {
    public final /* synthetic */ o1 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vv2(o1 o1Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.p = o1Var;
    }

    @Override // o8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        aw2 aw2Var = (aw2) this.p.b;
        aw2Var.k = null;
        aw2Var.K = false;
        if (aw2Var.R) {
            aw2Var.b();
        }
        View view = aw2Var.h;
        if (view != null) {
            if (view instanceof p0b) {
                ((p0b) view).setScaled(false);
            } else if (view instanceof m0b) {
                ((m0b) view).setScaled(false);
            } else if (view instanceof ew2) {
                ((ew2) view).setScaled(false);
            }
            aw2Var.h = null;
        }
    }
}
