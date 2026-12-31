// default package

import java.util.concurrent.CancellationException;
import org.telegram.tgnet.TLObject;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class xb1 extends ar3 implements vb1, ey2, qxf {
    public static final /* synthetic */ long f;
    public static final /* synthetic */ long h;
    public static final /* synthetic */ long n;
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;
    public final hx2 d;
    public final ux2 e;

    static {
        Unsafe unsafe = jy.a;
        f = unsafe.objectFieldOffset(xb1.class.getDeclaredField("_decisionAndIndex$volatile"));
        n = unsafe.objectFieldOffset(xb1.class.getDeclaredField("_state$volatile"));
        h = unsafe.objectFieldOffset(xb1.class.getDeclaredField("_parentHandle$volatile"));
    }

    public xb1(int i, hx2 hx2Var) {
        super(i);
        this.d = hx2Var;
        this.e = hx2Var.getContext();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = k9.a;
    }

    public static Object D(es7 es7Var, Object obj, int i, xu4 xu4Var) {
        if (obj instanceof fq2) {
            return obj;
        }
        if (i != 1 && i != 2) {
            return obj;
        }
        if (xu4Var != null || (es7Var instanceof tb1)) {
            return new dq2(obj, es7Var instanceof tb1 ? (tb1) es7Var : null, xu4Var, (CancellationException) null, 16);
        }
        return obj;
    }

    public static void x(es7 es7Var, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + es7Var + ", already has " + obj).toString());
    }

    public final void A(Object obj, xu4 xu4Var) {
        B(obj, this.c, xu4Var);
    }

    public final void B(Object obj, int i, xu4 xu4Var) {
        xb1 xb1Var;
        while (true) {
            Unsafe unsafe = jy.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof es7)) {
                xb1 xb1Var2 = this;
                if (objectVolatile instanceof zb1) {
                    zb1 zb1Var = (zb1) objectVolatile;
                    if (unsafe.compareAndSwapInt(zb1Var, zb1.c, 0, 1)) {
                        if (xu4Var != null) {
                            xb1Var2.k(xu4Var, zb1Var.a, obj);
                            return;
                        }
                        return;
                    }
                }
                c85.j(obj, "Already resumed, but proposed with update ");
                return;
            }
            Object D = D((es7) objectVolatile, obj, i, xu4Var);
            while (true) {
                Unsafe unsafe2 = jy.a;
                xb1Var = this;
                if (unsafe2.compareAndSwapObject(xb1Var, n, objectVolatile, D)) {
                    if (!xb1Var.w()) {
                        xb1Var.n();
                    }
                    xb1Var.o(i);
                    return;
                } else if (unsafe2.getObjectVolatile(xb1Var, j) != objectVolatile) {
                    break;
                } else {
                    this = xb1Var;
                }
            }
            this = xb1Var;
        }
    }

    public final void C(xx2 xx2Var) {
        hx2 hx2Var = this.d;
        yq3 yq3Var = hx2Var instanceof yq3 ? (yq3) hx2Var : null;
        B(fgf.a, (yq3Var != null ? yq3Var.d : null) == xx2Var ? 4 : this.c, null);
    }

    public final xt2 E(Object obj, xu4 xu4Var) {
        xb1 xb1Var;
        while (true) {
            Unsafe unsafe = jy.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof es7)) {
                return null;
            }
            Object D = D((es7) objectVolatile, obj, this.c, xu4Var);
            while (true) {
                Unsafe unsafe2 = jy.a;
                xb1Var = this;
                if (unsafe2.compareAndSwapObject(xb1Var, n, objectVolatile, D)) {
                    boolean w = xb1Var.w();
                    xt2 xt2Var = d73.a;
                    if (!w) {
                        xb1Var.n();
                    }
                    return xt2Var;
                }
                if (unsafe2.getObjectVolatile(xb1Var, j) != objectVolatile) {
                    break;
                }
                this = xb1Var;
            }
            this = xb1Var;
        }
    }

    @Override // qxf
    public final void a(j3a j3aVar, int i) {
        while (true) {
            Unsafe unsafe = jy.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if ((intVolatile & 536870911) != 536870911) {
                une.b("invokeOnCancellation should be called at most once");
                return;
            }
            xb1 xb1Var = this;
            if (unsafe.compareAndSwapInt(xb1Var, j, intVolatile, ((intVolatile >> 29) << 29) + i)) {
                xb1Var.v(j3aVar);
                return;
            }
            this = xb1Var;
        }
    }

    @Override // vb1
    public final xt2 b(Object obj, xu4 xu4Var) {
        return E(obj, xu4Var);
    }

    @Override // ar3
    public final void c(CancellationException cancellationException) {
        CancellationException cancellationException2;
        xb1 xb1Var;
        while (true) {
            Unsafe unsafe = jy.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (objectVolatile instanceof es7) {
                une.b("Not completed");
                return;
            }
            if (objectVolatile instanceof fq2) {
                return;
            }
            if (objectVolatile instanceof dq2) {
                dq2 dq2Var = (dq2) objectVolatile;
                if (dq2Var.e != null) {
                    une.b("Must be called at most once");
                    return;
                }
                dq2 a = dq2.a(dq2Var, null, cancellationException, 15);
                while (true) {
                    Unsafe unsafe2 = jy.a;
                    xb1 xb1Var2 = this;
                    if (unsafe2.compareAndSwapObject(xb1Var2, n, objectVolatile, a)) {
                        tb1 tb1Var = dq2Var.b;
                        if (tb1Var != null) {
                            xb1Var2.j(tb1Var, cancellationException);
                        }
                        xu4 xu4Var = dq2Var.c;
                        if (xu4Var != null) {
                            xb1Var2.k(xu4Var, cancellationException, dq2Var.a);
                            return;
                        }
                        return;
                    }
                    if (unsafe2.getObjectVolatile(xb1Var2, j) != objectVolatile) {
                        cancellationException2 = cancellationException;
                        xb1Var = xb1Var2;
                        break;
                    }
                    this = xb1Var2;
                }
            } else {
                xb1 xb1Var3 = this;
                CancellationException cancellationException3 = cancellationException;
                dq2 dq2Var2 = new dq2(objectVolatile, (tb1) null, (xu4) null, cancellationException3, 14);
                cancellationException2 = cancellationException3;
                while (true) {
                    dq2 dq2Var3 = dq2Var2;
                    Unsafe unsafe3 = jy.a;
                    xb1Var = xb1Var3;
                    boolean compareAndSwapObject = unsafe3.compareAndSwapObject(xb1Var, n, objectVolatile, dq2Var3);
                    dq2Var2 = dq2Var3;
                    if (compareAndSwapObject) {
                        return;
                    }
                    if (unsafe3.getObjectVolatile(xb1Var, j) != objectVolatile) {
                        break;
                    } else {
                        xb1Var3 = xb1Var;
                    }
                }
            }
            cancellationException = cancellationException2;
            this = xb1Var;
        }
    }

    @Override // ar3
    public final hx2 d() {
        return this.d;
    }

    @Override // vb1
    public final void e(Object obj) {
        o(this.c);
    }

    @Override // ar3
    public final Throwable f(Object obj) {
        Throwable f2 = super.f(obj);
        if (f2 != null) {
            return f2;
        }
        return null;
    }

    @Override // ar3
    public final Object g(Object obj) {
        return obj instanceof dq2 ? ((dq2) obj).a : obj;
    }

    @Override // ey2
    public final ey2 getCallerFrame() {
        hx2 hx2Var = this.d;
        if (hx2Var instanceof ey2) {
            return (ey2) hx2Var;
        }
        return null;
    }

    @Override // hx2
    public final ux2 getContext() {
        return this.e;
    }

    @Override // ar3
    public final Object i() {
        return r();
    }

    public final void j(tb1 tb1Var, Throwable th) {
        try {
            tb1Var.a(th);
        } catch (Throwable th2) {
            wqh.a(this.e, new gq2("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void k(xu4 xu4Var, Throwable th, Object obj) {
        ux2 ux2Var = this.e;
        try {
            xu4Var.a(th, obj, ux2Var);
        } catch (Throwable th2) {
            wqh.a(ux2Var, new gq2("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    public final void l(j3a j3aVar, Throwable th) {
        ux2 ux2Var = this.e;
        int intVolatile = jy.a.getIntVolatile(this, f) & 536870911;
        if (intVolatile == 536870911) {
            une.b("The index for Segment.onCancellation(..) is broken");
            return;
        }
        try {
            j3aVar.h(intVolatile, ux2Var);
        } catch (Throwable th2) {
            wqh.a(ux2Var, new gq2("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final boolean m(Throwable th) {
        xb1 xb1Var;
        while (true) {
            Unsafe unsafe = jy.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof es7)) {
                return false;
            }
            zb1 zb1Var = new zb1(this, th, (objectVolatile instanceof tb1) || (objectVolatile instanceof j3a));
            while (true) {
                Unsafe unsafe2 = jy.a;
                xb1Var = this;
                if (unsafe2.compareAndSwapObject(xb1Var, n, objectVolatile, zb1Var)) {
                    es7 es7Var = (es7) objectVolatile;
                    if (es7Var instanceof tb1) {
                        xb1Var.j((tb1) objectVolatile, th);
                    } else if (es7Var instanceof j3a) {
                        xb1Var.l((j3a) objectVolatile, th);
                    }
                    if (!xb1Var.w()) {
                        xb1Var.n();
                    }
                    xb1Var.o(xb1Var.c);
                    return true;
                }
                if (unsafe2.getObjectVolatile(xb1Var, j) != objectVolatile) {
                    break;
                }
                this = xb1Var;
            }
            this = xb1Var;
        }
    }

    public final void n() {
        Unsafe unsafe = jy.a;
        long j = h;
        er3 er3Var = (er3) unsafe.getObjectVolatile(this, j);
        if (er3Var == null) {
            return;
        }
        er3Var.dispose();
        unsafe.putObjectVolatile(this, j, ds7.a);
    }

    public final void o(int i) {
        while (true) {
            Unsafe unsafe = jy.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            int i2 = intVolatile >> 29;
            if (i2 != 0) {
                if (i2 != 1) {
                    une.b("Already resumed");
                    return;
                }
                boolean z = i == 4;
                hx2 hx2Var = this.d;
                if (!z && (hx2Var instanceof yq3)) {
                    boolean z2 = i == 1 || i == 2;
                    int i3 = this.c;
                    if (z2 == (i3 == 1 || i3 == 2)) {
                        yq3 yq3Var = (yq3) hx2Var;
                        xx2 xx2Var = yq3Var.d;
                        ux2 context = yq3Var.e.getContext();
                        if (xx2Var.e(context)) {
                            xx2Var.d(context, this);
                            return;
                        }
                        f64 a = yxe.a();
                        if (a.c >= 4294967296L) {
                            wt wtVar = a.e;
                            if (wtVar == null) {
                                wtVar = new wt();
                                a.e = wtVar;
                            }
                            wtVar.addLast(this);
                            return;
                        }
                        a.j(true);
                        try {
                            duh.a(this, hx2Var, true);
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
                duh.a(this, hx2Var, z);
                return;
            }
            xb1 xb1Var = this;
            if (unsafe.compareAndSwapInt(xb1Var, j, intVolatile, TLObject.FLAG_30 + (536870911 & intVolatile))) {
                return;
            } else {
                this = xb1Var;
            }
        }
    }

    public Throwable p(lz5 lz5Var) {
        return lz5Var.getCancellationException();
    }

    public final Object q() {
        xy5 xy5Var;
        boolean w = w();
        while (true) {
            Unsafe unsafe = jy.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            int i = intVolatile >> 29;
            if (i != 0) {
                if (i != 2) {
                    une.b("Already suspended");
                    return null;
                }
                if (w) {
                    this.z();
                }
                Object r = this.r();
                if (r instanceof fq2) {
                    throw ((fq2) r).a;
                }
                int i2 = this.c;
                if ((i2 != 1 && i2 != 2) || (xy5Var = (xy5) this.e.get(fk7.c)) == null || xy5Var.isActive()) {
                    return this.g(r);
                }
                CancellationException cancellationException = xy5Var.getCancellationException();
                this.c(cancellationException);
                throw cancellationException;
            }
            xb1 xb1Var = this;
            if (unsafe.compareAndSwapInt(xb1Var, j, intVolatile, TLObject.FLAG_29 + (536870911 & intVolatile))) {
                if (((er3) unsafe.getObjectVolatile(xb1Var, h)) == null) {
                    xb1Var.t();
                }
                if (w) {
                    xb1Var.z();
                }
                return dy2.a;
            }
            this = xb1Var;
        }
    }

    public final Object r() {
        return jy.a.getObjectVolatile(this, n);
    }

    @Override // hx2
    public final void resumeWith(Object obj) {
        Throwable a = pi9.a(obj);
        if (a != null) {
            obj = new fq2(a, false);
        }
        B(obj, this.c, null);
    }

    public final void s() {
        er3 t = t();
        if (t == null || (r() instanceof es7)) {
            return;
        }
        t.dispose();
        jy.a.putObjectVolatile(this, h, ds7.a);
    }

    public final er3 t() {
        xy5 xy5Var = (xy5) this.e.get(fk7.c);
        if (xy5Var == null) {
            return null;
        }
        er3 c = s1i.c(xy5Var, true, new eh2(this));
        while (true) {
            Unsafe unsafe = jy.a;
            long j = h;
            xb1 xb1Var = this;
            if (unsafe.compareAndSwapObject(xb1Var, j, (Object) null, c) || unsafe.getObjectVolatile(xb1Var, j) != null) {
                break;
            }
            this = xb1Var;
        }
        return c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(y());
        sb.append('(');
        sb.append(x93.b(this.d));
        sb.append("){");
        Object r = r();
        sb.append(r instanceof es7 ? "Active" : r instanceof zb1 ? "Cancelled" : "Completed");
        sb.append("}@");
        sb.append(x93.a(this));
        return sb.toString();
    }

    public final void u(hu4 hu4Var) {
        v(new sb1(hu4Var, (byte) 1));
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
    public final void v(es7 es7Var) {
        es7 es7Var2;
        xb1 xb1Var;
        xb1 xb1Var2;
        Unsafe unsafe;
        while (true) {
            Unsafe unsafe2 = jy.a;
            long j = n;
            Object objectVolatile = unsafe2.getObjectVolatile(this, j);
            if (objectVolatile instanceof k9) {
                while (true) {
                    Unsafe unsafe3 = jy.a;
                    xb1 xb1Var3 = this;
                    es7 es7Var3 = es7Var;
                    xb1Var = xb1Var3;
                    es7Var2 = es7Var3;
                    if (!unsafe3.compareAndSwapObject(xb1Var3, n, objectVolatile, es7Var3)) {
                        if (unsafe3.getObjectVolatile(xb1Var, j) != objectVolatile) {
                            break;
                        }
                        this = xb1Var;
                        es7Var = es7Var2;
                    } else {
                        return;
                    }
                }
            } else {
                es7Var2 = es7Var;
                xb1Var = this;
                if ((objectVolatile instanceof tb1) || (objectVolatile instanceof j3a)) {
                    break;
                }
                if (objectVolatile instanceof fq2) {
                    fq2 fq2Var = (fq2) objectVolatile;
                    if (!unsafe2.compareAndSwapInt(fq2Var, fq2.b, 0, 1)) {
                        x(es7Var2, objectVolatile);
                        throw null;
                    }
                    if (objectVolatile instanceof zb1) {
                        Throwable th = fq2Var.a;
                        if (es7Var2 instanceof tb1) {
                            xb1Var.j((tb1) es7Var2, th);
                            return;
                        } else {
                            xb1Var.l((j3a) es7Var2, th);
                            return;
                        }
                    }
                    return;
                }
                if (objectVolatile instanceof dq2) {
                    dq2 dq2Var = (dq2) objectVolatile;
                    if (dq2Var.b != null) {
                        x(es7Var2, objectVolatile);
                        throw null;
                    }
                    if (es7Var2 instanceof j3a) {
                        return;
                    }
                    tb1 tb1Var = (tb1) es7Var2;
                    Throwable th2 = dq2Var.e;
                    if (th2 != null) {
                        xb1Var.j(tb1Var, th2);
                        return;
                    }
                    dq2 a = dq2.a(dq2Var, tb1Var, null, 29);
                    do {
                        unsafe = jy.a;
                        if (unsafe.compareAndSwapObject(xb1Var, n, objectVolatile, a)) {
                            return;
                        }
                    } while (unsafe.getObjectVolatile(xb1Var, j) == objectVolatile);
                } else {
                    if (es7Var2 instanceof j3a) {
                        return;
                    }
                    dq2 dq2Var2 = new dq2(objectVolatile, (tb1) es7Var2, (xu4) null, (CancellationException) null, 28);
                    while (true) {
                        dq2 dq2Var3 = dq2Var2;
                        Unsafe unsafe4 = jy.a;
                        xb1Var2 = xb1Var;
                        boolean compareAndSwapObject = unsafe4.compareAndSwapObject(xb1Var2, n, objectVolatile, dq2Var3);
                        dq2Var2 = dq2Var3;
                        if (compareAndSwapObject) {
                            return;
                        }
                        if (unsafe4.getObjectVolatile(xb1Var2, j) != objectVolatile) {
                            break;
                        } else {
                            xb1Var = xb1Var2;
                        }
                    }
                    this = xb1Var2;
                    es7Var = es7Var2;
                }
            }
            xb1Var2 = xb1Var;
            this = xb1Var2;
            es7Var = es7Var2;
        }
    }

    public final boolean w() {
        if (this.c == 2) {
            return jy.a.getObjectVolatile((yq3) this.d, yq3.n) != null;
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
        xb1 xb1Var;
        Unsafe unsafe;
        hx2 hx2Var = this.d;
        Throwable th = null;
        yq3 yq3Var = hx2Var instanceof yq3 ? (yq3) hx2Var : null;
        if (yq3Var == null) {
            return;
        }
        long j = yq3.n;
        loop0: while (true) {
            Object objectVolatile = jy.a.getObjectVolatile(yq3Var, j);
            xt2 xt2Var = pef.b;
            if (objectVolatile != xt2Var) {
                xb1Var = this;
                if (!(objectVolatile instanceof Throwable)) {
                    c85.j(objectVolatile, "Inconsistent state ");
                    return;
                }
                do {
                    unsafe = jy.a;
                    if (unsafe.compareAndSwapObject(yq3Var, yq3.n, objectVolatile, (Object) null)) {
                        th = (Throwable) objectVolatile;
                    }
                } while (unsafe.getObjectVolatile(yq3Var, j) == objectVolatile);
                qf6.j("Failed requirement.");
                return;
            }
            while (true) {
                Unsafe unsafe2 = jy.a;
                xb1 xb1Var2 = this;
                xb1Var = xb1Var2;
                if (unsafe2.compareAndSwapObject(yq3Var, yq3.n, xt2Var, xb1Var2)) {
                    break loop0;
                } else if (unsafe2.getObjectVolatile(yq3Var, j) != xt2Var) {
                    break;
                } else {
                    this = xb1Var;
                }
            }
            this = xb1Var;
        }
    }
}
