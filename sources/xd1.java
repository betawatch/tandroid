// default package

import java.util.concurrent.CancellationException;
import org.telegram.tgnet.TLObject;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public class xd1 extends uv3 implements vd1, s23, pad {
    public static final /* synthetic */ long f;
    public static final /* synthetic */ long h;
    public static final /* synthetic */ long n;
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;
    public final v13 d;
    public final i23 e;

    static {
        Unsafe unsafe = ez.a;
        f = unsafe.objectFieldOffset(xd1.class.getDeclaredField("_decisionAndIndex$volatile"));
        n = unsafe.objectFieldOffset(xd1.class.getDeclaredField("_state$volatile"));
        h = unsafe.objectFieldOffset(xd1.class.getDeclaredField("_parentHandle$volatile"));
    }

    public xd1(int i, v13 v13Var) {
        super(i);
        this.d = v13Var;
        this.e = v13Var.getContext();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = k9.a;
    }

    public static Object D(d28 d28Var, Object obj, int i, q15 q15Var) {
        if (obj instanceof pu2) {
            return obj;
        }
        if (i != 1 && i != 2) {
            return obj;
        }
        if (q15Var != null || (d28Var instanceof td1)) {
            return new nu2(obj, d28Var instanceof td1 ? (td1) d28Var : null, q15Var, (CancellationException) null, 16);
        }
        return obj;
    }

    public static void x(d28 d28Var, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + d28Var + ", already has " + obj).toString());
    }

    public final void A(Object obj, q15 q15Var) {
        B(obj, this.c, q15Var);
    }

    public final void B(Object obj, int i, q15 q15Var) {
        xd1 xd1Var;
        while (true) {
            Unsafe unsafe = ez.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof d28)) {
                xd1 xd1Var2 = this;
                if (objectVolatile instanceof zd1) {
                    zd1 zd1Var = (zd1) objectVolatile;
                    if (unsafe.compareAndSwapInt(zd1Var, zd1.c, 0, 1)) {
                        if (q15Var != null) {
                            xd1Var2.k(q15Var, zd1Var.a, obj);
                            return;
                        }
                        return;
                    }
                }
                bf5.j(obj, "Already resumed, but proposed with update ");
                return;
            }
            Object D = D((d28) objectVolatile, obj, i, q15Var);
            while (true) {
                Unsafe unsafe2 = ez.a;
                xd1Var = this;
                if (unsafe2.compareAndSwapObject(xd1Var, n, objectVolatile, D)) {
                    if (!xd1Var.w()) {
                        xd1Var.n();
                    }
                    xd1Var.o(i);
                    return;
                } else if (unsafe2.getObjectVolatile(xd1Var, j) != objectVolatile) {
                    break;
                } else {
                    this = xd1Var;
                }
            }
            this = xd1Var;
        }
    }

    public final void C(l23 l23Var) {
        v13 v13Var = this.d;
        sv3 sv3Var = v13Var instanceof sv3 ? (sv3) v13Var : null;
        B(etc.a, (sv3Var != null ? sv3Var.d : null) == l23Var ? 4 : this.c, null);
    }

    public final a36 E(Object obj, q15 q15Var) {
        xd1 xd1Var;
        while (true) {
            Unsafe unsafe = ez.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof d28)) {
                return null;
            }
            Object D = D((d28) objectVolatile, obj, this.c, q15Var);
            while (true) {
                Unsafe unsafe2 = ez.a;
                xd1Var = this;
                if (unsafe2.compareAndSwapObject(xd1Var, n, objectVolatile, D)) {
                    boolean w = xd1Var.w();
                    a36 a36Var = na3.a;
                    if (!w) {
                        xd1Var.n();
                    }
                    return a36Var;
                }
                if (unsafe2.getObjectVolatile(xd1Var, j) != objectVolatile) {
                    break;
                }
                this = xd1Var;
            }
            this = xd1Var;
        }
    }

    @Override // pad
    public final void a(rga rgaVar, int i) {
        while (true) {
            Unsafe unsafe = ez.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if ((intVolatile & 536870911) != 536870911) {
                qac.g("invokeOnCancellation should be called at most once");
                return;
            }
            xd1 xd1Var = this;
            if (unsafe.compareAndSwapInt(xd1Var, j, intVolatile, ((intVolatile >> 29) << 29) + i)) {
                xd1Var.v(rgaVar);
                return;
            }
            this = xd1Var;
        }
    }

    @Override // vd1
    public final a36 b(Object obj, q15 q15Var) {
        return E(obj, q15Var);
    }

    @Override // uv3
    public final void c(CancellationException cancellationException) {
        CancellationException cancellationException2;
        xd1 xd1Var;
        while (true) {
            Unsafe unsafe = ez.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (objectVolatile instanceof d28) {
                qac.g("Not completed");
                return;
            }
            if (objectVolatile instanceof pu2) {
                return;
            }
            if (objectVolatile instanceof nu2) {
                nu2 nu2Var = (nu2) objectVolatile;
                if (nu2Var.e != null) {
                    qac.g("Must be called at most once");
                    return;
                }
                nu2 a = nu2.a(nu2Var, null, cancellationException, 15);
                while (true) {
                    Unsafe unsafe2 = ez.a;
                    xd1 xd1Var2 = this;
                    if (unsafe2.compareAndSwapObject(xd1Var2, n, objectVolatile, a)) {
                        td1 td1Var = nu2Var.b;
                        if (td1Var != null) {
                            xd1Var2.j(td1Var, cancellationException);
                        }
                        q15 q15Var = nu2Var.c;
                        if (q15Var != null) {
                            xd1Var2.k(q15Var, cancellationException, nu2Var.a);
                            return;
                        }
                        return;
                    }
                    if (unsafe2.getObjectVolatile(xd1Var2, j) != objectVolatile) {
                        cancellationException2 = cancellationException;
                        xd1Var = xd1Var2;
                        break;
                    }
                    this = xd1Var2;
                }
            } else {
                xd1 xd1Var3 = this;
                CancellationException cancellationException3 = cancellationException;
                nu2 nu2Var2 = new nu2(objectVolatile, (td1) null, (q15) null, cancellationException3, 14);
                cancellationException2 = cancellationException3;
                while (true) {
                    nu2 nu2Var3 = nu2Var2;
                    Unsafe unsafe3 = ez.a;
                    xd1Var = xd1Var3;
                    boolean compareAndSwapObject = unsafe3.compareAndSwapObject(xd1Var, n, objectVolatile, nu2Var3);
                    nu2Var2 = nu2Var3;
                    if (compareAndSwapObject) {
                        return;
                    }
                    if (unsafe3.getObjectVolatile(xd1Var, j) != objectVolatile) {
                        break;
                    } else {
                        xd1Var3 = xd1Var;
                    }
                }
            }
            cancellationException = cancellationException2;
            this = xd1Var;
        }
    }

    @Override // uv3
    public final v13 d() {
        return this.d;
    }

    @Override // vd1
    public final void e(Object obj) {
        o(this.c);
    }

    @Override // uv3
    public final Throwable f(Object obj) {
        Throwable f2 = super.f(obj);
        if (f2 != null) {
            return f2;
        }
        return null;
    }

    @Override // uv3
    public final Object g(Object obj) {
        return obj instanceof nu2 ? ((nu2) obj).a : obj;
    }

    @Override // s23
    public final s23 getCallerFrame() {
        v13 v13Var = this.d;
        if (v13Var instanceof s23) {
            return (s23) v13Var;
        }
        return null;
    }

    @Override // v13
    public final i23 getContext() {
        return this.e;
    }

    @Override // uv3
    public final Object i() {
        return r();
    }

    public final void j(td1 td1Var, Throwable th) {
        try {
            td1Var.a(th);
        } catch (Throwable th2) {
            m2f.a(this.e, new qu2("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void k(q15 q15Var, Throwable th, Object obj) {
        i23 i23Var = this.e;
        try {
            q15Var.a(th, obj, i23Var);
        } catch (Throwable th2) {
            m2f.a(i23Var, new qu2("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    public final void l(rga rgaVar, Throwable th) {
        i23 i23Var = this.e;
        int intVolatile = ez.a.getIntVolatile(this, f) & 536870911;
        if (intVolatile == 536870911) {
            qac.g("The index for Segment.onCancellation(..) is broken");
            return;
        }
        try {
            rgaVar.h(intVolatile, i23Var);
        } catch (Throwable th2) {
            m2f.a(i23Var, new qu2("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final boolean m(Throwable th) {
        xd1 xd1Var;
        while (true) {
            Unsafe unsafe = ez.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof d28)) {
                return false;
            }
            zd1 zd1Var = new zd1(this, th, (objectVolatile instanceof td1) || (objectVolatile instanceof rga));
            while (true) {
                Unsafe unsafe2 = ez.a;
                xd1Var = this;
                if (unsafe2.compareAndSwapObject(xd1Var, n, objectVolatile, zd1Var)) {
                    d28 d28Var = (d28) objectVolatile;
                    if (d28Var instanceof td1) {
                        xd1Var.j((td1) objectVolatile, th);
                    } else if (d28Var instanceof rga) {
                        xd1Var.l((rga) objectVolatile, th);
                    }
                    if (!xd1Var.w()) {
                        xd1Var.n();
                    }
                    xd1Var.o(xd1Var.c);
                    return true;
                }
                if (unsafe2.getObjectVolatile(xd1Var, j) != objectVolatile) {
                    break;
                }
                this = xd1Var;
            }
            this = xd1Var;
        }
    }

    public final void n() {
        Unsafe unsafe = ez.a;
        long j = h;
        yv3 yv3Var = (yv3) unsafe.getObjectVolatile(this, j);
        if (yv3Var == null) {
            return;
        }
        yv3Var.dispose();
        unsafe.putObjectVolatile(this, j, c28.a);
    }

    public final void o(int i) {
        while (true) {
            Unsafe unsafe = ez.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            int i2 = intVolatile >> 29;
            if (i2 != 0) {
                if (i2 != 1) {
                    qac.g("Already resumed");
                    return;
                }
                boolean z = i == 4;
                v13 v13Var = this.d;
                if (!z && (v13Var instanceof sv3)) {
                    boolean z2 = i == 1 || i == 2;
                    int i3 = this.c;
                    if (z2 == (i3 == 1 || i3 == 2)) {
                        sv3 sv3Var = (sv3) v13Var;
                        l23 l23Var = sv3Var.d;
                        i23 context = sv3Var.e.getContext();
                        if (l23Var.e(context)) {
                            l23Var.d(context, this);
                            return;
                        }
                        zb4 a = mac.a();
                        if (a.c >= 4294967296L) {
                            lu luVar = a.e;
                            if (luVar == null) {
                                luVar = new lu();
                                a.e = luVar;
                            }
                            luVar.addLast(this);
                            return;
                        }
                        a.j(true);
                        try {
                            j6f.a(this, v13Var, true);
                            do {
                            } while (a.m());
                        } finally {
                            try {
                                return;
                            } finally {
                            }
                        }
                        return;
                    }
                }
                j6f.a(this, v13Var, z);
                return;
            }
            xd1 xd1Var = this;
            if (unsafe.compareAndSwapInt(xd1Var, j, intVolatile, TLObject.FLAG_30 + (536870911 & intVolatile))) {
                return;
            } else {
                this = xd1Var;
            }
        }
    }

    public Throwable p(s86 s86Var) {
        return s86Var.getCancellationException();
    }

    public final Object q() {
        e86 e86Var;
        boolean w = w();
        while (true) {
            Unsafe unsafe = ez.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            int i = intVolatile >> 29;
            if (i != 0) {
                if (i != 2) {
                    qac.g("Already suspended");
                    return null;
                }
                if (w) {
                    this.z();
                }
                Object r = this.r();
                if (r instanceof pu2) {
                    throw ((pu2) r).a;
                }
                int i2 = this.c;
                if ((i2 != 1 && i2 != 2) || (e86Var = (e86) this.e.get(zt7.b)) == null || e86Var.isActive()) {
                    return this.g(r);
                }
                CancellationException cancellationException = e86Var.getCancellationException();
                this.c(cancellationException);
                throw cancellationException;
            }
            xd1 xd1Var = this;
            if (unsafe.compareAndSwapInt(xd1Var, j, intVolatile, TLObject.FLAG_29 + (536870911 & intVolatile))) {
                if (((yv3) unsafe.getObjectVolatile(xd1Var, h)) == null) {
                    xd1Var.t();
                }
                if (w) {
                    xd1Var.z();
                }
                return r23.a;
            }
            this = xd1Var;
        }
    }

    public final Object r() {
        return ez.a.getObjectVolatile(this, n);
    }

    @Override // v13
    public final void resumeWith(Object obj) {
        Throwable a = uu9.a(obj);
        if (a != null) {
            obj = new pu2(a, false);
        }
        B(obj, this.c, null);
    }

    public final void s() {
        yv3 t = t();
        if (t == null || (r() instanceof d28)) {
            return;
        }
        t.dispose();
        ez.a.putObjectVolatile(this, h, c28.a);
    }

    public final yv3 t() {
        e86 e86Var = (e86) this.e.get(zt7.b);
        if (e86Var == null) {
            return null;
        }
        yv3 c = ief.c(e86Var, true, new kl2(this));
        while (true) {
            Unsafe unsafe = ez.a;
            long j = h;
            xd1 xd1Var = this;
            if (unsafe.compareAndSwapObject(xd1Var, j, (Object) null, c) || unsafe.getObjectVolatile(xd1Var, j) != null) {
                break;
            }
            this = xd1Var;
        }
        return c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(y());
        sb.append('(');
        sb.append(oe3.d(this.d));
        sb.append("){");
        Object r = r();
        sb.append(r instanceof d28 ? "Active" : r instanceof zd1 ? "Cancelled" : "Completed");
        sb.append("}@");
        sb.append(oe3.a(this));
        return sb.toString();
    }

    public final void u(a15 a15Var) {
        v(new sd1(a15Var, (byte) 1));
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
    public final void v(d28 d28Var) {
        d28 d28Var2;
        xd1 xd1Var;
        xd1 xd1Var2;
        Unsafe unsafe;
        while (true) {
            Unsafe unsafe2 = ez.a;
            long j = n;
            Object objectVolatile = unsafe2.getObjectVolatile(this, j);
            if (objectVolatile instanceof k9) {
                while (true) {
                    Unsafe unsafe3 = ez.a;
                    xd1 xd1Var3 = this;
                    d28 d28Var3 = d28Var;
                    xd1Var = xd1Var3;
                    d28Var2 = d28Var3;
                    if (!unsafe3.compareAndSwapObject(xd1Var3, n, objectVolatile, d28Var3)) {
                        if (unsafe3.getObjectVolatile(xd1Var, j) != objectVolatile) {
                            break;
                        }
                        this = xd1Var;
                        d28Var = d28Var2;
                    } else {
                        return;
                    }
                }
            } else {
                d28Var2 = d28Var;
                xd1Var = this;
                if ((objectVolatile instanceof td1) || (objectVolatile instanceof rga)) {
                    break;
                }
                if (objectVolatile instanceof pu2) {
                    pu2 pu2Var = (pu2) objectVolatile;
                    if (!unsafe2.compareAndSwapInt(pu2Var, pu2.b, 0, 1)) {
                        x(d28Var2, objectVolatile);
                        throw null;
                    }
                    if (objectVolatile instanceof zd1) {
                        Throwable th = pu2Var.a;
                        if (d28Var2 instanceof td1) {
                            xd1Var.j((td1) d28Var2, th);
                            return;
                        } else {
                            xd1Var.l((rga) d28Var2, th);
                            return;
                        }
                    }
                    return;
                }
                if (objectVolatile instanceof nu2) {
                    nu2 nu2Var = (nu2) objectVolatile;
                    if (nu2Var.b != null) {
                        x(d28Var2, objectVolatile);
                        throw null;
                    }
                    if (d28Var2 instanceof rga) {
                        return;
                    }
                    td1 td1Var = (td1) d28Var2;
                    Throwable th2 = nu2Var.e;
                    if (th2 != null) {
                        xd1Var.j(td1Var, th2);
                        return;
                    }
                    nu2 a = nu2.a(nu2Var, td1Var, null, 29);
                    do {
                        unsafe = ez.a;
                        if (unsafe.compareAndSwapObject(xd1Var, n, objectVolatile, a)) {
                            return;
                        }
                    } while (unsafe.getObjectVolatile(xd1Var, j) == objectVolatile);
                } else {
                    if (d28Var2 instanceof rga) {
                        return;
                    }
                    nu2 nu2Var2 = new nu2(objectVolatile, (td1) d28Var2, (q15) null, (CancellationException) null, 28);
                    while (true) {
                        nu2 nu2Var3 = nu2Var2;
                        Unsafe unsafe4 = ez.a;
                        xd1Var2 = xd1Var;
                        boolean compareAndSwapObject = unsafe4.compareAndSwapObject(xd1Var2, n, objectVolatile, nu2Var3);
                        nu2Var2 = nu2Var3;
                        if (compareAndSwapObject) {
                            return;
                        }
                        if (unsafe4.getObjectVolatile(xd1Var2, j) != objectVolatile) {
                            break;
                        } else {
                            xd1Var = xd1Var2;
                        }
                    }
                    this = xd1Var2;
                    d28Var = d28Var2;
                }
            }
            xd1Var2 = xd1Var;
            this = xd1Var2;
            d28Var = d28Var2;
        }
    }

    public final boolean w() {
        if (this.c == 2) {
            return ez.a.getObjectVolatile((sv3) this.d, sv3.n) != null;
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
        xd1 xd1Var;
        Unsafe unsafe;
        v13 v13Var = this.d;
        Throwable th = null;
        sv3 sv3Var = v13Var instanceof sv3 ? (sv3) v13Var : null;
        if (sv3Var == null) {
            return;
        }
        long j = sv3.n;
        loop0: while (true) {
            Object objectVolatile = ez.a.getObjectVolatile(sv3Var, j);
            a36 a36Var = nrc.b;
            if (objectVolatile != a36Var) {
                xd1Var = this;
                if (!(objectVolatile instanceof Throwable)) {
                    bf5.j(objectVolatile, "Inconsistent state ");
                    return;
                }
                do {
                    unsafe = ez.a;
                    if (unsafe.compareAndSwapObject(sv3Var, sv3.n, objectVolatile, (Object) null)) {
                        th = (Throwable) objectVolatile;
                    }
                } while (unsafe.getObjectVolatile(sv3Var, j) == objectVolatile);
                to6.k("Failed requirement.");
                return;
            }
            while (true) {
                Unsafe unsafe2 = ez.a;
                xd1 xd1Var2 = this;
                xd1Var = xd1Var2;
                if (unsafe2.compareAndSwapObject(sv3Var, sv3.n, a36Var, xd1Var2)) {
                    break loop0;
                } else if (unsafe2.getObjectVolatile(sv3Var, j) != a36Var) {
                    break;
                } else {
                    this = xd1Var;
                }
            }
            this = xd1Var;
        }
    }
}
