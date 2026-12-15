// default package

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class y92 extends o8 {
    public final /* synthetic */ aa2 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y92(aa2 aa2Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.p = aa2Var;
    }

    @Override // o8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        gw1 gw1Var = this.p.H;
        if (gw1Var != null) {
            gw1Var.x6(false, true, 0.0f);
        }
    }
}
