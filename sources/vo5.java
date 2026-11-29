// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class vo5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yo5 b;

    public /* synthetic */ vo5(yo5 yo5Var, byte b) {
        this.a = b;
        this.b = yo5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yo5 yo5Var = this.b;
        switch (b) {
            case 0:
                dp5 dp5Var = yo5Var.h;
                ThreadLocal threadLocal = dp5.I;
                dp5Var.Q(true);
                break;
            case 1:
                yo5Var.h.u.remove(yo5Var.a.e);
                hm.c3(new vo5(yo5Var, (byte) 3));
                break;
            case 2:
                dp5 dp5Var2 = yo5Var.h;
                ThreadLocal threadLocal2 = dp5.I;
                dp5Var2.Q(true);
                break;
            default:
                ro5 ro5Var = yo5Var.a;
                op7.f(ro5Var.o).k(op7.Z1, ro5Var.e, 1);
                break;
        }
    }
}
