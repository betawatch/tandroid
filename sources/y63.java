// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y63 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e73 b;

    public /* synthetic */ y63(e73 e73Var, byte b) {
        this.a = b;
        this.b = e73Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e73 e73Var = this.b;
        switch (b) {
            case 0:
                e73Var.a.invalidate();
                break;
            default:
                fu fuVar = e73Var.c;
                if (fuVar.getParent() != null) {
                    if (e73Var.d) {
                        pl.D2(fuVar);
                    } else {
                        try {
                            e73Var.b.removeView(fuVar);
                        } catch (Exception unused) {
                        }
                    }
                    rj8 rj8Var = e73Var.q;
                    if (rj8Var != null) {
                        rj8Var.run();
                        break;
                    }
                }
                break;
        }
    }
}
