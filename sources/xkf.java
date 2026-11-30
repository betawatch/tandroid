// default package

import java.security.AccessController;
import java.security.PrivilegedActionException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class xkf extends odf {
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
                unsafe = (Unsafe) AccessController.doPrivileged(new r2((byte) 6));
            }
            try {
                c = unsafe.objectFieldOffset(alf.class.getDeclaredField("c"));
                b = unsafe.objectFieldOffset(alf.class.getDeclaredField("b"));
                d = unsafe.objectFieldOffset(alf.class.getDeclaredField("a"));
                e = unsafe.objectFieldOffset(ykf.class.getDeclaredField("a"));
                f = unsafe.objectFieldOffset(ykf.class.getDeclaredField("b"));
                a = unsafe;
            } catch (NoSuchFieldException e2) {
                llb.h(e2);
            } catch (RuntimeException e3) {
                throw e3;
            }
        } catch (PrivilegedActionException e4) {
            fhc.g("Could not initialize intrinsics", e4.getCause());
        }
    }

    @Override // odf
    public final ukf a(alf alfVar) {
        ukf ukfVar;
        ukf ukfVar2 = ukf.d;
        do {
            ukfVar = alfVar.b;
            if (ukfVar2 == ukfVar) {
                break;
            }
        } while (!e(alfVar, ukfVar, ukfVar2));
        return ukfVar;
    }

    @Override // odf
    public final ykf b(alf alfVar) {
        ykf ykfVar;
        ykf ykfVar2 = ykf.c;
        do {
            ykfVar = alfVar.c;
            if (ykfVar2 == ykfVar) {
                break;
            }
        } while (!g(alfVar, ykfVar, ykfVar2));
        return ykfVar;
    }

    @Override // odf
    public final void c(ykf ykfVar, ykf ykfVar2) {
        a.putObject(ykfVar, f, ykfVar2);
    }

    @Override // odf
    public final void d(ykf ykfVar, Thread thread) {
        a.putObject(ykfVar, e, thread);
    }

    @Override // odf
    public final boolean e(alf alfVar, ukf ukfVar, ukf ukfVar2) {
        return sdf.a(a, alfVar, b, ukfVar, ukfVar2);
    }

    @Override // odf
    public final boolean f(alf alfVar, Object obj, Object obj2) {
        return sdf.a(a, alfVar, d, obj, obj2);
    }

    @Override // odf
    public final boolean g(alf alfVar, ykf ykfVar, ykf ykfVar2) {
        return sdf.a(a, alfVar, c, ykfVar, ykfVar2);
    }
}
