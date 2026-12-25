// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public class xla {
    public static final /* synthetic */ AtomicLongFieldUpdater b;
    public static final /* synthetic */ AtomicLongFieldUpdater c;
    public static final /* synthetic */ AtomicIntegerFieldUpdater d;
    public static final /* synthetic */ long e;
    public static final /* synthetic */ long f;
    public static final /* synthetic */ long g;
    private volatile /* synthetic */ int _availablePermits$volatile;
    public final wd1 a;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    private volatile /* synthetic */ Object head$volatile;
    private volatile /* synthetic */ Object tail$volatile;

    static {
        Unsafe unsafe = ez.a;
        f = unsafe.objectFieldOffset(xla.class.getDeclaredField("head$volatile"));
        b = AtomicLongFieldUpdater.newUpdater(xla.class, "deqIdx$volatile");
        g = unsafe.objectFieldOffset(xla.class.getDeclaredField("tail$volatile"));
        c = AtomicLongFieldUpdater.newUpdater(xla.class, "enqIdx$volatile");
        d = AtomicIntegerFieldUpdater.newUpdater(xla.class, "_availablePermits$volatile");
        e = unsafe.objectFieldOffset(xla.class.getDeclaredField("_availablePermits$volatile"));
    }

    public xla() {
        zla zlaVar = new zla(0L, null, 2);
        this.head$volatile = zlaVar;
        this.tail$volatile = zlaVar;
        this._availablePermits$volatile = 1;
        this.a = new wd1((Object) this, (byte) 2);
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
    public final void a(hx7 hx7Var) {
        Object b2;
        etc etcVar;
        long j;
        vla vlaVar;
        long j2;
        long j3;
        xd1 xd1Var = hx7Var.a;
        ix7 ix7Var = hx7Var.b;
        while (true) {
            int andDecrement = d.getAndDecrement(this);
            if (andDecrement <= 1) {
                byte b3 = 0;
                etc etcVar2 = etc.a;
                if (andDecrement > 0) {
                    ix7.h.set(ix7Var, null);
                    xd1Var.B(etcVar2, xd1Var.c, new wd1(new z1(ix7Var, hx7Var), b3));
                    return;
                }
                Unsafe unsafe = ez.a;
                long j4 = g;
                zla zlaVar = (zla) unsafe.getObjectVolatile(this, j4);
                long andIncrement = c.getAndIncrement(this);
                vla vlaVar2 = vla.a;
                long j5 = andIncrement / yla.f;
                while (true) {
                    b2 = gk3.b(zlaVar, j5, vlaVar2);
                    if (ulf.b(b2)) {
                        etcVar = etcVar2;
                        break;
                    }
                    rga a = ulf.a(b2);
                    while (true) {
                        rga rgaVar = (rga) ez.a.getObjectVolatile(this, j4);
                        etcVar = etcVar2;
                        j = j4;
                        if (rgaVar.d >= a.d) {
                            break;
                        }
                        if (!a.j()) {
                            break;
                        }
                        vlaVar = vlaVar2;
                        while (true) {
                            Unsafe unsafe2 = ez.a;
                            j2 = j5;
                            if (!unsafe2.compareAndSwapObject(this, g, rgaVar, a)) {
                                j3 = j;
                                if (unsafe2.getObjectVolatile(this, j3) != rgaVar) {
                                    break;
                                }
                                j = j3;
                                j5 = j2;
                            } else if (rgaVar.f()) {
                                rgaVar.e();
                            }
                        }
                        j4 = j3;
                        vlaVar2 = vlaVar;
                        j5 = j2;
                        etcVar2 = etcVar;
                    }
                    etcVar2 = etcVar;
                    j4 = j;
                }
                zla zlaVar2 = (zla) ulf.a(b2);
                AtomicReferenceArray atomicReferenceArray = zlaVar2.g;
                int i = (int) (andIncrement % yla.f);
                while (!atomicReferenceArray.compareAndSet(i, null, hx7Var)) {
                    if (atomicReferenceArray.get(i) != null) {
                        a36 a36Var = yla.b;
                        a36 a36Var2 = yla.c;
                        while (!atomicReferenceArray.compareAndSet(i, a36Var, a36Var2)) {
                            etc etcVar3 = etcVar;
                            if (atomicReferenceArray.get(i) == a36Var) {
                                etcVar = etcVar3;
                            }
                        }
                        ix7.h.set(ix7Var, null);
                        xd1Var.B(etcVar, xd1Var.c, new wd1((Object) new z1(ix7Var, hx7Var), (byte) 0));
                        return;
                    }
                }
                hx7Var.a(zlaVar2, i);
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
        xla xlaVar = this;
        do {
            int andIncrement = d.getAndIncrement(xlaVar);
            boolean z3 = true;
            if (andIncrement >= 1) {
                while (true) {
                    Unsafe unsafe = ez.a;
                    long j3 = e;
                    int intVolatile = unsafe.getIntVolatile(xlaVar, j3);
                    if (intVolatile <= 1 || unsafe.compareAndSwapInt(xlaVar, j3, intVolatile, 1)) {
                        break;
                    } else {
                        xlaVar = this;
                    }
                }
                throw new IllegalStateException("The number of released permits cannot be greater than 1".toString());
            }
            if (andIncrement >= 0) {
                return;
            }
            Unsafe unsafe2 = ez.a;
            long j4 = f;
            zla zlaVar = (zla) unsafe2.getObjectVolatile(xlaVar, j4);
            long andIncrement2 = b.getAndIncrement(xlaVar);
            long j5 = andIncrement2 / yla.f;
            wla wlaVar = wla.a;
            while (true) {
                b2 = gk3.b(zlaVar, j5, wlaVar);
                if (ulf.b(b2)) {
                    z = z3;
                    break;
                }
                rga a = ulf.a(b2);
                while (true) {
                    rga rgaVar = (rga) ez.a.getObjectVolatile(xlaVar, j4);
                    z = z3;
                    j = j4;
                    if (rgaVar.d >= a.d) {
                        break;
                    }
                    if (!a.j()) {
                        break;
                    }
                    while (true) {
                        Unsafe unsafe3 = ez.a;
                        if (!unsafe3.compareAndSwapObject(xlaVar, f, rgaVar, a)) {
                            j2 = j;
                            if (unsafe3.getObjectVolatile(xlaVar, j2) != rgaVar) {
                                break;
                            } else {
                                j = j2;
                            }
                        } else if (rgaVar.f()) {
                            rgaVar.e();
                        }
                    }
                    j4 = j2;
                    z3 = z;
                }
                z3 = z;
                j4 = j;
            }
            zla zlaVar2 = (zla) ulf.a(b2);
            AtomicReferenceArray atomicReferenceArray = zlaVar2.g;
            zlaVar2.b();
            boolean z4 = false;
            if (zlaVar2.d <= j5) {
                int i = (int) (andIncrement2 % yla.f);
                Object andSet = atomicReferenceArray.getAndSet(i, yla.b);
                if (andSet == null) {
                    int i2 = yla.a;
                    for (int i3 = 0; i3 < i2; i3++) {
                        if (atomicReferenceArray.get(i) != yla.c) {
                        }
                    }
                    a36 a36Var = yla.b;
                    a36 a36Var2 = yla.d;
                    while (true) {
                        if (!atomicReferenceArray.compareAndSet(i, a36Var, a36Var2)) {
                            if (atomicReferenceArray.get(i) != a36Var) {
                                break;
                            }
                        } else {
                            z4 = z;
                            break;
                        }
                    }
                    z2 = !z4;
                } else if (andSet != yla.e) {
                    if (!(andSet instanceof vd1)) {
                        bf5.j(andSet, "unexpected: ");
                        return;
                    }
                    vd1 vd1Var = (vd1) andSet;
                    a36 b3 = vd1Var.b(etc.a, xlaVar.a);
                    if (b3 != null) {
                        vd1Var.e(b3);
                    }
                }
                z2 = z;
                break;
            }
            z2 = false;
        } while (!z2);
    }
}
