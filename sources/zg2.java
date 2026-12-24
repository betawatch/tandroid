// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class zg2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fh2 b;

    public /* synthetic */ zg2(fh2 fh2Var, byte b) {
        this.a = b;
        this.b = fh2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fh2 fh2Var = this.b;
        switch (b) {
            case 0:
                j38.f(fh2Var.C.a).k(j38.x2, Long.valueOf(fh2Var.c), Long.valueOf(fh2Var.b.id), Boolean.FALSE);
                break;
            case 1:
                fh2Var.E = false;
                fh2Var.d();
                j38.f(fh2Var.C.a).k(j38.D2, new Object[0]);
                break;
            case 2:
            default:
                fh2Var.e();
                break;
        }
    }
}
