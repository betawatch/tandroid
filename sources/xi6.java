// default package

import org.telegram.messenger.a;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xi6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nj6 b;
    public final /* synthetic */ gq5 c;

    public /* synthetic */ xi6(nj6 nj6Var, gq5 gq5Var, byte b) {
        this.a = b;
        this.b = nj6Var;
        this.c = gq5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                nj6 nj6Var = this.b;
                gq5 gq5Var = this.c;
                if (nj6Var.H != null && nj6Var.getParentActivity() != null) {
                    try {
                        ((mo2) gq5Var).x();
                        ((yef) a.j()).initializeMaps(a.b);
                        ((mo2) nj6Var.H).p(new dx(nj6Var, (byte) 9));
                        nj6Var.x0 = true;
                        if (nj6Var.y0) {
                            ((mo2) nj6Var.H).B();
                            break;
                        }
                    } catch (Exception e) {
                        bg4.g(e, true);
                        return;
                    }
                }
                break;
            default:
                nj6 nj6Var2 = this.b;
                gq5 gq5Var2 = this.c;
                try {
                    ((mo2) gq5Var2).x();
                } catch (Exception unused) {
                }
                bm.f3(new xi6(nj6Var2, gq5Var2, (byte) 0));
                break;
        }
    }
}
