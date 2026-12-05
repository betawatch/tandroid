// default package

import android.widget.PopupWindow;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class z67 implements PopupWindow.OnDismissListener {
    public final /* synthetic */ b77 a;

    public z67(b77 b77Var) {
        this.a = b77Var;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.a.c();
    }
}
