// default package

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ww2 extends m8 {
    public final /* synthetic */ yw2 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ww2(yw2 yw2Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.o = yw2Var;
    }

    @Override // m8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        cx2 cx2Var = this.o.a;
        cx2Var.k = null;
        cx2Var.K = false;
        if (cx2Var.R) {
            cx2Var.b();
        }
    }
}
