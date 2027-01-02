// default package

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class xv2 extends o8 {
    public final /* synthetic */ o1 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xv2(o1 o1Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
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
    }
}
