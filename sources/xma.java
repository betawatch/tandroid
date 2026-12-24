// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class xma {
    public static final /* synthetic */ AtomicLongFieldUpdater b;
    public static final /* synthetic */ AtomicLongFieldUpdater c;
    public static final /* synthetic */ AtomicIntegerFieldUpdater d;
    public static final /* synthetic */ long e;
    public static final /* synthetic */ long f;
    public static final /* synthetic */ long g;
    private volatile /* synthetic */ int _availablePermits$volatile;
    public final yd1 a;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    private volatile /* synthetic */ Object head$volatile;
    private volatile /* synthetic */ Object tail$volatile;

    static {
        Unsafe unsafe = ez.a;
        f = unsafe.objectFieldOffset(xma.class.getDeclaredField("head$volatile"));
        b = AtomicLongFieldUpdater.newUpdater(xma.class, "deqIdx$volatile");
        g = unsafe.objectFieldOffset(xma.class.getDeclaredField("tail$volatile"));
        c = AtomicLongFieldUpdater.newUpdater(xma.class, "enqIdx$volatile");
        d = AtomicIntegerFieldUpdater.newUpdater(xma.class, "_availablePermits$volatile");
        e = unsafe.objectFieldOffset(xma.class.getDeclaredField("_availablePermits$volatile"));
    }

    public xma() {
        zma zmaVar = new zma(0L, null, 2);
        this.head$volatile = zmaVar;
        this.tail$volatile = zmaVar;
        this._availablePermits$volatile = 1;
        this.a = new yd1((Object) this, (byte) 2);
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
    public final void a(vx7 vx7Var) {
        Object b2;
        nuc nucVar;
        long j;
        vma vmaVar;
        long j2;
        long j3;
        zd1 zd1Var = vx7Var.a;
        wx7 wx7Var = vx7Var.b;
        while (true) {
            int andDecrement = d.getAndDecrement(this);
            if (andDecrement <= 1) {
                byte b3 = 0;
                nuc nucVar2 = nuc.a;
                if (andDecrement > 0) {
                    wx7.h.set(wx7Var, null);
                    zd1Var.B(nucVar2, zd1Var.c, new yd1(new z1(wx7Var, vx7Var), b3));
                    return;
                }
                Unsafe unsafe = ez.a;
                long j4 = g;
                zma zmaVar = (zma) unsafe.getObjectVolatile(this, j4);
                long andIncrement = c.getAndIncrement(this);
                vma vmaVar2 = vma.a;
                long j5 = andIncrement / yma.f;
                while (true) {
                    b2 = ik3.b(zmaVar, j5, vmaVar2);
                    if (cnf.b(b2)) {
                        nucVar = nucVar2;
                        break;
                    }
                    rha a = cnf.a(b2);
                    while (true) {
                        rha rhaVar = (rha) ez.a.getObjectVolatile(this, j4);
                        nucVar = nucVar2;
                        j = j4;
                        if (rhaVar.d >= a.d) {
                            break;
                        }
                        if (!a.j()) {
                            break;
                        }
                        vmaVar = vmaVar2;
                        while (true) {
                            Unsafe unsafe2 = ez.a;
                            j2 = j5;
                            if (!unsafe2.compareAndSwapObject(this, g, rhaVar, a)) {
                                j3 = j;
                                if (unsafe2.getObjectVolatile(this, j3) != rhaVar) {
                                    break;
                                }
                                j = j3;
                                j5 = j2;
                            } else if (rhaVar.f()) {
                                rhaVar.e();
                            }
                        }
                        j4 = j3;
                        vmaVar2 = vmaVar;
                        j5 = j2;
                        nucVar2 = nucVar;
                    }
                    nucVar2 = nucVar;
                    j4 = j;
                }
                zma zmaVar2 = (zma) cnf.a(b2);
                AtomicReferenceArray atomicReferenceArray = zmaVar2.g;
                int i = (int) (andIncrement % yma.f);
                while (!atomicReferenceArray.compareAndSet(i, null, vx7Var)) {
                    if (atomicReferenceArray.get(i) != null) {
                        e36 e36Var = yma.b;
                        e36 e36Var2 = yma.c;
                        while (!atomicReferenceArray.compareAndSet(i, e36Var, e36Var2)) {
                            nuc nucVar3 = nucVar;
                            if (atomicReferenceArray.get(i) == e36Var) {
                                nucVar = nucVar3;
                            }
                        }
                        wx7.h.set(wx7Var, null);
                        zd1Var.B(nucVar, zd1Var.c, new yd1((Object) new z1(wx7Var, vx7Var), (byte) 0));
                        return;
                    }
                }
                vx7Var.a(zmaVar2, i);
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
        xma xmaVar = this;
        do {
            int andIncrement = d.getAndIncrement(xmaVar);
            boolean z3 = true;
            if (andIncrement >= 1) {
                while (true) {
                    Unsafe unsafe = ez.a;
                    long j3 = e;
                    int intVolatile = unsafe.getIntVolatile(xmaVar, j3);
                    if (intVolatile <= 1 || unsafe.compareAndSwapInt(xmaVar, j3, intVolatile, 1)) {
                        break;
                    } else {
                        xmaVar = this;
                    }
                }
                throw new IllegalStateException("The number of released permits cannot be greater than 1".toString());
            }
            if (andIncrement >= 0) {
                return;
            }
            Unsafe unsafe2 = ez.a;
            long j4 = f;
            zma zmaVar = (zma) unsafe2.getObjectVolatile(xmaVar, j4);
            long andIncrement2 = b.getAndIncrement(xmaVar);
            long j5 = andIncrement2 / yma.f;
            wma wmaVar = wma.a;
            while (true) {
                b2 = ik3.b(zmaVar, j5, wmaVar);
                if (cnf.b(b2)) {
                    z = z3;
                    break;
                }
                rha a = cnf.a(b2);
                while (true) {
                    rha rhaVar = (rha) ez.a.getObjectVolatile(xmaVar, j4);
                    z = z3;
                    j = j4;
                    if (rhaVar.d >= a.d) {
                        break;
                    }
                    if (!a.j()) {
                        break;
                    }
                    while (true) {
                        Unsafe unsafe3 = ez.a;
                        if (!unsafe3.compareAndSwapObject(xmaVar, f, rhaVar, a)) {
                            j2 = j;
                            if (unsafe3.getObjectVolatile(xmaVar, j2) != rhaVar) {
                                break;
                            } else {
                                j = j2;
                            }
                        } else if (rhaVar.f()) {
                            rhaVar.e();
                        }
                    }
                    j4 = j2;
                    z3 = z;
                }
                z3 = z;
                j4 = j;
            }
            zma zmaVar2 = (zma) cnf.a(b2);
            AtomicReferenceArray atomicReferenceArray = zmaVar2.g;
            zmaVar2.b();
            boolean z4 = false;
            if (zmaVar2.d <= j5) {
                int i = (int) (andIncrement2 % yma.f);
                Object andSet = atomicReferenceArray.getAndSet(i, yma.b);
                if (andSet == null) {
                    int i2 = yma.a;
                    for (int i3 = 0; i3 < i2; i3++) {
                        if (atomicReferenceArray.get(i) != yma.c) {
                        }
                    }
                    e36 e36Var = yma.b;
                    e36 e36Var2 = yma.d;
                    while (true) {
                        if (!atomicReferenceArray.compareAndSet(i, e36Var, e36Var2)) {
                            if (atomicReferenceArray.get(i) != e36Var) {
                                break;
                            }
                        } else {
                            z4 = z;
                            break;
                        }
                    }
                    z2 = !z4;
                } else if (andSet != yma.e) {
                    if (!(andSet instanceof xd1)) {
                        ff5.j(andSet, "unexpected: ");
                        return;
                    }
                    xd1 xd1Var = (xd1) andSet;
                    e36 b3 = xd1Var.b(nuc.a, xmaVar.a);
                    if (b3 != null) {
                        xd1Var.e(b3);
                    }
                }
                z2 = z;
                break;
            }
            z2 = false;
        } while (!z2);
    }
}
