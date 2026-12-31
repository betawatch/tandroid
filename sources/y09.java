// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class y09 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e19 b;

    public /* synthetic */ y09(e19 e19Var, byte b) {
        this.a = b;
        this.b = e19Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e19 e19Var = this.b;
        switch (b) {
            case 0:
                e19Var.h0 = true;
                break;
            case 1:
                e19Var.r();
                break;
            default:
                if (!e19Var.n0) {
                    ox6 ox6Var = e19Var.M;
                    ox6Var.getClass();
                    ox6Var.r(e19Var);
                    break;
                }
                break;
        }
    }
}
