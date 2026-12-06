// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class vt9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xt9 b;

    public /* synthetic */ vt9(xt9 xt9Var, byte b) {
        this.a = b;
        this.b = xt9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xt9 xt9Var = this.b;
        switch (b) {
            case 0:
                xt9Var.g(false);
                break;
            default:
                yt7.f(xt9Var.c).k(yt7.j5, new Object[0]);
                break;
        }
    }
}
