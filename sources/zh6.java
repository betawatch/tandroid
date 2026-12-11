// default package

import org.telegram.messenger.a;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class zh6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pi6 b;
    public final /* synthetic */ jp5 c;

    public /* synthetic */ zh6(pi6 pi6Var, jp5 jp5Var, byte b) {
        this.a = b;
        this.b = pi6Var;
        this.c = jp5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                pi6 pi6Var = this.b;
                jp5 jp5Var = this.c;
                if (pi6Var.H != null && pi6Var.getParentActivity() != null) {
                    try {
                        ((ao2) jp5Var).y();
                        ((wcf) a.j()).initializeMaps(a.b);
                        ((ao2) pi6Var.H).o(new cx(pi6Var, (byte) 9));
                        pi6Var.x0 = true;
                        if (pi6Var.y0) {
                            ((ao2) pi6Var.H).B();
                            break;
                        }
                    } catch (Exception e) {
                        lf4.g(e, true);
                        return;
                    }
                }
                break;
            default:
                pi6 pi6Var2 = this.b;
                jp5 jp5Var2 = this.c;
                try {
                    ((ao2) jp5Var2).y();
                } catch (Exception unused) {
                }
                am.f3(new zh6(pi6Var2, jp5Var2, (byte) 0));
                break;
        }
    }
}
