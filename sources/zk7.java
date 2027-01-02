// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class zk7 extends t3a implements xk7 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater h = AtomicReferenceFieldUpdater.newUpdater(zk7.class, Object.class, "owner$volatile");
    public static final /* synthetic */ long i = iy.a.objectFieldOffset(zk7.class.getDeclaredField("owner$volatile"));
    private volatile /* synthetic */ Object owner$volatile = oog.c;

    public final boolean c() {
        return Math.max(iy.a.getIntVolatile(this, t3a.e), 0) == 0;
    }

    public final Object d(iw2 iw2Var) {
        boolean e = e();
        egf egfVar = egf.a;
        if (!e) {
            rb1 a = w6h.a(f1i.a(iw2Var));
            try {
                a(new yk7(this, a));
                Object q = a.q();
                dx2 dx2Var = dx2.a;
                if (q != dx2Var) {
                    q = egfVar;
                }
                if (q == dx2Var) {
                    return q;
                }
            } catch (Throwable th) {
                a.z();
                throw th;
            }
        }
        return egfVar;
    }

    public final boolean e() {
        zk7 zk7Var;
        while (true) {
            Unsafe unsafe = iy.a;
            long j = t3a.e;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile > 1) {
                while (true) {
                    Unsafe unsafe2 = iy.a;
                    long j2 = t3a.e;
                    int intVolatile2 = unsafe2.getIntVolatile(this, j2);
                    if (intVolatile2 <= 1) {
                        zk7Var = this;
                        break;
                    }
                    zk7 zk7Var2 = this;
                    zk7Var = zk7Var2;
                    if (!unsafe2.compareAndSwapInt(zk7Var2, j2, intVolatile2, 1)) {
                        this = zk7Var;
                    }
                }
            } else {
                zk7Var = this;
                if (intVolatile <= 0) {
                    return false;
                }
                if (unsafe.compareAndSwapInt(zk7Var, j, intVolatile, intVolatile - 1)) {
                    unsafe.putObjectVolatile(zk7Var, i, (Object) null);
                    return true;
                }
            }
            this = zk7Var;
        }
    }

    public final void f(Object obj) {
        while (this.c()) {
            Unsafe unsafe = iy.a;
            long j = i;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            za4 za4Var = oog.c;
            if (objectVolatile != za4Var) {
                if (objectVolatile != obj && obj != null) {
                    throw new IllegalStateException(("This mutex is locked by " + objectVolatile + ", but " + obj + " is expected").toString());
                }
                while (true) {
                    Unsafe unsafe2 = iy.a;
                    zk7 zk7Var = this;
                    if (unsafe2.compareAndSwapObject(zk7Var, i, objectVolatile, za4Var)) {
                        zk7Var.b();
                        return;
                    } else {
                        if (unsafe2.getObjectVolatile(zk7Var, j) != objectVolatile) {
                            this = zk7Var;
                            break;
                        }
                        this = zk7Var;
                    }
                }
            }
        }
        fce.b("This mutex is not locked");
    }

    public final String toString() {
        return "Mutex@" + s83.a(this) + "[isLocked=" + c() + ",owner=" + iy.a.getObjectVolatile(this, i) + ']';
    }
}
