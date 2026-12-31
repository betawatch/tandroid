// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class xm3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ in3 b;

    public /* synthetic */ xm3(in3 in3Var, byte b) {
        this.a = b;
        this.b = in3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        in3 in3Var = this.b;
        switch (b) {
            case 0:
                zi4 zi4Var = in3Var.E0;
                if (zi4Var != null) {
                    ((ri3) zi4Var).i(false, null, in3Var.C0, in3Var.D0);
                    break;
                }
                break;
            default:
                in3Var.c = fn3.d;
                in3Var.M.clear();
                int i = in3Var.J0;
                if (i >= 0 && i < in3Var.b()) {
                    in3Var.g(in3Var.J0);
                }
                in3Var.P();
                break;
        }
    }
}
