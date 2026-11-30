// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class yc2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ed2 b;

    public /* synthetic */ yc2(ed2 ed2Var, byte b) {
        this.a = b;
        this.b = ed2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ed2 ed2Var = this.b;
        switch (b) {
            case 0:
                lq7.f(ed2Var.C.a).k(lq7.v2, Long.valueOf(ed2Var.c), Long.valueOf(ed2Var.b.id), Boolean.FALSE);
                break;
            case 1:
                ed2Var.E = false;
                ed2Var.d();
                lq7.f(ed2Var.C.a).k(lq7.B2, new Object[0]);
                break;
            case 2:
            default:
                ed2Var.e();
                break;
        }
    }
}
