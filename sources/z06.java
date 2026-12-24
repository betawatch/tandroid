// default package

import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class z06 extends o8 {
    public final /* synthetic */ ViewGroup p;
    public final /* synthetic */ g16 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z06(g16 g16Var, View view, ViewGroup viewGroup) {
        super(view, -2, -2);
        this.q = g16Var;
        this.p = viewGroup;
    }

    @Override // o8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        ViewGroup viewGroup = this.p;
        g16 g16Var = this.q;
        g16Var.w(viewGroup);
        Runnable runnable = g16Var.p;
        if (runnable != null) {
            runnable.run();
            g16Var.p = null;
        }
    }
}
