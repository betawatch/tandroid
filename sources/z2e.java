// default package

import java.security.AccessController;
import java.security.PrivilegedActionException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class z2e extends ikf {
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
                unsafe = (Unsafe) AccessController.doPrivileged(new r2((byte) 2));
            }
            try {
                c = unsafe.objectFieldOffset(g3e.class.getDeclaredField("c"));
                b = unsafe.objectFieldOffset(g3e.class.getDeclaredField("b"));
                d = unsafe.objectFieldOffset(g3e.class.getDeclaredField("a"));
                e = unsafe.objectFieldOffset(a3e.class.getDeclaredField("a"));
                f = unsafe.objectFieldOffset(a3e.class.getDeclaredField("b"));
                a = unsafe;
            } catch (NoSuchFieldException e2) {
                cub.c(e2);
            }
        } catch (PrivilegedActionException e3) {
            gic.h("Could not initialize intrinsics", e3.getCause());
        }
    }

    @Override // ikf
    public final s2e a(w7e w7eVar) {
        s2e s2eVar;
        s2e s2eVar2 = s2e.d;
        do {
            s2eVar = w7eVar.b;
            if (s2eVar2 == s2eVar) {
                break;
            }
        } while (!e(w7eVar, s2eVar, s2eVar2));
        return s2eVar;
    }

    @Override // ikf
    public final a3e b(w7e w7eVar) {
        a3e a3eVar;
        a3e a3eVar2 = a3e.c;
        do {
            a3eVar = w7eVar.c;
            if (a3eVar2 == a3eVar) {
                break;
            }
        } while (!g(w7eVar, a3eVar, a3eVar2));
        return a3eVar;
    }

    @Override // ikf
    public final void c(a3e a3eVar, a3e a3eVar2) {
        a.putObject(a3eVar, f, a3eVar2);
    }

    @Override // ikf
    public final void d(a3e a3eVar, Thread thread) {
        a.putObject(a3eVar, e, thread);
    }

    @Override // ikf
    public final boolean e(w7e w7eVar, s2e s2eVar, s2e s2eVar2) {
        return kkf.a(a, w7eVar, b, s2eVar, s2eVar2);
    }

    @Override // ikf
    public final boolean f(g3e g3eVar, Object obj, Object obj2) {
        return kkf.a(a, g3eVar, d, obj, obj2);
    }

    @Override // ikf
    public final boolean g(g3e g3eVar, a3e a3eVar, a3e a3eVar2) {
        return kkf.a(a, g3eVar, c, a3eVar, a3eVar2);
    }
}
