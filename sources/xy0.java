// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class xy0 extends d6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nz0 b;

    public /* synthetic */ xy0(nz0 nz0Var, byte b) {
        this.a = b;
        this.b = nz0Var;
    }

    @Override // d6
    public final void b(int i) {
        byte b = this.a;
        nz0 nz0Var = this.b;
        switch (b) {
            case 0:
                if (i != -1) {
                    if (i == R.id.menu_collapse_bot) {
                        nz0Var.C0 = true;
                        nz0Var.m(true);
                        break;
                    }
                } else if (!nz0Var.H.A()) {
                    nz0Var.v();
                    break;
                }
                break;
            default:
                if (i == -1) {
                    nz0Var.v();
                    break;
                }
                break;
        }
    }
}
