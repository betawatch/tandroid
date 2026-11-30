// default package

import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class vwd {
    public static Object a(ft4 ft4Var) {
        Thread currentThread = Thread.currentThread();
        zj2 zj2Var = zj2.b;
        i54 a = stb.a();
        vx2 a2 = d7e.a(d34.a, a, true);
        zc3 zc3Var = lp3.a;
        if (a2 != zc3Var && a2.get(zj2Var) == null) {
            a2 = a2.plus(zc3Var);
        }
        pk0 pk0Var = new pk0(a2, currentThread, a);
        pk0Var.R(gy2.a, pk0Var, ft4Var);
        i54 i54Var = pk0Var.f;
        if (i54Var != null) {
            int i = i54.f;
            i54Var.g(false);
        }
        while (!Thread.interrupted()) {
            try {
                long h = i54Var != null ? i54Var.h() : Long.MAX_VALUE;
                if (!(pk0Var.v() instanceof gq5)) {
                    Object a3 = vhd.a(pk0Var.v());
                    hq2 hq2Var = a3 instanceof hq2 ? (hq2) a3 : null;
                    if (hq2Var == null) {
                        return a3;
                    }
                    throw hq2Var.a;
                }
                LockSupport.parkNanos(pk0Var, h);
            } finally {
                if (i54Var != null) {
                    int i2 = i54.f;
                    i54Var.f(false);
                }
            }
        }
        InterruptedException interruptedException = new InterruptedException();
        pk0Var.i(interruptedException);
        throw interruptedException;
    }
}
