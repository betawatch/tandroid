// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x05 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g15 b;

    public /* synthetic */ x05(g15 g15Var, byte b) {
        this.a = b;
        this.b = g15Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        g15 g15Var = this.b;
        switch (b) {
            case 0:
                g15Var.n.setVisibility(8);
                break;
            case 1:
                if (!g15Var.B) {
                    g15Var.o.setVisibility(8);
                    break;
                }
                break;
            case 2:
                g15Var.b.presentFragment(new g9b());
                break;
            case 3:
                g15Var.b.presentFragment(new nrb());
                break;
            case 4:
                if (!g15Var.A) {
                    g15Var.i.setVisibility(8);
                }
                g15Var.f.a.z0();
                break;
            default:
                g15Var.f();
                break;
        }
    }
}
