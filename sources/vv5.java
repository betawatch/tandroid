// default package

import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class vv5 extends m8 {
    public final /* synthetic */ ViewGroup o;
    public final /* synthetic */ bw5 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vv5(bw5 bw5Var, View view, ViewGroup viewGroup) {
        super(view, -2, -2);
        this.p = bw5Var;
        this.o = viewGroup;
    }

    @Override // m8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        ViewGroup viewGroup = this.o;
        bw5 bw5Var = this.p;
        bw5Var.v(viewGroup);
        Runnable runnable = bw5Var.p;
        if (runnable != null) {
            runnable.run();
            bw5Var.p = null;
        }
    }
}
