// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class wg6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ty5 b;
    public final /* synthetic */ fh6 c;

    public /* synthetic */ wg6(ty5 ty5Var, fh6 fh6Var, byte b) {
        this.a = b;
        this.b = ty5Var;
        this.c = fh6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fh6 fh6Var = this.c;
        ty5 ty5Var = this.b;
        switch (b) {
            case 0:
                ty5Var.run();
                fh6Var.a();
                break;
            default:
                ty5Var.run();
                fh6Var.a();
                break;
        }
    }
}
