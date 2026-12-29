// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class xx0 extends c6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ny0 b;

    public /* synthetic */ xx0(ny0 ny0Var, byte b) {
        this.a = b;
        this.b = ny0Var;
    }

    @Override // c6
    public final void b(int i) {
        byte b = this.a;
        ny0 ny0Var = this.b;
        switch (b) {
            case 0:
                if (i != -1) {
                    if (i == R.id.menu_collapse_bot) {
                        ny0Var.C0 = true;
                        ny0Var.m(true);
                        break;
                    }
                } else if (!ny0Var.H.A()) {
                    ny0Var.v();
                    break;
                }
                break;
            default:
                if (i == -1) {
                    ny0Var.v();
                    break;
                }
                break;
        }
    }
}
