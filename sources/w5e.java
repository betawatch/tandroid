// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class w5e {
    public static og3 a(l03 l03Var, jw4 jw4Var) {
        og3 og3Var = new og3(hpe.b(l03Var, v54.a), true);
        og3Var.R(o03.a, og3Var, jw4Var);
        return og3Var;
    }

    public static o0b b(l03 l03Var, jw4 jw4Var) {
        o0b o0bVar = new o0b(hpe.b(l03Var, v54.a), true);
        o0bVar.R(o03.a, o0bVar, jw4Var);
        return o0bVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object c(d03 d03Var, jw4 jw4Var, qz2 qz2Var) {
        Unsafe unsafe;
        long j;
        d03 context = qz2Var.getContext();
        d03 plus = !((Boolean) d03Var.fold(Boolean.FALSE, new jp2((byte) 2))).booleanValue() ? context.plus(d03Var) : hpe.a(context, d03Var, false);
        w1f.a(plus);
        if (plus == context) {
            j3a j3aVar = new j3a(qz2Var, plus);
            return pdf.a(j3aVar, j3aVar, jw4Var);
        }
        bm2 bm2Var = bm2.b;
        if (gy5.a(plus.get(bm2Var), context.get(bm2Var))) {
            hjc hjcVar = new hjc(qz2Var, plus);
            d03 d03Var2 = hjcVar.d;
            Object c = itd.c(d03Var2, null);
            try {
                return pdf.a(hjcVar, hjcVar, jw4Var);
            } finally {
                itd.a(d03Var2, c);
            }
        }
        zr3 zr3Var = new zr3(qz2Var, plus);
        try {
            zhc.c(h1f.a(((yg0) jw4Var).create(zr3Var, zr3Var)), qjc.a);
            do {
                unsafe = cy.a;
                j = zr3.f;
                int intVolatile = unsafe.getIntVolatile(zr3Var, j);
                if (intVolatile != 0) {
                    if (intVolatile != 2) {
                        vrb.b("Already suspended");
                        return null;
                    }
                    Object a = iqd.a(zr3Var.v());
                    if (a instanceof js2) {
                        throw ((js2) a).a;
                    }
                    return a;
                }
            } while (!unsafe.compareAndSwapInt(zr3Var, j, 0, 1));
            return m03.a;
        } catch (Throwable th) {
            zr3Var.resumeWith(new dn9(th));
            throw th;
        }
    }
}
