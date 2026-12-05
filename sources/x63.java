// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x63 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d73 b;

    public /* synthetic */ x63(d73 d73Var, byte b) {
        this.a = b;
        this.b = d73Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        d73 d73Var = this.b;
        switch (b) {
            case 0:
                d73Var.a.invalidate();
                break;
            default:
                fu fuVar = d73Var.c;
                if (fuVar.getParent() != null) {
                    if (d73Var.d) {
                        pl.D2(fuVar);
                    } else {
                        try {
                            d73Var.b.removeView(fuVar);
                        } catch (Exception unused) {
                        }
                    }
                    l79 l79Var = d73Var.q;
                    if (l79Var != null) {
                        l79Var.run();
                        break;
                    }
                }
                break;
        }
    }
}
