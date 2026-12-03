// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public class yh6 {
    public static final /* synthetic */ long a = rx.a.objectFieldOffset(yh6.class.getDeclaredField("_cur$volatile"));
    private volatile /* synthetic */ Object _cur$volatile = new ai6(8, false);

    public final boolean a(Runnable runnable) {
        yh6 yh6Var;
        while (true) {
            Unsafe unsafe = rx.a;
            long j = a;
            ai6 ai6Var = (ai6) unsafe.getObjectVolatile(this, j);
            int a2 = ai6Var.a(runnable);
            if (a2 == 0) {
                return true;
            }
            if (a2 == 1) {
                ai6 c = ai6Var.c();
                while (true) {
                    Unsafe unsafe2 = rx.a;
                    yh6Var = this;
                    if (!unsafe2.compareAndSwapObject(yh6Var, a, ai6Var, c) && unsafe2.getObjectVolatile(yh6Var, j) == ai6Var) {
                        this = yh6Var;
                    }
                }
            } else {
                if (a2 == 2) {
                    return false;
                }
                yh6Var = this;
            }
            this = yh6Var;
        }
    }

    public final void b() {
        yh6 yh6Var;
        while (true) {
            Unsafe unsafe = rx.a;
            long j = a;
            ai6 ai6Var = (ai6) unsafe.getObjectVolatile(this, j);
            if (ai6Var.b()) {
                return;
            }
            ai6 c = ai6Var.c();
            while (true) {
                yh6Var = this;
                if (!rx.a.compareAndSwapObject(yh6Var, a, ai6Var, c) && rx.a.getObjectVolatile(yh6Var, j) == ai6Var) {
                    this = yh6Var;
                }
            }
            this = yh6Var;
        }
    }

    public final int c() {
        ai6 ai6Var = (ai6) rx.a.getObjectVolatile(this, a);
        ai6Var.getClass();
        long longVolatile = rx.a.getLongVolatile(ai6Var, ai6.g);
        return (((int) ((longVolatile & 1152921503533105152L) >> 30)) - ((int) (1073741823 & longVolatile))) & 1073741823;
    }

    public final Object d() {
        yh6 yh6Var;
        while (true) {
            Unsafe unsafe = rx.a;
            long j = a;
            ai6 ai6Var = (ai6) unsafe.getObjectVolatile(this, j);
            Object d = ai6Var.d();
            if (d != ai6.e) {
                return d;
            }
            ai6 c = ai6Var.c();
            while (true) {
                yh6Var = this;
                if (!rx.a.compareAndSwapObject(yh6Var, a, ai6Var, c) && rx.a.getObjectVolatile(yh6Var, j) == ai6Var) {
                    this = yh6Var;
                }
            }
            this = yh6Var;
        }
    }
}
