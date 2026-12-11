// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class yre {
    public static final void a(gc1 gc1Var, dz2 dz2Var, boolean z) {
        Object r = gc1Var.r();
        Throwable f = gc1Var.f(r);
        Object ul9Var = f != null ? new ul9(f) : gc1Var.g(r);
        if (!z) {
            dz2Var.resumeWith(ul9Var);
            return;
        }
        dz2Var.getClass();
        hr3 hr3Var = (hr3) dz2Var;
        ez2 ez2Var = hr3Var.e;
        Object obj = hr3Var.h;
        qz2 context = ez2Var.getContext();
        Object c = crd.c(context, obj);
        dhc c2 = c != crd.a ? ume.c(ez2Var, context, c) : null;
        try {
            ez2Var.resumeWith(ul9Var);
            if (c2 == null || c2.S()) {
                crd.a(context, c);
            }
        } catch (Throwable th) {
            if (c2 == null || c2.S()) {
                crd.a(context, c);
            }
            throw th;
        }
    }
}
