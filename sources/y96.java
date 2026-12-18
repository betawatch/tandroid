// default package

import android.widget.FrameLayout;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y96 implements dy3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ FrameLayout b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ y96(FrameLayout frameLayout, boolean z, byte b) {
        this.a = b;
        this.b = frameLayout;
        this.c = z;
    }

    @Override // dy3
    public final void a(j7b j7bVar, boolean z, float f, float f2) {
        byte b = this.a;
        boolean z2 = this.c;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                ra6 ra6Var = (ra6) frameLayout;
                bb8 bb8Var = ra6Var.Z0;
                if (j7bVar == ra6Var.j1) {
                    ra6Var.j1 = null;
                    if (!z2) {
                        bb8Var.setVisibility(8);
                    }
                    bb8Var.setMaskProvider(null);
                    break;
                }
                break;
            case 1:
                ra6 ra6Var2 = (ra6) frameLayout;
                ma6 ma6Var = ra6Var2.k1;
                if (j7bVar == ra6Var2.q1) {
                    ra6Var2.q1 = null;
                    if (!z2) {
                        ma6Var.setVisibility(8);
                        jm8.e(ra6Var2.t1).g();
                        ma6Var.getAdapter().f();
                        break;
                    }
                }
                break;
            default:
                zd7 zd7Var = (zd7) frameLayout;
                if (!z) {
                    zd7Var.P = null;
                    zd7Var.setVisibility(z2 ? 8 : 0);
                    if (zd7Var.S && z2) {
                        zd7Var.S = false;
                        zd7Var.b.setLayoutManager(zd7Var.getNeededLayoutManager());
                        zd7Var.N = true;
                        zd7Var.o(true);
                        break;
                    }
                }
                break;
        }
    }
}
