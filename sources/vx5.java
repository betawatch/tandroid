// default package

import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class vx5 extends m8 {
    public final /* synthetic */ ViewGroup o;
    public final /* synthetic */ by5 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vx5(by5 by5Var, View view, ViewGroup viewGroup) {
        super(view, -2, -2);
        this.p = by5Var;
        this.o = viewGroup;
    }

    @Override // m8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        ViewGroup viewGroup = this.o;
        by5 by5Var = this.p;
        by5Var.w(viewGroup);
        Runnable runnable = by5Var.p;
        if (runnable != null) {
            runnable.run();
            by5Var.p = null;
        }
    }
}
