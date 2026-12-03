// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class wq5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yq5 b;
    public final /* synthetic */ Boolean c;

    public /* synthetic */ wq5(yq5 yq5Var, Boolean bool, byte b) {
        this.a = b;
        this.b = yq5Var;
        this.c = bool;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Boolean bool = this.c;
        yq5 yq5Var = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                yq5Var.h.u.remove(yq5Var.a.e);
                pl.e3(new wq5(yq5Var, bool, b2));
                break;
            default:
                boolean booleanValue = bool.booleanValue();
                rq5 rq5Var = yq5Var.a;
                if (!booleanValue) {
                    es7.f(rq5Var.o).k(es7.Z1, rq5Var.e, 2);
                    break;
                } else {
                    es7.f(rq5Var.o).k(es7.Y1, rq5Var.e, rq5Var.p);
                    break;
                }
        }
    }
}
