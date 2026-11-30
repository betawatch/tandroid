// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wb5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xb5 b;

    public /* synthetic */ wb5(xb5 xb5Var, byte b) {
        this.a = b;
        this.b = xb5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xb5 xb5Var = this.b;
        switch (b) {
            case 0:
                int width = xb5Var.getWidth();
                int height = xb5Var.getHeight();
                if (xb5Var.w && !xb5Var.y && width > 0 && height > 0 && !xb5Var.a.isEmpty() && xb5Var.F > 0.0f && xb5Var.b() && Math.abs(Math.log((width / height) / xb5Var.F)) > 0.06d) {
                    xb5Var.f(true);
                    break;
                }
                break;
            default:
                if (xb5Var.y) {
                    xb5Var.g();
                    xb5Var.post(new wb5(xb5Var, (byte) 0));
                    break;
                }
                break;
        }
    }
}
