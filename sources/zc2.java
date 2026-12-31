// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class zc2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ed2 b;

    public /* synthetic */ zc2(ed2 ed2Var, byte b) {
        this.a = b;
        this.b = ed2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ed2 ed2Var = this.b;
        switch (b) {
            case 0:
                ws7.f(ed2Var.C.a).k(ws7.x2, Long.valueOf(ed2Var.c), Long.valueOf(ed2Var.b.id), Boolean.FALSE);
                break;
            case 1:
                ed2Var.E = false;
                ed2Var.d();
                ws7.f(ed2Var.C.a).k(ws7.D2, new Object[0]);
                break;
            case 2:
            default:
                ed2Var.e();
                break;
        }
    }
}
