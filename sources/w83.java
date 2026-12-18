// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w83 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c93 b;

    public /* synthetic */ w83(c93 c93Var, byte b) {
        this.a = b;
        this.b = c93Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        c93 c93Var = this.b;
        switch (b) {
            case 0:
                c93Var.a.invalidate();
                break;
            default:
                gfa gfaVar = c93Var.c;
                if (gfaVar.getParent() != null) {
                    if (c93Var.d) {
                        cm.E2(gfaVar);
                    } else {
                        try {
                            c93Var.b.removeView(gfaVar);
                        } catch (Exception unused) {
                        }
                    }
                    bb9 bb9Var = c93Var.q;
                    if (bb9Var != null) {
                        bb9Var.run();
                        break;
                    }
                }
                break;
        }
    }
}
