// default package

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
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
        hw1 hw1Var = this.p.H;
        if (hw1Var != null) {
            hw1Var.z6(false, true, 0.0f);
        }
    }
}
