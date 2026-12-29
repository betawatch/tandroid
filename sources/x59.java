// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class x59 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b69 b;

    public /* synthetic */ x59(b69 b69Var, byte b) {
        this.a = b;
        this.b = b69Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        b69 b69Var = this.b;
        switch (b) {
            case 0:
                if (!b69Var.W && !b69Var.V) {
                    b69Var.a(1.0f);
                    break;
                }
                break;
            default:
                if (!b69Var.W && !b69Var.V) {
                    vm0.d(b69Var.I, b69Var.h);
                    b69Var.J.d();
                    isf isfVar = b69Var.r;
                    x59 x59Var = new x59(b69Var, (byte) 0);
                    csf csfVar = isfVar.H;
                    if (csfVar == null) {
                        x59Var.run();
                        break;
                    } else if (csfVar.b == null) {
                        csfVar.d = x59Var;
                        break;
                    } else {
                        x59Var.run();
                        break;
                    }
                }
                break;
        }
    }
}
