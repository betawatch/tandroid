// default package

import java.security.AccessController;
import java.security.PrivilegedActionException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class vlh extends wgh {
    public static final Unsafe a;
    public static final long b;
    public static final long c;
    public static final long d;
    public static final long e;
    public static final long f;

    static {
        Unsafe unsafe;
        try {
            try {
                unsafe = Unsafe.getUnsafe();
            } catch (SecurityException unused) {
                unsafe = (Unsafe) AccessController.doPrivileged(new q2((byte) 6));
            }
            try {
                c = unsafe.objectFieldOffset(ylh.class.getDeclaredField("c"));
                b = unsafe.objectFieldOffset(ylh.class.getDeclaredField("b"));
                d = unsafe.objectFieldOffset(ylh.class.getDeclaredField("a"));
                e = unsafe.objectFieldOffset(wlh.class.getDeclaredField("a"));
                f = unsafe.objectFieldOffset(wlh.class.getDeclaredField("b"));
                a = unsafe;
            } catch (NoSuchFieldException e2) {
                mvd.j(e2);
            } catch (RuntimeException e3) {
                throw e3;
            }
        } catch (PrivilegedActionException e4) {
            mvd.h("Could not initialize intrinsics", e4.getCause());
        }
    }

    @Override // wgh
    public final slh a(ylh ylhVar) {
        slh slhVar;
        slh slhVar2 = slh.d;
        do {
            slhVar = ylhVar.b;
            if (slhVar2 == slhVar) {
                break;
            }
        } while (!e(ylhVar, slhVar, slhVar2));
        return slhVar;
    }

    @Override // wgh
    public final wlh b(ylh ylhVar) {
        wlh wlhVar;
        wlh wlhVar2 = wlh.c;
        do {
            wlhVar = ylhVar.c;
            if (wlhVar2 == wlhVar) {
                break;
            }
        } while (!g(ylhVar, wlhVar, wlhVar2));
        return wlhVar;
    }

    @Override // wgh
    public final void c(wlh wlhVar, wlh wlhVar2) {
        a.putObject(wlhVar, f, wlhVar2);
    }

    @Override // wgh
    public final void d(wlh wlhVar, Thread thread) {
        a.putObject(wlhVar, e, thread);
    }

    @Override // wgh
    public final boolean e(ylh ylhVar, slh slhVar, slh slhVar2) {
        return ygh.a(a, ylhVar, b, slhVar, slhVar2);
    }

    @Override // wgh
    public final boolean f(ylh ylhVar, Object obj, Object obj2) {
        return ygh.a(a, ylhVar, d, obj, obj2);
    }

    @Override // wgh
    public final boolean g(ylh ylhVar, wlh wlhVar, wlh wlhVar2) {
        return ygh.a(a, ylhVar, c, wlhVar, wlhVar2);
    }
}
