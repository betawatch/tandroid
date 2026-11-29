// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class vxd {
    public static cf3 a(az2 az2Var, kt4 kt4Var) {
        cf3 cf3Var = new cf3(wge.b(az2Var, z34.a), true);
        cf3Var.R(dz2.a, cf3Var, kt4Var);
        return cf3Var;
    }

    public static pta b(az2 az2Var, kt4 kt4Var) {
        pta ptaVar = new pta(wge.b(az2Var, z34.a), true);
        ptaVar.R(dz2.a, ptaVar, kt4Var);
        return ptaVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object c(sy2 sy2Var, kt4 kt4Var, fy2 fy2Var) {
        Unsafe unsafe;
        long j;
        sy2 context = fy2Var.getContext();
        sy2 plus = !((Boolean) sy2Var.fold(Boolean.FALSE, new eo2((byte) 2))).booleanValue() ? context.plus(sy2Var) : wge.a(context, sy2Var, false);
        qte.a(plus);
        if (plus == context) {
            cx9 cx9Var = new cx9(fy2Var, plus);
            return j5f.a(cx9Var, cx9Var, kt4Var);
        }
        yk2 yk2Var = yk2.b;
        if (pt5.a(plus.get(yk2Var), context.get(yk2Var))) {
            acc accVar = new acc(fy2Var, plus);
            sy2 sy2Var2 = accVar.d;
            Object c = lld.c(sy2Var2, null);
            try {
                return j5f.a(accVar, accVar, kt4Var);
            } finally {
                lld.a(sy2Var2, c);
            }
        }
        gq3 gq3Var = new gq3(fy2Var, plus);
        try {
            tac.c(hte.a(((qg0) kt4Var).create(gq3Var, gq3Var)), icc.a);
            do {
                unsafe = fy.a;
                j = gq3.f;
                int intVolatile = unsafe.getIntVolatile(gq3Var, j);
                if (intVolatile != 0) {
                    if (intVolatile != 2) {
                        okb.g("Already suspended");
                        return null;
                    }
                    Object a = mid.a(gq3Var.v());
                    if (a instanceof er2) {
                        throw ((er2) a).a;
                    }
                    return a;
                }
            } while (!unsafe.compareAndSwapInt(gq3Var, j, 0, 1));
            return bz2.a;
        } catch (Throwable th) {
            gq3Var.resumeWith(new ah9(th));
            throw th;
        }
    }
}
