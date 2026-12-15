// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class xh6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uz5 b;
    public final /* synthetic */ gi6 c;

    public /* synthetic */ xh6(uz5 uz5Var, gi6 gi6Var, byte b) {
        this.a = b;
        this.b = uz5Var;
        this.c = gi6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gi6 gi6Var = this.c;
        uz5 uz5Var = this.b;
        switch (b) {
            case 0:
                uz5Var.run();
                gi6Var.a();
                break;
            default:
                uz5Var.run();
                gi6Var.a();
                break;
        }
    }
}
