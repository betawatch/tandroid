// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wc7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xc7 b;

    public /* synthetic */ wc7(xc7 xc7Var, byte b) {
        this.a = b;
        this.b = xc7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xc7 xc7Var = this.b;
        switch (b) {
            case 0:
                if (xc7Var.W != -1) {
                    xw7.f(xc7Var.Y.d0.x).j(xc7Var.W);
                    xc7Var.W = -1;
                    break;
                }
                break;
            case 1:
                xc7Var.Y.i();
                break;
            default:
                if (xc7Var.W != -1) {
                    xw7.f(xc7Var.Y.d0.x).j(xc7Var.W);
                    xc7Var.W = -1;
                    break;
                }
                break;
        }
    }
}
