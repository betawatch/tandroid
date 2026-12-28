// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yx2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ my2 b;

    public /* synthetic */ yx2(my2 my2Var, byte b) {
        this.a = b;
        this.b = my2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        my2 my2Var = this.b;
        switch (b) {
            case 0:
                my2Var.c0 = null;
                break;
            case 1:
                my2Var.A.e0(null);
                l68 l68Var = my2Var.C;
                if (l68Var != null) {
                    l68Var.a();
                    my2Var.z.removeView(my2Var.C);
                    my2Var.C = null;
                    break;
                }
                break;
            default:
                my2Var.Q.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(420L).setInterpolator(h63.h).start();
                break;
        }
    }
}
