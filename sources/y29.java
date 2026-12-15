// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y29 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i39 b;

    public /* synthetic */ y29(i39 i39Var, byte b) {
        this.a = b;
        this.b = i39Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        i39 i39Var = this.b;
        switch (b) {
            case 0:
                i39Var.c();
                break;
            case 1:
                i39Var.d();
                break;
            case 2:
                i39Var.g(false);
                break;
            default:
                i39Var.e();
                break;
        }
    }
}
