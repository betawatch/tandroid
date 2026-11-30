// default package

import java.util.concurrent.CancellationException;
import org.telegram.tgnet.TLObject;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public class xa1 extends kp3 implements va1, fy2, hrc {
    public static final /* synthetic */ long f;
    public static final /* synthetic */ long h;
    public static final /* synthetic */ long n;
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;
    public final ix2 d;
    public final vx2 e;

    static {
        Unsafe unsafe = ex.a;
        f = unsafe.objectFieldOffset(xa1.class.getDeclaredField("_decisionAndIndex$volatile"));
        n = unsafe.objectFieldOffset(xa1.class.getDeclaredField("_state$volatile"));
        h = unsafe.objectFieldOffset(xa1.class.getDeclaredField("_parentHandle$volatile"));
    }

    public xa1(int i, ix2 ix2Var) {
        super(i);
        this.d = ix2Var;
        this.e = ix2Var.getContext();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = h9.a;
    }

    public static Object D(no7 no7Var, Object obj, int i, ht4 ht4Var) {
        if (obj instanceof hq2) {
            return obj;
        }
        if (i != 1 && i != 2) {
            return obj;
        }
        if (ht4Var != null || (no7Var instanceof ta1)) {
            return new fq2(obj, no7Var instanceof ta1 ? (ta1) no7Var : null, ht4Var, (CancellationException) null, 16);
        }
        return obj;
    }

    public static void x(no7 no7Var, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + no7Var + ", already has " + obj).toString());
    }

    public final void A(Object obj, ht4 ht4Var) {
        B(obj, this.c, ht4Var);
    }

    public final void B(Object obj, int i, ht4 ht4Var) {
        xa1 xa1Var;
        while (true) {
            Unsafe unsafe = ex.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof no7)) {
                xa1 xa1Var2 = this;
                if (objectVolatile instanceof za1) {
                    za1 za1Var = (za1) objectVolatile;
                    if (unsafe.compareAndSwapInt(za1Var, za1.c, 0, 1)) {
                        if (ht4Var != null) {
                            xa1Var2.k(ht4Var, za1Var.a, obj);
                            return;
                        }
                        return;
                    }
                }
                kr5.h(obj, "Already resumed, but proposed with update ");
                return;
            }
            Object D = D((no7) objectVolatile, obj, i, ht4Var);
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

    public final void C(yx2 yx2Var) {
        ix2 ix2Var = this.d;
        ip3 ip3Var = ix2Var instanceof ip3 ? (ip3) ix2Var : null;
        B(xbc.a, (ip3Var != null ? ip3Var.d : null) == yx2Var ? 4 : this.c, null);
    }

    public final px5 E(Object obj, ht4 ht4Var) {
        xa1 xa1Var;
        while (true) {
            Unsafe unsafe = ex.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof no7)) {
                return null;
            }
            Object D = D((no7) objectVolatile, obj, this.c, ht4Var);
            while (true) {
                Unsafe unsafe2 = ex.a;
                xa1Var = this;
                if (unsafe2.compareAndSwapObject(xa1Var, n, objectVolatile, D)) {
                    boolean w = xa1Var.w();
                    px5 px5Var = w53.a;
                    if (!w) {
                        xa1Var.n();
                    }
                    return px5Var;
                }
                if (unsafe2.getObjectVolatile(xa1Var, j) != objectVolatile) {
                    break;
                }
                this = xa1Var;
            }
            this = xa1Var;
        }
    }

    @Override // hrc
    public final void a(s1a s1aVar, int i) {
        while (true) {
            Unsafe unsafe = ex.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if ((intVolatile & 536870911) != 536870911) {
                wtb.i("invokeOnCancellation should be called at most once");
                return;
            }
            xa1 xa1Var = this;
            if (unsafe.compareAndSwapInt(xa1Var, j, intVolatile, ((intVolatile >> 29) << 29) + i)) {
                xa1Var.v(s1aVar);
                return;
            }
            this = xa1Var;
        }
    }

    @Override // va1
    public final px5 b(Object obj, ht4 ht4Var) {
        return E(obj, ht4Var);
    }

    @Override // kp3
    public final void c(CancellationException cancellationException) {
        CancellationException cancellationException2;
        xa1 xa1Var;
        while (true) {
            Unsafe unsafe = ex.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (objectVolatile instanceof no7) {
                wtb.i("Not completed");
                return;
            }
            if (objectVolatile instanceof hq2) {
                return;
            }
            if (objectVolatile instanceof fq2) {
                fq2 fq2Var = (fq2) objectVolatile;
                if (fq2Var.e != null) {
                    wtb.i("Must be called at most once");
                    return;
                }
                fq2 a = fq2.a(fq2Var, null, cancellationException, 15);
                while (true) {
                    Unsafe unsafe2 = ex.a;
                    xa1 xa1Var2 = this;
                    if (unsafe2.compareAndSwapObject(xa1Var2, n, objectVolatile, a)) {
                        ta1 ta1Var = fq2Var.b;
                        if (ta1Var != null) {
                            xa1Var2.j(ta1Var, cancellationException);
                        }
                        ht4 ht4Var = fq2Var.c;
                        if (ht4Var != null) {
                            xa1Var2.k(ht4Var, cancellationException, fq2Var.a);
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
                fq2 fq2Var2 = new fq2(objectVolatile, (ta1) null, (ht4) null, cancellationException3, 14);
                cancellationException2 = cancellationException3;
                while (true) {
                    fq2 fq2Var3 = fq2Var2;
                    Unsafe unsafe3 = ex.a;
                    xa1Var = xa1Var3;
                    boolean compareAndSwapObject = unsafe3.compareAndSwapObject(xa1Var, n, objectVolatile, fq2Var3);
                    fq2Var2 = fq2Var3;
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

    @Override // kp3
    public final ix2 d() {
        return this.d;
    }

    @Override // va1
    public final void e(Object obj) {
        o(this.c);
    }

    @Override // kp3
    public final Throwable f(Object obj) {
        Throwable f2 = super.f(obj);
        if (f2 != null) {
            return f2;
        }
        return null;
    }

    @Override // kp3
    public final Object g(Object obj) {
        return obj instanceof fq2 ? ((fq2) obj).a : obj;
    }

    @Override // fy2
    public final fy2 getCallerFrame() {
        ix2 ix2Var = this.d;
        if (ix2Var instanceof fy2) {
            return (fy2) ix2Var;
        }
        return null;
    }

    @Override // ix2
    public final vx2 getContext() {
        return this.e;
    }

    @Override // kp3
    public final Object i() {
        return r();
    }

    public final void j(ta1 ta1Var, Throwable th) {
        try {
            ta1Var.a(th);
        } catch (Throwable th2) {
            pge.a(this.e, new iq2("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void k(ht4 ht4Var, Throwable th, Object obj) {
        vx2 vx2Var = this.e;
        try {
            ht4Var.a(th, obj, vx2Var);
        } catch (Throwable th2) {
            pge.a(vx2Var, new iq2("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    public final void l(s1a s1aVar, Throwable th) {
        vx2 vx2Var = this.e;
        int intVolatile = ex.a.getIntVolatile(this, f) & 536870911;
        if (intVolatile == 536870911) {
            wtb.i("The index for Segment.onCancellation(..) is broken");
            return;
        }
        try {
            s1aVar.h(intVolatile, vx2Var);
        } catch (Throwable th2) {
            pge.a(vx2Var, new iq2("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final boolean m(Throwable th) {
        xa1 xa1Var;
        while (true) {
            Unsafe unsafe = ex.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof no7)) {
                return false;
            }
            za1 za1Var = new za1(this, th, (objectVolatile instanceof ta1) || (objectVolatile instanceof s1a));
            while (true) {
                Unsafe unsafe2 = ex.a;
                xa1Var = this;
                if (unsafe2.compareAndSwapObject(xa1Var, n, objectVolatile, za1Var)) {
                    no7 no7Var = (no7) objectVolatile;
                    if (no7Var instanceof ta1) {
                        xa1Var.j((ta1) objectVolatile, th);
                    } else if (no7Var instanceof s1a) {
                        xa1Var.l((s1a) objectVolatile, th);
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
        op3 op3Var = (op3) unsafe.getObjectVolatile(this, j);
        if (op3Var == null) {
            return;
        }
        op3Var.dispose();
        unsafe.putObjectVolatile(this, j, mo7.a);
    }

    public final void o(int i) {
        while (true) {
            Unsafe unsafe = ex.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            int i2 = intVolatile >> 29;
            if (i2 != 0) {
                if (i2 != 1) {
                    wtb.i("Already resumed");
                    return;
                }
                boolean z = i == 4;
                ix2 ix2Var = this.d;
                if (!z && (ix2Var instanceof ip3)) {
                    boolean z2 = i == 1 || i == 2;
                    int i3 = this.c;
                    if (z2 == (i3 == 1 || i3 == 2)) {
                        ip3 ip3Var = (ip3) ix2Var;
                        yx2 yx2Var = ip3Var.d;
                        vx2 context = ip3Var.e.getContext();
                        if (yx2Var.d(context)) {
                            yx2Var.c(context, this);
                            return;
                        }
                        i54 a = stb.a();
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
                            sle.a(this, ix2Var, true);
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
                sle.a(this, ix2Var, z);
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

    public Throwable p(tw5 tw5Var) {
        return tw5Var.getCancellationException();
    }

    public final Object q() {
        fw5 fw5Var;
        boolean w = w();
        while (true) {
            Unsafe unsafe = ex.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            int i = intVolatile >> 29;
            if (i != 0) {
                if (i != 2) {
                    wtb.i("Already suspended");
                    return null;
                }
                if (w) {
                    this.z();
                }
                Object r = this.r();
                if (r instanceof hq2) {
                    throw ((hq2) r).a;
                }
                int i2 = this.c;
                if ((i2 != 1 && i2 != 2) || (fw5Var = (fw5) this.e.get(og5.c)) == null || fw5Var.isActive()) {
                    return this.g(r);
                }
                CancellationException cancellationException = fw5Var.getCancellationException();
                this.c(cancellationException);
                throw cancellationException;
            }
            xa1 xa1Var = this;
            if (unsafe.compareAndSwapInt(xa1Var, j, intVolatile, TLObject.FLAG_29 + (536870911 & intVolatile))) {
                if (((op3) unsafe.getObjectVolatile(xa1Var, h)) == null) {
                    xa1Var.t();
                }
                if (w) {
                    xa1Var.z();
                }
                return ey2.a;
            }
            this = xa1Var;
        }
    }

    public final Object r() {
        return ex.a.getObjectVolatile(this, n);
    }

    @Override // ix2
    public final void resumeWith(Object obj) {
        Throwable a = rg9.a(obj);
        if (a != null) {
            obj = new hq2(a, false);
        }
        B(obj, this.c, null);
    }

    public final void s() {
        op3 t = t();
        if (t == null || (r() instanceof no7)) {
            return;
        }
        t.dispose();
        ex.a.putObjectVolatile(this, h, mo7.a);
    }

    public final op3 t() {
        fw5 fw5Var = (fw5) this.e.get(og5.c);
        if (fw5Var == null) {
            return null;
        }
        op3 c = dte.c(fw5Var, true, new eh2(this));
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
        sb.append(u93.d(this.d));
        sb.append("){");
        Object r = r();
        sb.append(r instanceof no7 ? "Active" : r instanceof za1 ? "Cancelled" : "Completed");
        sb.append("}@");
        sb.append(u93.a(this));
        return sb.toString();
    }

    public final void u(rs4 rs4Var) {
        v(new sa1(rs4Var, (byte) 1));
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
    public final void v(no7 no7Var) {
        no7 no7Var2;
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
                    no7 no7Var3 = no7Var;
                    xa1Var = xa1Var3;
                    no7Var2 = no7Var3;
                    if (!unsafe3.compareAndSwapObject(xa1Var3, n, objectVolatile, no7Var3)) {
                        if (unsafe3.getObjectVolatile(xa1Var, j) != objectVolatile) {
                            break;
                        }
                        this = xa1Var;
                        no7Var = no7Var2;
                    } else {
                        return;
                    }
                }
            } else {
                no7Var2 = no7Var;
                xa1Var = this;
                if ((objectVolatile instanceof ta1) || (objectVolatile instanceof s1a)) {
                    break;
                }
                if (objectVolatile instanceof hq2) {
                    hq2 hq2Var = (hq2) objectVolatile;
                    if (!unsafe2.compareAndSwapInt(hq2Var, hq2.b, 0, 1)) {
                        x(no7Var2, objectVolatile);
                        throw null;
                    }
                    if (objectVolatile instanceof za1) {
                        Throwable th = hq2Var.a;
                        if (no7Var2 instanceof ta1) {
                            xa1Var.j((ta1) no7Var2, th);
                            return;
                        } else {
                            xa1Var.l((s1a) no7Var2, th);
                            return;
                        }
                    }
                    return;
                }
                if (objectVolatile instanceof fq2) {
                    fq2 fq2Var = (fq2) objectVolatile;
                    if (fq2Var.b != null) {
                        x(no7Var2, objectVolatile);
                        throw null;
                    }
                    if (no7Var2 instanceof s1a) {
                        return;
                    }
                    ta1 ta1Var = (ta1) no7Var2;
                    Throwable th2 = fq2Var.e;
                    if (th2 != null) {
                        xa1Var.j(ta1Var, th2);
                        return;
                    }
                    fq2 a = fq2.a(fq2Var, ta1Var, null, 29);
                    do {
                        unsafe = ex.a;
                        if (unsafe.compareAndSwapObject(xa1Var, n, objectVolatile, a)) {
                            return;
                        }
                    } while (unsafe.getObjectVolatile(xa1Var, j) == objectVolatile);
                } else {
                    if (no7Var2 instanceof s1a) {
                        return;
                    }
                    fq2 fq2Var2 = new fq2(objectVolatile, (ta1) no7Var2, (ht4) null, (CancellationException) null, 28);
                    while (true) {
                        fq2 fq2Var3 = fq2Var2;
                        Unsafe unsafe4 = ex.a;
                        xa1Var2 = xa1Var;
                        boolean compareAndSwapObject = unsafe4.compareAndSwapObject(xa1Var2, n, objectVolatile, fq2Var3);
                        fq2Var2 = fq2Var3;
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
                    no7Var = no7Var2;
                }
            }
            xa1Var2 = xa1Var;
            this = xa1Var2;
            no7Var = no7Var2;
        }
    }

    public final boolean w() {
        if (this.c == 2) {
            return ex.a.getObjectVolatile((ip3) this.d, ip3.n) != null;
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
        ix2 ix2Var = this.d;
        Throwable th = null;
        ip3 ip3Var = ix2Var instanceof ip3 ? (ip3) ix2Var : null;
        if (ip3Var == null) {
            return;
        }
        long j = ip3.n;
        loop0: while (true) {
            Object objectVolatile = ex.a.getObjectVolatile(ip3Var, j);
            px5 px5Var = iac.b;
            if (objectVolatile != px5Var) {
                xa1Var = this;
                if (!(objectVolatile instanceof Throwable)) {
                    kr5.h(objectVolatile, "Inconsistent state ");
                    return;
                }
                do {
                    unsafe = ex.a;
                    if (unsafe.compareAndSwapObject(ip3Var, ip3.n, objectVolatile, (Object) null)) {
                        th = (Throwable) objectVolatile;
                    }
                } while (unsafe.getObjectVolatile(ip3Var, j) == objectVolatile);
                kr5.i("Failed requirement.");
                return;
            }
            while (true) {
                Unsafe unsafe2 = ex.a;
                xa1 xa1Var2 = this;
                xa1Var = xa1Var2;
                if (unsafe2.compareAndSwapObject(ip3Var, ip3.n, px5Var, xa1Var2)) {
                    break loop0;
                } else if (unsafe2.getObjectVolatile(ip3Var, j) != px5Var) {
                    break;
                } else {
                    this = xa1Var;
                }
            }
            this = xa1Var;
        }
    }
}
