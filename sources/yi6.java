// default package

import org.telegram.messenger.a;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yi6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oj6 b;
    public final /* synthetic */ hq5 c;

    public /* synthetic */ yi6(oj6 oj6Var, hq5 hq5Var, byte b) {
        this.a = b;
        this.b = oj6Var;
        this.c = hq5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                oj6 oj6Var = this.b;
                hq5 hq5Var = this.c;
                if (oj6Var.H != null && oj6Var.getParentActivity() != null) {
                    try {
                        ((mo2) hq5Var).x();
                        ((aff) a.j()).initializeMaps(a.b);
                        ((mo2) oj6Var.H).p(new dx(oj6Var, (byte) 9));
                        oj6Var.x0 = true;
                        if (oj6Var.y0) {
                            ((mo2) oj6Var.H).B();
                            break;
                        }
                    } catch (Exception e) {
                        cg4.g(e, true);
                        return;
                    }
                }
                break;
            default:
                oj6 oj6Var2 = this.b;
                hq5 hq5Var2 = this.c;
                try {
                    ((mo2) hq5Var2).x();
                } catch (Exception unused) {
                }
                bm.f3(new yi6(oj6Var2, hq5Var2, (byte) 0));
                break;
        }
    }
}
