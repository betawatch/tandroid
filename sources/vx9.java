// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class vx9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iy9 b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ vx9(iy9 iy9Var, Exception exc, byte b) {
        this.a = b;
        this.b = iy9Var;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        iy9 iy9Var = this.b;
        switch (b) {
            case 0:
                iy9Var.h(exc);
                break;
            case 1:
                iy9Var.h(exc);
                break;
            case 2:
                iy9Var.h(exc);
                break;
            default:
                iy9Var.h(exc);
                break;
        }
    }
}
