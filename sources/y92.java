// default package

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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
