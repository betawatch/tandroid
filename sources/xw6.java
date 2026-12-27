// default package

import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class xw6 implements Runnable {
    public final /* synthetic */ hx6 a;

    public xw6(hx6 hx6Var) {
        this.a = hx6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        hx6 hx6Var = this.a;
        if (hx6Var.b == null) {
            return;
        }
        for (int i = 0; i < hx6Var.b.getChildCount(); i++) {
            View childAt = hx6Var.b.getChildAt(i);
            if (childAt instanceof ex6) {
                ex6 ex6Var = (ex6) childAt;
                if (ex6Var.M) {
                    ex6Var.b(ex6Var.n, ex6Var.r);
                }
            }
        }
        an.i3(this, 500L);
    }
}
