// default package

import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class vv6 implements Runnable {
    public final /* synthetic */ fw6 a;

    public vv6(fw6 fw6Var) {
        this.a = fw6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        fw6 fw6Var = this.a;
        if (fw6Var.b == null) {
            return;
        }
        for (int i = 0; i < fw6Var.b.getChildCount(); i++) {
            View childAt = fw6Var.b.getChildAt(i);
            if (childAt instanceof cw6) {
                cw6 cw6Var = (cw6) childAt;
                if (cw6Var.M) {
                    cw6Var.b(cw6Var.n, cw6Var.r);
                }
            }
        }
        cm.g3(this, 500L);
    }
}
