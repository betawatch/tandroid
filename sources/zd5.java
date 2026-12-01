// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zd5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ae5 b;

    public /* synthetic */ zd5(ae5 ae5Var, byte b) {
        this.a = b;
        this.b = ae5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ae5 ae5Var = this.b;
        switch (b) {
            case 0:
                int width = ae5Var.getWidth();
                int height = ae5Var.getHeight();
                if (ae5Var.w && !ae5Var.y && width > 0 && height > 0 && !ae5Var.a.isEmpty() && ae5Var.F > 0.0f && ae5Var.b() && Math.abs(Math.log((width / height) / ae5Var.F)) > 0.06d) {
                    ae5Var.f(true);
                    break;
                }
                break;
            default:
                if (ae5Var.y) {
                    ae5Var.g();
                    ae5Var.post(new zd5(ae5Var, (byte) 0));
                    break;
                }
                break;
        }
    }
}
