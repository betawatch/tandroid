// default package

import java.util.concurrent.CancellationException;
import org.telegram.tgnet.TLObject;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public class xa1 extends np3 implements va1, hy2, rsc {
    public static final /* synthetic */ long f;
    public static final /* synthetic */ long h;
    public static final /* synthetic */ long n;
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;
    public final kx2 d;
    public final xx2 e;

    static {
        Unsafe unsafe = ex.a;
        f = unsafe.objectFieldOffset(xa1.class.getDeclaredField("_decisionAndIndex$volatile"));
        n = unsafe.objectFieldOffset(xa1.class.getDeclaredField("_state$volatile"));
        h = unsafe.objectFieldOffset(xa1.class.getDeclaredField("_parentHandle$volatile"));
    }

    public xa1(int i, kx2 kx2Var) {
        super(i);
        this.d = kx2Var;
        this.e = kx2Var.getContext();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = h9.a;
    }

    public static Object D(up7 up7Var, Object obj, int i, mt4 mt4Var) {
        if (obj instanceof iq2) {
            return obj;
        }
        if (i != 1 && i != 2) {
            return obj;
        }
        if (mt4Var != null || (up7Var instanceof ta1)) {
            return new gq2(obj, up7Var instanceof ta1 ? (ta1) up7Var : null, mt4Var, (CancellationException) null, 16);
        }
        return obj;
    }

    public static void x(up7 up7Var, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + up7Var + ", already has " + obj).toString());
    }

    public final void A(Object obj, mt4 mt4Var) {
        B(obj, this.c, mt4Var);
    }

    public final void B(Object obj, int i, mt4 mt4Var) {
        xa1 xa1Var;
        while (true) {
            Unsafe unsafe = ex.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof up7)) {
                xa1 xa1Var2 = this;
                if (objectVolatile instanceof za1) {
                    za1 za1Var = (za1) objectVolatile;
                    if (unsafe.compareAndSwapInt(za1Var, za1.c, 0, 1)) {
                        if (mt4Var != null) {
                            xa1Var2.k(mt4Var, za1Var.a, obj);
                            return;
                        }
                        return;
                    }
                }
                d85.h(obj, "Already resumed, but proposed with update ");
                return;
            }
            Object D = D((up7) objectVolatile, obj, i, mt4Var);
            while (true) {
                Unsafe unsafe2 = ex.a;
                xa1Var = this;
                if (unsafe2.compareAndSwapObject(xa1Var, n, objectVolatile, D)) {
                    if (!xa1Var.w()) {
                        xa1Var.n();
                    }
                    xa1Var.o(i);
                    return;
                } else if (unsafe2.getObjectVolatile(xa1Var, j) != objectVolatile) {
                    break;
                } else {
                    this = xa1Var;
                }
            }
            this = xa1Var;
        }
    }

    public final void C(ay2 ay2Var) {
        kx2 kx2Var = this.d;
        lp3 lp3Var = kx2Var instanceof lp3 ? (lp3) kx2Var : null;
        B(edc.a, (lp3Var != null ? lp3Var.d : null) == ay2Var ? 4 : this.c, null);
    }

    public final sy5 E(Object obj, mt4 mt4Var) {
        xa1 xa1Var;
        while (true) {
            Unsafe unsafe = ex.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof up7)) {
                return null;
            }
            Object D = D((up7) objectVolatile, obj, this.c, mt4Var);
            while (true) {
                Unsafe unsafe2 = ex.a;
                xa1Var = this;
                if (unsafe2.compareAndSwapObject(xa1Var, n, objectVolatile, D)) {
                    boolean w = xa1Var.w();
                    sy5 sy5Var = y53.a;
                    if (!w) {
                        xa1Var.n();
                    }
                    return sy5Var;
                }
                if (unsafe2.getObjectVolatile(xa1Var, j) != objectVolatile) {
                    break;
                }
                this = xa1Var;
            }
            this = xa1Var;
        }
    }

    @Override // rsc
    public final void a(z2a z2aVar, int i) {
        while (true) {
            Unsafe unsafe = ex.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if ((intVolatile & 536870911) != 536870911) {
                llb.g("invokeOnCancellation should be called at most once");
                return;
            }
            xa1 xa1Var = this;
            if (unsafe.compareAndSwapInt(xa1Var, j, intVolatile, ((intVolatile >> 29) << 29) + i)) {
                xa1Var.v(z2aVar);
                return;
            }
            this = xa1Var;
        }
    }

    @Override // va1
    public final sy5 b(Object obj, mt4 mt4Var) {
        return E(obj, mt4Var);
    }

    @Override // np3
    public final void c(CancellationException cancellationException) {
        CancellationException cancellationException2;
        xa1 xa1Var;
        while (true) {
            Unsafe unsafe = ex.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (objectVolatile instanceof up7) {
                llb.g("Not completed");
                return;
            }
            if (objectVolatile instanceof iq2) {
                return;
            }
            if (objectVolatile instanceof gq2) {
                gq2 gq2Var = (gq2) objectVolatile;
                if (gq2Var.e != null) {
                    llb.g("Must be called at most once");
                    return;
                }
                gq2 a = gq2.a(gq2Var, null, cancellationException, 15);
                while (true) {
                    Unsafe unsafe2 = ex.a;
                    xa1 xa1Var2 = this;
                    if (unsafe2.compareAndSwapObject(xa1Var2, n, objectVolatile, a)) {
                        ta1 ta1Var = gq2Var.b;
                        if (ta1Var != null) {
                            xa1Var2.j(ta1Var, cancellationException);
                        }
                        mt4 mt4Var = gq2Var.c;
                        if (mt4Var != null) {
                            xa1Var2.k(mt4Var, cancellationException, gq2Var.a);
                            return;
                        }
                        return;
                    }
                    if (unsafe2.getObjectVolatile(xa1Var2, j) != objectVolatile) {
                        cancellationException2 = cancellationException;
                        xa1Var = xa1Var2;
                        break;
                    }
                    this = xa1Var2;
                }
            } else {
                xa1 xa1Var3 = this;
                CancellationException cancellationException3 = cancellationException;
                gq2 gq2Var2 = new gq2(objectVolatile, (ta1) null, (mt4) null, cancellationException3, 14);
                cancellationException2 = cancellationException3;
                while (true) {
                    gq2 gq2Var3 = gq2Var2;
                    Unsafe unsafe3 = ex.a;
                    xa1Var = xa1Var3;
                    boolean compareAndSwapObject = unsafe3.compareAndSwapObject(xa1Var, n, objectVolatile, gq2Var3);
                    gq2Var2 = gq2Var3;
                    if (compareAndSwapObject) {
                        return;
                    }
                    if (unsafe3.getObjectVolatile(xa1Var, j) != objectVolatile) {
                        break;
                    } else {
                        xa1Var3 = xa1Var;
                    }
                }
            }
            cancellationException = cancellationException2;
            this = xa1Var;
        }
    }

    @Override // np3
    public final kx2 d() {
        return this.d;
    }

    @Override // va1
    public final void e(Object obj) {
        o(this.c);
    }

    @Override // np3
    public final Throwable f(Object obj) {
        Throwable f2 = super.f(obj);
        if (f2 != null) {
            return f2;
        }
        return null;
    }

    @Override // np3
    public final Object g(Object obj) {
        return obj instanceof gq2 ? ((gq2) obj).a : obj;
    }

    @Override // hy2
    public final hy2 getCallerFrame() {
        kx2 kx2Var = this.d;
        if (kx2Var instanceof hy2) {
            return (hy2) kx2Var;
        }
        return null;
    }

    @Override // kx2
    public final xx2 getContext() {
        return this.e;
    }

    @Override // np3
    public final Object i() {
        return r();
    }

    public final void j(ta1 ta1Var, Throwable th) {
        try {
            ta1Var.a(th);
        } catch (Throwable th2) {
            tie.a(this.e, new jq2("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void k(mt4 mt4Var, Throwable th, Object obj) {
        xx2 xx2Var = this.e;
        try {
            mt4Var.a(th, obj, xx2Var);
        } catch (Throwable th2) {
            tie.a(xx2Var, new jq2("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    public final void l(z2a z2aVar, Throwable th) {
        xx2 xx2Var = this.e;
        int intVolatile = ex.a.getIntVolatile(this, f) & 536870911;
        if (intVolatile == 536870911) {
            llb.g("The index for Segment.onCancellation(..) is broken");
            return;
        }
        try {
            z2aVar.h(intVolatile, xx2Var);
        } catch (Throwable th2) {
            tie.a(xx2Var, new jq2("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final boolean m(Throwable th) {
        xa1 xa1Var;
        while (true) {
            Unsafe unsafe = ex.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof up7)) {
                return false;
            }
            za1 za1Var = new za1(this, th, (objectVolatile instanceof ta1) || (objectVolatile instanceof z2a));
            while (true) {
                Unsafe unsafe2 = ex.a;
                xa1Var = this;
                if (unsafe2.compareAndSwapObject(xa1Var, n, objectVolatile, za1Var)) {
                    up7 up7Var = (up7) objectVolatile;
                    if (up7Var instanceof ta1) {
                        xa1Var.j((ta1) objectVolatile, th);
                    } else if (up7Var instanceof z2a) {
                        xa1Var.l((z2a) objectVolatile, th);
                    }
                    if (!xa1Var.w()) {
                        xa1Var.n();
                    }
                    xa1Var.o(xa1Var.c);
                    return true;
                }
                if (unsafe2.getObjectVolatile(xa1Var, j) != objectVolatile) {
                    break;
                }
                this = xa1Var;
            }
            this = xa1Var;
        }
    }

    public final void n() {
        Unsafe unsafe = ex.a;
        long j = h;
        rp3 rp3Var = (rp3) unsafe.getObjectVolatile(this, j);
        if (rp3Var == null) {
            return;
        }
        rp3Var.dispose();
        unsafe.putObjectVolatile(this, j, tp7.a);
    }

    public final void o(int i) {
        while (true) {
            Unsafe unsafe = ex.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            int i2 = intVolatile >> 29;
            if (i2 != 0) {
                if (i2 != 1) {
                    llb.g("Already resumed");
                    return;
                }
                boolean z = i == 4;
                kx2 kx2Var = this.d;
                if (!z && (kx2Var instanceof lp3)) {
                    boolean z2 = i == 1 || i == 2;
                    int i3 = this.c;
                    if (z2 == (i3 == 1 || i3 == 2)) {
                        lp3 lp3Var = (lp3) kx2Var;
                        ay2 ay2Var = lp3Var.d;
                        xx2 context = lp3Var.e.getContext();
                        if (ay2Var.d(context)) {
                            ay2Var.c(context, this);
                            return;
                        }
                        k54 a = avb.a();
                        if (a.c >= 4294967296L) {
                            ks ksVar = a.e;
                            if (ksVar == null) {
                                ksVar = new ks();
                                a.e = ksVar;
                            }
                            ksVar.addLast(this);
                            return;
                        }
                        a.g(true);
                        try {
                            qne.a(this, kx2Var, true);
                            do {
                            } while (a.i());
                        } finally {
                            try {
                                return;
                            } finally {
                            }
                        }
                        return;
                    }
                }
                qne.a(this, kx2Var, z);
                return;
            }
            xa1 xa1Var = this;
            if (unsafe.compareAndSwapInt(xa1Var, j, intVolatile, TLObject.FLAG_30 + (536870911 & intVolatile))) {
                return;
            } else {
                this = xa1Var;
            }
        }
    }

    public Throwable p(wx5 wx5Var) {
        return wx5Var.getCancellationException();
    }

    public final Object q() {
        ix5 ix5Var;
        boolean w = w();
        while (true) {
            Unsafe unsafe = ex.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            int i = intVolatile >> 29;
            if (i != 0) {
                if (i != 2) {
                    llb.g("Already suspended");
                    return null;
                }
                if (w) {
                    this.z();
                }
                Object r = this.r();
                if (r instanceof iq2) {
                    throw ((iq2) r).a;
                }
                int i2 = this.c;
                if ((i2 != 1 && i2 != 2) || (ix5Var = (ix5) this.e.get(sh5.c)) == null || ix5Var.isActive()) {
                    return this.g(r);
                }
                CancellationException cancellationException = ix5Var.getCancellationException();
                this.c(cancellationException);
                throw cancellationException;
            }
            xa1 xa1Var = this;
            if (unsafe.compareAndSwapInt(xa1Var, j, intVolatile, TLObject.FLAG_29 + (536870911 & intVolatile))) {
                if (((rp3) unsafe.getObjectVolatile(xa1Var, h)) == null) {
                    xa1Var.t();
                }
                if (w) {
                    xa1Var.z();
                }
                return gy2.a;
            }
            this = xa1Var;
        }
    }

    public final Object r() {
        return ex.a.getObjectVolatile(this, n);
    }

    @Override // kx2
    public final void resumeWith(Object obj) {
        Throwable a = yh9.a(obj);
        if (a != null) {
            obj = new iq2(a, false);
        }
        B(obj, this.c, null);
    }

    public final void s() {
        rp3 t = t();
        if (t == null || (r() instanceof up7)) {
            return;
        }
        t.dispose();
        ex.a.putObjectVolatile(this, h, tp7.a);
    }

    public final rp3 t() {
        ix5 ix5Var = (ix5) this.e.get(sh5.c);
        if (ix5Var == null) {
            return null;
        }
        rp3 c = yue.c(ix5Var, true, new fh2(this));
        while (true) {
            Unsafe unsafe = ex.a;
            long j = h;
            xa1 xa1Var = this;
            if (unsafe.compareAndSwapObject(xa1Var, j, (Object) null, c) || unsafe.getObjectVolatile(xa1Var, j) != null) {
                break;
            }
            this = xa1Var;
        }
        return c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(y());
        sb.append('(');
        sb.append(x93.d(this.d));
        sb.append("){");
        Object r = r();
        sb.append(r instanceof up7 ? "Active" : r instanceof za1 ? "Cancelled" : "Completed");
        sb.append("}@");
        sb.append(x93.a(this));
        return sb.toString();
    }

    public final void u(ws4 ws4Var) {
        v(new sa1(ws4Var, (byte) 1));
    }

    /* JADX WARN: Code restructure failed: missing block: B:74:0x00bf, code lost:
    
        x(r9, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x00c2, code lost:
    
        throw null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v(up7 up7Var) {
        up7 up7Var2;
        xa1 xa1Var;
        xa1 xa1Var2;
        Unsafe unsafe;
        while (true) {
            Unsafe unsafe2 = ex.a;
            long j = n;
            Object objectVolatile = unsafe2.getObjectVolatile(this, j);
            if (objectVolatile instanceof h9) {
                while (true) {
                    Unsafe unsafe3 = ex.a;
                    xa1 xa1Var3 = this;
                    up7 up7Var3 = up7Var;
                    xa1Var = xa1Var3;
                    up7Var2 = up7Var3;
                    if (!unsafe3.compareAndSwapObject(xa1Var3, n, objectVolatile, up7Var3)) {
                        if (unsafe3.getObjectVolatile(xa1Var, j) != objectVolatile) {
                            break;
                        }
                        this = xa1Var;
                        up7Var = up7Var2;
                    } else {
                        return;
                    }
                }
            } else {
                up7Var2 = up7Var;
                xa1Var = this;
                if ((objectVolatile instanceof ta1) || (objectVolatile instanceof z2a)) {
                    break;
                }
                if (objectVolatile instanceof iq2) {
                    iq2 iq2Var = (iq2) objectVolatile;
                    if (!unsafe2.compareAndSwapInt(iq2Var, iq2.b, 0, 1)) {
                        x(up7Var2, objectVolatile);
                        throw null;
                    }
                    if (objectVolatile instanceof za1) {
                        Throwable th = iq2Var.a;
                        if (up7Var2 instanceof ta1) {
                            xa1Var.j((ta1) up7Var2, th);
                            return;
                        } else {
                            xa1Var.l((z2a) up7Var2, th);
                            return;
                        }
                    }
                    return;
                }
                if (objectVolatile instanceof gq2) {
                    gq2 gq2Var = (gq2) objectVolatile;
                    if (gq2Var.b != null) {
                        x(up7Var2, objectVolatile);
                        throw null;
                    }
                    if (up7Var2 instanceof z2a) {
                        return;
                    }
                    ta1 ta1Var = (ta1) up7Var2;
                    Throwable th2 = gq2Var.e;
                    if (th2 != null) {
                        xa1Var.j(ta1Var, th2);
                        return;
                    }
                    gq2 a = gq2.a(gq2Var, ta1Var, null, 29);
                    do {
                        unsafe = ex.a;
                        if (unsafe.compareAndSwapObject(xa1Var, n, objectVolatile, a)) {
                            return;
                        }
                    } while (unsafe.getObjectVolatile(xa1Var, j) == objectVolatile);
                } else {
                    if (up7Var2 instanceof z2a) {
                        return;
                    }
                    gq2 gq2Var2 = new gq2(objectVolatile, (ta1) up7Var2, (mt4) null, (CancellationException) null, 28);
                    while (true) {
                        gq2 gq2Var3 = gq2Var2;
                        Unsafe unsafe4 = ex.a;
                        xa1Var2 = xa1Var;
                        boolean compareAndSwapObject = unsafe4.compareAndSwapObject(xa1Var2, n, objectVolatile, gq2Var3);
                        gq2Var2 = gq2Var3;
                        if (compareAndSwapObject) {
                            return;
                        }
                        if (unsafe4.getObjectVolatile(xa1Var2, j) != objectVolatile) {
                            break;
                        } else {
                            xa1Var = xa1Var2;
                        }
                    }
                    this = xa1Var2;
                    up7Var = up7Var2;
                }
            }
            xa1Var2 = xa1Var;
            this = xa1Var2;
            up7Var = up7Var2;
        }
    }

    public final boolean w() {
        if (this.c == 2) {
            return ex.a.getObjectVolatile((lp3) this.d, lp3.n) != null;
        }
        return false;
    }

    public String y() {
        return "CancellableContinuation";
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0045, code lost:
    
        if (r2 == null) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0047, code lost:
    
        r9.n();
        r9.m(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x004d, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void z() {
        xa1 xa1Var;
        Unsafe unsafe;
        kx2 kx2Var = this.d;
        Throwable th = null;
        lp3 lp3Var = kx2Var instanceof lp3 ? (lp3) kx2Var : null;
        if (lp3Var == null) {
            return;
        }
        long j = lp3.n;
        loop0: while (true) {
            Object objectVolatile = ex.a.getObjectVolatile(lp3Var, j);
            sy5 sy5Var = pbc.b;
            if (objectVolatile != sy5Var) {
                xa1Var = this;
                if (!(objectVolatile instanceof Throwable)) {
                    d85.h(objectVolatile, "Inconsistent state ");
                    return;
                }
                do {
                    unsafe = ex.a;
                    if (unsafe.compareAndSwapObject(lp3Var, lp3.n, objectVolatile, (Object) null)) {
                        th = (Throwable) objectVolatile;
                    }
                } while (unsafe.getObjectVolatile(lp3Var, j) == objectVolatile);
                wd6.i("Failed requirement.");
                return;
            }
            while (true) {
                Unsafe unsafe2 = ex.a;
                xa1 xa1Var2 = this;
                xa1Var = xa1Var2;
                if (unsafe2.compareAndSwapObject(lp3Var, lp3.n, sy5Var, xa1Var2)) {
                    break loop0;
                } else if (unsafe2.getObjectVolatile(lp3Var, j) != sy5Var) {
                    break;
                } else {
                    this = xa1Var;
                }
            }
            this = xa1Var;
        }
    }
}
