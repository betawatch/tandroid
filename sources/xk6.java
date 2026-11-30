// default package

import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class xk6 implements Runnable {
    public final /* synthetic */ hl6 a;

    public xk6(hl6 hl6Var) {
        this.a = hl6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        hl6 hl6Var = this.a;
        if (hl6Var.b == null) {
            return;
        }
        for (int i = 0; i < hl6Var.b.getChildCount(); i++) {
            View childAt = hl6Var.b.getChildAt(i);
            if (childAt instanceof el6) {
                el6 el6Var = (el6) childAt;
                if (el6Var.J) {
                    el6Var.b(el6Var.n, el6Var.r);
                }
            }
        }
        gl.e3(this, 500L);
    }
}
