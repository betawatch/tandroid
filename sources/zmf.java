// default package

import java.security.AccessController;
import java.security.PrivilegedActionException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class zmf extends sff {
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
                c = unsafe.objectFieldOffset(cnf.class.getDeclaredField("c"));
                b = unsafe.objectFieldOffset(cnf.class.getDeclaredField("b"));
                d = unsafe.objectFieldOffset(cnf.class.getDeclaredField("a"));
                e = unsafe.objectFieldOffset(anf.class.getDeclaredField("a"));
                f = unsafe.objectFieldOffset(anf.class.getDeclaredField("b"));
                a = unsafe;
            } catch (NoSuchFieldException e2) {
                knb.h(e2);
            } catch (RuntimeException e3) {
                throw e3;
            }
        } catch (PrivilegedActionException e4) {
            rkc.f("Could not initialize intrinsics", e4.getCause());
        }
    }

    @Override // sff
    public final wmf a(cnf cnfVar) {
        wmf wmfVar;
        wmf wmfVar2 = wmf.d;
        do {
            wmfVar = cnfVar.b;
            if (wmfVar2 == wmfVar) {
                break;
            }
        } while (!e(cnfVar, wmfVar, wmfVar2));
        return wmfVar;
    }

    @Override // sff
    public final anf b(cnf cnfVar) {
        anf anfVar;
        anf anfVar2 = anf.c;
        do {
            anfVar = cnfVar.c;
            if (anfVar2 == anfVar) {
                break;
            }
        } while (!g(cnfVar, anfVar, anfVar2));
        return anfVar;
    }

    @Override // sff
    public final void c(anf anfVar, anf anfVar2) {
        a.putObject(anfVar, f, anfVar2);
    }

    @Override // sff
    public final void d(anf anfVar, Thread thread) {
        a.putObject(anfVar, e, thread);
    }

    @Override // sff
    public final boolean e(cnf cnfVar, wmf wmfVar, wmf wmfVar2) {
        return wff.a(a, cnfVar, b, wmfVar, wmfVar2);
    }

    @Override // sff
    public final boolean f(cnf cnfVar, Object obj, Object obj2) {
        return wff.a(a, cnfVar, d, obj, obj2);
    }

    @Override // sff
    public final boolean g(cnf cnfVar, anf anfVar, anf anfVar2) {
        return wff.a(a, cnfVar, c, anfVar, anfVar2);
    }
}
