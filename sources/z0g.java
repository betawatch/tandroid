// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class z0g {
    public static xj3 a(j23 j23Var, j15 j15Var) {
        xj3 xj3Var = new xj3(hlg.b(j23Var, o94.a), true);
        xj3Var.R(m23.a, xj3Var, j15Var);
        return xj3Var;
    }

    public static x8b b(j23 j23Var, j15 j15Var) {
        x8b x8bVar = new x8b(hlg.b(j23Var, o94.a), true);
        x8bVar.R(m23.a, x8bVar, j15Var);
        return x8bVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object c(b23 b23Var, j15 j15Var, o13 o13Var) {
        Unsafe unsafe;
        long j;
        b23 context = o13Var.getContext();
        b23 plus = !((Boolean) b23Var.fold(Boolean.FALSE, new hr2((byte) 2))).booleanValue() ? context.plus(b23Var) : hlg.a(context, b23Var, false);
        pxg.a(plus);
        if (plus == context) {
            gba gbaVar = new gba(o13Var, plus);
            return v8h.a(gbaVar, gbaVar, j15Var);
        }
        qr5 qr5Var = qr5.a;
        if (g46.a(plus.get(qr5Var), context.get(qr5Var))) {
            wbe wbeVar = new wbe(o13Var, plus);
            b23 b23Var2 = wbeVar.d;
            Object c = bof.c(b23Var2, null);
            try {
                return v8h.a(wbeVar, wbeVar, j15Var);
            } finally {
                bof.a(b23Var2, c);
            }
        }
        ov3 ov3Var = new ov3(o13Var, plus);
        try {
            m9f.a(hwg.a(((hi0) j15Var).create(ov3Var, ov3Var)), fce.a);
            do {
                unsafe = cz.a;
                j = ov3.f;
                int intVolatile = unsafe.getIntVolatile(ov3Var, j);
                if (intVolatile != 0) {
                    if (intVolatile != 2) {
                        ujd.b("Already suspended");
                        return null;
                    }
                    Object a = blf.a(ov3Var.v());
                    if (a instanceof iu2) {
                        throw ((iu2) a).a;
                    }
                    return a;
                }
            } while (!unsafe.compareAndSwapInt(ov3Var, j, 0, 1));
            return k23.a;
        } catch (Throwable th) {
            ov3Var.resumeWith(new pu9(th));
            throw th;
        }
    }
}
