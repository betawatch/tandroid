// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
