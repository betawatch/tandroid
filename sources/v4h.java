// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class v4h {
    public static je3 a(cx2 cx2Var, bt4 bt4Var) {
        je3 je3Var = new je3(oqh.b(cx2Var, j24.a), true);
        je3Var.R(fx2.a, je3Var, bt4Var);
        return je3Var;
    }

    public static bpa b(cx2 cx2Var, bt4 bt4Var) {
        bpa bpaVar = new bpa(oqh.b(cx2Var, j24.a), true);
        bpaVar.R(fx2.a, bpaVar, bt4Var);
        return bpaVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object c(uw2 uw2Var, bt4 bt4Var, iw2 iw2Var) {
        Unsafe unsafe;
        long j;
        uw2 context = iw2Var.getContext();
        uw2 plus = !((Boolean) uw2Var.fold(Boolean.FALSE, new km2((byte) 2))).booleanValue() ? context.plus(uw2Var) : oqh.a(context, uw2Var, false);
        r1i.a(plus);
        if (plus == context) {
            cu9 cu9Var = new cu9(iw2Var, plus);
            return uei.a(cu9Var, cu9Var, bt4Var);
        }
        fh5 fh5Var = fh5.b;
        if (mt5.a(plus.get(fh5Var), context.get(fh5Var))) {
            vff vffVar = new vff(iw2Var, plus);
            uw2 uw2Var2 = vffVar.d;
            Object c = arg.c(uw2Var2, null);
            try {
                return uei.a(vffVar, vffVar, bt4Var);
            } finally {
                arg.a(uw2Var2, c);
            }
        }
        qp3 qp3Var = new qp3(iw2Var, plus);
        try {
            p18.b(f1i.a(((hh0) bt4Var).create(qp3Var, qp3Var)), egf.a);
            do {
                unsafe = iy.a;
                j = qp3.f;
                int intVolatile = unsafe.getIntVolatile(qp3Var, j);
                if (intVolatile != 0) {
                    if (intVolatile != 2) {
                        fce.b("Already suspended");
                        return null;
                    }
                    Object a = yng.a(qp3Var.v());
                    if (a instanceof jp2) {
                        throw ((jp2) a).a;
                    }
                    return a;
                }
            } while (!unsafe.compareAndSwapInt(qp3Var, j, 0, 1));
            return dx2.a;
        } catch (Throwable th) {
            qp3Var.resumeWith(new te9(th));
            throw th;
        }
    }
}
