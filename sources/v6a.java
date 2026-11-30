// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public class v6a {
    public static final /* synthetic */ AtomicLongFieldUpdater b;
    public static final /* synthetic */ AtomicLongFieldUpdater c;
    public static final /* synthetic */ AtomicIntegerFieldUpdater d;
    public static final /* synthetic */ long e;
    public static final /* synthetic */ long f;
    public static final /* synthetic */ long g;
    private volatile /* synthetic */ int _availablePermits$volatile;
    public final wa1 a;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    private volatile /* synthetic */ Object head$volatile;
    private volatile /* synthetic */ Object tail$volatile;

    static {
        Unsafe unsafe = ex.a;
        f = unsafe.objectFieldOffset(v6a.class.getDeclaredField("head$volatile"));
        b = AtomicLongFieldUpdater.newUpdater(v6a.class, "deqIdx$volatile");
        g = unsafe.objectFieldOffset(v6a.class.getDeclaredField("tail$volatile"));
        c = AtomicLongFieldUpdater.newUpdater(v6a.class, "enqIdx$volatile");
        d = AtomicIntegerFieldUpdater.newUpdater(v6a.class, "_availablePermits$volatile");
        e = unsafe.objectFieldOffset(v6a.class.getDeclaredField("_availablePermits$volatile"));
    }

    public v6a() {
        x6a x6aVar = new x6a(0L, null, 2);
        this.head$volatile = x6aVar;
        this.tail$volatile = x6aVar;
        this._availablePermits$volatile = 1;
        this.a = new wa1((Object) this, (byte) 2);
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
    public final void a(gl7 gl7Var) {
        Object b2;
        xbc xbcVar;
        long j;
        t6a t6aVar;
        long j2;
        long j3;
        xa1 xa1Var = gl7Var.a;
        hl7 hl7Var = gl7Var.b;
        while (true) {
            int andDecrement = d.getAndDecrement(this);
            if (andDecrement <= 1) {
                byte b3 = 0;
                xbc xbcVar2 = xbc.a;
                if (andDecrement > 0) {
                    hl7.h.set(hl7Var, null);
                    xa1Var.B(xbcVar2, xa1Var.c, new wa1(new a2(hl7Var, gl7Var), b3));
                    return;
                }
                Unsafe unsafe = ex.a;
                long j4 = g;
                x6a x6aVar = (x6a) unsafe.getObjectVolatile(this, j4);
                long andIncrement = c.getAndIncrement(this);
                t6a t6aVar2 = t6a.a;
                long j5 = andIncrement / w6a.f;
                while (true) {
                    b2 = ce3.b(x6aVar, j5, t6aVar2);
                    if (k1f.b(b2)) {
                        xbcVar = xbcVar2;
                        break;
                    }
                    s1a a = k1f.a(b2);
                    while (true) {
                        s1a s1aVar = (s1a) ex.a.getObjectVolatile(this, j4);
                        xbcVar = xbcVar2;
                        j = j4;
                        if (s1aVar.d >= a.d) {
                            break;
                        }
                        if (!a.j()) {
                            break;
                        }
                        t6aVar = t6aVar2;
                        while (true) {
                            Unsafe unsafe2 = ex.a;
                            j2 = j5;
                            if (!unsafe2.compareAndSwapObject(this, g, s1aVar, a)) {
                                j3 = j;
                                if (unsafe2.getObjectVolatile(this, j3) != s1aVar) {
                                    break;
                                }
                                j = j3;
                                j5 = j2;
                            } else if (s1aVar.f()) {
                                s1aVar.e();
                            }
                        }
                        j4 = j3;
                        t6aVar2 = t6aVar;
                        j5 = j2;
                        xbcVar2 = xbcVar;
                    }
                    xbcVar2 = xbcVar;
                    j4 = j;
                }
                x6a x6aVar2 = (x6a) k1f.a(b2);
                AtomicReferenceArray atomicReferenceArray = x6aVar2.g;
                int i = (int) (andIncrement % w6a.f);
                while (!atomicReferenceArray.compareAndSet(i, null, gl7Var)) {
                    if (atomicReferenceArray.get(i) != null) {
                        px5 px5Var = w6a.b;
                        px5 px5Var2 = w6a.c;
                        while (!atomicReferenceArray.compareAndSet(i, px5Var, px5Var2)) {
                            xbc xbcVar3 = xbcVar;
                            if (atomicReferenceArray.get(i) == px5Var) {
                                xbcVar = xbcVar3;
                            }
                        }
                        hl7.h.set(hl7Var, null);
                        xa1Var.B(xbcVar, xa1Var.c, new wa1((Object) new a2(hl7Var, gl7Var), (byte) 0));
                        return;
                    }
                }
                gl7Var.a(x6aVar2, i);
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
        v6a v6aVar = this;
        do {
            int andIncrement = d.getAndIncrement(v6aVar);
            boolean z3 = true;
            if (andIncrement >= 1) {
                while (true) {
                    Unsafe unsafe = ex.a;
                    long j3 = e;
                    int intVolatile = unsafe.getIntVolatile(v6aVar, j3);
                    if (intVolatile <= 1 || unsafe.compareAndSwapInt(v6aVar, j3, intVolatile, 1)) {
                        break;
                    } else {
                        v6aVar = this;
                    }
                }
                throw new IllegalStateException("The number of released permits cannot be greater than 1".toString());
            }
            if (andIncrement >= 0) {
                return;
            }
            Unsafe unsafe2 = ex.a;
            long j4 = f;
            x6a x6aVar = (x6a) unsafe2.getObjectVolatile(v6aVar, j4);
            long andIncrement2 = b.getAndIncrement(v6aVar);
            long j5 = andIncrement2 / w6a.f;
            u6a u6aVar = u6a.a;
            while (true) {
                b2 = ce3.b(x6aVar, j5, u6aVar);
                if (k1f.b(b2)) {
                    z = z3;
                    break;
                }
                s1a a = k1f.a(b2);
                while (true) {
                    s1a s1aVar = (s1a) ex.a.getObjectVolatile(v6aVar, j4);
                    z = z3;
                    j = j4;
                    if (s1aVar.d >= a.d) {
                        break;
                    }
                    if (!a.j()) {
                        break;
                    }
                    while (true) {
                        Unsafe unsafe3 = ex.a;
                        if (!unsafe3.compareAndSwapObject(v6aVar, f, s1aVar, a)) {
                            j2 = j;
                            if (unsafe3.getObjectVolatile(v6aVar, j2) != s1aVar) {
                                break;
                            } else {
                                j = j2;
                            }
                        } else if (s1aVar.f()) {
                            s1aVar.e();
                        }
                    }
                    j4 = j2;
                    z3 = z;
                }
                z3 = z;
                j4 = j;
            }
            x6a x6aVar2 = (x6a) k1f.a(b2);
            AtomicReferenceArray atomicReferenceArray = x6aVar2.g;
            x6aVar2.b();
            boolean z4 = false;
            if (x6aVar2.d <= j5) {
                int i = (int) (andIncrement2 % w6a.f);
                Object andSet = atomicReferenceArray.getAndSet(i, w6a.b);
                if (andSet == null) {
                    int i2 = w6a.a;
                    for (int i3 = 0; i3 < i2; i3++) {
                        if (atomicReferenceArray.get(i) != w6a.c) {
                        }
                    }
                    px5 px5Var = w6a.b;
                    px5 px5Var2 = w6a.d;
                    while (true) {
                        if (!atomicReferenceArray.compareAndSet(i, px5Var, px5Var2)) {
                            if (atomicReferenceArray.get(i) != px5Var) {
                                break;
                            }
                        } else {
                            z4 = z;
                            break;
                        }
                    }
                    z2 = !z4;
                } else if (andSet != w6a.e) {
                    if (!(andSet instanceof va1)) {
                        kr5.h(andSet, "unexpected: ");
                        return;
                    }
                    va1 va1Var = (va1) andSet;
                    px5 b3 = va1Var.b(xbc.a, v6aVar.a);
                    if (b3 != null) {
                        va1Var.e(b3);
                    }
                }
                z2 = z;
                break;
            }
            z2 = false;
        } while (!z2);
    }
}
