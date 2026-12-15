// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class vhc {
    public static final yk9 a = new yk9("UNDEFINED", (byte) 1);
    public static final yk9 b = new yk9("REUSABLE_CLAIMED", (byte) 1);

    public static void a(int i, Object obj) {
        if (obj == null || b(i, obj)) {
            return;
        }
        ClassCastException classCastException = new ClassCastException(io4.x(obj.getClass().getName(), " cannot be cast to ", ps9.j(i, "kotlin.jvm.functions.Function")));
        dy5.d(classCastException, vhc.class.getName());
        throw classCastException;
    }

    public static boolean b(int i, Object obj) {
        if (obj instanceof hw4) {
            if ((obj instanceof qw4 ? ((qw4) obj).getArity() : obj instanceof qv4 ? 0 : obj instanceof sv4 ? 1 : obj instanceof gw4 ? 2 : obj instanceof iw4 ? 3 : -1) == i) {
                return true;
            }
        }
        return false;
    }

    public static final void c(qz2 qz2Var, Object obj) {
        if (!(qz2Var instanceof xr3)) {
            qz2Var.resumeWith(obj);
            return;
        }
        xr3 xr3Var = (xr3) qz2Var;
        g03 g03Var = xr3Var.d;
        rz2 rz2Var = xr3Var.e;
        Throwable a2 = cn9.a(obj);
        Object js2Var = a2 == null ? obj : new js2(a2, false);
        if (g03Var.d(rz2Var.getContext())) {
            xr3Var.f = js2Var;
            xr3Var.c = 1;
            g03Var.c(rz2Var.getContext(), xr3Var);
            return;
        }
        x74 a3 = k1c.a();
        if (a3.c >= 4294967296L) {
            xr3Var.f = js2Var;
            xr3Var.c = 1;
            kt ktVar = a3.e;
            if (ktVar == null) {
                ktVar = new kt();
                a3.e = ktVar;
            }
            ktVar.addLast(xr3Var);
            return;
        }
        a3.g(true);
        try {
            r16 r16Var = (r16) rz2Var.getContext().get(zl5.c);
            if (r16Var == null || r16Var.isActive()) {
                Object obj2 = xr3Var.h;
                d03 context = rz2Var.getContext();
                Object c = etd.c(context, obj2);
                djc c2 = c != etd.a ? dpe.c(rz2Var, context, c) : null;
                try {
                    rz2Var.resumeWith(obj);
                } finally {
                    if (c2 == null || c2.S()) {
                        etd.a(context, c);
                    }
                }
            } else {
                xr3Var.resumeWith(a9f.a(r16Var.getCancellationException()));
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
