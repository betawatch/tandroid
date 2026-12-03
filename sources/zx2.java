// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class zx2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oy2 b;

    public /* synthetic */ zx2(oy2 oy2Var, byte b) {
        this.a = b;
        this.b = oy2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        oy2 oy2Var = this.b;
        switch (b) {
            case 0:
                oy2Var.c0 = null;
                break;
            case 1:
                oy2Var.A.g0(null);
                p28 p28Var = oy2Var.C;
                if (p28Var != null) {
                    p28Var.a();
                    oy2Var.z.removeView(oy2Var.C);
                    oy2Var.C = null;
                    break;
                }
                break;
            default:
                oy2Var.Q.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(420L).setInterpolator(j63.h).start();
                break;
        }
    }
}
