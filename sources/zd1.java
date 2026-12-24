// default package

import java.util.concurrent.CancellationException;
import org.telegram.tgnet.TLObject;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class zd1 extends wv3 implements xd1, u23, zbd {
    public static final /* synthetic */ long f;
    public static final /* synthetic */ long h;
    public static final /* synthetic */ long n;
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;
    public final x13 d;
    public final k23 e;

    static {
        Unsafe unsafe = ez.a;
        f = unsafe.objectFieldOffset(zd1.class.getDeclaredField("_decisionAndIndex$volatile"));
        n = unsafe.objectFieldOffset(zd1.class.getDeclaredField("_state$volatile"));
        h = unsafe.objectFieldOffset(zd1.class.getDeclaredField("_parentHandle$volatile"));
    }

    public zd1(int i, x13 x13Var) {
        super(i);
        this.d = x13Var;
        this.e = x13Var.getContext();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = k9.a;
    }

    public static Object D(q28 q28Var, Object obj, int i, s15 s15Var) {
        if (obj instanceof ru2) {
            return obj;
        }
        if (i != 1 && i != 2) {
            return obj;
        }
        if (s15Var != null || (q28Var instanceof vd1)) {
            return new pu2(obj, q28Var instanceof vd1 ? (vd1) q28Var : null, s15Var, (CancellationException) null, 16);
        }
        return obj;
    }

    public static void x(q28 q28Var, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + q28Var + ", already has " + obj).toString());
    }

    public final void A(Object obj, s15 s15Var) {
        B(obj, this.c, s15Var);
    }

    public final void B(Object obj, int i, s15 s15Var) {
        zd1 zd1Var;
        while (true) {
            Unsafe unsafe = ez.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof q28)) {
                zd1 zd1Var2 = this;
                if (objectVolatile instanceof be1) {
                    be1 be1Var = (be1) objectVolatile;
                    if (unsafe.compareAndSwapInt(be1Var, be1.c, 0, 1)) {
                        if (s15Var != null) {
                            zd1Var2.k(s15Var, be1Var.a, obj);
                            return;
                        }
                        return;
                    }
                }
                ff5.j(obj, "Already resumed, but proposed with update ");
                return;
            }
            Object D = D((q28) objectVolatile, obj, i, s15Var);
            while (true) {
                Unsafe unsafe2 = ez.a;
                zd1Var = this;
                if (unsafe2.compareAndSwapObject(zd1Var, n, objectVolatile, D)) {
                    if (!zd1Var.w()) {
                        zd1Var.n();
                    }
                    zd1Var.o(i);
                    return;
                } else if (unsafe2.getObjectVolatile(zd1Var, j) != objectVolatile) {
                    break;
                } else {
                    this = zd1Var;
                }
            }
            this = zd1Var;
        }
    }

    public final void C(n23 n23Var) {
        x13 x13Var = this.d;
        uv3 uv3Var = x13Var instanceof uv3 ? (uv3) x13Var : null;
        B(nuc.a, (uv3Var != null ? uv3Var.d : null) == n23Var ? 4 : this.c, null);
    }

    public final e36 E(Object obj, s15 s15Var) {
        zd1 zd1Var;
        while (true) {
            Unsafe unsafe = ez.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof q28)) {
                return null;
            }
            Object D = D((q28) objectVolatile, obj, this.c, s15Var);
            while (true) {
                Unsafe unsafe2 = ez.a;
                zd1Var = this;
                if (unsafe2.compareAndSwapObject(zd1Var, n, objectVolatile, D)) {
                    boolean w = zd1Var.w();
                    e36 e36Var = pa3.a;
                    if (!w) {
                        zd1Var.n();
                    }
                    return e36Var;
                }
                if (unsafe2.getObjectVolatile(zd1Var, j) != objectVolatile) {
                    break;
                }
                this = zd1Var;
            }
            this = zd1Var;
        }
    }

    @Override // zbd
    public final void a(rha rhaVar, int i) {
        while (true) {
            Unsafe unsafe = ez.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if ((intVolatile & 536870911) != 536870911) {
                w5c.h("invokeOnCancellation should be called at most once");
                return;
            }
            zd1 zd1Var = this;
            if (unsafe.compareAndSwapInt(zd1Var, j, intVolatile, ((intVolatile >> 29) << 29) + i)) {
                zd1Var.v(rhaVar);
                return;
            }
            this = zd1Var;
        }
    }

    @Override // xd1
    public final e36 b(Object obj, s15 s15Var) {
        return E(obj, s15Var);
    }

    @Override // wv3
    public final void c(CancellationException cancellationException) {
        CancellationException cancellationException2;
        zd1 zd1Var;
        while (true) {
            Unsafe unsafe = ez.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (objectVolatile instanceof q28) {
                w5c.h("Not completed");
                return;
            }
            if (objectVolatile instanceof ru2) {
                return;
            }
            if (objectVolatile instanceof pu2) {
                pu2 pu2Var = (pu2) objectVolatile;
                if (pu2Var.e != null) {
                    w5c.h("Must be called at most once");
                    return;
                }
                pu2 a = pu2.a(pu2Var, null, cancellationException, 15);
                while (true) {
                    Unsafe unsafe2 = ez.a;
                    zd1 zd1Var2 = this;
                    if (unsafe2.compareAndSwapObject(zd1Var2, n, objectVolatile, a)) {
                        vd1 vd1Var = pu2Var.b;
                        if (vd1Var != null) {
                            zd1Var2.j(vd1Var, cancellationException);
                        }
                        s15 s15Var = pu2Var.c;
                        if (s15Var != null) {
                            zd1Var2.k(s15Var, cancellationException, pu2Var.a);
                            return;
                        }
                        return;
                    }
                    if (unsafe2.getObjectVolatile(zd1Var2, j) != objectVolatile) {
                        cancellationException2 = cancellationException;
                        zd1Var = zd1Var2;
                        break;
                    }
                    this = zd1Var2;
                }
            } else {
                zd1 zd1Var3 = this;
                CancellationException cancellationException3 = cancellationException;
                pu2 pu2Var2 = new pu2(objectVolatile, (vd1) null, (s15) null, cancellationException3, 14);
                cancellationException2 = cancellationException3;
                while (true) {
                    pu2 pu2Var3 = pu2Var2;
                    Unsafe unsafe3 = ez.a;
                    zd1Var = zd1Var3;
                    boolean compareAndSwapObject = unsafe3.compareAndSwapObject(zd1Var, n, objectVolatile, pu2Var3);
                    pu2Var2 = pu2Var3;
                    if (compareAndSwapObject) {
                        return;
                    }
                    if (unsafe3.getObjectVolatile(zd1Var, j) != objectVolatile) {
                        break;
                    } else {
                        zd1Var3 = zd1Var;
                    }
                }
            }
            cancellationException = cancellationException2;
            this = zd1Var;
        }
    }

    @Override // wv3
    public final x13 d() {
        return this.d;
    }

    @Override // xd1
    public final void e(Object obj) {
        o(this.c);
    }

    @Override // wv3
    public final Throwable f(Object obj) {
        Throwable f2 = super.f(obj);
        if (f2 != null) {
            return f2;
        }
        return null;
    }

    @Override // wv3
    public final Object g(Object obj) {
        return obj instanceof pu2 ? ((pu2) obj).a : obj;
    }

    @Override // u23
    public final u23 getCallerFrame() {
        x13 x13Var = this.d;
        if (x13Var instanceof u23) {
            return (u23) x13Var;
        }
        return null;
    }

    @Override // x13
    public final k23 getContext() {
        return this.e;
    }

    @Override // wv3
    public final Object i() {
        return r();
    }

    public final void j(vd1 vd1Var, Throwable th) {
        try {
            vd1Var.a(th);
        } catch (Throwable th2) {
            q3f.a(this.e, new su2("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void k(s15 s15Var, Throwable th, Object obj) {
        k23 k23Var = this.e;
        try {
            s15Var.a(th, obj, k23Var);
        } catch (Throwable th2) {
            q3f.a(k23Var, new su2("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    public final void l(rha rhaVar, Throwable th) {
        k23 k23Var = this.e;
        int intVolatile = ez.a.getIntVolatile(this, f) & 536870911;
        if (intVolatile == 536870911) {
            w5c.h("The index for Segment.onCancellation(..) is broken");
            return;
        }
        try {
            rhaVar.h(intVolatile, k23Var);
        } catch (Throwable th2) {
            q3f.a(k23Var, new su2("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final boolean m(Throwable th) {
        zd1 zd1Var;
        while (true) {
            Unsafe unsafe = ez.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof q28)) {
                return false;
            }
            be1 be1Var = new be1(this, th, (objectVolatile instanceof vd1) || (objectVolatile instanceof rha));
            while (true) {
                Unsafe unsafe2 = ez.a;
                zd1Var = this;
                if (unsafe2.compareAndSwapObject(zd1Var, n, objectVolatile, be1Var)) {
                    q28 q28Var = (q28) objectVolatile;
                    if (q28Var instanceof vd1) {
                        zd1Var.j((vd1) objectVolatile, th);
                    } else if (q28Var instanceof rha) {
                        zd1Var.l((rha) objectVolatile, th);
                    }
                    if (!zd1Var.w()) {
                        zd1Var.n();
                    }
                    zd1Var.o(zd1Var.c);
                    return true;
                }
                if (unsafe2.getObjectVolatile(zd1Var, j) != objectVolatile) {
                    break;
                }
                this = zd1Var;
            }
            this = zd1Var;
        }
    }

    public final void n() {
        Unsafe unsafe = ez.a;
        long j = h;
        aw3 aw3Var = (aw3) unsafe.getObjectVolatile(this, j);
        if (aw3Var == null) {
            return;
        }
        aw3Var.dispose();
        unsafe.putObjectVolatile(this, j, p28.a);
    }

    public final void o(int i) {
        while (true) {
            Unsafe unsafe = ez.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            int i2 = intVolatile >> 29;
            if (i2 != 0) {
                if (i2 != 1) {
                    w5c.h("Already resumed");
                    return;
                }
                boolean z = i == 4;
                x13 x13Var = this.d;
                if (!z && (x13Var instanceof uv3)) {
                    boolean z2 = i == 1 || i == 2;
                    int i3 = this.c;
                    if (z2 == (i3 == 1 || i3 == 2)) {
                        uv3 uv3Var = (uv3) x13Var;
                        n23 n23Var = uv3Var.d;
                        k23 context = uv3Var.e.getContext();
                        if (n23Var.e(context)) {
                            n23Var.d(context, this);
                            return;
                        }
                        bc4 a = vbc.a();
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
                            o7f.a(this, x13Var, true);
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
                o7f.a(this, x13Var, z);
                return;
            }
            zd1 zd1Var = this;
            if (unsafe.compareAndSwapInt(zd1Var, j, intVolatile, TLObject.FLAG_30 + (536870911 & intVolatile))) {
                return;
            } else {
                this = zd1Var;
            }
        }
    }

    public Throwable p(v86 v86Var) {
        return v86Var.getCancellationException();
    }

    public final Object q() {
        h86 h86Var;
        boolean w = w();
        while (true) {
            Unsafe unsafe = ez.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            int i = intVolatile >> 29;
            if (i != 0) {
                if (i != 2) {
                    w5c.h("Already suspended");
                    return null;
                }
                if (w) {
                    this.z();
                }
                Object r = this.r();
                if (r instanceof ru2) {
                    throw ((ru2) r).a;
                }
                int i2 = this.c;
                if ((i2 != 1 && i2 != 2) || (h86Var = (h86) this.e.get(nu7.b)) == null || h86Var.isActive()) {
                    return this.g(r);
                }
                CancellationException cancellationException = h86Var.getCancellationException();
                this.c(cancellationException);
                throw cancellationException;
            }
            zd1 zd1Var = this;
            if (unsafe.compareAndSwapInt(zd1Var, j, intVolatile, TLObject.FLAG_29 + (536870911 & intVolatile))) {
                if (((aw3) unsafe.getObjectVolatile(zd1Var, h)) == null) {
                    zd1Var.t();
                }
                if (w) {
                    zd1Var.z();
                }
                return t23.a;
            }
            this = zd1Var;
        }
    }

    public final Object r() {
        return ez.a.getObjectVolatile(this, n);
    }

    @Override // x13
    public final void resumeWith(Object obj) {
        Throwable a = uv9.a(obj);
        if (a != null) {
            obj = new ru2(a, false);
        }
        B(obj, this.c, null);
    }

    public final void s() {
        aw3 t = t();
        if (t == null || (r() instanceof q28)) {
            return;
        }
        t.dispose();
        ez.a.putObjectVolatile(this, h, p28.a);
    }

    public final aw3 t() {
        h86 h86Var = (h86) this.e.get(nu7.b);
        if (h86Var == null) {
            return null;
        }
        aw3 c = qff.c(h86Var, true, new ml2(this));
        while (true) {
            Unsafe unsafe = ez.a;
            long j = h;
            zd1 zd1Var = this;
            if (unsafe.compareAndSwapObject(zd1Var, j, (Object) null, c) || unsafe.getObjectVolatile(zd1Var, j) != null) {
                break;
            }
            this = zd1Var;
        }
        return c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(y());
        sb.append('(');
        sb.append(qe3.d(this.d));
        sb.append("){");
        Object r = r();
        sb.append(r instanceof q28 ? "Active" : r instanceof be1 ? "Cancelled" : "Completed");
        sb.append("}@");
        sb.append(qe3.a(this));
        return sb.toString();
    }

    public final void u(c15 c15Var) {
        v(new ud1(c15Var, (byte) 1));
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
    public final void v(q28 q28Var) {
        q28 q28Var2;
        zd1 zd1Var;
        zd1 zd1Var2;
        Unsafe unsafe;
        while (true) {
            Unsafe unsafe2 = ez.a;
            long j = n;
            Object objectVolatile = unsafe2.getObjectVolatile(this, j);
            if (objectVolatile instanceof k9) {
                while (true) {
                    Unsafe unsafe3 = ez.a;
                    zd1 zd1Var3 = this;
                    q28 q28Var3 = q28Var;
                    zd1Var = zd1Var3;
                    q28Var2 = q28Var3;
                    if (!unsafe3.compareAndSwapObject(zd1Var3, n, objectVolatile, q28Var3)) {
                        if (unsafe3.getObjectVolatile(zd1Var, j) != objectVolatile) {
                            break;
                        }
                        this = zd1Var;
                        q28Var = q28Var2;
                    } else {
                        return;
                    }
                }
            } else {
                q28Var2 = q28Var;
                zd1Var = this;
                if ((objectVolatile instanceof vd1) || (objectVolatile instanceof rha)) {
                    break;
                }
                if (objectVolatile instanceof ru2) {
                    ru2 ru2Var = (ru2) objectVolatile;
                    if (!unsafe2.compareAndSwapInt(ru2Var, ru2.b, 0, 1)) {
                        x(q28Var2, objectVolatile);
                        throw null;
                    }
                    if (objectVolatile instanceof be1) {
                        Throwable th = ru2Var.a;
                        if (q28Var2 instanceof vd1) {
                            zd1Var.j((vd1) q28Var2, th);
                            return;
                        } else {
                            zd1Var.l((rha) q28Var2, th);
                            return;
                        }
                    }
                    return;
                }
                if (objectVolatile instanceof pu2) {
                    pu2 pu2Var = (pu2) objectVolatile;
                    if (pu2Var.b != null) {
                        x(q28Var2, objectVolatile);
                        throw null;
                    }
                    if (q28Var2 instanceof rha) {
                        return;
                    }
                    vd1 vd1Var = (vd1) q28Var2;
                    Throwable th2 = pu2Var.e;
                    if (th2 != null) {
                        zd1Var.j(vd1Var, th2);
                        return;
                    }
                    pu2 a = pu2.a(pu2Var, vd1Var, null, 29);
                    do {
                        unsafe = ez.a;
                        if (unsafe.compareAndSwapObject(zd1Var, n, objectVolatile, a)) {
                            return;
                        }
                    } while (unsafe.getObjectVolatile(zd1Var, j) == objectVolatile);
                } else {
                    if (q28Var2 instanceof rha) {
                        return;
                    }
                    pu2 pu2Var2 = new pu2(objectVolatile, (vd1) q28Var2, (s15) null, (CancellationException) null, 28);
                    while (true) {
                        pu2 pu2Var3 = pu2Var2;
                        Unsafe unsafe4 = ez.a;
                        zd1Var2 = zd1Var;
                        boolean compareAndSwapObject = unsafe4.compareAndSwapObject(zd1Var2, n, objectVolatile, pu2Var3);
                        pu2Var2 = pu2Var3;
                        if (compareAndSwapObject) {
                            return;
                        }
                        if (unsafe4.getObjectVolatile(zd1Var2, j) != objectVolatile) {
                            break;
                        } else {
                            zd1Var = zd1Var2;
                        }
                    }
                    this = zd1Var2;
                    q28Var = q28Var2;
                }
            }
            zd1Var2 = zd1Var;
            this = zd1Var2;
            q28Var = q28Var2;
        }
    }

    public final boolean w() {
        if (this.c == 2) {
            return ez.a.getObjectVolatile((uv3) this.d, uv3.n) != null;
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
        zd1 zd1Var;
        Unsafe unsafe;
        x13 x13Var = this.d;
        Throwable th = null;
        uv3 uv3Var = x13Var instanceof uv3 ? (uv3) x13Var : null;
        if (uv3Var == null) {
            return;
        }
        long j = uv3.n;
        loop0: while (true) {
            Object objectVolatile = ez.a.getObjectVolatile(uv3Var, j);
            e36 e36Var = we8.b;
            if (objectVolatile != e36Var) {
                zd1Var = this;
                if (!(objectVolatile instanceof Throwable)) {
                    ff5.j(objectVolatile, "Inconsistent state ");
                    return;
                }
                do {
                    unsafe = ez.a;
                    if (unsafe.compareAndSwapObject(uv3Var, uv3.n, objectVolatile, (Object) null)) {
                        th = (Throwable) objectVolatile;
                    }
                } while (unsafe.getObjectVolatile(uv3Var, j) == objectVolatile);
                wo6.j("Failed requirement.");
                return;
            }
            while (true) {
                Unsafe unsafe2 = ez.a;
                zd1 zd1Var2 = this;
                zd1Var = zd1Var2;
                if (unsafe2.compareAndSwapObject(uv3Var, uv3.n, e36Var, zd1Var2)) {
                    break loop0;
                } else if (unsafe2.getObjectVolatile(uv3Var, j) != e36Var) {
                    break;
                } else {
                    this = zd1Var;
                }
            }
            this = zd1Var;
        }
    }
}
