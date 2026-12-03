// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
                    rj8 rj8Var = d73Var.q;
                    if (rj8Var != null) {
                        rj8Var.run();
                        break;
                    }
                }
                break;
        }
    }
}
