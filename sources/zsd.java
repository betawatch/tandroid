// default package

import java.security.AccessController;
import java.security.PrivilegedActionException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class zsd extends gaf {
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
                c = unsafe.objectFieldOffset(gtd.class.getDeclaredField("c"));
                b = unsafe.objectFieldOffset(gtd.class.getDeclaredField("b"));
                d = unsafe.objectFieldOffset(gtd.class.getDeclaredField("a"));
                e = unsafe.objectFieldOffset(atd.class.getDeclaredField("a"));
                f = unsafe.objectFieldOffset(atd.class.getDeclaredField("b"));
                a = unsafe;
            } catch (NoSuchFieldException e2) {
                llb.h(e2);
            }
        } catch (PrivilegedActionException e3) {
            fhc.g("Could not initialize intrinsics", e3.getCause());
        }
    }

    @Override // gaf
    public final ssd a(zxd zxdVar) {
        ssd ssdVar;
        ssd ssdVar2 = ssd.d;
        do {
            ssdVar = zxdVar.b;
            if (ssdVar2 == ssdVar) {
                break;
            }
        } while (!e(zxdVar, ssdVar, ssdVar2));
        return ssdVar;
    }

    @Override // gaf
    public final atd b(zxd zxdVar) {
        atd atdVar;
        atd atdVar2 = atd.c;
        do {
            atdVar = zxdVar.c;
            if (atdVar2 == atdVar) {
                break;
            }
        } while (!g(zxdVar, atdVar, atdVar2));
        return atdVar;
    }

    @Override // gaf
    public final void c(atd atdVar, atd atdVar2) {
        a.putObject(atdVar, f, atdVar2);
    }

    @Override // gaf
    public final void d(atd atdVar, Thread thread) {
        a.putObject(atdVar, e, thread);
    }

    @Override // gaf
    public final boolean e(zxd zxdVar, ssd ssdVar, ssd ssdVar2) {
        return kaf.a(a, zxdVar, b, ssdVar, ssdVar2);
    }

    @Override // gaf
    public final boolean f(gtd gtdVar, Object obj, Object obj2) {
        return kaf.a(a, gtdVar, d, obj, obj2);
    }

    @Override // gaf
    public final boolean g(gtd gtdVar, atd atdVar, atd atdVar2) {
        return kaf.a(a, gtdVar, c, atdVar, atdVar2);
    }
}
