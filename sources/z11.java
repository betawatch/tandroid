// default package

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public class z11 implements xf1 {
    public static final /* synthetic */ long E;
    public static final /* synthetic */ long F;
    public static final /* synthetic */ AtomicLongFieldUpdater b = AtomicLongFieldUpdater.newUpdater(z11.class, "sendersAndCloseStatus$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater c;
    public static final /* synthetic */ AtomicLongFieldUpdater d;
    public static final /* synthetic */ AtomicLongFieldUpdater e;
    public static final /* synthetic */ AtomicReferenceFieldUpdater f;
    public static final /* synthetic */ long h;
    public static final /* synthetic */ long n;
    public static final /* synthetic */ long r;
    public static final /* synthetic */ long s;
    public static final /* synthetic */ long w;
    public static final /* synthetic */ long x;
    public static final /* synthetic */ long y;
    private volatile /* synthetic */ Object _closeCause$volatile;
    public final int a;
    private volatile /* synthetic */ long bufferEnd$volatile;
    private volatile /* synthetic */ Object bufferEndSegment$volatile;
    private volatile /* synthetic */ Object closeHandler$volatile;
    private volatile /* synthetic */ long completedExpandBuffersAndPauseFlag$volatile;
    private volatile /* synthetic */ Object receiveSegment$volatile;
    private volatile /* synthetic */ long receivers$volatile;
    private volatile /* synthetic */ Object sendSegment$volatile;
    private volatile /* synthetic */ long sendersAndCloseStatus$volatile;

    static {
        Unsafe unsafe = fy.a;
        F = unsafe.objectFieldOffset(z11.class.getDeclaredField("sendersAndCloseStatus$volatile"));
        c = AtomicLongFieldUpdater.newUpdater(z11.class, "receivers$volatile");
        y = unsafe.objectFieldOffset(z11.class.getDeclaredField("receivers$volatile"));
        d = AtomicLongFieldUpdater.newUpdater(z11.class, "bufferEnd$volatile");
        n = unsafe.objectFieldOffset(z11.class.getDeclaredField("bufferEnd$volatile"));
        e = AtomicLongFieldUpdater.newUpdater(z11.class, "completedExpandBuffersAndPauseFlag$volatile");
        w = unsafe.objectFieldOffset(z11.class.getDeclaredField("completedExpandBuffersAndPauseFlag$volatile"));
        E = unsafe.objectFieldOffset(z11.class.getDeclaredField("sendSegment$volatile"));
        f = AtomicReferenceFieldUpdater.newUpdater(z11.class, Object.class, "receiveSegment$volatile");
        x = unsafe.objectFieldOffset(z11.class.getDeclaredField("receiveSegment$volatile"));
        r = unsafe.objectFieldOffset(z11.class.getDeclaredField("bufferEndSegment$volatile"));
        h = unsafe.objectFieldOffset(z11.class.getDeclaredField("_closeCause$volatile"));
        s = unsafe.objectFieldOffset(z11.class.getDeclaredField("closeHandler$volatile"));
    }

    public z11(int i) {
        this.a = i;
        if (i < 0) {
            vpa.c(te4.n(i, "Invalid channel capacity: ", ", should be >=0"));
            throw null;
        }
        qk1 qk1Var = b21.a;
        this.bufferEnd$volatile = i != 0 ? i != Integer.MAX_VALUE ? i : Long.MAX_VALUE : 0L;
        this.completedExpandBuffersAndPauseFlag$volatile = j();
        qk1 qk1Var2 = new qk1(0L, null, this, 3);
        this.sendSegment$volatile = qk1Var2;
        this.receiveSegment$volatile = qk1Var2;
        if (v()) {
            qk1Var2 = b21.a;
            qk1Var2.getClass();
        }
        this.bufferEndSegment$volatile = qk1Var2;
        this._closeCause$volatile = b21.s;
    }

    public static boolean B(Object obj) {
        if (!(obj instanceof vb1)) {
            no5.h(obj, "Unexpected waiter: ");
            return false;
        }
        vb1 vb1Var = (vb1) obj;
        qk1 qk1Var = b21.a;
        ky5 b2 = vb1Var.b(icc.a, null);
        if (b2 == null) {
            return false;
        }
        vb1Var.e(b2);
        return true;
    }

    public final boolean A(Object obj, Object obj2) {
        if (!(obj instanceof y11)) {
            if (!(obj instanceof vb1)) {
                no5.h(obj, "Unexpected receiver type: ");
                return false;
            }
            vb1 vb1Var = (vb1) obj;
            qk1 qk1Var = b21.a;
            ky5 b2 = vb1Var.b(obj2, null);
            if (b2 == null) {
                return false;
            }
            vb1Var.e(b2);
            return true;
        }
        y11 y11Var = (y11) obj;
        xb1 xb1Var = y11Var.b;
        xb1Var.getClass();
        y11Var.b = null;
        y11Var.a = obj2;
        Boolean bool = Boolean.TRUE;
        qk1 qk1Var2 = b21.a;
        ky5 b3 = xb1Var.b(bool, null);
        if (b3 == null) {
            return false;
        }
        xb1Var.e(b3);
        return true;
    }

    public final Object C(qk1 qk1Var, int i, long j, Object obj) {
        AtomicReferenceArray atomicReferenceArray = qk1Var.h;
        Object l = qk1Var.l(i);
        long j2 = F;
        if (l == null) {
            if (j >= (fy.a.getLongVolatile(this, j2) & 1152921504606846975L)) {
                if (obj == null) {
                    return b21.n;
                }
                if (qk1Var.k(i, l, obj)) {
                    g();
                    return b21.m;
                }
            }
        } else if (l == b21.d && qk1Var.k(i, l, b21.i)) {
            g();
            Object obj2 = atomicReferenceArray.get(i << 1);
            qk1Var.n(i, null);
            return obj2;
        }
        while (true) {
            Object l2 = qk1Var.l(i);
            if (l2 == null || l2 == b21.e) {
                if (j < (fy.a.getLongVolatile(this, j2) & 1152921504606846975L)) {
                    if (qk1Var.k(i, l2, b21.h)) {
                        g();
                        return b21.o;
                    }
                } else {
                    if (obj == null) {
                        return b21.n;
                    }
                    if (qk1Var.k(i, l2, obj)) {
                        g();
                        return b21.m;
                    }
                }
            } else if (l2 != b21.d) {
                ky5 ky5Var = b21.j;
                if (l2 == ky5Var) {
                    return b21.o;
                }
                if (l2 == b21.h) {
                    return b21.o;
                }
                if (l2 == b21.l) {
                    g();
                    return b21.o;
                }
                if (l2 != b21.g && qk1Var.k(i, l2, b21.f)) {
                    boolean z = l2 instanceof src;
                    if (z) {
                        l2 = ((src) l2).a;
                    }
                    if (B(l2)) {
                        qk1Var.o(i, b21.i);
                        g();
                        Object obj3 = atomicReferenceArray.get(i << 1);
                        qk1Var.n(i, null);
                        return obj3;
                    }
                    qk1Var.o(i, ky5Var);
                    qk1Var.i();
                    if (z) {
                        g();
                    }
                    return b21.o;
                }
            } else if (qk1Var.k(i, l2, b21.i)) {
                g();
                Object obj4 = atomicReferenceArray.get(i << 1);
                qk1Var.n(i, null);
                return obj4;
            }
        }
    }

    public final int D(qk1 qk1Var, int i, Object obj, long j, Object obj2, boolean z) {
        qk1Var.n(i, obj);
        if (z) {
            return E(qk1Var, i, obj, j, obj2, z);
        }
        Object l = qk1Var.l(i);
        if (l == null) {
            if (b(j)) {
                if (qk1Var.k(i, null, b21.d)) {
                    return 1;
                }
            } else {
                if (obj2 == null) {
                    return 3;
                }
                if (qk1Var.k(i, null, obj2)) {
                    return 2;
                }
            }
        } else if (l instanceof rrc) {
            qk1Var.n(i, null);
            if (A(l, obj)) {
                qk1Var.o(i, b21.i);
                return 0;
            }
            ky5 ky5Var = b21.k;
            if (qk1Var.h.getAndSet((i << 1) + 1, ky5Var) == ky5Var) {
                return 5;
            }
            qk1Var.m(i, true);
            return 5;
        }
        return E(qk1Var, i, obj, j, obj2, z);
    }

    public final int E(qk1 qk1Var, int i, Object obj, long j, Object obj2, boolean z) {
        while (true) {
            Object l = qk1Var.l(i);
            if (l == null) {
                if (!b(j) || z) {
                    if (z) {
                        if (qk1Var.k(i, null, b21.j)) {
                            qk1Var.i();
                            return 4;
                        }
                    } else {
                        if (obj2 == null) {
                            return 3;
                        }
                        if (qk1Var.k(i, null, obj2)) {
                            return 2;
                        }
                    }
                } else if (qk1Var.k(i, null, b21.d)) {
                    break;
                }
            } else {
                if (l != b21.e) {
                    ky5 ky5Var = b21.k;
                    if (l == ky5Var) {
                        qk1Var.n(i, null);
                        return 5;
                    }
                    if (l == b21.h) {
                        qk1Var.n(i, null);
                        return 5;
                    }
                    if (l == b21.l) {
                        qk1Var.n(i, null);
                        t();
                        return 4;
                    }
                    qk1Var.n(i, null);
                    if (l instanceof src) {
                        l = ((src) l).a;
                    }
                    if (A(l, obj)) {
                        qk1Var.o(i, b21.i);
                        return 0;
                    }
                    if (qk1Var.h.getAndSet((i << 1) + 1, ky5Var) != ky5Var) {
                        qk1Var.m(i, true);
                    }
                    return 5;
                }
                if (qk1Var.k(i, l, b21.d)) {
                    break;
                }
            }
        }
        return 1;
    }

    public final void F(long j) {
        z11 z11Var = this;
        if (z11Var.v()) {
            return;
        }
        while (z11Var.j() <= j) {
            z11Var = this;
        }
        int i = b21.c;
        int i2 = 0;
        while (true) {
            long j2 = w;
            if (i2 < i) {
                long j3 = z11Var.j();
                if (j3 == (fy.a.getLongVolatile(z11Var, j2) & 4611686018427387903L) && j3 == z11Var.j()) {
                    return;
                } else {
                    i2++;
                }
            } else {
                while (true) {
                    Unsafe unsafe = fy.a;
                    long longVolatile = unsafe.getLongVolatile(z11Var, j2);
                    if (unsafe.compareAndSwapLong(z11Var, w, longVolatile, 4611686018427387904L + (longVolatile & 4611686018427387903L))) {
                        break;
                    } else {
                        z11Var = this;
                    }
                }
                while (true) {
                    long j4 = z11Var.j();
                    Unsafe unsafe2 = fy.a;
                    long longVolatile2 = unsafe2.getLongVolatile(z11Var, j2);
                    long j5 = longVolatile2 & 4611686018427387903L;
                    boolean z = (longVolatile2 & 4611686018427387904L) != 0;
                    if (j4 == j5 && j4 == z11Var.j()) {
                        break;
                    }
                    if (z) {
                        z11Var = this;
                    } else {
                        z11Var = this;
                        unsafe2.compareAndSwapLong(z11Var, w, longVolatile2, j5 + 4611686018427387904L);
                    }
                }
                while (true) {
                    Unsafe unsafe3 = fy.a;
                    long longVolatile3 = unsafe3.getLongVolatile(z11Var, j2);
                    if (unsafe3.compareAndSwapLong(z11Var, w, longVolatile3, longVolatile3 & 4611686018427387903L)) {
                        return;
                    } else {
                        z11Var = this;
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0152 A[RETURN] */
    @Override // g7a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(fy2 fy2Var, Object obj) {
        Object obj2;
        Object obj3;
        Object q;
        Object obj4;
        String str;
        int i;
        z11 z11Var = this;
        Unsafe unsafe = fy.a;
        long j = E;
        qk1 qk1Var = (qk1) unsafe.getObjectVolatile(z11Var, j);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = b;
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(z11Var);
            long j2 = andIncrement & 1152921504606846975L;
            boolean r2 = z11Var.r(andIncrement, false);
            int i2 = b21.b;
            long j3 = i2;
            long j4 = j2 / j3;
            int i3 = (int) (j2 % j3);
            long j5 = qk1Var.d;
            Object obj5 = bz2.a;
            obj2 = icc.a;
            if (j5 != j4) {
                qk1 i4 = z11Var.i(j4, qk1Var);
                if (i4 != null) {
                    qk1Var = i4;
                } else if (r2) {
                    Object x2 = x(fy2Var, obj);
                    if (x2 == obj5) {
                        return x2;
                    }
                }
            }
            int D = z11Var.D(qk1Var, i3, obj, j2, null, r2);
            if (D == 0) {
                qk1Var.b();
                return obj2;
            }
            if (D == 1) {
                break;
            }
            if (D != 2) {
                if (D == 3) {
                    xb1 a = lyd.a(hte.a(fy2Var));
                    try {
                        int D2 = D(qk1Var, i3, obj, j2, a, false);
                        if (D2 != 0) {
                            if (D2 == 1) {
                                obj3 = obj5;
                                a.resumeWith(obj2);
                            } else if (D2 != 2) {
                                if (D2 != 4) {
                                    String str2 = "unexpected";
                                    if (D2 != 5) {
                                        throw new IllegalStateException("unexpected");
                                    }
                                    qk1Var.b();
                                    qk1 qk1Var2 = (qk1) fy.a.getObjectVolatile(this, j);
                                    while (true) {
                                        long andIncrement2 = atomicLongFieldUpdater.getAndIncrement(this);
                                        long j6 = andIncrement2 & 1152921504606846975L;
                                        boolean r3 = r(andIncrement2, false);
                                        int i5 = b21.b;
                                        AtomicLongFieldUpdater atomicLongFieldUpdater2 = atomicLongFieldUpdater;
                                        long j7 = i5;
                                        obj3 = obj5;
                                        long j8 = j6 / j7;
                                        int i6 = (int) (j6 % j7);
                                        if (qk1Var2.d != j8) {
                                            qk1 i7 = i(j8, qk1Var2);
                                            if (i7 != null) {
                                                str = str2;
                                                i = i6;
                                                qk1Var2 = i7;
                                            } else {
                                                if (r3) {
                                                    break;
                                                }
                                                atomicLongFieldUpdater = atomicLongFieldUpdater2;
                                                obj5 = obj3;
                                            }
                                        } else {
                                            str = str2;
                                            i = i6;
                                        }
                                        int D3 = D(qk1Var2, i, obj, j6, a, r3);
                                        if (D3 == 0) {
                                            qk1Var2.b();
                                            break;
                                        }
                                        if (D3 == 1) {
                                            break;
                                        }
                                        if (D3 != 2) {
                                            if (D3 == 3) {
                                                throw new IllegalStateException(str);
                                            }
                                            if (D3 != 4) {
                                                if (D3 == 5) {
                                                    qk1Var2.b();
                                                }
                                                str2 = str;
                                                atomicLongFieldUpdater = atomicLongFieldUpdater2;
                                                obj5 = obj3;
                                            } else if (j6 < m()) {
                                                qk1Var2.b();
                                            }
                                        } else if (r3) {
                                            qk1Var2.i();
                                        } else {
                                            a.a(qk1Var2, i + i5);
                                        }
                                    }
                                } else {
                                    obj3 = obj5;
                                    if (j2 < m()) {
                                        qk1Var.b();
                                    }
                                }
                                y(obj, a);
                            } else {
                                obj3 = obj5;
                                a.a(qk1Var, i3 + i2);
                            }
                            q = a.q();
                            obj4 = obj3;
                            if (q != obj4) {
                                q = obj2;
                            }
                            if (q != obj4) {
                                return q;
                            }
                        } else {
                            obj3 = obj5;
                            qk1Var.b();
                        }
                        a.resumeWith(obj2);
                        q = a.q();
                        obj4 = obj3;
                        if (q != obj4) {
                        }
                        if (q != obj4) {
                            break;
                        }
                    } catch (Throwable th) {
                        a.z();
                        throw th;
                    }
                } else if (D != 4) {
                    if (D == 5) {
                        qk1Var.b();
                    }
                    z11Var = this;
                } else {
                    if (j2 < m()) {
                        qk1Var.b();
                    }
                    Object x3 = x(fy2Var, obj);
                    if (x3 == obj5) {
                        return x3;
                    }
                }
            } else if (r2) {
                qk1Var.i();
                Object x4 = x(fy2Var, obj);
                if (x4 == obj5) {
                    return x4;
                }
            }
        }
        return obj2;
    }

    public final boolean b(long j) {
        return j < j() || j < m() + ((long) this.a);
    }

    public final boolean c(Throwable th, boolean z) {
        boolean z2;
        Unsafe unsafe;
        long j;
        long longVolatile;
        long j2;
        Object objectVolatile;
        Unsafe unsafe2;
        Unsafe unsafe3;
        long j3;
        long longVolatile2;
        z11 z11Var = this;
        if (z) {
            while (true) {
                Unsafe unsafe4 = fy.a;
                long j4 = F;
                long longVolatile3 = unsafe4.getLongVolatile(z11Var, j4);
                if (((int) (longVolatile3 >> 60)) != 0) {
                    break;
                }
                qk1 qk1Var = b21.a;
                if (unsafe4.compareAndSwapLong(z11Var, j4, longVolatile3, (longVolatile3 & 1152921504606846975L) + 1152921504606846976L)) {
                    break;
                }
                z11Var = this;
            }
        }
        ky5 ky5Var = b21.s;
        while (true) {
            Unsafe unsafe5 = fy.a;
            long j5 = h;
            if (unsafe5.compareAndSwapObject(this, j5, ky5Var, th)) {
                z2 = true;
                break;
            }
            if (unsafe5.getObjectVolatile(this, j5) != ky5Var) {
                z2 = false;
                break;
            }
        }
        if (z) {
            do {
                unsafe3 = fy.a;
                j3 = F;
                longVolatile2 = unsafe3.getLongVolatile(this, j3);
            } while (!unsafe3.compareAndSwapLong(this, j3, longVolatile2, (longVolatile2 & 1152921504606846975L) + 3458764513820540928L));
        } else {
            do {
                unsafe = fy.a;
                j = F;
                longVolatile = unsafe.getLongVolatile(this, j);
                int i = (int) (longVolatile >> 60);
                if (i == 0) {
                    j2 = (longVolatile & 1152921504606846975L) + 2305843009213693952L;
                } else {
                    if (i != 1) {
                        break;
                    }
                    j2 = (longVolatile & 1152921504606846975L) + 3458764513820540928L;
                }
            } while (!unsafe.compareAndSwapLong(this, j, longVolatile, j2));
        }
        t();
        if (z2) {
            loop3: while (true) {
                Unsafe unsafe6 = fy.a;
                long j6 = s;
                objectVolatile = unsafe6.getObjectVolatile(this, j6);
                ky5 ky5Var2 = objectVolatile == null ? b21.q : b21.r;
                do {
                    unsafe2 = fy.a;
                    if (unsafe2.compareAndSwapObject(this, s, objectVolatile, ky5Var2)) {
                        break loop3;
                    }
                } while (unsafe2.getObjectVolatile(this, j6) == objectVolatile);
            }
            if (objectVolatile != null) {
                tac.a(1, objectVolatile);
                ((ws4) objectVolatile).invoke(k());
                return z2;
            }
        }
        return z2;
    }

    @Override // xf1
    public final void cancel(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new CancellationException("Channel was cancelled");
        }
        c(cancellationException, true);
    }

    @Override // g7a
    public Object d(Object obj) {
        z11 z11Var = this;
        Unsafe unsafe = fy.a;
        long j = 1152921504606846975L;
        boolean z = z11Var.r(unsafe.getLongVolatile(z11Var, F), false) ? false : !z11Var.b(r2 & 1152921504606846975L);
        ok1 ok1Var = pk1.b;
        if (z) {
            return ok1Var;
        }
        Object obj2 = b21.j;
        qk1 qk1Var = (qk1) unsafe.getObjectVolatile(z11Var, E);
        while (true) {
            long andIncrement = b.getAndIncrement(z11Var);
            long j2 = andIncrement & j;
            boolean r2 = z11Var.r(andIncrement, false);
            int i = b21.b;
            long j3 = i;
            long j4 = j2 / j3;
            int i2 = (int) (j2 % j3);
            if (qk1Var.d != j4) {
                qk1 i3 = z11Var.i(j4, qk1Var);
                if (i3 != null) {
                    qk1Var = i3;
                } else {
                    if (r2) {
                        return new nk1(z11Var.n());
                    }
                    j = 1152921504606846975L;
                }
            }
            int D = z11Var.D(qk1Var, i2, obj, j2, obj2, r2);
            icc iccVar = icc.a;
            if (D == 0) {
                qk1Var.b();
                return iccVar;
            }
            if (D == 1) {
                return iccVar;
            }
            if (D == 2) {
                if (r2) {
                    qk1Var.i();
                    return new nk1(n());
                }
                rrc rrcVar = obj2 instanceof rrc ? (rrc) obj2 : null;
                if (rrcVar != null) {
                    rrcVar.a(qk1Var, i2 + i);
                }
                qk1Var.i();
                return ok1Var;
            }
            if (D == 3) {
                okb.g("unexpected");
                return null;
            }
            if (D == 4) {
                if (j2 < m()) {
                    qk1Var.b();
                }
                return new nk1(n());
            }
            if (D == 5) {
                qk1Var.b();
            }
            j = 1152921504606846975L;
            z11Var = this;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x0093, code lost:
    
        r0 = (qk1) ((ts2) fy.a.getObjectVolatile(r0, ts2.b));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final qk1 e(long j) {
        ts2 ts2Var;
        long j2;
        Unsafe unsafe;
        long j3;
        Unsafe unsafe2 = fy.a;
        Object objectVolatile = unsafe2.getObjectVolatile(this, r);
        qk1 qk1Var = (qk1) unsafe2.getObjectVolatile(this, E);
        if (qk1Var.d > ((qk1) objectVolatile).d) {
            objectVolatile = qk1Var;
        }
        qk1 qk1Var2 = (qk1) unsafe2.getObjectVolatile(this, x);
        if (qk1Var2.d > ((qk1) objectVolatile).d) {
            objectVolatile = qk1Var2;
        }
        ts2 ts2Var2 = (ts2) objectVolatile;
        loop0: while (true) {
            ts2Var = ts2Var2;
            while (true) {
                int i = ts2.c;
                ts2Var.getClass();
                Object objectVolatile2 = fy.a.getObjectVolatile(ts2Var, ts2.a);
                ky5 ky5Var = df3.a;
                if (objectVolatile2 == ky5Var) {
                    break loop0;
                }
                ts2Var2 = (ts2) objectVolatile2;
                if (ts2Var2 == null) {
                    do {
                        unsafe = fy.a;
                        j3 = ts2.a;
                        if (unsafe.compareAndSwapObject(ts2Var, j3, (Object) null, ky5Var)) {
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(ts2Var, j3) == null);
                }
            }
        }
        qk1 qk1Var3 = (qk1) ts2Var;
        if (u()) {
            qk1 qk1Var4 = qk1Var3;
            loop3: do {
                int i2 = b21.b - 1;
                while (true) {
                    if (-1 >= i2) {
                        break;
                    }
                    j2 = (qk1Var4.d * b21.b) + i2;
                    if (j2 < m()) {
                        break loop3;
                    }
                    while (true) {
                        Object l = qk1Var4.l(i2);
                        if (l != null && l != b21.e) {
                            if (l == b21.d) {
                                break loop3;
                            }
                        } else {
                            if (qk1Var4.k(i2, l, b21.l)) {
                                qk1Var4.i();
                                break;
                            }
                        }
                    }
                    i2--;
                }
            } while (qk1Var4 != null);
            j2 = -1;
            if (j2 != -1) {
                f(j2);
            }
        }
        Object obj = null;
        loop6: for (qk1 qk1Var5 = qk1Var3; qk1Var5 != null; qk1Var5 = (qk1) ((ts2) fy.a.getObjectVolatile(qk1Var5, ts2.b))) {
            for (int i3 = b21.b - 1; -1 < i3; i3--) {
                if ((qk1Var5.d * b21.b) + i3 < j) {
                    break loop6;
                }
                while (true) {
                    Object l2 = qk1Var5.l(i3);
                    if (l2 != null && l2 != b21.e) {
                        if (!(l2 instanceof src)) {
                            if (!(l2 instanceof rrc)) {
                                break;
                            }
                            if (qk1Var5.k(i3, l2, b21.l)) {
                                obj = bte.a(obj, l2);
                                qk1Var5.m(i3, true);
                                break;
                            }
                        } else {
                            if (qk1Var5.k(i3, l2, b21.l)) {
                                obj = bte.a(obj, ((src) l2).a);
                                qk1Var5.m(i3, true);
                                break;
                            }
                        }
                    } else {
                        if (qk1Var5.k(i3, l2, b21.l)) {
                            qk1Var5.i();
                            break;
                        }
                    }
                }
            }
        }
        if (obj != null) {
            if (!(obj instanceof ArrayList)) {
                z((rrc) obj, true);
                return qk1Var3;
            }
            ArrayList arrayList = (ArrayList) obj;
            for (int size = arrayList.size() - 1; -1 < size; size--) {
                z((rrc) arrayList.get(size), true);
            }
        }
        return qk1Var3;
    }

    public final void f(long j) {
        qk1 qk1Var = (qk1) fy.a.getObjectVolatile(this, x);
        while (true) {
            Unsafe unsafe = fy.a;
            long j2 = y;
            long longVolatile = unsafe.getLongVolatile(this, j2);
            if (j < Math.max(this.a + longVolatile, this.j())) {
                return;
            }
            z11 z11Var = this;
            if (unsafe.compareAndSwapLong(z11Var, j2, longVolatile, 1 + longVolatile)) {
                long j3 = b21.b;
                long j4 = longVolatile / j3;
                int i = (int) (longVolatile % j3);
                if (qk1Var.d != j4) {
                    qk1 h2 = z11Var.h(j4, qk1Var);
                    if (h2 != null) {
                        qk1Var = h2;
                    }
                }
                qk1 qk1Var2 = qk1Var;
                if (z11Var.C(qk1Var2, i, longVolatile, null) != b21.o) {
                    qk1Var2.b();
                } else if (longVolatile < z11Var.o()) {
                    qk1Var2.b();
                }
                this = z11Var;
                qk1Var = qk1Var2;
            }
            this = z11Var;
        }
    }

    public final void g() {
        Object b2;
        Unsafe unsafe;
        if (v()) {
            return;
        }
        Unsafe unsafe2 = fy.a;
        long j = r;
        qk1 qk1Var = (qk1) unsafe2.getObjectVolatile(this, j);
        loop0: while (true) {
            long andIncrement = d.getAndIncrement(this);
            long j2 = andIncrement / b21.b;
            if (o() <= andIncrement) {
                if (qk1Var.d < j2 && qk1Var.c() != null) {
                    w(j2, qk1Var);
                }
                p(1L);
                return;
            }
            if (qk1Var.d != j2) {
                a21 a21Var = a21.a;
                while (true) {
                    b2 = df3.b(qk1Var, j2, a21Var);
                    if (w1f.b(b2)) {
                        break;
                    }
                    a2a a = w1f.a(b2);
                    while (true) {
                        a2a a2aVar = (a2a) fy.a.getObjectVolatile(this, j);
                        if (a2aVar.d >= a.d) {
                            break;
                        }
                        if (a.j()) {
                            do {
                                unsafe = fy.a;
                                if (unsafe.compareAndSwapObject(this, r, a2aVar, a)) {
                                    if (a2aVar.f()) {
                                        a2aVar.e();
                                    }
                                }
                            } while (unsafe.getObjectVolatile(this, j) == a2aVar);
                            if (a.f()) {
                                a.e();
                            }
                        }
                    }
                }
                qk1 qk1Var2 = null;
                if (w1f.b(b2)) {
                    t();
                    w(j2, qk1Var);
                    p(1L);
                } else {
                    qk1 qk1Var3 = (qk1) w1f.a(b2);
                    long j3 = qk1Var3.d;
                    if (j3 > j2) {
                        long j4 = b21.b * j3;
                        if (fy.a.compareAndSwapLong(this, n, 1 + andIncrement, j4)) {
                            p(j4 - andIncrement);
                        } else {
                            p(1L);
                        }
                    } else {
                        qk1Var2 = qk1Var3;
                    }
                }
                if (qk1Var2 != null) {
                    qk1Var = qk1Var2;
                } else {
                    continue;
                }
            }
            int i = (int) (andIncrement % b21.b);
            Object l = qk1Var.l(i);
            boolean z = l instanceof rrc;
            long j5 = y;
            if (!z || andIncrement < fy.a.getLongVolatile(this, j5) || !qk1Var.k(i, l, b21.g)) {
                while (true) {
                    Object l2 = qk1Var.l(i);
                    if (!(l2 instanceof rrc)) {
                        if (l2 != b21.j) {
                            if (l2 != null) {
                                if (l2 == b21.d || l2 == b21.h || l2 == b21.i || l2 == b21.k || l2 == b21.l) {
                                    break loop0;
                                } else if (l2 != b21.f) {
                                    no5.h(l2, "Unexpected cell state: ");
                                    return;
                                }
                            } else if (qk1Var.k(i, l2, b21.e)) {
                                break loop0;
                            }
                        } else {
                            break;
                        }
                    } else if (andIncrement < fy.a.getLongVolatile(this, j5)) {
                        if (qk1Var.k(i, l2, new src((rrc) l2))) {
                            break loop0;
                        }
                    } else if (qk1Var.k(i, l2, b21.g)) {
                        if (B(l2)) {
                            qk1Var.o(i, b21.d);
                            break;
                        } else {
                            qk1Var.o(i, b21.j);
                            qk1Var.i();
                        }
                    }
                }
                p(1L);
            } else if (B(l)) {
                qk1Var.o(i, b21.d);
                break;
            } else {
                qk1Var.o(i, b21.j);
                qk1Var.i();
                p(1L);
            }
        }
        p(1L);
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x00c2, code lost:
    
        if (r8.f() == false) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00c4, code lost:
    
        r8.e();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final qk1 h(long j, qk1 qk1Var) {
        Object b2;
        qk1 qk1Var2;
        Unsafe unsafe;
        long j2;
        long longVolatile;
        Unsafe unsafe2;
        qk1 qk1Var3 = b21.a;
        a21 a21Var = a21.a;
        loop0: while (true) {
            b2 = df3.b(qk1Var, j, a21Var);
            if (w1f.b(b2)) {
                break;
            }
            a2a a = w1f.a(b2);
            while (true) {
                Unsafe unsafe3 = fy.a;
                long j3 = x;
                a2a a2aVar = (a2a) unsafe3.getObjectVolatile(this, j3);
                if (a2aVar.d >= a.d) {
                    break loop0;
                }
                if (a.j()) {
                    do {
                        unsafe2 = fy.a;
                        if (unsafe2.compareAndSwapObject(this, x, a2aVar, a)) {
                            if (a2aVar.f()) {
                                a2aVar.e();
                            }
                        }
                    } while (unsafe2.getObjectVolatile(this, j3) == a2aVar);
                    if (a.f()) {
                        a.e();
                    }
                }
            }
        }
        if (w1f.b(b2)) {
            t();
            if (qk1Var.d * b21.b < o()) {
                qk1Var.b();
                return null;
            }
        } else {
            qk1 qk1Var4 = (qk1) w1f.a(b2);
            long j4 = qk1Var4.d;
            if (!v() && j <= j() / b21.b) {
                while (true) {
                    Unsafe unsafe4 = fy.a;
                    long j5 = r;
                    a2a a2aVar2 = (a2a) unsafe4.getObjectVolatile(this, j5);
                    if (a2aVar2.d >= j4 || !qk1Var4.j()) {
                        break;
                    }
                    while (true) {
                        Unsafe unsafe5 = fy.a;
                        qk1Var2 = qk1Var4;
                        if (unsafe5.compareAndSwapObject(this, r, a2aVar2, qk1Var4)) {
                            if (a2aVar2.f()) {
                                a2aVar2.e();
                            }
                        } else {
                            if (unsafe5.getObjectVolatile(this, j5) != a2aVar2) {
                                break;
                            }
                            qk1Var4 = qk1Var2;
                        }
                    }
                    qk1Var4 = qk1Var2;
                }
            }
            qk1Var2 = qk1Var4;
            if (j4 <= j) {
                return qk1Var2;
            }
            long j6 = j4 * b21.b;
            do {
                unsafe = fy.a;
                j2 = y;
                longVolatile = unsafe.getLongVolatile(this, j2);
                if (longVolatile >= j6) {
                    break;
                }
            } while (!unsafe.compareAndSwapLong(this, j2, longVolatile, j6));
            if (j4 * b21.b < o()) {
                qk1Var2.b();
            }
        }
        return null;
    }

    public final qk1 i(long j, qk1 qk1Var) {
        Object b2;
        qk1 qk1Var2;
        long j2;
        Unsafe unsafe;
        z11 z11Var = this;
        qk1 qk1Var3 = b21.a;
        a21 a21Var = a21.a;
        loop0: while (true) {
            b2 = df3.b(qk1Var, j, a21Var);
            if (w1f.b(b2)) {
                break;
            }
            a2a a = w1f.a(b2);
            while (true) {
                Unsafe unsafe2 = fy.a;
                long j3 = E;
                a2a a2aVar = (a2a) unsafe2.getObjectVolatile(z11Var, j3);
                if (a2aVar.d >= a.d) {
                    break loop0;
                }
                if (a.j()) {
                    do {
                        unsafe = fy.a;
                        if (unsafe.compareAndSwapObject(z11Var, E, a2aVar, a)) {
                            if (a2aVar.f()) {
                                a2aVar.e();
                            }
                        }
                    } while (unsafe.getObjectVolatile(z11Var, j3) == a2aVar);
                    if (a.f()) {
                        a.e();
                    }
                }
            }
        }
        qk1 qk1Var4 = null;
        if (w1f.b(b2)) {
            z11Var.t();
            if (qk1Var.d * b21.b >= z11Var.m()) {
                return null;
            }
            qk1Var.b();
            return null;
        }
        qk1 qk1Var5 = (qk1) w1f.a(b2);
        long j4 = qk1Var5.d;
        if (j4 <= j) {
            return qk1Var5;
        }
        long j5 = j4 * b21.b;
        while (true) {
            Unsafe unsafe3 = fy.a;
            long j6 = F;
            long longVolatile = unsafe3.getLongVolatile(z11Var, j6);
            long j7 = 1152921504606846975L & longVolatile;
            if (j7 >= j5) {
                qk1Var2 = qk1Var4;
                j2 = j4;
                break;
            }
            qk1Var2 = qk1Var4;
            j2 = j4;
            if (unsafe3.compareAndSwapLong(z11Var, j6, longVolatile, j7 + (((int) (longVolatile >> 60)) << 60))) {
                break;
            }
            z11Var = this;
            qk1Var4 = qk1Var2;
            j4 = j2;
        }
        if (j2 * b21.b >= m()) {
            return qk1Var2;
        }
        qk1Var5.b();
        return qk1Var2;
    }

    public final long j() {
        return fy.a.getLongVolatile(this, n);
    }

    public final Throwable k() {
        return (Throwable) fy.a.getObjectVolatile(this, h);
    }

    public final Throwable l() {
        Throwable k = k();
        return k == null ? new bl2("Channel was closed") : k;
    }

    public final long m() {
        return fy.a.getLongVolatile(this, y);
    }

    public final Throwable n() {
        Throwable k = k();
        return k == null ? new cl2("Channel was closed") : k;
    }

    public final long o() {
        return fy.a.getLongVolatile(this, F) & 1152921504606846975L;
    }

    public final void p(long j) {
        if ((e.addAndGet(this, j) & 4611686018427387904L) != 0) {
            while ((fy.a.getLongVolatile(this, w) & 4611686018427387904L) != 0) {
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:123:0x0157, code lost:
    
        fy.a.compareAndSwapLong(r11, z11.y, r7, r7 + 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x009d, code lost:
    
        r12 = (qk1) ((ts2) fy.a.getObjectVolatile(r12, ts2.b));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean r(long j, boolean z) {
        int i = (int) (j >> 60);
        if (i != 0 && i != 1) {
            if (i == 2) {
                e(j & 1152921504606846975L);
                if (z) {
                    while (true) {
                        Unsafe unsafe = fy.a;
                        long j2 = x;
                        qk1 qk1Var = (qk1) unsafe.getObjectVolatile(this, j2);
                        long m = m();
                        if (o() <= m) {
                            break;
                        }
                        long j3 = b21.b;
                        long j4 = m / j3;
                        if (qk1Var.d != j4 && (qk1Var = h(j4, qk1Var)) == null) {
                            if (((qk1) unsafe.getObjectVolatile(this, j2)).d < j4) {
                                break;
                            }
                        } else {
                            qk1Var.b();
                            int i2 = (int) (m % j3);
                            while (true) {
                                Object l = qk1Var.l(i2);
                                if (l == null || l == b21.e) {
                                    if (qk1Var.k(i2, l, b21.h)) {
                                        g();
                                        break;
                                    }
                                } else {
                                    if (l == b21.d) {
                                        break;
                                    }
                                    if (l != b21.j) {
                                        if (l != b21.l) {
                                            if (l != b21.i) {
                                                if (l != b21.h) {
                                                    if (l == b21.g) {
                                                        break;
                                                    }
                                                    if (l != b21.f && m == m()) {
                                                        break;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            } else {
                if (i != 3) {
                    throw new IllegalStateException(mk9.k(i, "unexpected close status: ").toString());
                }
                qk1 e2 = e(j & 1152921504606846975L);
                Object obj = null;
                loop0: do {
                    int i3 = b21.b - 1;
                    while (true) {
                        if (-1 >= i3) {
                            break;
                        }
                        long j5 = (e2.d * b21.b) + i3;
                        while (true) {
                            Object l2 = e2.l(i3);
                            if (l2 == b21.i) {
                                break loop0;
                            }
                            if (l2 == b21.d) {
                                if (j5 < m()) {
                                    break loop0;
                                }
                                if (e2.k(i3, l2, b21.l)) {
                                    e2.n(i3, null);
                                    e2.i();
                                    break;
                                }
                            } else if (l2 != b21.e && l2 != null) {
                                if (!(l2 instanceof rrc) && !(l2 instanceof src)) {
                                    ky5 ky5Var = b21.g;
                                    if (l2 == ky5Var || l2 == b21.f) {
                                        break loop0;
                                    }
                                    if (l2 != ky5Var) {
                                        break;
                                    }
                                } else {
                                    if (j5 < m()) {
                                        break loop0;
                                    }
                                    rrc rrcVar = l2 instanceof src ? ((src) l2).a : (rrc) l2;
                                    if (e2.k(i3, l2, b21.l)) {
                                        obj = bte.a(obj, rrcVar);
                                        e2.n(i3, null);
                                        e2.i();
                                        break;
                                    }
                                }
                            } else if (e2.k(i3, l2, b21.l)) {
                                e2.i();
                                break;
                            }
                        }
                        i3--;
                    }
                } while (e2 != null);
                if (obj != null) {
                    if (obj instanceof ArrayList) {
                        ArrayList arrayList = (ArrayList) obj;
                        for (int size = arrayList.size() - 1; -1 < size; size--) {
                            z((rrc) arrayList.get(size), false);
                        }
                    } else {
                        z((rrc) obj, false);
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final boolean s() {
        return r(fy.a.getLongVolatile(this, F), true);
    }

    public final void t() {
        r(fy.a.getLongVolatile(this, F), false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:92:0x0188, code lost:
    
        r3 = (qk1) r3.c();
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x018f, code lost:
    
        if (r3 != null) goto L77;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        Unsafe unsafe = fy.a;
        int longVolatile = (int) (unsafe.getLongVolatile(this, F) >> 60);
        if (longVolatile == 2) {
            sb.append("closed,");
        } else if (longVolatile == 3) {
            sb.append("cancelled,");
        }
        sb.append("capacity=" + this.a + ',');
        sb.append("data=[");
        int i = 0;
        List b2 = an2.b(unsafe.getObjectVolatile(this, x), unsafe.getObjectVolatile(this, E), unsafe.getObjectVolatile(this, r));
        ArrayList arrayList = new ArrayList();
        for (Object obj : b2) {
            if (((qk1) obj) != b21.a) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            no5.n();
            return null;
        }
        Object next = it.next();
        if (it.hasNext()) {
            long j = ((qk1) next).d;
            do {
                Object next2 = it.next();
                long j2 = ((qk1) next2).d;
                if (j > j2) {
                    next = next2;
                    j = j2;
                }
            } while (it.hasNext());
        }
        qk1 qk1Var = (qk1) next;
        long m = m();
        long o = o();
        loop2: while (true) {
            int i2 = b21.b;
            int i3 = i;
            while (true) {
                if (i3 >= i2) {
                    break;
                }
                long j3 = (qk1Var.d * b21.b) + i3;
                if (j3 >= o && j3 >= m) {
                    break loop2;
                }
                Object l = qk1Var.l(i3);
                Object obj2 = qk1Var.h.get(i3 << 1);
                if (l instanceof vb1) {
                    str = (j3 >= m || j3 < o) ? (j3 >= o || j3 < m) ? "cont" : "send" : "receive";
                } else if (l instanceof src) {
                    str = "EB(" + l + ')';
                } else if (pt5.a(l, b21.f) || pt5.a(l, b21.g)) {
                    str = "resuming_sender";
                } else {
                    if (l != null && !l.equals(b21.e) && !l.equals(b21.i) && !l.equals(b21.h) && !l.equals(b21.k) && !l.equals(b21.j) && !l.equals(b21.l)) {
                        str = l.toString();
                    }
                    i3++;
                }
                if (obj2 != null) {
                    sb.append("(" + str + ',' + obj2 + "),");
                } else {
                    sb.append(str + ',');
                }
                i3++;
            }
            i = 0;
        }
        if (sb.length() == 0) {
            throw new NoSuchElementException("Char sequence is empty.");
        }
        if (sb.charAt(sb.length() - 1) == ',') {
            sb.deleteCharAt(sb.length() - 1).getClass();
        }
        sb.append("]");
        return sb.toString();
    }

    public boolean u() {
        return false;
    }

    public final boolean v() {
        long j = j();
        return j == 0 || j == Long.MAX_VALUE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x005b, code lost:
    
        if (r5.f() == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x005d, code lost:
    
        r5.e();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void w(long j, qk1 qk1Var) {
        z11 z11Var;
        qk1 qk1Var2;
        qk1 qk1Var3;
        while (qk1Var.d < j && (qk1Var3 = (qk1) qk1Var.c()) != null) {
            qk1Var = qk1Var3;
        }
        while (true) {
            qk1 qk1Var4 = qk1Var;
            while (qk1Var4.d() && (qk1Var2 = (qk1) qk1Var4.c()) != null) {
                qk1Var4 = qk1Var2;
            }
            while (true) {
                Unsafe unsafe = fy.a;
                long j2 = r;
                a2a a2aVar = (a2a) unsafe.getObjectVolatile(this, j2);
                if (a2aVar.d >= qk1Var4.d) {
                    return;
                }
                if (!qk1Var4.j()) {
                    break;
                }
                while (true) {
                    Unsafe unsafe2 = fy.a;
                    z11Var = this;
                    if (unsafe2.compareAndSwapObject(z11Var, r, a2aVar, qk1Var4)) {
                        if (a2aVar.f()) {
                            a2aVar.e();
                            return;
                        }
                        return;
                    } else if (unsafe2.getObjectVolatile(z11Var, j2) != a2aVar) {
                        break;
                    } else {
                        this = z11Var;
                    }
                }
                this = z11Var;
            }
            qk1Var = qk1Var4;
        }
    }

    public final Object x(fy2 fy2Var, Object obj) {
        xb1 xb1Var = new xb1(1, hte.a(fy2Var));
        xb1Var.s();
        xb1Var.resumeWith(new ah9(n()));
        Object q = xb1Var.q();
        return q == bz2.a ? q : icc.a;
    }

    public final void y(Object obj, xb1 xb1Var) {
        xb1Var.resumeWith(new ah9(n()));
    }

    public final void z(rrc rrcVar, boolean z) {
        if (rrcVar instanceof vb1) {
            ((fy2) rrcVar).resumeWith(new ah9(z ? l() : n()));
            return;
        }
        if (!(rrcVar instanceof y11)) {
            no5.h(rrcVar, "Unexpected waiter: ");
            return;
        }
        y11 y11Var = (y11) rrcVar;
        xb1 xb1Var = y11Var.b;
        xb1Var.getClass();
        y11Var.b = null;
        y11Var.a = b21.l;
        Throwable k = y11Var.c.k();
        if (k == null) {
            xb1Var.resumeWith(Boolean.FALSE);
        } else {
            xb1Var.resumeWith(new ah9(k));
        }
    }
}
