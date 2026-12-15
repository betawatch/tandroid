// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class zhc {
    public static final bl9 a = new bl9("UNDEFINED", (byte) 1);
    public static final bl9 b = new bl9("REUSABLE_CLAIMED", (byte) 1);

    public static void a(int i, Object obj) {
        if (obj == null || b(i, obj)) {
            return;
        }
        ClassCastException classCastException = new ClassCastException(jo4.x(obj.getClass().getName(), " cannot be cast to ", ss9.j(i, "kotlin.jvm.functions.Function")));
        gy5.d(classCastException, zhc.class.getName());
        throw classCastException;
    }

    public static boolean b(int i, Object obj) {
        if (obj instanceof kw4) {
            if ((obj instanceof tw4 ? ((tw4) obj).getArity() : obj instanceof tv4 ? 0 : obj instanceof vv4 ? 1 : obj instanceof jw4 ? 2 : obj instanceof lw4 ? 3 : -1) == i) {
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
        Throwable a2 = fn9.a(obj);
        Object js2Var = a2 == null ? obj : new js2(a2, false);
        if (g03Var.d(rz2Var.getContext())) {
            yr3Var.f = js2Var;
            yr3Var.c = 1;
            g03Var.c(rz2Var.getContext(), yr3Var);
            return;
        }
        y74 a3 = o1c.a();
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
            u16 u16Var = (u16) rz2Var.getContext().get(cm5.c);
            if (u16Var == null || u16Var.isActive()) {
                Object obj2 = yr3Var.h;
                d03 context = rz2Var.getContext();
                Object c = itd.c(context, obj2);
                hjc c2 = c != itd.a ? hpe.c(rz2Var, context, c) : null;
                try {
                    rz2Var.resumeWith(obj);
                } finally {
                    if (c2 == null || c2.S()) {
                        itd.a(context, c);
                    }
                }
            } else {
                yr3Var.resumeWith(e9f.a(u16Var.getCancellationException()));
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
