// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class w4h {
    public static nf3 a(cy2 cy2Var, vu4 vu4Var) {
        nf3 nf3Var = new nf3(sqh.b(cy2Var, c44.a), true);
        nf3Var.R(fy2.a, nf3Var, vu4Var);
        return nf3Var;
    }

    public static xta b(cy2 cy2Var, vu4 vu4Var) {
        xta xtaVar = new xta(sqh.b(cy2Var, c44.a), true);
        xtaVar.R(fy2.a, xtaVar, vu4Var);
        return xtaVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object c(ux2 ux2Var, vu4 vu4Var, hx2 hx2Var) {
        Unsafe unsafe;
        long j;
        ux2 context = hx2Var.getContext();
        ux2 plus = !((Boolean) ux2Var.fold(Boolean.FALSE, new gn2((byte) 2))).booleanValue() ? context.plus(ux2Var) : sqh.a(context, ux2Var, false);
        s1i.a(plus);
        if (plus == context) {
            ky9 ky9Var = new ky9(hx2Var, plus);
            return bei.a(ky9Var, ky9Var, vu4Var);
        }
        bj5 bj5Var = bj5.b;
        if (lv5.a(plus.get(bj5Var), context.get(bj5Var))) {
            wff wffVar = new wff(hx2Var, plus);
            ux2 ux2Var2 = wffVar.d;
            Object c = hrg.c(ux2Var2, null);
            try {
                return bei.a(wffVar, wffVar, vu4Var);
            } finally {
                hrg.a(ux2Var2, c);
            }
        }
        zq3 zq3Var = new zq3(hx2Var, plus);
        try {
            pef.c(c1i.a(((ih0) vu4Var).create(zq3Var, zq3Var)), fgf.a);
            do {
                unsafe = jy.a;
                j = zq3.f;
                int intVolatile = unsafe.getIntVolatile(zq3Var, j);
                if (intVolatile != 0) {
                    if (intVolatile != 2) {
                        une.b("Already suspended");
                        return null;
                    }
                    Object a = hog.a(zq3Var.v());
                    if (a instanceof fq2) {
                        throw ((fq2) a).a;
                    }
                    return a;
                }
            } while (!unsafe.compareAndSwapInt(zq3Var, j, 0, 1));
            return dy2.a;
        } catch (Throwable th) {
            zq3Var.resumeWith(new oi9(th));
            throw th;
        }
    }
}
