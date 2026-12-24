// default package

import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class z66 extends o8 {
    public final /* synthetic */ ViewGroup p;
    public final /* synthetic */ g76 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z66(g76 g76Var, View view, ViewGroup viewGroup) {
        super(view, -2, -2);
        this.q = g76Var;
        this.p = viewGroup;
    }

    @Override // o8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        ViewGroup viewGroup = this.p;
        g76 g76Var = this.q;
        g76Var.w(viewGroup);
        Runnable runnable = g76Var.p;
        if (runnable != null) {
            runnable.run();
            g76Var.p = null;
        }
    }
}
