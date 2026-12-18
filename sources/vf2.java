// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class vf2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bg2 b;

    public /* synthetic */ vf2(bg2 bg2Var, byte b) {
        this.a = b;
        this.b = bg2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bg2 bg2Var = this.b;
        switch (b) {
            case 0:
                v18.f(bg2Var.C.a).k(v18.x2, Long.valueOf(bg2Var.c), Long.valueOf(bg2Var.b.id), Boolean.FALSE);
                break;
            case 1:
                bg2Var.E = false;
                bg2Var.d();
                v18.f(bg2Var.C.a).k(v18.D2, new Object[0]);
                break;
            case 2:
            default:
                bg2Var.e();
                break;
        }
    }
}
