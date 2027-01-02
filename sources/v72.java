// default package

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class v72 extends o8 {
    public final /* synthetic */ x72 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v72(x72 x72Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.p = x72Var;
    }

    @Override // o8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        ku1 ku1Var = this.p.K;
        if (ku1Var != null) {
            ku1Var.F6(false, true, 0.0f);
        }
    }
}
