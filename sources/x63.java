// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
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
                eu euVar = d73Var.c;
                if (euVar.getParent() != null) {
                    if (d73Var.d) {
                        ol.C2(euVar);
                    } else {
                        try {
                            d73Var.b.removeView(euVar);
                        } catch (Exception unused) {
                        }
                    }
                    qj8 qj8Var = d73Var.q;
                    if (qj8Var != null) {
                        qj8Var.run();
                        break;
                    }
                }
                break;
        }
    }
}
