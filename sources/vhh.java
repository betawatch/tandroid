// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class vhh {
    public static final void a(lc1 lc1Var, uy2 uy2Var, boolean z) {
        Object r = lc1Var.r();
        Throwable f = lc1Var.f(r);
        Object im9Var = f != null ? new im9(f) : lc1Var.g(r);
        if (!z) {
            uy2Var.resumeWith(im9Var);
            return;
        }
        uy2Var.getClass();
        ns3 ns3Var = (ns3) uy2Var;
        vy2 vy2Var = ns3Var.e;
        Object obj = ns3Var.h;
        hz2 context = vy2Var.getContext();
        Object c = wfg.c(context, obj);
        a4f c2 = c != wfg.a ? xdh.c(vy2Var, context, c) : null;
        try {
            vy2Var.resumeWith(im9Var);
            if (c2 == null || c2.S()) {
                wfg.a(context, c);
            }
        } catch (Throwable th) {
            if (c2 == null || c2.S()) {
                wfg.a(context, c);
            }
            throw th;
        }
    }
}
