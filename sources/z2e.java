// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class z2e {
    public static sf3 a(rz2 rz2Var, jv4 jv4Var) {
        sf3 sf3Var = new sf3(dme.b(rz2Var, y44.a), true);
        sf3Var.R(uz2.a, sf3Var, jv4Var);
        return sf3Var;
    }

    public static zxa b(rz2 rz2Var, jv4 jv4Var) {
        zxa zxaVar = new zxa(dme.b(rz2Var, y44.a), true);
        zxaVar.R(uz2.a, zxaVar, jv4Var);
        return zxaVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object c(jz2 jz2Var, jv4 jv4Var, wy2 wy2Var) {
        Unsafe unsafe;
        long j;
        jz2 context = wy2Var.getContext();
        jz2 plus = !((Boolean) jz2Var.fold(Boolean.FALSE, new oo2((byte) 2))).booleanValue() ? context.plus(jz2Var) : dme.a(context, jz2Var, false);
        tye.a(plus);
        if (plus == context) {
            a1a a1aVar = new a1a(wy2Var, plus);
            return oaf.a(a1aVar, a1aVar, jv4Var);
        }
        gl2 gl2Var = gl2.b;
        if (yv5.a(plus.get(gl2Var), context.get(gl2Var))) {
            ngc ngcVar = new ngc(wy2Var, plus);
            jz2 jz2Var2 = ngcVar.d;
            Object c = mqd.c(jz2Var2, null);
            try {
                return oaf.a(ngcVar, ngcVar, jv4Var);
            } finally {
                mqd.a(jz2Var2, c);
            }
        }
        br3 br3Var = new br3(wy2Var, plus);
        try {
            gfc.c(hye.a(((og0) jv4Var).create(br3Var, br3Var)), vgc.a);
            do {
                unsafe = rx.a;
                j = br3.f;
                int intVolatile = unsafe.getIntVolatile(br3Var, j);
                if (intVolatile != 0) {
                    if (intVolatile != 2) {
                        xob.c("Already suspended");
                        return null;
                    }
                    Object a = lnd.a(br3Var.v());
                    if (a instanceof pr2) {
                        throw ((pr2) a).a;
                    }
                    return a;
                }
            } while (!unsafe.compareAndSwapInt(br3Var, j, 0, 1));
            return sz2.a;
        } catch (Throwable th) {
            br3Var.resumeWith(new xk9(th));
            throw th;
        }
    }
}
