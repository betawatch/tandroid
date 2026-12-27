// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class yqg {
    public static final void a(td1 td1Var, p13 p13Var, boolean z) {
        Object r = td1Var.r();
        Throwable f = td1Var.f(r);
        Object ov9Var = f != null ? new ov9(f) : td1Var.g(r);
        if (!z) {
            p13Var.resumeWith(ov9Var);
            return;
        }
        p13Var.getClass();
        ov3 ov3Var = (ov3) p13Var;
        q13 q13Var = ov3Var.e;
        Object obj = ov3Var.h;
        c23 context = q13Var.getContext();
        Object c = opf.c(context, obj);
        ide c2 = c != opf.a ? lmg.c(q13Var, context, c) : null;
        try {
            q13Var.resumeWith(ov9Var);
            if (c2 == null || c2.S()) {
                opf.a(context, c);
            }
        } catch (Throwable th) {
            if (c2 == null || c2.S()) {
                opf.a(context, c);
            }
            throw th;
        }
    }
}
