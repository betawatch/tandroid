// default package

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class wj6 extends o8 {
    public final /* synthetic */ ck6 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wj6(ck6 ck6Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.p = ck6Var;
    }

    @Override // o8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        this.p.P0 = null;
    }
}
