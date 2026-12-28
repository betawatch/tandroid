// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class zu3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bv3 b;
    public final /* synthetic */ cv3 c;

    public /* synthetic */ zu3(bv3 bv3Var, cv3 cv3Var, byte b) {
        this.a = b;
        this.b = bv3Var;
        this.c = cv3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cv3 cv3Var = this.c;
        bv3 bv3Var = this.b;
        switch (b) {
            case 0:
                cv3Var.J(bv3Var.a, bv3Var.b);
                break;
            default:
                cv3Var.z(bv3Var.a, bv3Var.b);
                break;
        }
    }
}
