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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public class x11 implements yf1 {
    public static final /* synthetic */ long E;
    public static final /* synthetic */ long F;
    public static final /* synthetic */ AtomicLongFieldUpdater b = AtomicLongFieldUpdater.newUpdater(x11.class, "sendersAndCloseStatus$volatile");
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
        Unsafe unsafe = qx.a;
        F = unsafe.objectFieldOffset(x11.class.getDeclaredField("sendersAndCloseStatus$volatile"));
        c = AtomicLongFieldUpdater.newUpdater(x11.class, "receivers$volatile");
        y = unsafe.objectFieldOffset(x11.class.getDeclaredField("receivers$volatile"));
        d = AtomicLongFieldUpdater.newUpdater(x11.class, "bufferEnd$volatile");
        n = unsafe.objectFieldOffset(x11.class.getDeclaredField("bufferEnd$volatile"));
        e = AtomicLongFieldUpdater.newUpdater(x11.class, "completedExpandBuffersAndPauseFlag$volatile");
        w = unsafe.objectFieldOffset(x11.class.getDeclaredField("completedExpandBuffersAndPauseFlag$volatile"));
        E = unsafe.objectFieldOffset(x11.class.getDeclaredField("sendSegment$volatile"));
        f = AtomicReferenceFieldUpdater.newUpdater(x11.class, Object.class, "receiveSegment$volatile");
        x = unsafe.objectFieldOffset(x11.class.getDeclaredField("receiveSegment$volatile"));
        r = unsafe.objectFieldOffset(x11.class.getDeclaredField("bufferEndSegment$volatile"));
        h = unsafe.objectFieldOffset(x11.class.getDeclaredField("_closeCause$volatile"));
        s = unsafe.objectFieldOffset(x11.class.getDeclaredField("closeHandler$volatile"));
    }

    public x11(int i) {
        this.a = i;
        if (i < 0) {
            cqa.h(jg4.n(i, "Invalid channel capacity: ", ", should be >=0"));
            throw null;
        }
        rk1 rk1Var = z11.a;
        this.bufferEnd$volatile = i != 0 ? i != Integer.MAX_VALUE ? i : Long.MAX_VALUE : 0L;
        this.completedExpandBuffersAndPauseFlag$volatile = j();
        rk1 rk1Var2 = new rk1(0L, null, this, 3);
        this.sendSegment$volatile = rk1Var2;
        this.receiveSegment$volatile = rk1Var2;
        if (v()) {
            rk1Var2 = z11.a;
            rk1Var2.getClass();
        }
        this.bufferEndSegment$volatile = rk1Var2;
        this._closeCause$volatile = z11.s;
    }

    public static boolean B(Object obj) {
        if (!(obj instanceof tb1)) {
            v95.h(obj, "Unexpected waiter: ");
            return false;
        }
        tb1 tb1Var = (tb1) obj;
        rk1 rk1Var = z11.a;
        iu5 b2 = tb1Var.b(gfc.a, null);
        if (b2 == null) {
            return false;
        }
        tb1Var.e(b2);
        return true;
    }

    public final boolean A(Object obj, Object obj2) {
        if (!(obj instanceof w11)) {
            if (!(obj instanceof tb1)) {
                v95.h(obj, "Unexpected receiver type: ");
                return false;
            }
            tb1 tb1Var = (tb1) obj;
            rk1 rk1Var = z11.a;
            iu5 b2 = tb1Var.b(obj2, null);
            if (b2 == null) {
                return false;
            }
            tb1Var.e(b2);
            return true;
        }
        w11 w11Var = (w11) obj;
        vb1 vb1Var = w11Var.b;
        vb1Var.getClass();
        w11Var.b = null;
        w11Var.a = obj2;
        Boolean bool = Boolean.TRUE;
        rk1 rk1Var2 = z11.a;
        iu5 b3 = vb1Var.b(bool, null);
        if (b3 == null) {
            return false;
        }
        vb1Var.e(b3);
        return true;
    }

    public final Object C(rk1 rk1Var, int i, long j, Object obj) {
        AtomicReferenceArray atomicReferenceArray = rk1Var.h;
        Object l = rk1Var.l(i);
        long j2 = F;
        if (l == null) {
            if (j >= (qx.a.getLongVolatile(this, j2) & 1152921504606846975L)) {
                if (obj == null) {
                    return z11.n;
                }
                if (rk1Var.k(i, l, obj)) {
                    g();
                    return z11.m;
                }
            }
        } else if (l == z11.d && rk1Var.k(i, l, z11.i)) {
            g();
            Object obj2 = atomicReferenceArray.get(i << 1);
            rk1Var.n(i, null);
            return obj2;
        }
        while (true) {
            Object l2 = rk1Var.l(i);
            if (l2 == null || l2 == z11.e) {
                if (j < (qx.a.getLongVolatile(this, j2) & 1152921504606846975L)) {
                    if (rk1Var.k(i, l2, z11.h)) {
                        g();
                        return z11.o;
                    }
                } else {
                    if (obj == null) {
                        return z11.n;
                    }
                    if (rk1Var.k(i, l2, obj)) {
                        g();
                        return z11.m;
                    }
                }
            } else if (l2 != z11.d) {
                iu5 iu5Var = z11.j;
                if (l2 == iu5Var) {
                    return z11.o;
                }
                if (l2 == z11.h) {
                    return z11.o;
                }
                if (l2 == z11.l) {
                    g();
                    return z11.o;
                }
                if (l2 != z11.g && rk1Var.k(i, l2, z11.f)) {
                    boolean z = l2 instanceof suc;
                    if (z) {
                        l2 = ((suc) l2).a;
                    }
                    if (B(l2)) {
                        rk1Var.o(i, z11.i);
                        g();
                        Object obj3 = atomicReferenceArray.get(i << 1);
                        rk1Var.n(i, null);
                        return obj3;
                    }
                    rk1Var.o(i, iu5Var);
                    rk1Var.i();
                    if (z) {
                        g();
                    }
                    return z11.o;
                }
            } else if (rk1Var.k(i, l2, z11.i)) {
                g();
                Object obj4 = atomicReferenceArray.get(i << 1);
                rk1Var.n(i, null);
                return obj4;
            }
        }
    }

    public final int D(rk1 rk1Var, int i, Object obj, long j, Object obj2, boolean z) {
        rk1Var.n(i, obj);
        if (z) {
            return E(rk1Var, i, obj, j, obj2, z);
        }
        Object l = rk1Var.l(i);
        if (l == null) {
            if (b(j)) {
                if (rk1Var.k(i, null, z11.d)) {
                    return 1;
                }
            } else {
                if (obj2 == null) {
                    return 3;
                }
                if (rk1Var.k(i, null, obj2)) {
                    return 2;
                }
            }
        } else if (l instanceof ruc) {
            rk1Var.n(i, null);
            if (A(l, obj)) {
                rk1Var.o(i, z11.i);
                return 0;
            }
            iu5 iu5Var = z11.k;
            if (rk1Var.h.getAndSet((i << 1) + 1, iu5Var) == iu5Var) {
                return 5;
            }
            rk1Var.m(i, true);
            return 5;
        }
        return E(rk1Var, i, obj, j, obj2, z);
    }

    public final int E(rk1 rk1Var, int i, Object obj, long j, Object obj2, boolean z) {
        while (true) {
            Object l = rk1Var.l(i);
            if (l == null) {
                if (!b(j) || z) {
                    if (z) {
                        if (rk1Var.k(i, null, z11.j)) {
                            rk1Var.i();
                            return 4;
                        }
                    } else {
                        if (obj2 == null) {
                            return 3;
                        }
                        if (rk1Var.k(i, null, obj2)) {
                            return 2;
                        }
                    }
                } else if (rk1Var.k(i, null, z11.d)) {
                    break;
                }
            } else {
                if (l != z11.e) {
                    iu5 iu5Var = z11.k;
                    if (l == iu5Var) {
                        rk1Var.n(i, null);
                        return 5;
                    }
                    if (l == z11.h) {
                        rk1Var.n(i, null);
                        return 5;
                    }
                    if (l == z11.l) {
                        rk1Var.n(i, null);
                        t();
                        return 4;
                    }
                    rk1Var.n(i, null);
                    if (l instanceof suc) {
                        l = ((suc) l).a;
                    }
                    if (A(l, obj)) {
                        rk1Var.o(i, z11.i);
                        return 0;
                    }
                    if (rk1Var.h.getAndSet((i << 1) + 1, iu5Var) != iu5Var) {
                        rk1Var.m(i, true);
                    }
                    return 5;
                }
                if (rk1Var.k(i, l, z11.d)) {
                    break;
                }
            }
        }
        return 1;
    }

    public final void F(long j) {
        x11 x11Var = this;
        if (x11Var.v()) {
            return;
        }
        while (x11Var.j() <= j) {
            x11Var = this;
        }
        int i = z11.c;
        int i2 = 0;
        while (true) {
            long j2 = w;
            if (i2 < i) {
                long j3 = x11Var.j();
                if (j3 == (qx.a.getLongVolatile(x11Var, j2) & 4611686018427387903L) && j3 == x11Var.j()) {
                    return;
                } else {
                    i2++;
                }
            } else {
                while (true) {
                    Unsafe unsafe = qx.a;
                    long longVolatile = unsafe.getLongVolatile(x11Var, j2);
                    if (unsafe.compareAndSwapLong(x11Var, w, longVolatile, 4611686018427387904L + (longVolatile & 4611686018427387903L))) {
                        break;
                    } else {
                        x11Var = this;
                    }
                }
                while (true) {
                    long j4 = x11Var.j();
                    Unsafe unsafe2 = qx.a;
                    long longVolatile2 = unsafe2.getLongVolatile(x11Var, j2);
                    long j5 = longVolatile2 & 4611686018427387903L;
                    boolean z = (longVolatile2 & 4611686018427387904L) != 0;
                    if (j4 == j5 && j4 == x11Var.j()) {
                        break;
                    }
                    if (z) {
                        x11Var = this;
                    } else {
                        x11Var = this;
                        unsafe2.compareAndSwapLong(x11Var, w, longVolatile2, j5 + 4611686018427387904L);
                    }
                }
                while (true) {
                    Unsafe unsafe3 = qx.a;
                    long longVolatile3 = unsafe3.getLongVolatile(x11Var, j2);
                    if (unsafe3.compareAndSwapLong(x11Var, w, longVolatile3, longVolatile3 & 4611686018427387903L)) {
                        return;
                    } else {
                        x11Var = this;
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0152 A[RETURN] */
    @Override // z9a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(wy2 wy2Var, Object obj) {
        Object obj2;
        Object obj3;
        Object q;
        Object obj4;
        String str;
        int i;
        x11 x11Var = this;
        Unsafe unsafe = qx.a;
        long j = E;
        rk1 rk1Var = (rk1) unsafe.getObjectVolatile(x11Var, j);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = b;
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(x11Var);
            long j2 = andIncrement & 1152921504606846975L;
            boolean r2 = x11Var.r(andIncrement, false);
            int i2 = z11.b;
            long j3 = i2;
            long j4 = j2 / j3;
            int i3 = (int) (j2 % j3);
            long j5 = rk1Var.d;
            Object obj5 = sz2.a;
            obj2 = gfc.a;
            if (j5 != j4) {
                rk1 i4 = x11Var.i(j4, rk1Var);
                if (i4 != null) {
                    rk1Var = i4;
                } else if (r2) {
                    Object x2 = x(wy2Var, obj);
                    if (x2 == obj5) {
                        return x2;
                    }
                }
            }
            int D = x11Var.D(rk1Var, i3, obj, j2, null, r2);
            if (D == 0) {
                rk1Var.b();
                return obj2;
            }
            if (D == 1) {
                break;
            }
            if (D != 2) {
                if (D == 3) {
                    vb1 a = b2e.a(rwe.a(wy2Var));
                    try {
                        int D2 = D(rk1Var, i3, obj, j2, a, false);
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
                                    rk1Var.b();
                                    rk1 rk1Var2 = (rk1) qx.a.getObjectVolatile(this, j);
                                    while (true) {
                                        long andIncrement2 = atomicLongFieldUpdater.getAndIncrement(this);
                                        long j6 = andIncrement2 & 1152921504606846975L;
                                        boolean r3 = r(andIncrement2, false);
                                        int i5 = z11.b;
                                        AtomicLongFieldUpdater atomicLongFieldUpdater2 = atomicLongFieldUpdater;
                                        long j7 = i5;
                                        obj3 = obj5;
                                        long j8 = j6 / j7;
                                        int i6 = (int) (j6 % j7);
                                        if (rk1Var2.d != j8) {
                                            rk1 i7 = i(j8, rk1Var2);
                                            if (i7 != null) {
                                                str = str2;
                                                i = i6;
                                                rk1Var2 = i7;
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
                                        int D3 = D(rk1Var2, i, obj, j6, a, r3);
                                        if (D3 == 0) {
                                            rk1Var2.b();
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
                                                    rk1Var2.b();
                                                }
                                                str2 = str;
                                                atomicLongFieldUpdater = atomicLongFieldUpdater2;
                                                obj5 = obj3;
                                            } else if (j6 < m()) {
                                                rk1Var2.b();
                                            }
                                        } else if (r3) {
                                            rk1Var2.i();
                                        } else {
                                            a.a(rk1Var2, i + i5);
                                        }
                                    }
                                } else {
                                    obj3 = obj5;
                                    if (j2 < m()) {
                                        rk1Var.b();
                                    }
                                }
                                y(obj, a);
                            } else {
                                obj3 = obj5;
                                a.a(rk1Var, i3 + i2);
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
                            rk1Var.b();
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
                        rk1Var.b();
                    }
                    x11Var = this;
                } else {
                    if (j2 < m()) {
                        rk1Var.b();
                    }
                    Object x3 = x(wy2Var, obj);
                    if (x3 == obj5) {
                        return x3;
                    }
                }
            } else if (r2) {
                rk1Var.i();
                Object x4 = x(wy2Var, obj);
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
        x11 x11Var = this;
        if (z) {
            while (true) {
                Unsafe unsafe4 = qx.a;
                long j4 = F;
                long longVolatile3 = unsafe4.getLongVolatile(x11Var, j4);
                if (((int) (longVolatile3 >> 60)) != 0) {
                    break;
                }
                rk1 rk1Var = z11.a;
                if (unsafe4.compareAndSwapLong(x11Var, j4, longVolatile3, (longVolatile3 & 1152921504606846975L) + 1152921504606846976L)) {
                    break;
                }
                x11Var = this;
            }
        }
        iu5 iu5Var = z11.s;
        while (true) {
            Unsafe unsafe5 = qx.a;
            long j5 = h;
            if (unsafe5.compareAndSwapObject(this, j5, iu5Var, th)) {
                z2 = true;
                break;
            }
            if (unsafe5.getObjectVolatile(this, j5) != iu5Var) {
                z2 = false;
                break;
            }
        }
        if (z) {
            do {
                unsafe3 = qx.a;
                j3 = F;
                longVolatile2 = unsafe3.getLongVolatile(this, j3);
            } while (!unsafe3.compareAndSwapLong(this, j3, longVolatile2, (longVolatile2 & 1152921504606846975L) + 3458764513820540928L));
        } else {
            do {
                unsafe = qx.a;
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
                Unsafe unsafe6 = qx.a;
                long j6 = s;
                objectVolatile = unsafe6.getObjectVolatile(this, j6);
                iu5 iu5Var2 = objectVolatile == null ? z11.q : z11.r;
                do {
                    unsafe2 = qx.a;
                    if (unsafe2.compareAndSwapObject(this, s, objectVolatile, iu5Var2)) {
                        break loop3;
                    }
                } while (unsafe2.getObjectVolatile(this, j6) == objectVolatile);
            }
            if (objectVolatile != null) {
                rdc.a(1, objectVolatile);
                ((mu4) objectVolatile).invoke(k());
                return z2;
            }
        }
        return z2;
    }

    @Override // yf1
    public final void cancel(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new CancellationException("Channel was cancelled");
        }
        c(cancellationException, true);
    }

    @Override // z9a
    public Object d(Object obj) {
        x11 x11Var = this;
        Unsafe unsafe = qx.a;
        long j = 1152921504606846975L;
        boolean z = x11Var.r(unsafe.getLongVolatile(x11Var, F), false) ? false : !x11Var.b(r2 & 1152921504606846975L);
        pk1 pk1Var = qk1.b;
        if (z) {
            return pk1Var;
        }
        Object obj2 = z11.j;
        rk1 rk1Var = (rk1) unsafe.getObjectVolatile(x11Var, E);
        while (true) {
            long andIncrement = b.getAndIncrement(x11Var);
            long j2 = andIncrement & j;
            boolean r2 = x11Var.r(andIncrement, false);
            int i = z11.b;
            long j3 = i;
            long j4 = j2 / j3;
            int i2 = (int) (j2 % j3);
            if (rk1Var.d != j4) {
                rk1 i3 = x11Var.i(j4, rk1Var);
                if (i3 != null) {
                    rk1Var = i3;
                } else {
                    if (r2) {
                        return new ok1(x11Var.n());
                    }
                    j = 1152921504606846975L;
                }
            }
            int D = x11Var.D(rk1Var, i2, obj, j2, obj2, r2);
            gfc gfcVar = gfc.a;
            if (D == 0) {
                rk1Var.b();
                return gfcVar;
            }
            if (D == 1) {
                return gfcVar;
            }
            if (D == 2) {
                if (r2) {
                    rk1Var.i();
                    return new ok1(n());
                }
                ruc rucVar = obj2 instanceof ruc ? (ruc) obj2 : null;
                if (rucVar != null) {
                    rucVar.a(rk1Var, i2 + i);
                }
                rk1Var.i();
                return pk1Var;
            }
            if (D == 3) {
                knb.g("unexpected");
                return null;
            }
            if (D == 4) {
                if (j2 < m()) {
                    rk1Var.b();
                }
                return new ok1(n());
            }
            if (D == 5) {
                rk1Var.b();
            }
            j = 1152921504606846975L;
            x11Var = this;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x0093, code lost:
    
        r0 = (rk1) ((it2) qx.a.getObjectVolatile(r0, it2.b));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final rk1 e(long j) {
        it2 it2Var;
        long j2;
        Unsafe unsafe;
        long j3;
        Unsafe unsafe2 = qx.a;
        Object objectVolatile = unsafe2.getObjectVolatile(this, r);
        rk1 rk1Var = (rk1) unsafe2.getObjectVolatile(this, E);
        if (rk1Var.d > ((rk1) objectVolatile).d) {
            objectVolatile = rk1Var;
        }
        rk1 rk1Var2 = (rk1) unsafe2.getObjectVolatile(this, x);
        if (rk1Var2.d > ((rk1) objectVolatile).d) {
            objectVolatile = rk1Var2;
        }
        it2 it2Var2 = (it2) objectVolatile;
        loop0: while (true) {
            it2Var = it2Var2;
            while (true) {
                int i = it2.c;
                it2Var.getClass();
                Object objectVolatile2 = qx.a.getObjectVolatile(it2Var, it2.a);
                iu5 iu5Var = tf3.a;
                if (objectVolatile2 == iu5Var) {
                    break loop0;
                }
                it2Var2 = (it2) objectVolatile2;
                if (it2Var2 == null) {
                    do {
                        unsafe = qx.a;
                        j3 = it2.a;
                        if (unsafe.compareAndSwapObject(it2Var, j3, (Object) null, iu5Var)) {
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(it2Var, j3) == null);
                }
            }
        }
        rk1 rk1Var3 = (rk1) it2Var;
        if (u()) {
            rk1 rk1Var4 = rk1Var3;
            loop3: do {
                int i2 = z11.b - 1;
                while (true) {
                    if (-1 >= i2) {
                        break;
                    }
                    j2 = (rk1Var4.d * z11.b) + i2;
                    if (j2 < m()) {
                        break loop3;
                    }
                    while (true) {
                        Object l = rk1Var4.l(i2);
                        if (l != null && l != z11.e) {
                            if (l == z11.d) {
                                break loop3;
                            }
                        } else {
                            if (rk1Var4.k(i2, l, z11.l)) {
                                rk1Var4.i();
                                break;
                            }
                        }
                    }
                    i2--;
                }
            } while (rk1Var4 != null);
            j2 = -1;
            if (j2 != -1) {
                f(j2);
            }
        }
        Object obj = null;
        loop6: for (rk1 rk1Var5 = rk1Var3; rk1Var5 != null; rk1Var5 = (rk1) ((it2) qx.a.getObjectVolatile(rk1Var5, it2.b))) {
            for (int i3 = z11.b - 1; -1 < i3; i3--) {
                if ((rk1Var5.d * z11.b) + i3 < j) {
                    break loop6;
                }
                while (true) {
                    Object l2 = rk1Var5.l(i3);
                    if (l2 != null && l2 != z11.e) {
                        if (!(l2 instanceof suc)) {
                            if (!(l2 instanceof ruc)) {
                                break;
                            }
                            if (rk1Var5.k(i3, l2, z11.l)) {
                                obj = lwe.a(obj, l2);
                                rk1Var5.m(i3, true);
                                break;
                            }
                        } else {
                            if (rk1Var5.k(i3, l2, z11.l)) {
                                obj = lwe.a(obj, ((suc) l2).a);
                                rk1Var5.m(i3, true);
                                break;
                            }
                        }
                    } else {
                        if (rk1Var5.k(i3, l2, z11.l)) {
                            rk1Var5.i();
                            break;
                        }
                    }
                }
            }
        }
        if (obj != null) {
            if (!(obj instanceof ArrayList)) {
                z((ruc) obj, true);
                return rk1Var3;
            }
            ArrayList arrayList = (ArrayList) obj;
            for (int size = arrayList.size() - 1; -1 < size; size--) {
                z((ruc) arrayList.get(size), true);
            }
        }
        return rk1Var3;
    }

    public final void f(long j) {
        rk1 rk1Var = (rk1) qx.a.getObjectVolatile(this, x);
        while (true) {
            Unsafe unsafe = qx.a;
            long j2 = y;
            long longVolatile = unsafe.getLongVolatile(this, j2);
            if (j < Math.max(this.a + longVolatile, this.j())) {
                return;
            }
            x11 x11Var = this;
            if (unsafe.compareAndSwapLong(x11Var, j2, longVolatile, 1 + longVolatile)) {
                long j3 = z11.b;
                long j4 = longVolatile / j3;
                int i = (int) (longVolatile % j3);
                if (rk1Var.d != j4) {
                    rk1 h2 = x11Var.h(j4, rk1Var);
                    if (h2 != null) {
                        rk1Var = h2;
                    }
                }
                rk1 rk1Var2 = rk1Var;
                if (x11Var.C(rk1Var2, i, longVolatile, null) != z11.o) {
                    rk1Var2.b();
                } else if (longVolatile < x11Var.o()) {
                    rk1Var2.b();
                }
                this = x11Var;
                rk1Var = rk1Var2;
            }
            this = x11Var;
        }
    }

    public final void g() {
        Object b2;
        Unsafe unsafe;
        if (v()) {
            return;
        }
        Unsafe unsafe2 = qx.a;
        long j = r;
        rk1 rk1Var = (rk1) unsafe2.getObjectVolatile(this, j);
        loop0: while (true) {
            long andIncrement = d.getAndIncrement(this);
            long j2 = andIncrement / z11.b;
            if (o() <= andIncrement) {
                if (rk1Var.d < j2 && rk1Var.c() != null) {
                    w(j2, rk1Var);
                }
                p(1L);
                return;
            }
            if (rk1Var.d != j2) {
                y11 y11Var = y11.a;
                while (true) {
                    b2 = tf3.b(rk1Var, j2, y11Var);
                    if (h5f.b(b2)) {
                        break;
                    }
                    s4a a = h5f.a(b2);
                    while (true) {
                        s4a s4aVar = (s4a) qx.a.getObjectVolatile(this, j);
                        if (s4aVar.d >= a.d) {
                            break;
                        }
                        if (a.j()) {
                            do {
                                unsafe = qx.a;
                                if (unsafe.compareAndSwapObject(this, r, s4aVar, a)) {
                                    if (s4aVar.f()) {
                                        s4aVar.e();
                                    }
                                }
                            } while (unsafe.getObjectVolatile(this, j) == s4aVar);
                            if (a.f()) {
                                a.e();
                            }
                        }
                    }
                }
                rk1 rk1Var2 = null;
                if (h5f.b(b2)) {
                    t();
                    w(j2, rk1Var);
                    p(1L);
                } else {
                    rk1 rk1Var3 = (rk1) h5f.a(b2);
                    long j3 = rk1Var3.d;
                    if (j3 > j2) {
                        long j4 = z11.b * j3;
                        if (qx.a.compareAndSwapLong(this, n, 1 + andIncrement, j4)) {
                            p(j4 - andIncrement);
                        } else {
                            p(1L);
                        }
                    } else {
                        rk1Var2 = rk1Var3;
                    }
                }
                if (rk1Var2 != null) {
                    rk1Var = rk1Var2;
                } else {
                    continue;
                }
            }
            int i = (int) (andIncrement % z11.b);
            Object l = rk1Var.l(i);
            boolean z = l instanceof ruc;
            long j5 = y;
            if (!z || andIncrement < qx.a.getLongVolatile(this, j5) || !rk1Var.k(i, l, z11.g)) {
                while (true) {
                    Object l2 = rk1Var.l(i);
                    if (!(l2 instanceof ruc)) {
                        if (l2 != z11.j) {
                            if (l2 != null) {
                                if (l2 == z11.d || l2 == z11.h || l2 == z11.i || l2 == z11.k || l2 == z11.l) {
                                    break loop0;
                                } else if (l2 != z11.f) {
                                    v95.h(l2, "Unexpected cell state: ");
                                    return;
                                }
                            } else if (rk1Var.k(i, l2, z11.e)) {
                                break loop0;
                            }
                        } else {
                            break;
                        }
                    } else if (andIncrement < qx.a.getLongVolatile(this, j5)) {
                        if (rk1Var.k(i, l2, new suc((ruc) l2))) {
                            break loop0;
                        }
                    } else if (rk1Var.k(i, l2, z11.g)) {
                        if (B(l2)) {
                            rk1Var.o(i, z11.d);
                            break;
                        } else {
                            rk1Var.o(i, z11.j);
                            rk1Var.i();
                        }
                    }
                }
                p(1L);
            } else if (B(l)) {
                rk1Var.o(i, z11.d);
                break;
            } else {
                rk1Var.o(i, z11.j);
                rk1Var.i();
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
    public final rk1 h(long j, rk1 rk1Var) {
        Object b2;
        rk1 rk1Var2;
        Unsafe unsafe;
        long j2;
        long longVolatile;
        Unsafe unsafe2;
        rk1 rk1Var3 = z11.a;
        y11 y11Var = y11.a;
        loop0: while (true) {
            b2 = tf3.b(rk1Var, j, y11Var);
            if (h5f.b(b2)) {
                break;
            }
            s4a a = h5f.a(b2);
            while (true) {
                Unsafe unsafe3 = qx.a;
                long j3 = x;
                s4a s4aVar = (s4a) unsafe3.getObjectVolatile(this, j3);
                if (s4aVar.d >= a.d) {
                    break loop0;
                }
                if (a.j()) {
                    do {
                        unsafe2 = qx.a;
                        if (unsafe2.compareAndSwapObject(this, x, s4aVar, a)) {
                            if (s4aVar.f()) {
                                s4aVar.e();
                            }
                        }
                    } while (unsafe2.getObjectVolatile(this, j3) == s4aVar);
                    if (a.f()) {
                        a.e();
                    }
                }
            }
        }
        if (h5f.b(b2)) {
            t();
            if (rk1Var.d * z11.b < o()) {
                rk1Var.b();
                return null;
            }
        } else {
            rk1 rk1Var4 = (rk1) h5f.a(b2);
            long j4 = rk1Var4.d;
            if (!v() && j <= j() / z11.b) {
                while (true) {
                    Unsafe unsafe4 = qx.a;
                    long j5 = r;
                    s4a s4aVar2 = (s4a) unsafe4.getObjectVolatile(this, j5);
                    if (s4aVar2.d >= j4 || !rk1Var4.j()) {
                        break;
                    }
                    while (true) {
                        Unsafe unsafe5 = qx.a;
                        rk1Var2 = rk1Var4;
                        if (unsafe5.compareAndSwapObject(this, r, s4aVar2, rk1Var4)) {
                            if (s4aVar2.f()) {
                                s4aVar2.e();
                            }
                        } else {
                            if (unsafe5.getObjectVolatile(this, j5) != s4aVar2) {
                                break;
                            }
                            rk1Var4 = rk1Var2;
                        }
                    }
                    rk1Var4 = rk1Var2;
                }
            }
            rk1Var2 = rk1Var4;
            if (j4 <= j) {
                return rk1Var2;
            }
            long j6 = j4 * z11.b;
            do {
                unsafe = qx.a;
                j2 = y;
                longVolatile = unsafe.getLongVolatile(this, j2);
                if (longVolatile >= j6) {
                    break;
                }
            } while (!unsafe.compareAndSwapLong(this, j2, longVolatile, j6));
            if (j4 * z11.b < o()) {
                rk1Var2.b();
            }
        }
        return null;
    }

    public final rk1 i(long j, rk1 rk1Var) {
        Object b2;
        rk1 rk1Var2;
        long j2;
        Unsafe unsafe;
        x11 x11Var = this;
        rk1 rk1Var3 = z11.a;
        y11 y11Var = y11.a;
        loop0: while (true) {
            b2 = tf3.b(rk1Var, j, y11Var);
            if (h5f.b(b2)) {
                break;
            }
            s4a a = h5f.a(b2);
            while (true) {
                Unsafe unsafe2 = qx.a;
                long j3 = E;
                s4a s4aVar = (s4a) unsafe2.getObjectVolatile(x11Var, j3);
                if (s4aVar.d >= a.d) {
                    break loop0;
                }
                if (a.j()) {
                    do {
                        unsafe = qx.a;
                        if (unsafe.compareAndSwapObject(x11Var, E, s4aVar, a)) {
                            if (s4aVar.f()) {
                                s4aVar.e();
                            }
                        }
                    } while (unsafe.getObjectVolatile(x11Var, j3) == s4aVar);
                    if (a.f()) {
                        a.e();
                    }
                }
            }
        }
        rk1 rk1Var4 = null;
        if (h5f.b(b2)) {
            x11Var.t();
            if (rk1Var.d * z11.b >= x11Var.m()) {
                return null;
            }
            rk1Var.b();
            return null;
        }
        rk1 rk1Var5 = (rk1) h5f.a(b2);
        long j4 = rk1Var5.d;
        if (j4 <= j) {
            return rk1Var5;
        }
        long j5 = j4 * z11.b;
        while (true) {
            Unsafe unsafe3 = qx.a;
            long j6 = F;
            long longVolatile = unsafe3.getLongVolatile(x11Var, j6);
            long j7 = 1152921504606846975L & longVolatile;
            if (j7 >= j5) {
                rk1Var2 = rk1Var4;
                j2 = j4;
                break;
            }
            rk1Var2 = rk1Var4;
            j2 = j4;
            if (unsafe3.compareAndSwapLong(x11Var, j6, longVolatile, j7 + (((int) (longVolatile >> 60)) << 60))) {
                break;
            }
            x11Var = this;
            rk1Var4 = rk1Var2;
            j4 = j2;
        }
        if (j2 * z11.b >= m()) {
            return rk1Var2;
        }
        rk1Var5.b();
        return rk1Var2;
    }

    public final long j() {
        return qx.a.getLongVolatile(this, n);
    }

    public final Throwable k() {
        return (Throwable) qx.a.getObjectVolatile(this, h);
    }

    public final Throwable l() {
        Throwable k = k();
        return k == null ? new jl2("Channel was closed") : k;
    }

    public final long m() {
        return qx.a.getLongVolatile(this, y);
    }

    public final Throwable n() {
        Throwable k = k();
        return k == null ? new kl2("Channel was closed") : k;
    }

    public final long o() {
        return qx.a.getLongVolatile(this, F) & 1152921504606846975L;
    }

    public final void p(long j) {
        if ((e.addAndGet(this, j) & 4611686018427387904L) != 0) {
            while ((qx.a.getLongVolatile(this, w) & 4611686018427387904L) != 0) {
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:123:0x0157, code lost:
    
        qx.a.compareAndSwapLong(r11, x11.y, r7, r7 + 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x009d, code lost:
    
        r12 = (rk1) ((it2) qx.a.getObjectVolatile(r12, it2.b));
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
                        Unsafe unsafe = qx.a;
                        long j2 = x;
                        rk1 rk1Var = (rk1) unsafe.getObjectVolatile(this, j2);
                        long m = m();
                        if (o() <= m) {
                            break;
                        }
                        long j3 = z11.b;
                        long j4 = m / j3;
                        if (rk1Var.d != j4 && (rk1Var = h(j4, rk1Var)) == null) {
                            if (((rk1) unsafe.getObjectVolatile(this, j2)).d < j4) {
                                break;
                            }
                        } else {
                            rk1Var.b();
                            int i2 = (int) (m % j3);
                            while (true) {
                                Object l = rk1Var.l(i2);
                                if (l == null || l == z11.e) {
                                    if (rk1Var.k(i2, l, z11.h)) {
                                        g();
                                        break;
                                    }
                                } else {
                                    if (l == z11.d) {
                                        break;
                                    }
                                    if (l != z11.j) {
                                        if (l != z11.l) {
                                            if (l != z11.i) {
                                                if (l != z11.h) {
                                                    if (l == z11.g) {
                                                        break;
                                                    }
                                                    if (l != z11.f && m == m()) {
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
                    throw new IllegalStateException(dn9.k(i, "unexpected close status: ").toString());
                }
                rk1 e2 = e(j & 1152921504606846975L);
                Object obj = null;
                loop0: do {
                    int i3 = z11.b - 1;
                    while (true) {
                        if (-1 >= i3) {
                            break;
                        }
                        long j5 = (e2.d * z11.b) + i3;
                        while (true) {
                            Object l2 = e2.l(i3);
                            if (l2 == z11.i) {
                                break loop0;
                            }
                            if (l2 == z11.d) {
                                if (j5 < m()) {
                                    break loop0;
                                }
                                if (e2.k(i3, l2, z11.l)) {
                                    e2.n(i3, null);
                                    e2.i();
                                    break;
                                }
                            } else if (l2 != z11.e && l2 != null) {
                                if (!(l2 instanceof ruc) && !(l2 instanceof suc)) {
                                    iu5 iu5Var = z11.g;
                                    if (l2 == iu5Var || l2 == z11.f) {
                                        break loop0;
                                    }
                                    if (l2 != iu5Var) {
                                        break;
                                    }
                                } else {
                                    if (j5 < m()) {
                                        break loop0;
                                    }
                                    ruc rucVar = l2 instanceof suc ? ((suc) l2).a : (ruc) l2;
                                    if (e2.k(i3, l2, z11.l)) {
                                        obj = lwe.a(obj, rucVar);
                                        e2.n(i3, null);
                                        e2.i();
                                        break;
                                    }
                                }
                            } else if (e2.k(i3, l2, z11.l)) {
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
                            z((ruc) arrayList.get(size), false);
                        }
                    } else {
                        z((ruc) obj, false);
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final boolean s() {
        return r(qx.a.getLongVolatile(this, F), true);
    }

    public final void t() {
        r(qx.a.getLongVolatile(this, F), false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:92:0x0188, code lost:
    
        r3 = (rk1) r3.c();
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
        Unsafe unsafe = qx.a;
        int longVolatile = (int) (unsafe.getLongVolatile(this, F) >> 60);
        if (longVolatile == 2) {
            sb.append("closed,");
        } else if (longVolatile == 3) {
            sb.append("cancelled,");
        }
        sb.append("capacity=" + this.a + ',');
        sb.append("data=[");
        int i = 0;
        List b2 = kn2.b(unsafe.getObjectVolatile(this, x), unsafe.getObjectVolatile(this, E), unsafe.getObjectVolatile(this, r));
        ArrayList arrayList = new ArrayList();
        for (Object obj : b2) {
            if (((rk1) obj) != z11.a) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            v95.m();
            return null;
        }
        Object next = it.next();
        if (it.hasNext()) {
            long j = ((rk1) next).d;
            do {
                Object next2 = it.next();
                long j2 = ((rk1) next2).d;
                if (j > j2) {
                    next = next2;
                    j = j2;
                }
            } while (it.hasNext());
        }
        rk1 rk1Var = (rk1) next;
        long m = m();
        long o = o();
        loop2: while (true) {
            int i2 = z11.b;
            int i3 = i;
            while (true) {
                if (i3 >= i2) {
                    break;
                }
                long j3 = (rk1Var.d * z11.b) + i3;
                if (j3 >= o && j3 >= m) {
                    break loop2;
                }
                Object l = rk1Var.l(i3);
                Object obj2 = rk1Var.h.get(i3 << 1);
                if (l instanceof tb1) {
                    str = (j3 >= m || j3 < o) ? (j3 >= o || j3 < m) ? "cont" : "send" : "receive";
                } else if (l instanceof suc) {
                    str = "EB(" + l + ')';
                } else if (pv5.a(l, z11.f) || pv5.a(l, z11.g)) {
                    str = "resuming_sender";
                } else {
                    if (l != null && !l.equals(z11.e) && !l.equals(z11.i) && !l.equals(z11.h) && !l.equals(z11.k) && !l.equals(z11.j) && !l.equals(z11.l)) {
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
    public final void w(long j, rk1 rk1Var) {
        x11 x11Var;
        rk1 rk1Var2;
        rk1 rk1Var3;
        while (rk1Var.d < j && (rk1Var3 = (rk1) rk1Var.c()) != null) {
            rk1Var = rk1Var3;
        }
        while (true) {
            rk1 rk1Var4 = rk1Var;
            while (rk1Var4.d() && (rk1Var2 = (rk1) rk1Var4.c()) != null) {
                rk1Var4 = rk1Var2;
            }
            while (true) {
                Unsafe unsafe = qx.a;
                long j2 = r;
                s4a s4aVar = (s4a) unsafe.getObjectVolatile(this, j2);
                if (s4aVar.d >= rk1Var4.d) {
                    return;
                }
                if (!rk1Var4.j()) {
                    break;
                }
                while (true) {
                    Unsafe unsafe2 = qx.a;
                    x11Var = this;
                    if (unsafe2.compareAndSwapObject(x11Var, r, s4aVar, rk1Var4)) {
                        if (s4aVar.f()) {
                            s4aVar.e();
                            return;
                        }
                        return;
                    } else if (unsafe2.getObjectVolatile(x11Var, j2) != s4aVar) {
                        break;
                    } else {
                        this = x11Var;
                    }
                }
                this = x11Var;
            }
            rk1Var = rk1Var4;
        }
    }

    public final Object x(wy2 wy2Var, Object obj) {
        vb1 vb1Var = new vb1(1, rwe.a(wy2Var));
        vb1Var.s();
        vb1Var.resumeWith(new rj9(n()));
        Object q = vb1Var.q();
        return q == sz2.a ? q : gfc.a;
    }

    public final void y(Object obj, vb1 vb1Var) {
        vb1Var.resumeWith(new rj9(n()));
    }

    public final void z(ruc rucVar, boolean z) {
        if (rucVar instanceof tb1) {
            ((wy2) rucVar).resumeWith(new rj9(z ? l() : n()));
            return;
        }
        if (!(rucVar instanceof w11)) {
            v95.h(rucVar, "Unexpected waiter: ");
            return;
        }
        w11 w11Var = (w11) rucVar;
        vb1 vb1Var = w11Var.b;
        vb1Var.getClass();
        w11Var.b = null;
        w11Var.a = z11.l;
        Throwable k = w11Var.c.k();
        if (k == null) {
            vb1Var.resumeWith(Boolean.FALSE);
        } else {
            vb1Var.resumeWith(new rj9(k));
        }
    }
}
