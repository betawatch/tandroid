// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class x09 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b19 b;

    public /* synthetic */ x09(b19 b19Var, byte b) {
        this.a = b;
        this.b = b19Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        b19 b19Var = this.b;
        switch (b) {
            case 0:
                if (!b19Var.T && !b19Var.S) {
                    b19Var.a(1.0f);
                    break;
                }
                break;
            default:
                if (!b19Var.T && !b19Var.S) {
                    rl0.d(b19Var.F, b19Var.h);
                    b19Var.G.d();
                    kxc kxcVar = b19Var.r;
                    x09 x09Var = new x09(b19Var, (byte) 0);
                    exc excVar = kxcVar.E;
                    if (excVar == null) {
                        x09Var.run();
                        break;
                    } else if (excVar.b == null) {
                        excVar.d = x09Var;
                        break;
                    } else {
                        x09Var.run();
                        break;
                    }
                }
                break;
        }
    }
}
