// default package

import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class yie {
    public static Object a(q15 q15Var) {
        Thread currentThread = Thread.currentThread();
        bs5 bs5Var = bs5.a;
        bc4 a = vbc.a();
        k23 a2 = z2f.a(v94.a, a, true);
        mi3 mi3Var = xv3.a;
        if (a2 != mi3Var && a2.get(bs5Var) == null) {
            a2 = a2.plus(mi3Var);
        }
        qn0 qn0Var = new qn0(a2, currentThread, a);
        qn0Var.R(v23.a, qn0Var, q15Var);
        bc4 bc4Var = qn0Var.f;
        if (bc4Var != null) {
            int i = bc4.f;
            bc4Var.j(false);
        }
        while (!Thread.interrupted()) {
            try {
                long l = bc4Var != null ? bc4Var.l() : Long.MAX_VALUE;
                if (!(qn0Var.v() instanceof v16)) {
                    Object a3 = e3e.a(qn0Var.v());
                    ru2 ru2Var = a3 instanceof ru2 ? (ru2) a3 : null;
                    if (ru2Var == null) {
                        return a3;
                    }
                    throw ru2Var.a;
                }
                LockSupport.parkNanos(qn0Var, l);
            } finally {
                if (bc4Var != null) {
                    int i2 = bc4.f;
                    bc4Var.i(false);
                }
            }
        }
        InterruptedException interruptedException = new InterruptedException();
        qn0Var.i(interruptedException);
        throw interruptedException;
    }
}
