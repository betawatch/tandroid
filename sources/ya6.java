// default package

import android.widget.FrameLayout;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ya6 implements fz3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ FrameLayout b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ ya6(FrameLayout frameLayout, boolean z, byte b) {
        this.a = b;
        this.b = frameLayout;
        this.c = z;
    }

    @Override // fz3
    public final void a(z8b z8bVar, boolean z, float f, float f2) {
        byte b = this.a;
        boolean z2 = this.c;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                rb6 rb6Var = (rb6) frameLayout;
                lc8 lc8Var = rb6Var.Z0;
                if (z8bVar == rb6Var.k1) {
                    rb6Var.k1 = null;
                    if (!z2) {
                        lc8Var.setVisibility(8);
                    }
                    lc8Var.setMaskProvider(null);
                    break;
                }
                break;
            case 1:
                rb6 rb6Var2 = (rb6) frameLayout;
                db6 db6Var = rb6Var2.l1;
                if (z8bVar == rb6Var2.r1) {
                    rb6Var2.r1 = null;
                    if (!z2) {
                        db6Var.setVisibility(8);
                        rn8.e(rb6Var2.u1).g();
                        db6Var.getAdapter().f();
                        break;
                    }
                }
                break;
            default:
                df7 df7Var = (df7) frameLayout;
                if (!z) {
                    df7Var.P = null;
                    df7Var.setVisibility(z2 ? 8 : 0);
                    if (df7Var.S && z2) {
                        df7Var.S = false;
                        df7Var.b.setLayoutManager(df7Var.getNeededLayoutManager());
                        df7Var.N = true;
                        df7Var.o(true);
                        break;
                    }
                }
                break;
        }
    }
}
