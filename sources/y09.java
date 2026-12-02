// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class y09 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c19 b;

    public /* synthetic */ y09(c19 c19Var, byte b) {
        this.a = b;
        this.b = c19Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        c19 c19Var = this.b;
        switch (b) {
            case 0:
                if (!c19Var.T && !c19Var.S) {
                    c19Var.a(1.0f);
                    break;
                }
                break;
            default:
                if (!c19Var.T && !c19Var.S) {
                    rl0.d(c19Var.F, c19Var.h);
                    c19Var.G.d();
                    lxc lxcVar = c19Var.r;
                    y09 y09Var = new y09(c19Var, (byte) 0);
                    fxc fxcVar = lxcVar.E;
                    if (fxcVar == null) {
                        y09Var.run();
                        break;
                    } else if (fxcVar.b == null) {
                        fxcVar.d = y09Var;
                        break;
                    } else {
                        y09Var.run();
                        break;
                    }
                }
                break;
        }
    }
}
