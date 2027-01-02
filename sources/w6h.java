// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class w6h {
    public static final rb1 a(iw2 iw2Var) {
        Unsafe unsafe;
        rb1 rb1Var;
        rb1 rb1Var2;
        if (!(iw2Var instanceof pp3)) {
            return new rb1(1, iw2Var);
        }
        pp3 pp3Var = (pp3) iw2Var;
        long j = pp3.n;
        loop0: while (true) {
            unsafe = iy.a;
            Object objectVolatile = unsafe.getObjectVolatile(pp3Var, j);
            rb1Var = null;
            za4 za4Var = p18.b;
            if (objectVolatile == null) {
                unsafe.putObjectVolatile(pp3Var, j, za4Var);
                rb1Var2 = null;
                break;
            }
            if (objectVolatile instanceof rb1) {
                do {
                    unsafe = iy.a;
                    if (unsafe.compareAndSwapObject(pp3Var, pp3.n, objectVolatile, za4Var)) {
                        rb1Var2 = (rb1) objectVolatile;
                        break loop0;
                    }
                } while (unsafe.getObjectVolatile(pp3Var, j) == objectVolatile);
            } else if (objectVolatile != za4Var && !(objectVolatile instanceof Throwable)) {
                g65.k(objectVolatile, "Inconsistent state ");
                return null;
            }
        }
        if (rb1Var2 != null) {
            long j2 = rb1.n;
            Object objectVolatile2 = unsafe.getObjectVolatile(rb1Var2, j2);
            if (!(objectVolatile2 instanceof hp2) || ((hp2) objectVolatile2).d == null) {
                unsafe.putIntVolatile(rb1Var2, rb1.f, 536870911);
                unsafe.putObjectVolatile(rb1Var2, j2, k9.a);
                rb1Var = rb1Var2;
            } else {
                rb1Var2.n();
            }
            if (rb1Var != null) {
                return rb1Var;
            }
        }
        return new rb1(2, iw2Var);
    }
}
