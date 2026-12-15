// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class wte {
    public static final void a(jc1 jc1Var, qz2 qz2Var, boolean z) {
        Object r = jc1Var.r();
        Throwable f = jc1Var.f(r);
        Object xm9Var = f != null ? new xm9(f) : jc1Var.g(r);
        if (!z) {
            qz2Var.resumeWith(xm9Var);
            return;
        }
        qz2Var.getClass();
        vr3 vr3Var = (vr3) qz2Var;
        rz2 rz2Var = vr3Var.e;
        Object obj = vr3Var.h;
        d03 context = rz2Var.getContext();
        Object c = usd.c(context, obj);
        wic c2 = c != usd.a ? toe.c(rz2Var, context, c) : null;
        try {
            rz2Var.resumeWith(xm9Var);
            if (c2 == null || c2.S()) {
                usd.a(context, c);
            }
        } catch (Throwable th) {
            if (c2 == null || c2.S()) {
                usd.a(context, c);
            }
            throw th;
        }
    }
}
