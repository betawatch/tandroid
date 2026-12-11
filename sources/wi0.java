// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class wi0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yi0 b;

    public /* synthetic */ wi0(yi0 yi0Var, byte b) {
        this.a = b;
        this.b = yi0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yi0 yi0Var = this.b;
        switch (b) {
            case 0:
                yi0Var.a(null, false);
                break;
            default:
                yi0Var.b(true);
                break;
        }
    }
}
