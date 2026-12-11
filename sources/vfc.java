// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class vfc {
    public static final qv2 a = new qv2("UNDEFINED", (byte) 3);
    public static final qv2 b = new qv2("REUSABLE_CLAIMED", (byte) 3);

    public static void a(int i, Object obj) {
        if (obj == null || b(i, obj)) {
            return;
        }
        ClassCastException classCastException = new ClassCastException(ah4.y(obj.getClass().getName(), " cannot be cast to ", gp9.k(i, "kotlin.jvm.functions.Function")));
        fx5.d(classCastException, vfc.class.getName());
        throw classCastException;
    }

    public static boolean b(int i, Object obj) {
        if (obj instanceof sv4) {
            if ((obj instanceof bw4 ? ((bw4) obj).getArity() : obj instanceof bv4 ? 0 : obj instanceof dv4 ? 1 : obj instanceof rv4 ? 2 : obj instanceof tv4 ? 3 : -1) == i) {
                return true;
            }
        }
        return false;
    }

    public static final void c(dz2 dz2Var, Object obj) {
        if (!(dz2Var instanceof hr3)) {
            dz2Var.resumeWith(obj);
            return;
        }
        hr3 hr3Var = (hr3) dz2Var;
        tz2 tz2Var = hr3Var.d;
        ez2 ez2Var = hr3Var.e;
        Throwable a2 = vl9.a(obj);
        Object xr2Var = a2 == null ? obj : new xr2(a2, false);
        if (tz2Var.d(ez2Var.getContext())) {
            hr3Var.f = xr2Var;
            hr3Var.c = 1;
            tz2Var.c(ez2Var.getContext(), hr3Var);
            return;
        }
        h74 a3 = mzb.a();
        if (a3.c >= 4294967296L) {
            hr3Var.f = xr2Var;
            hr3Var.c = 1;
            jt jtVar = a3.e;
            if (jtVar == null) {
                jtVar = new jt();
                a3.e = jtVar;
            }
            jtVar.addLast(hr3Var);
            return;
        }
        a3.g(true);
        try {
            t06 t06Var = (t06) ez2Var.getContext().get(cl5.c);
            if (t06Var == null || t06Var.isActive()) {
                Object obj2 = hr3Var.h;
                qz2 context = ez2Var.getContext();
                Object c = crd.c(context, obj2);
                dhc c2 = c != crd.a ? ume.c(ez2Var, context, c) : null;
                try {
                    ez2Var.resumeWith(obj);
                } finally {
                    if (c2 == null || c2.S()) {
                        crd.a(context, c);
                    }
                }
            } else {
                hr3Var.resumeWith(w6f.a(t06Var.getCancellationException()));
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
