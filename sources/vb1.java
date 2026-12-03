// default package

import java.util.concurrent.CancellationException;
import org.telegram.tgnet.TLObject;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public class vb1 extends br3 implements tb1, tz2, quc {
    public static final /* synthetic */ long f;
    public static final /* synthetic */ long h;
    public static final /* synthetic */ long n;
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;
    public final wy2 d;
    public final jz2 e;

    static {
        Unsafe unsafe = qx.a;
        f = unsafe.objectFieldOffset(vb1.class.getDeclaredField("_decisionAndIndex$volatile"));
        n = unsafe.objectFieldOffset(vb1.class.getDeclaredField("_state$volatile"));
        h = unsafe.objectFieldOffset(vb1.class.getDeclaredField("_parentHandle$volatile"));
    }

    public vb1(int i, wy2 wy2Var) {
        super(i);
        this.d = wy2Var;
        this.e = wy2Var.getContext();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = h9.a;
    }

    public static Object D(mr7 mr7Var, Object obj, int i, bv4 bv4Var) {
        if (obj instanceof or2) {
            return obj;
        }
        if (i != 1 && i != 2) {
            return obj;
        }
        if (bv4Var != null || (mr7Var instanceof rb1)) {
            return new mr2(obj, mr7Var instanceof rb1 ? (rb1) mr7Var : null, bv4Var, (CancellationException) null, 16);
        }
        return obj;
    }

    public static void x(mr7 mr7Var, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + mr7Var + ", already has " + obj).toString());
    }

    public final void A(Object obj, bv4 bv4Var) {
        B(obj, this.c, bv4Var);
    }

    public final void B(Object obj, int i, bv4 bv4Var) {
        vb1 vb1Var;
        while (true) {
            Unsafe unsafe = qx.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof mr7)) {
                vb1 vb1Var2 = this;
                if (objectVolatile instanceof xb1) {
                    xb1 xb1Var = (xb1) objectVolatile;
                    if (unsafe.compareAndSwapInt(xb1Var, xb1.c, 0, 1)) {
                        if (bv4Var != null) {
                            vb1Var2.k(bv4Var, xb1Var.a, obj);
                            return;
                        }
                        return;
                    }
                }
                u95.h(obj, "Already resumed, but proposed with update ");
                return;
            }
            Object D = D((mr7) objectVolatile, obj, i, bv4Var);
            while (true) {
                Unsafe unsafe2 = qx.a;
                vb1Var = this;
                if (unsafe2.compareAndSwapObject(vb1Var, n, objectVolatile, D)) {
                    if (!vb1Var.w()) {
                        vb1Var.n();
                    }
                    vb1Var.o(i);
                    return;
                } else if (unsafe2.getObjectVolatile(vb1Var, j) != objectVolatile) {
                    break;
                } else {
                    this = vb1Var;
                }
            }
            this = vb1Var;
        }
    }

    public final void C(mz2 mz2Var) {
        wy2 wy2Var = this.d;
        zq3 zq3Var = wy2Var instanceof zq3 ? (zq3) wy2Var : null;
        B(ffc.a, (zq3Var != null ? zq3Var.d : null) == mz2Var ? 4 : this.c, null);
    }

    public final hu5 E(Object obj, bv4 bv4Var) {
        vb1 vb1Var;
        while (true) {
            Unsafe unsafe = qx.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof mr7)) {
                return null;
            }
            Object D = D((mr7) objectVolatile, obj, this.c, bv4Var);
            while (true) {
                Unsafe unsafe2 = qx.a;
                vb1Var = this;
                if (unsafe2.compareAndSwapObject(vb1Var, n, objectVolatile, D)) {
                    boolean w = vb1Var.w();
                    hu5 hu5Var = m73.a;
                    if (!w) {
                        vb1Var.n();
                    }
                    return hu5Var;
                }
                if (unsafe2.getObjectVolatile(vb1Var, j) != objectVolatile) {
                    break;
                }
                this = vb1Var;
            }
            this = vb1Var;
        }
    }

    @Override // quc
    public final void a(r4a r4aVar, int i) {
        while (true) {
            Unsafe unsafe = qx.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if ((intVolatile & 536870911) != 536870911) {
                jnb.g("invokeOnCancellation should be called at most once");
                return;
            }
            vb1 vb1Var = this;
            if (unsafe.compareAndSwapInt(vb1Var, j, intVolatile, ((intVolatile >> 29) << 29) + i)) {
                vb1Var.v(r4aVar);
                return;
            }
            this = vb1Var;
        }
    }

    @Override // tb1
    public final hu5 b(Object obj, bv4 bv4Var) {
        return E(obj, bv4Var);
    }

    @Override // br3
    public final void c(CancellationException cancellationException) {
        CancellationException cancellationException2;
        vb1 vb1Var;
        while (true) {
            Unsafe unsafe = qx.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (objectVolatile instanceof mr7) {
                jnb.g("Not completed");
                return;
            }
            if (objectVolatile instanceof or2) {
                return;
            }
            if (objectVolatile instanceof mr2) {
                mr2 mr2Var = (mr2) objectVolatile;
                if (mr2Var.e != null) {
                    jnb.g("Must be called at most once");
                    return;
                }
                mr2 a = mr2.a(mr2Var, null, cancellationException, 15);
                while (true) {
                    Unsafe unsafe2 = qx.a;
                    vb1 vb1Var2 = this;
                    if (unsafe2.compareAndSwapObject(vb1Var2, n, objectVolatile, a)) {
                        rb1 rb1Var = mr2Var.b;
                        if (rb1Var != null) {
                            vb1Var2.j(rb1Var, cancellationException);
                        }
                        bv4 bv4Var = mr2Var.c;
                        if (bv4Var != null) {
                            vb1Var2.k(bv4Var, cancellationException, mr2Var.a);
                            return;
                        }
                        return;
                    }
                    if (unsafe2.getObjectVolatile(vb1Var2, j) != objectVolatile) {
                        cancellationException2 = cancellationException;
                        vb1Var = vb1Var2;
                        break;
                    }
                    this = vb1Var2;
                }
            } else {
                vb1 vb1Var3 = this;
                CancellationException cancellationException3 = cancellationException;
                mr2 mr2Var2 = new mr2(objectVolatile, (rb1) null, (bv4) null, cancellationException3, 14);
                cancellationException2 = cancellationException3;
                while (true) {
                    mr2 mr2Var3 = mr2Var2;
                    Unsafe unsafe3 = qx.a;
                    vb1Var = vb1Var3;
                    boolean compareAndSwapObject = unsafe3.compareAndSwapObject(vb1Var, n, objectVolatile, mr2Var3);
                    mr2Var2 = mr2Var3;
                    if (compareAndSwapObject) {
                        return;
                    }
                    if (unsafe3.getObjectVolatile(vb1Var, j) != objectVolatile) {
                        break;
                    } else {
                        vb1Var3 = vb1Var;
                    }
                }
            }
            cancellationException = cancellationException2;
            this = vb1Var;
        }
    }

    @Override // br3
    public final wy2 d() {
        return this.d;
    }

    @Override // tb1
    public final void e(Object obj) {
        o(this.c);
    }

    @Override // br3
    public final Throwable f(Object obj) {
        Throwable f2 = super.f(obj);
        if (f2 != null) {
            return f2;
        }
        return null;
    }

    @Override // br3
    public final Object g(Object obj) {
        return obj instanceof mr2 ? ((mr2) obj).a : obj;
    }

    @Override // tz2
    public final tz2 getCallerFrame() {
        wy2 wy2Var = this.d;
        if (wy2Var instanceof tz2) {
            return (tz2) wy2Var;
        }
        return null;
    }

    @Override // wy2
    public final jz2 getContext() {
        return this.e;
    }

    @Override // br3
    public final Object i() {
        return r();
    }

    public final void j(rb1 rb1Var, Throwable th) {
        try {
            rb1Var.a(th);
        } catch (Throwable th2) {
            zke.a(this.e, new pr2("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void k(bv4 bv4Var, Throwable th, Object obj) {
        jz2 jz2Var = this.e;
        try {
            bv4Var.a(th, obj, jz2Var);
        } catch (Throwable th2) {
            zke.a(jz2Var, new pr2("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    public final void l(r4a r4aVar, Throwable th) {
        jz2 jz2Var = this.e;
        int intVolatile = qx.a.getIntVolatile(this, f) & 536870911;
        if (intVolatile == 536870911) {
            jnb.g("The index for Segment.onCancellation(..) is broken");
            return;
        }
        try {
            r4aVar.h(intVolatile, jz2Var);
        } catch (Throwable th2) {
            zke.a(jz2Var, new pr2("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final boolean m(Throwable th) {
        vb1 vb1Var;
        while (true) {
            Unsafe unsafe = qx.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof mr7)) {
                return false;
            }
            xb1 xb1Var = new xb1(this, th, (objectVolatile instanceof rb1) || (objectVolatile instanceof r4a));
            while (true) {
                Unsafe unsafe2 = qx.a;
                vb1Var = this;
                if (unsafe2.compareAndSwapObject(vb1Var, n, objectVolatile, xb1Var)) {
                    mr7 mr7Var = (mr7) objectVolatile;
                    if (mr7Var instanceof rb1) {
                        vb1Var.j((rb1) objectVolatile, th);
                    } else if (mr7Var instanceof r4a) {
                        vb1Var.l((r4a) objectVolatile, th);
                    }
                    if (!vb1Var.w()) {
                        vb1Var.n();
                    }
                    vb1Var.o(vb1Var.c);
                    return true;
                }
                if (unsafe2.getObjectVolatile(vb1Var, j) != objectVolatile) {
                    break;
                }
                this = vb1Var;
            }
            this = vb1Var;
        }
    }

    public final void n() {
        Unsafe unsafe = qx.a;
        long j = h;
        fr3 fr3Var = (fr3) unsafe.getObjectVolatile(this, j);
        if (fr3Var == null) {
            return;
        }
        fr3Var.dispose();
        unsafe.putObjectVolatile(this, j, lr7.a);
    }

    public final void o(int i) {
        while (true) {
            Unsafe unsafe = qx.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            int i2 = intVolatile >> 29;
            if (i2 != 0) {
                if (i2 != 1) {
                    jnb.g("Already resumed");
                    return;
                }
                boolean z = i == 4;
                wy2 wy2Var = this.d;
                if (!z && (wy2Var instanceof zq3)) {
                    boolean z2 = i == 1 || i == 2;
                    int i3 = this.c;
                    if (z2 == (i3 == 1 || i3 == 2)) {
                        zq3 zq3Var = (zq3) wy2Var;
                        mz2 mz2Var = zq3Var.d;
                        jz2 context = zq3Var.e.getContext();
                        if (mz2Var.d(context)) {
                            mz2Var.c(context, this);
                            return;
                        }
                        a74 a = zwb.a();
                        if (a.c >= 4294967296L) {
                            ws wsVar = a.e;
                            if (wsVar == null) {
                                wsVar = new ws();
                                a.e = wsVar;
                            }
                            wsVar.addLast(this);
                            return;
                        }
                        a.g(true);
                        try {
                            spe.a(this, wy2Var, true);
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
                spe.a(this, wy2Var, z);
                return;
            }
            vb1 vb1Var = this;
            if (unsafe.compareAndSwapInt(vb1Var, j, intVolatile, TLObject.FLAG_30 + (536870911 & intVolatile))) {
                return;
            } else {
                this = vb1Var;
            }
        }
    }

    public Throwable p(oz5 oz5Var) {
        return oz5Var.getCancellationException();
    }

    public final Object q() {
        az5 az5Var;
        boolean w = w();
        while (true) {
            Unsafe unsafe = qx.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            int i = intVolatile >> 29;
            if (i != 0) {
                if (i != 2) {
                    jnb.g("Already suspended");
                    return null;
                }
                if (w) {
                    this.z();
                }
                Object r = this.r();
                if (r instanceof or2) {
                    throw ((or2) r).a;
                }
                int i2 = this.c;
                if ((i2 != 1 && i2 != 2) || (az5Var = (az5) this.e.get(jj5.c)) == null || az5Var.isActive()) {
                    return this.g(r);
                }
                CancellationException cancellationException = az5Var.getCancellationException();
                this.c(cancellationException);
                throw cancellationException;
            }
            vb1 vb1Var = this;
            if (unsafe.compareAndSwapInt(vb1Var, j, intVolatile, TLObject.FLAG_29 + (536870911 & intVolatile))) {
                if (((fr3) unsafe.getObjectVolatile(vb1Var, h)) == null) {
                    vb1Var.t();
                }
                if (w) {
                    vb1Var.z();
                }
                return sz2.a;
            }
            this = vb1Var;
        }
    }

    public final Object r() {
        return qx.a.getObjectVolatile(this, n);
    }

    @Override // wy2
    public final void resumeWith(Object obj) {
        Throwable a = rj9.a(obj);
        if (a != null) {
            obj = new or2(a, false);
        }
        B(obj, this.c, null);
    }

    public final void s() {
        fr3 t = t();
        if (t == null || (r() instanceof mr7)) {
            return;
        }
        t.dispose();
        qx.a.putObjectVolatile(this, h, lr7.a);
    }

    public final fr3 t() {
        az5 az5Var = (az5) this.e.get(jj5.c);
        if (az5Var == null) {
            return null;
        }
        fr3 c = cxe.c(az5Var, true, new li2(this));
        while (true) {
            Unsafe unsafe = qx.a;
            long j = h;
            vb1 vb1Var = this;
            if (unsafe.compareAndSwapObject(vb1Var, j, (Object) null, c) || unsafe.getObjectVolatile(vb1Var, j) != null) {
                break;
            }
            this = vb1Var;
        }
        return c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(y());
        sb.append('(');
        sb.append(kb3.d(this.d));
        sb.append("){");
        Object r = r();
        sb.append(r instanceof mr7 ? "Active" : r instanceof xb1 ? "Cancelled" : "Completed");
        sb.append("}@");
        sb.append(kb3.a(this));
        return sb.toString();
    }

    public final void u(lu4 lu4Var) {
        v(new qb1(lu4Var, (byte) 1));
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
    public final void v(mr7 mr7Var) {
        mr7 mr7Var2;
        vb1 vb1Var;
        vb1 vb1Var2;
        Unsafe unsafe;
        while (true) {
            Unsafe unsafe2 = qx.a;
            long j = n;
            Object objectVolatile = unsafe2.getObjectVolatile(this, j);
            if (objectVolatile instanceof h9) {
                while (true) {
                    Unsafe unsafe3 = qx.a;
                    vb1 vb1Var3 = this;
                    mr7 mr7Var3 = mr7Var;
                    vb1Var = vb1Var3;
                    mr7Var2 = mr7Var3;
                    if (!unsafe3.compareAndSwapObject(vb1Var3, n, objectVolatile, mr7Var3)) {
                        if (unsafe3.getObjectVolatile(vb1Var, j) != objectVolatile) {
                            break;
                        }
                        this = vb1Var;
                        mr7Var = mr7Var2;
                    } else {
                        return;
                    }
                }
            } else {
                mr7Var2 = mr7Var;
                vb1Var = this;
                if ((objectVolatile instanceof rb1) || (objectVolatile instanceof r4a)) {
                    break;
                }
                if (objectVolatile instanceof or2) {
                    or2 or2Var = (or2) objectVolatile;
                    if (!unsafe2.compareAndSwapInt(or2Var, or2.b, 0, 1)) {
                        x(mr7Var2, objectVolatile);
                        throw null;
                    }
                    if (objectVolatile instanceof xb1) {
                        Throwable th = or2Var.a;
                        if (mr7Var2 instanceof rb1) {
                            vb1Var.j((rb1) mr7Var2, th);
                            return;
                        } else {
                            vb1Var.l((r4a) mr7Var2, th);
                            return;
                        }
                    }
                    return;
                }
                if (objectVolatile instanceof mr2) {
                    mr2 mr2Var = (mr2) objectVolatile;
                    if (mr2Var.b != null) {
                        x(mr7Var2, objectVolatile);
                        throw null;
                    }
                    if (mr7Var2 instanceof r4a) {
                        return;
                    }
                    rb1 rb1Var = (rb1) mr7Var2;
                    Throwable th2 = mr2Var.e;
                    if (th2 != null) {
                        vb1Var.j(rb1Var, th2);
                        return;
                    }
                    mr2 a = mr2.a(mr2Var, rb1Var, null, 29);
                    do {
                        unsafe = qx.a;
                        if (unsafe.compareAndSwapObject(vb1Var, n, objectVolatile, a)) {
                            return;
                        }
                    } while (unsafe.getObjectVolatile(vb1Var, j) == objectVolatile);
                } else {
                    if (mr7Var2 instanceof r4a) {
                        return;
                    }
                    mr2 mr2Var2 = new mr2(objectVolatile, (rb1) mr7Var2, (bv4) null, (CancellationException) null, 28);
                    while (true) {
                        mr2 mr2Var3 = mr2Var2;
                        Unsafe unsafe4 = qx.a;
                        vb1Var2 = vb1Var;
                        boolean compareAndSwapObject = unsafe4.compareAndSwapObject(vb1Var2, n, objectVolatile, mr2Var3);
                        mr2Var2 = mr2Var3;
                        if (compareAndSwapObject) {
                            return;
                        }
                        if (unsafe4.getObjectVolatile(vb1Var2, j) != objectVolatile) {
                            break;
                        } else {
                            vb1Var = vb1Var2;
                        }
                    }
                    this = vb1Var2;
                    mr7Var = mr7Var2;
                }
            }
            vb1Var2 = vb1Var;
            this = vb1Var2;
            mr7Var = mr7Var2;
        }
    }

    public final boolean w() {
        if (this.c == 2) {
            return qx.a.getObjectVolatile((zq3) this.d, zq3.n) != null;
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
        vb1 vb1Var;
        Unsafe unsafe;
        wy2 wy2Var = this.d;
        Throwable th = null;
        zq3 zq3Var = wy2Var instanceof zq3 ? (zq3) wy2Var : null;
        if (zq3Var == null) {
            return;
        }
        long j = zq3.n;
        loop0: while (true) {
            Object objectVolatile = qx.a.getObjectVolatile(zq3Var, j);
            hu5 hu5Var = qdc.b;
            if (objectVolatile != hu5Var) {
                vb1Var = this;
                if (!(objectVolatile instanceof Throwable)) {
                    u95.h(objectVolatile, "Inconsistent state ");
                    return;
                }
                do {
                    unsafe = qx.a;
                    if (unsafe.compareAndSwapObject(zq3Var, zq3.n, objectVolatile, (Object) null)) {
                        th = (Throwable) objectVolatile;
                    }
                } while (unsafe.getObjectVolatile(zq3Var, j) == objectVolatile);
                nf6.i("Failed requirement.");
                return;
            }
            while (true) {
                Unsafe unsafe2 = qx.a;
                vb1 vb1Var2 = this;
                vb1Var = vb1Var2;
                if (unsafe2.compareAndSwapObject(zq3Var, zq3.n, hu5Var, vb1Var2)) {
                    break loop0;
                } else if (unsafe2.getObjectVolatile(zq3Var, j) != hu5Var) {
                    break;
                } else {
                    this = vb1Var;
                }
            }
            this = vb1Var;
        }
    }
}
