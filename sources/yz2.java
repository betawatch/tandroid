// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yz2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n03 b;

    public /* synthetic */ yz2(n03 n03Var, byte b) {
        this.a = b;
        this.b = n03Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        n03 n03Var = this.b;
        switch (b) {
            case 0:
                n03Var.c0 = null;
                break;
            case 1:
                n03Var.A.f0(null);
                vc8 vc8Var = n03Var.C;
                if (vc8Var != null) {
                    vc8Var.a();
                    n03Var.z.removeView(n03Var.C);
                    n03Var.C = null;
                    break;
                }
                break;
            default:
                n03Var.Q.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(420L).setInterpolator(i83.h).start();
                break;
        }
    }
}
