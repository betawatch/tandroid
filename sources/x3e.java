// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class x3e {
    public static cg3 a(b03 b03Var, tv4 tv4Var) {
        cg3 cg3Var = new cg3(cne.b(b03Var, g54.a), true);
        cg3Var.R(e03.a, cg3Var, tv4Var);
        return cg3Var;
    }

    public static eza b(b03 b03Var, tv4 tv4Var) {
        eza ezaVar = new eza(cne.b(b03Var, g54.a), true);
        ezaVar.R(e03.a, ezaVar, tv4Var);
        return ezaVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object c(tz2 tz2Var, tv4 tv4Var, gz2 gz2Var) {
        Unsafe unsafe;
        long j;
        tz2 context = gz2Var.getContext();
        tz2 plus = !((Boolean) tz2Var.fold(Boolean.FALSE, new xo2((byte) 2))).booleanValue() ? context.plus(tz2Var) : cne.a(context, tz2Var, false);
        wze.a(plus);
        if (plus == context) {
            g2a g2aVar = new g2a(gz2Var, plus);
            return qbf.a(g2aVar, g2aVar, tv4Var);
        }
        pl2 pl2Var = pl2.b;
        if (hx5.a(plus.get(pl2Var), context.get(pl2Var))) {
            ohc ohcVar = new ohc(gz2Var, plus);
            tz2 tz2Var2 = ohcVar.d;
            Object c = jrd.c(tz2Var2, null);
            try {
                return qbf.a(ohcVar, ohcVar, tv4Var);
            } finally {
                jrd.a(tz2Var2, c);
            }
        }
        jr3 jr3Var = new jr3(gz2Var, plus);
        try {
            hgc.c(ize.a(((yg0) tv4Var).create(jr3Var, jr3Var)), whc.a);
            do {
                unsafe = cy.a;
                j = jr3.f;
                int intVolatile = unsafe.getIntVolatile(jr3Var, j);
                if (intVolatile != 0) {
                    if (intVolatile != 2) {
                        bqb.d("Already suspended");
                        return null;
                    }
                    Object a = jod.a(jr3Var.v());
                    if (a instanceof yr2) {
                        throw ((yr2) a).a;
                    }
                    return a;
                }
            } while (!unsafe.compareAndSwapInt(jr3Var, j, 0, 1));
            return c03.a;
        } catch (Throwable th) {
            jr3Var.resumeWith(new cm9(th));
            throw th;
        }
    }
}
