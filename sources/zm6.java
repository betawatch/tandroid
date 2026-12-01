// default package

import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class zm6 implements Runnable {
    public final /* synthetic */ jn6 a;

    public zm6(jn6 jn6Var) {
        this.a = jn6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        jn6 jn6Var = this.a;
        if (jn6Var.b == null) {
            return;
        }
        for (int i = 0; i < jn6Var.b.getChildCount(); i++) {
            View childAt = jn6Var.b.getChildAt(i);
            if (childAt instanceof gn6) {
                gn6 gn6Var = (gn6) childAt;
                if (gn6Var.J) {
                    gn6Var.b(gn6Var.n, gn6Var.r);
                }
            }
        }
        gl.e3(this, 500L);
    }
}
