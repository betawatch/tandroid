// default package

import android.widget.PopupWindow;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class y87 implements PopupWindow.OnDismissListener {
    public final /* synthetic */ a97 a;

    public y87(a97 a97Var) {
        this.a = a97Var;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.a.c();
    }
}
