// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public class v9a {
    public static final /* synthetic */ AtomicLongFieldUpdater b;
    public static final /* synthetic */ AtomicLongFieldUpdater c;
    public static final /* synthetic */ AtomicIntegerFieldUpdater d;
    public static final /* synthetic */ long e;
    public static final /* synthetic */ long f;
    public static final /* synthetic */ long g;
    private volatile /* synthetic */ int _availablePermits$volatile;
    public final ub1 a;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    private volatile /* synthetic */ Object head$volatile;
    private volatile /* synthetic */ Object tail$volatile;

    static {
        Unsafe unsafe = qx.a;
        f = unsafe.objectFieldOffset(v9a.class.getDeclaredField("head$volatile"));
        b = AtomicLongFieldUpdater.newUpdater(v9a.class, "deqIdx$volatile");
        g = unsafe.objectFieldOffset(v9a.class.getDeclaredField("tail$volatile"));
        c = AtomicLongFieldUpdater.newUpdater(v9a.class, "enqIdx$volatile");
        d = AtomicIntegerFieldUpdater.newUpdater(v9a.class, "_availablePermits$volatile");
        e = unsafe.objectFieldOffset(v9a.class.getDeclaredField("_availablePermits$volatile"));
    }

    public v9a() {
        x9a x9aVar = new x9a(0L, null, 2);
        this.head$volatile = x9aVar;
        this.tail$volatile = x9aVar;
        this._availablePermits$volatile = 1;
        this.a = new ub1((Object) this, (byte) 2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0093, code lost:
    
        if (r5.f() == false) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0095, code lost:
    
        r5.e();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(yn7 yn7Var) {
        Object b2;
        gfc gfcVar;
        long j;
        t9a t9aVar;
        long j2;
        long j3;
        vb1 vb1Var = yn7Var.a;
        zn7 zn7Var = yn7Var.b;
        while (true) {
            int andDecrement = d.getAndDecrement(this);
            if (andDecrement <= 1) {
                byte b3 = 0;
                gfc gfcVar2 = gfc.a;
                if (andDecrement > 0) {
                    zn7.h.set(zn7Var, null);
                    vb1Var.B(gfcVar2, vb1Var.c, new ub1(new a2(zn7Var, yn7Var), b3));
                    return;
                }
                Unsafe unsafe = qx.a;
                long j4 = g;
                x9a x9aVar = (x9a) unsafe.getObjectVolatile(this, j4);
                long andIncrement = c.getAndIncrement(this);
                t9a t9aVar2 = t9a.a;
                long j5 = andIncrement / w9a.f;
                while (true) {
                    b2 = tf3.b(x9aVar, j5, t9aVar2);
                    if (h5f.b(b2)) {
                        gfcVar = gfcVar2;
                        break;
                    }
                    s4a a = h5f.a(b2);
                    while (true) {
                        s4a s4aVar = (s4a) qx.a.getObjectVolatile(this, j4);
                        gfcVar = gfcVar2;
                        j = j4;
                        if (s4aVar.d >= a.d) {
                            break;
                        }
                        if (!a.j()) {
                            break;
                        }
                        t9aVar = t9aVar2;
                        while (true) {
                            Unsafe unsafe2 = qx.a;
                            j2 = j5;
                            if (!unsafe2.compareAndSwapObject(this, g, s4aVar, a)) {
                                j3 = j;
                                if (unsafe2.getObjectVolatile(this, j3) != s4aVar) {
                                    break;
                                }
                                j = j3;
                                j5 = j2;
                            } else if (s4aVar.f()) {
                                s4aVar.e();
                            }
                        }
                        j4 = j3;
                        t9aVar2 = t9aVar;
                        j5 = j2;
                        gfcVar2 = gfcVar;
                    }
                    gfcVar2 = gfcVar;
                    j4 = j;
                }
                x9a x9aVar2 = (x9a) h5f.a(b2);
                AtomicReferenceArray atomicReferenceArray = x9aVar2.g;
                int i = (int) (andIncrement % w9a.f);
                while (!atomicReferenceArray.compareAndSet(i, null, yn7Var)) {
                    if (atomicReferenceArray.get(i) != null) {
                        iu5 iu5Var = w9a.b;
                        iu5 iu5Var2 = w9a.c;
                        while (!atomicReferenceArray.compareAndSet(i, iu5Var, iu5Var2)) {
                            gfc gfcVar3 = gfcVar;
                            if (atomicReferenceArray.get(i) == iu5Var) {
                                gfcVar = gfcVar3;
                            }
                        }
                        zn7.h.set(zn7Var, null);
                        vb1Var.B(gfcVar, vb1Var.c, new ub1((Object) new a2(zn7Var, yn7Var), (byte) 0));
                        return;
                    }
                }
                yn7Var.a(x9aVar2, i);
                return;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0073, code lost:
    
        if (r5.f() == false) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0075, code lost:
    
        r5.e();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b() {
        Object b2;
        boolean z;
        boolean z2;
        long j;
        long j2;
        v9a v9aVar = this;
        do {
            int andIncrement = d.getAndIncrement(v9aVar);
            boolean z3 = true;
            if (andIncrement >= 1) {
                while (true) {
                    Unsafe unsafe = qx.a;
                    long j3 = e;
                    int intVolatile = unsafe.getIntVolatile(v9aVar, j3);
                    if (intVolatile <= 1 || unsafe.compareAndSwapInt(v9aVar, j3, intVolatile, 1)) {
                        break;
                    } else {
                        v9aVar = this;
                    }
                }
                throw new IllegalStateException("The number of released permits cannot be greater than 1".toString());
            }
            if (andIncrement >= 0) {
                return;
            }
            Unsafe unsafe2 = qx.a;
            long j4 = f;
            x9a x9aVar = (x9a) unsafe2.getObjectVolatile(v9aVar, j4);
            long andIncrement2 = b.getAndIncrement(v9aVar);
            long j5 = andIncrement2 / w9a.f;
            u9a u9aVar = u9a.a;
            while (true) {
                b2 = tf3.b(x9aVar, j5, u9aVar);
                if (h5f.b(b2)) {
                    z = z3;
                    break;
                }
                s4a a = h5f.a(b2);
                while (true) {
                    s4a s4aVar = (s4a) qx.a.getObjectVolatile(v9aVar, j4);
                    z = z3;
                    j = j4;
                    if (s4aVar.d >= a.d) {
                        break;
                    }
                    if (!a.j()) {
                        break;
                    }
                    while (true) {
                        Unsafe unsafe3 = qx.a;
                        if (!unsafe3.compareAndSwapObject(v9aVar, f, s4aVar, a)) {
                            j2 = j;
                            if (unsafe3.getObjectVolatile(v9aVar, j2) != s4aVar) {
                                break;
                            } else {
                                j = j2;
                            }
                        } else if (s4aVar.f()) {
                            s4aVar.e();
                        }
                    }
                    j4 = j2;
                    z3 = z;
                }
                z3 = z;
                j4 = j;
            }
            x9a x9aVar2 = (x9a) h5f.a(b2);
            AtomicReferenceArray atomicReferenceArray = x9aVar2.g;
            x9aVar2.b();
            boolean z4 = false;
            if (x9aVar2.d <= j5) {
                int i = (int) (andIncrement2 % w9a.f);
                Object andSet = atomicReferenceArray.getAndSet(i, w9a.b);
                if (andSet == null) {
                    int i2 = w9a.a;
                    for (int i3 = 0; i3 < i2; i3++) {
                        if (atomicReferenceArray.get(i) != w9a.c) {
                        }
                    }
                    iu5 iu5Var = w9a.b;
                    iu5 iu5Var2 = w9a.d;
                    while (true) {
                        if (!atomicReferenceArray.compareAndSet(i, iu5Var, iu5Var2)) {
                            if (atomicReferenceArray.get(i) != iu5Var) {
                                break;
                            }
                        } else {
                            z4 = z;
                            break;
                        }
                    }
                    z2 = !z4;
                } else if (andSet != w9a.e) {
                    if (!(andSet instanceof tb1)) {
                        v95.h(andSet, "unexpected: ");
                        return;
                    }
                    tb1 tb1Var = (tb1) andSet;
                    iu5 b3 = tb1Var.b(gfc.a, v9aVar.a);
                    if (b3 != null) {
                        tb1Var.e(b3);
                    }
                }
                z2 = z;
                break;
            }
            z2 = false;
        } while (!z2);
    }
}
