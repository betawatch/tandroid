// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class yg6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jh6 b;
    public final /* synthetic */ int c;

    public /* synthetic */ yg6(jh6 jh6Var, int i, byte b) {
        this.a = b;
        this.b = jh6Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        jh6 jh6Var = this.b;
        switch (b) {
            case 0:
                jh6Var.P = false;
                jh6Var.j(i);
                break;
            case 1:
                jh6Var.P = false;
                jh6Var.j(i);
                break;
            case 2:
                jh6Var.Z0(i, null, true, null);
                break;
            default:
                jh6Var.Z0(i, null, true, null);
                break;
        }
    }
}
