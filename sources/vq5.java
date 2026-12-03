// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final /* synthetic */ class vq5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xq5 b;
    public final /* synthetic */ Boolean c;

    public /* synthetic */ vq5(xq5 xq5Var, Boolean bool, byte b) {
        this.a = b;
        this.b = xq5Var;
        this.c = bool;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Boolean bool = this.c;
        xq5 xq5Var = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                xq5Var.h.u.remove(xq5Var.a.e);
                ol.d3(new vq5(xq5Var, bool, b2));
                break;
            default:
                boolean booleanValue = bool.booleanValue();
                qq5 qq5Var = xq5Var.a;
                if (!booleanValue) {
                    es7.f(qq5Var.o).k(es7.Z1, qq5Var.e, 2);
                    break;
                } else {
                    es7.f(qq5Var.o).k(es7.Y1, qq5Var.e, qq5Var.p);
                    break;
                }
        }
    }
}
