// default package

import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class zw6 implements Runnable {
    public final /* synthetic */ jx6 a;

    public zw6(jx6 jx6Var) {
        this.a = jx6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        jx6 jx6Var = this.a;
        if (jx6Var.b == null) {
            return;
        }
        for (int i = 0; i < jx6Var.b.getChildCount(); i++) {
            View childAt = jx6Var.b.getChildAt(i);
            if (childAt instanceof gx6) {
                gx6 gx6Var = (gx6) childAt;
                if (gx6Var.M) {
                    gx6Var.b(gx6Var.n, gx6Var.r);
                }
            }
        }
        an.i3(this, 500L);
    }
}
