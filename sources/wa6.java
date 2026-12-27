// default package

import android.widget.FrameLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wa6 implements ez3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ FrameLayout b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ wa6(FrameLayout frameLayout, boolean z, byte b) {
        this.a = b;
        this.b = frameLayout;
        this.c = z;
    }

    @Override // ez3
    public final void a(a8b a8bVar, boolean z, float f, float f2) {
        byte b = this.a;
        boolean z2 = this.c;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                pb6 pb6Var = (pb6) frameLayout;
                lb8 lb8Var = pb6Var.Z0;
                if (a8bVar == pb6Var.k1) {
                    pb6Var.k1 = null;
                    if (!z2) {
                        lb8Var.setVisibility(8);
                    }
                    lb8Var.setMaskProvider(null);
                    break;
                }
                break;
            case 1:
                pb6 pb6Var2 = (pb6) frameLayout;
                bb6 bb6Var = pb6Var2.l1;
                if (a8bVar == pb6Var2.r1) {
                    pb6Var2.r1 = null;
                    if (!z2) {
                        bb6Var.setVisibility(8);
                        rm8.e(pb6Var2.u1).g();
                        bb6Var.getAdapter().f();
                        break;
                    }
                }
                break;
            default:
                pe7 pe7Var = (pe7) frameLayout;
                if (!z) {
                    pe7Var.P = null;
                    pe7Var.setVisibility(z2 ? 8 : 0);
                    if (pe7Var.S && z2) {
                        pe7Var.S = false;
                        pe7Var.b.setLayoutManager(pe7Var.getNeededLayoutManager());
                        pe7Var.N = true;
                        pe7Var.o(true);
                        break;
                    }
                }
                break;
        }
    }
}
