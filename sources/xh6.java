// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class xh6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oz5 b;
    public final /* synthetic */ gi6 c;

    public /* synthetic */ xh6(oz5 oz5Var, gi6 gi6Var, byte b) {
        this.a = b;
        this.b = oz5Var;
        this.c = gi6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gi6 gi6Var = this.c;
        oz5 oz5Var = this.b;
        switch (b) {
            case 0:
                oz5Var.run();
                gi6Var.a();
                break;
            default:
                oz5Var.run();
                gi6Var.a();
                break;
        }
    }
}
