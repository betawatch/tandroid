// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class vw9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yw9 b;

    public /* synthetic */ vw9(yw9 yw9Var, byte b) {
        this.a = b;
        this.b = yw9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yw9 yw9Var = this.b;
        switch (b) {
            case 0:
                if (yw9Var.W != 0) {
                    yw9Var.V = true;
                    break;
                }
                break;
            default:
                yw9Var.c();
                break;
        }
    }
}
