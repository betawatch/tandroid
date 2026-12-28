// default package

import java.security.AccessController;
import java.security.PrivilegedActionException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class zlg extends i4i {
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
                unsafe = (Unsafe) AccessController.doPrivileged(new q2((byte) 2));
            }
            try {
                c = unsafe.objectFieldOffset(gmg.class.getDeclaredField("c"));
                b = unsafe.objectFieldOffset(gmg.class.getDeclaredField("b"));
                d = unsafe.objectFieldOffset(gmg.class.getDeclaredField("a"));
                e = unsafe.objectFieldOffset(amg.class.getDeclaredField("a"));
                f = unsafe.objectFieldOffset(amg.class.getDeclaredField("b"));
                a = unsafe;
            } catch (NoSuchFieldException e2) {
                wte.l(e2);
            }
        } catch (PrivilegedActionException e3) {
            wte.i("Could not initialize intrinsics", e3.getCause());
        }
    }

    @Override // i4i
    public final slg a(wqg wqgVar) {
        slg slgVar;
        slg slgVar2 = slg.d;
        do {
            slgVar = wqgVar.b;
            if (slgVar2 == slgVar) {
                break;
            }
        } while (!e(wqgVar, slgVar, slgVar2));
        return slgVar;
    }

    @Override // i4i
    public final amg b(wqg wqgVar) {
        amg amgVar;
        amg amgVar2 = amg.c;
        do {
            amgVar = wqgVar.c;
            if (amgVar2 == amgVar) {
                break;
            }
        } while (!g(wqgVar, amgVar, amgVar2));
        return amgVar;
    }

    @Override // i4i
    public final void c(amg amgVar, amg amgVar2) {
        a.putObject(amgVar, f, amgVar2);
    }

    @Override // i4i
    public final void d(amg amgVar, Thread thread) {
        a.putObject(amgVar, e, thread);
    }

    @Override // i4i
    public final boolean e(wqg wqgVar, slg slgVar, slg slgVar2) {
        return m4i.a(a, wqgVar, b, slgVar, slgVar2);
    }

    @Override // i4i
    public final boolean f(gmg gmgVar, Object obj, Object obj2) {
        return m4i.a(a, gmgVar, d, obj, obj2);
    }

    @Override // i4i
    public final boolean g(gmg gmgVar, amg amgVar, amg amgVar2) {
        return m4i.a(a, gmgVar, c, amgVar, amgVar2);
    }
}
