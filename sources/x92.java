// default package

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class x92 extends o8 {
    public final /* synthetic */ z92 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x92(z92 z92Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.p = z92Var;
    }

    @Override // o8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        zv1 zv1Var = this.p.H;
        if (zv1Var != null) {
            zv1Var.x6(false, true, 0.0f);
        }
    }
}
