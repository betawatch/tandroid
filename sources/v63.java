// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v63 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b73 b;

    public /* synthetic */ v63(b73 b73Var, byte b) {
        this.a = b;
        this.b = b73Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        b73 b73Var = this.b;
        switch (b) {
            case 0:
                b73Var.a.invalidate();
                break;
            default:
                u6a u6aVar = b73Var.c;
                if (u6aVar.getParent() != null) {
                    if (b73Var.d) {
                        nm.F2(u6aVar);
                    } else {
                        try {
                            b73Var.b.removeView(u6aVar);
                        } catch (Exception unused) {
                        }
                    }
                    qy8 qy8Var = b73Var.q;
                    if (qy8Var != null) {
                        qy8Var.run();
                        break;
                    }
                }
                break;
        }
    }
}
