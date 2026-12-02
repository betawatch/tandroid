// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public abstract class wcc {
    public static final yd3 a = new yd3("UNDEFINED", (byte) 2);
    public static final yd3 b = new yd3("REUSABLE_CLAIMED", (byte) 2);

    public static void a(int i, Object obj) {
        if (obj == null || b(i, obj)) {
            return;
        }
        ClassCastException classCastException = new ClassCastException(rw6.o(obj.getClass().getName(), " cannot be cast to ", nm9.j(i, "kotlin.jvm.functions.Function")));
        uu5.d(classCastException, wcc.class.getName());
        throw classCastException;
    }

    public static boolean b(int i, Object obj) {
        if (obj instanceof hu4) {
            if ((obj instanceof qu4 ? ((qu4) obj).getArity() : obj instanceof qt4 ? 0 : obj instanceof st4 ? 1 : obj instanceof gu4 ? 2 : obj instanceof iu4 ? 3 : -1) == i) {
                return true;
            }
        }
        return false;
    }

    public static final void c(dy2 dy2Var, Object obj) {
        if (!(dy2Var instanceof eq3)) {
            dy2Var.resumeWith(obj);
            return;
        }
        eq3 eq3Var = (eq3) dy2Var;
        ty2 ty2Var = eq3Var.d;
        ey2 ey2Var = eq3Var.e;
        Throwable a2 = cj9.a(obj);
        Object br2Var = a2 == null ? obj : new br2(a2, false);
        if (ty2Var.d(ey2Var.getContext())) {
            eq3Var.f = br2Var;
            eq3Var.c = 1;
            ty2Var.c(ey2Var.getContext(), eq3Var);
            return;
        }
        f64 a3 = hwb.a();
        if (a3.c >= 4294967296L) {
            eq3Var.f = br2Var;
            eq3Var.c = 1;
            js jsVar = a3.e;
            if (jsVar == null) {
                jsVar = new js();
                a3.e = jsVar;
            }
            jsVar.addLast(eq3Var);
            return;
        }
        a3.g(true);
        try {
            gy5 gy5Var = (gy5) ey2Var.getContext().get(pi5.c);
            if (gy5Var == null || gy5Var.isActive()) {
                Object obj2 = eq3Var.h;
                qy2 context = ey2Var.getContext();
                Object c = xnd.c(context, obj2);
                dec c2 = c != xnd.a ? qje.c(ey2Var, context, c) : null;
                try {
                    ey2Var.resumeWith(obj);
                } finally {
                    if (c2 == null || c2.S()) {
                        xnd.a(context, c);
                    }
                }
            } else {
                eq3Var.resumeWith(m3f.a(gy5Var.getCancellationException()));
            }
            while (a3.i()) {
            }
        } finally {
            try {
            } finally {
            }
        }
    }
}
