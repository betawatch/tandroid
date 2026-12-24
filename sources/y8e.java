// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class y8e {
    public static lg3 a(i03 i03Var, ow4 ow4Var) {
        lg3 lg3Var = new lg3(ese.b(i03Var, t54.a), true);
        lg3Var.R(l03.a, lg3Var, ow4Var);
        return lg3Var;
    }

    public static i2b b(i03 i03Var, ow4 ow4Var) {
        i2b i2bVar = new i2b(ese.b(i03Var, t54.a), true);
        i2bVar.R(l03.a, i2bVar, ow4Var);
        return i2bVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object c(a03 a03Var, ow4 ow4Var, nz2 nz2Var) {
        Unsafe unsafe;
        long j;
        a03 context = nz2Var.getContext();
        a03 plus = !((Boolean) a03Var.fold(Boolean.FALSE, new hp2((byte) 2))).booleanValue() ? context.plus(a03Var) : ese.a(context, a03Var, false);
        x4f.a(plus);
        if (plus == context) {
            d5a d5aVar = new d5a(nz2Var, plus);
            return tgf.a(d5aVar, d5aVar, ow4Var);
        }
        bm2 bm2Var = bm2.b;
        if (ry5.a(plus.get(bm2Var), context.get(bm2Var))) {
            vlc vlcVar = new vlc(nz2Var, plus);
            a03 a03Var2 = vlcVar.d;
            Object c = qwd.c(a03Var2, null);
            try {
                return tgf.a(vlcVar, vlcVar, ow4Var);
            } finally {
                qwd.a(a03Var2, c);
            }
        }
        cs3 cs3Var = new cs3(nz2Var, plus);
        try {
            k88.b(l4f.a(((yg0) ow4Var).create(cs3Var, cs3Var)), emc.a);
            do {
                unsafe = cy.a;
                j = cs3.f;
                int intVolatile = unsafe.getIntVolatile(cs3Var, j);
                if (intVolatile != 0) {
                    if (intVolatile != 2) {
                        cub.b("Already suspended");
                        return null;
                    }
                    Object a = ltd.a(cs3Var.v());
                    if (a instanceof hs2) {
                        throw ((hs2) a).a;
                    }
                    return a;
                }
            } while (!unsafe.compareAndSwapInt(cs3Var, j, 0, 1));
            return j03.a;
        } catch (Throwable th) {
            cs3Var.resumeWith(new ap9(th));
            throw th;
        }
    }
}
