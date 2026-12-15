// default package

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
