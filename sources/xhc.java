// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class xhc {
    public static final zk9 a = new zk9("UNDEFINED", (byte) 1);
    public static final zk9 b = new zk9("REUSABLE_CLAIMED", (byte) 1);

    public static void a(int i, Object obj) {
        if (obj == null || b(i, obj)) {
            return;
        }
        ClassCastException classCastException = new ClassCastException(jo4.x(obj.getClass().getName(), " cannot be cast to ", qs9.j(i, "kotlin.jvm.functions.Function")));
        ey5.d(classCastException, xhc.class.getName());
        throw classCastException;
    }

    public static boolean b(int i, Object obj) {
        if (obj instanceof iw4) {
            if ((obj instanceof rw4 ? ((rw4) obj).getArity() : obj instanceof rv4 ? 0 : obj instanceof tv4 ? 1 : obj instanceof hw4 ? 2 : obj instanceof jw4 ? 3 : -1) == i) {
                return true;
            }
        }
        return false;
    }

    public static final void c(qz2 qz2Var, Object obj) {
        if (!(qz2Var instanceof yr3)) {
            qz2Var.resumeWith(obj);
            return;
        }
        yr3 yr3Var = (yr3) qz2Var;
        g03 g03Var = yr3Var.d;
        rz2 rz2Var = yr3Var.e;
        Throwable a2 = dn9.a(obj);
        Object js2Var = a2 == null ? obj : new js2(a2, false);
        if (g03Var.d(rz2Var.getContext())) {
            yr3Var.f = js2Var;
            yr3Var.c = 1;
            g03Var.c(rz2Var.getContext(), yr3Var);
            return;
        }
        y74 a3 = m1c.a();
        if (a3.c >= 4294967296L) {
            yr3Var.f = js2Var;
            yr3Var.c = 1;
            kt ktVar = a3.e;
            if (ktVar == null) {
                ktVar = new kt();
                a3.e = ktVar;
            }
            ktVar.addLast(yr3Var);
            return;
        }
        a3.g(true);
        try {
            s16 s16Var = (s16) rz2Var.getContext().get(am5.c);
            if (s16Var == null || s16Var.isActive()) {
                Object obj2 = yr3Var.h;
                d03 context = rz2Var.getContext();
                Object c = gtd.c(context, obj2);
                fjc c2 = c != gtd.a ? fpe.c(rz2Var, context, c) : null;
                try {
                    rz2Var.resumeWith(obj);
                } finally {
                    if (c2 == null || c2.S()) {
                        gtd.a(context, c);
                    }
                }
            } else {
                yr3Var.resumeWith(c9f.a(s16Var.getCancellationException()));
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
