// default package

import android.view.View;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class ym6 implements Runnable {
    public final /* synthetic */ in6 a;

    public ym6(in6 in6Var) {
        this.a = in6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        in6 in6Var = this.a;
        if (in6Var.b == null) {
            return;
        }
        for (int i = 0; i < in6Var.b.getChildCount(); i++) {
            View childAt = in6Var.b.getChildAt(i);
            if (childAt instanceof fn6) {
                fn6 fn6Var = (fn6) childAt;
                if (fn6Var.J) {
                    fn6Var.b(fn6Var.n, fn6Var.r);
                }
            }
        }
        gl.e3(this, 500L);
    }
}
