// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wh5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xh5 b;

    public /* synthetic */ wh5(xh5 xh5Var, byte b) {
        this.a = b;
        this.b = xh5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xh5 xh5Var = this.b;
        switch (b) {
            case 0:
                int width = xh5Var.getWidth();
                int height = xh5Var.getHeight();
                if (xh5Var.w && !xh5Var.y && width > 0 && height > 0 && !xh5Var.a.isEmpty() && xh5Var.F > 0.0f && xh5Var.b() && Math.abs(Math.log((width / height) / xh5Var.F)) > 0.06d) {
                    xh5Var.f(true);
                    break;
                }
                break;
            default:
                if (xh5Var.y) {
                    xh5Var.g();
                    xh5Var.post(new wh5(xh5Var, (byte) 0));
                    break;
                }
                break;
        }
    }
}
