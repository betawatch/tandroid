// default package

import java.security.AccessController;
import java.security.PrivilegedActionException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class zlf extends sef {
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
                c = unsafe.objectFieldOffset(cmf.class.getDeclaredField("c"));
                b = unsafe.objectFieldOffset(cmf.class.getDeclaredField("b"));
                d = unsafe.objectFieldOffset(cmf.class.getDeclaredField("a"));
                e = unsafe.objectFieldOffset(amf.class.getDeclaredField("a"));
                f = unsafe.objectFieldOffset(amf.class.getDeclaredField("b"));
                a = unsafe;
            } catch (NoSuchFieldException e2) {
                qmb.h(e2);
            } catch (RuntimeException e3) {
                throw e3;
            }
        } catch (PrivilegedActionException e4) {
            kic.g("Could not initialize intrinsics", e4.getCause());
        }
    }

    @Override // sef
    public final wlf a(cmf cmfVar) {
        wlf wlfVar;
        wlf wlfVar2 = wlf.d;
        do {
            wlfVar = cmfVar.b;
            if (wlfVar2 == wlfVar) {
                break;
            }
        } while (!e(cmfVar, wlfVar, wlfVar2));
        return wlfVar;
    }

    @Override // sef
    public final amf b(cmf cmfVar) {
        amf amfVar;
        amf amfVar2 = amf.c;
        do {
            amfVar = cmfVar.c;
            if (amfVar2 == amfVar) {
                break;
            }
        } while (!g(cmfVar, amfVar, amfVar2));
        return amfVar;
    }

    @Override // sef
    public final void c(amf amfVar, amf amfVar2) {
        a.putObject(amfVar, f, amfVar2);
    }

    @Override // sef
    public final void d(amf amfVar, Thread thread) {
        a.putObject(amfVar, e, thread);
    }

    @Override // sef
    public final boolean e(cmf cmfVar, wlf wlfVar, wlf wlfVar2) {
        return wef.a(a, cmfVar, b, wlfVar, wlfVar2);
    }

    @Override // sef
    public final boolean f(cmf cmfVar, Object obj, Object obj2) {
        return wef.a(a, cmfVar, d, obj, obj2);
    }

    @Override // sef
    public final boolean g(cmf cmfVar, amf amfVar, amf amfVar2) {
        return wef.a(a, cmfVar, c, amfVar, amfVar2);
    }
}
