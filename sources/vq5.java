// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class vq5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yq5 b;

    public /* synthetic */ vq5(yq5 yq5Var, byte b) {
        this.a = b;
        this.b = yq5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yq5 yq5Var = this.b;
        switch (b) {
            case 0:
                dr5 dr5Var = yq5Var.h;
                ThreadLocal threadLocal = dr5.I;
                dr5Var.R(true);
                break;
            case 1:
                yq5Var.h.u.remove(yq5Var.a.e);
                pl.e3(new vq5(yq5Var, (byte) 3));
                break;
            case 2:
                dr5 dr5Var2 = yq5Var.h;
                ThreadLocal threadLocal2 = dr5.I;
                dr5Var2.R(true);
                break;
            default:
                rq5 rq5Var = yq5Var.a;
                es7.f(rq5Var.o).k(es7.Z1, rq5Var.e, 1);
                break;
        }
    }
}
