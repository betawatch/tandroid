// default package

import java.util.concurrent.CancellationException;
import org.telegram.tgnet.TLObject;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public class wb1 extends cr3 implements ub1, tz2, gwc {
    public static final /* synthetic */ long f;
    public static final /* synthetic */ long h;
    public static final /* synthetic */ long n;
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;
    public final wy2 d;
    public final jz2 e;

    static {
        Unsafe unsafe = rx.a;
        f = unsafe.objectFieldOffset(wb1.class.getDeclaredField("_decisionAndIndex$volatile"));
        n = unsafe.objectFieldOffset(wb1.class.getDeclaredField("_state$volatile"));
        h = unsafe.objectFieldOffset(wb1.class.getDeclaredField("_parentHandle$volatile"));
    }

    public wb1(int i, wy2 wy2Var) {
        super(i);
        this.d = wy2Var;
        this.e = wy2Var.getContext();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = i9.a;
    }

    public static Object D(at7 at7Var, Object obj, int i, lv4 lv4Var) {
        if (obj instanceof pr2) {
            return obj;
        }
        if (i != 1 && i != 2) {
            return obj;
        }
        if (lv4Var != null || (at7Var instanceof sb1)) {
            return new nr2(obj, at7Var instanceof sb1 ? (sb1) at7Var : null, lv4Var, (CancellationException) null, 16);
        }
        return obj;
    }

    public static void x(at7 at7Var, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + at7Var + ", already has " + obj).toString());
    }

    public final void A(Object obj, lv4 lv4Var) {
        B(obj, this.c, lv4Var);
    }

    public final void B(Object obj, int i, lv4 lv4Var) {
        wb1 wb1Var;
        while (true) {
            Unsafe unsafe = rx.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof at7)) {
                wb1 wb1Var2 = this;
                if (objectVolatile instanceof yb1) {
                    yb1 yb1Var = (yb1) objectVolatile;
                    if (unsafe.compareAndSwapInt(yb1Var, yb1.c, 0, 1)) {
                        if (lv4Var != null) {
                            wb1Var2.k(lv4Var, yb1Var.a, obj);
                            return;
                        }
                        return;
                    }
                }
                ea5.i(obj, "Already resumed, but proposed with update ");
                return;
            }
            Object D = D((at7) objectVolatile, obj, i, lv4Var);
            while (true) {
                Unsafe unsafe2 = rx.a;
                wb1Var = this;
                if (unsafe2.compareAndSwapObject(wb1Var, n, objectVolatile, D)) {
                    if (!wb1Var.w()) {
                        wb1Var.n();
                    }
                    wb1Var.o(i);
                    return;
                } else if (unsafe2.getObjectVolatile(wb1Var, j) != objectVolatile) {
                    break;
                } else {
                    this = wb1Var;
                }
            }
            this = wb1Var;
        }
    }

    public final void C(mz2 mz2Var) {
        wy2 wy2Var = this.d;
        ar3 ar3Var = wy2Var instanceof ar3 ? (ar3) wy2Var : null;
        B(vgc.a, (ar3Var != null ? ar3Var.d : null) == mz2Var ? 4 : this.c, null);
    }

    public final ct8 E(Object obj, lv4 lv4Var) {
        wb1 wb1Var;
        while (true) {
            Unsafe unsafe = rx.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof at7)) {
                return null;
            }
            Object D = D((at7) objectVolatile, obj, this.c, lv4Var);
            while (true) {
                Unsafe unsafe2 = rx.a;
                wb1Var = this;
                if (unsafe2.compareAndSwapObject(wb1Var, n, objectVolatile, D)) {
                    boolean w = wb1Var.w();
                    ct8 ct8Var = m73.a;
                    if (!w) {
                        wb1Var.n();
                    }
                    return ct8Var;
                }
                if (unsafe2.getObjectVolatile(wb1Var, j) != objectVolatile) {
                    break;
                }
                this = wb1Var;
            }
            this = wb1Var;
        }
    }

    @Override // gwc
    public final void a(a6a a6aVar, int i) {
        while (true) {
            Unsafe unsafe = rx.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if ((intVolatile & 536870911) != 536870911) {
                xob.c("invokeOnCancellation should be called at most once");
                return;
            }
            wb1 wb1Var = this;
            if (unsafe.compareAndSwapInt(wb1Var, j, intVolatile, ((intVolatile >> 29) << 29) + i)) {
                wb1Var.v(a6aVar);
                return;
            }
            this = wb1Var;
        }
    }

    @Override // ub1
    public final ct8 b(Object obj, lv4 lv4Var) {
        return E(obj, lv4Var);
    }

    @Override // cr3
    public final void c(CancellationException cancellationException) {
        CancellationException cancellationException2;
        wb1 wb1Var;
        while (true) {
            Unsafe unsafe = rx.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (objectVolatile instanceof at7) {
                xob.c("Not completed");
                return;
            }
            if (objectVolatile instanceof pr2) {
                return;
            }
            if (objectVolatile instanceof nr2) {
                nr2 nr2Var = (nr2) objectVolatile;
                if (nr2Var.e != null) {
                    xob.c("Must be called at most once");
                    return;
                }
                nr2 a = nr2.a(nr2Var, null, cancellationException, 15);
                while (true) {
                    Unsafe unsafe2 = rx.a;
                    wb1 wb1Var2 = this;
                    if (unsafe2.compareAndSwapObject(wb1Var2, n, objectVolatile, a)) {
                        sb1 sb1Var = nr2Var.b;
                        if (sb1Var != null) {
                            wb1Var2.j(sb1Var, cancellationException);
                        }
                        lv4 lv4Var = nr2Var.c;
                        if (lv4Var != null) {
                            wb1Var2.k(lv4Var, cancellationException, nr2Var.a);
                            return;
                        }
                        return;
                    }
                    if (unsafe2.getObjectVolatile(wb1Var2, j) != objectVolatile) {
                        cancellationException2 = cancellationException;
                        wb1Var = wb1Var2;
                        break;
                    }
                    this = wb1Var2;
                }
            } else {
                wb1 wb1Var3 = this;
                CancellationException cancellationException3 = cancellationException;
                nr2 nr2Var2 = new nr2(objectVolatile, (sb1) null, (lv4) null, cancellationException3, 14);
                cancellationException2 = cancellationException3;
                while (true) {
                    nr2 nr2Var3 = nr2Var2;
                    Unsafe unsafe3 = rx.a;
                    wb1Var = wb1Var3;
                    boolean compareAndSwapObject = unsafe3.compareAndSwapObject(wb1Var, n, objectVolatile, nr2Var3);
                    nr2Var2 = nr2Var3;
                    if (compareAndSwapObject) {
                        return;
                    }
                    if (unsafe3.getObjectVolatile(wb1Var, j) != objectVolatile) {
                        break;
                    } else {
                        wb1Var3 = wb1Var;
                    }
                }
            }
            cancellationException = cancellationException2;
            this = wb1Var;
        }
    }

    @Override // cr3
    public final wy2 d() {
        return this.d;
    }

    @Override // ub1
    public final void e(Object obj) {
        o(this.c);
    }

    @Override // cr3
    public final Throwable f(Object obj) {
        Throwable f2 = super.f(obj);
        if (f2 != null) {
            return f2;
        }
        return null;
    }

    @Override // cr3
    public final Object g(Object obj) {
        return obj instanceof nr2 ? ((nr2) obj).a : obj;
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

    @Override // cr3
    public final Object i() {
        return r();
    }

    public final void j(sb1 sb1Var, Throwable th) {
        try {
            sb1Var.a(th);
        } catch (Throwable th2) {
            ome.a(this.e, new qr2("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void k(lv4 lv4Var, Throwable th, Object obj) {
        jz2 jz2Var = this.e;
        try {
            lv4Var.a(th, obj, jz2Var);
        } catch (Throwable th2) {
            ome.a(jz2Var, new qr2("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    public final void l(a6a a6aVar, Throwable th) {
        jz2 jz2Var = this.e;
        int intVolatile = rx.a.getIntVolatile(this, f) & 536870911;
        if (intVolatile == 536870911) {
            xob.c("The index for Segment.onCancellation(..) is broken");
            return;
        }
        try {
            a6aVar.h(intVolatile, jz2Var);
        } catch (Throwable th2) {
            ome.a(jz2Var, new qr2("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final boolean m(Throwable th) {
        wb1 wb1Var;
        while (true) {
            Unsafe unsafe = rx.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof at7)) {
                return false;
            }
            yb1 yb1Var = new yb1(this, th, (objectVolatile instanceof sb1) || (objectVolatile instanceof a6a));
            while (true) {
                Unsafe unsafe2 = rx.a;
                wb1Var = this;
                if (unsafe2.compareAndSwapObject(wb1Var, n, objectVolatile, yb1Var)) {
                    at7 at7Var = (at7) objectVolatile;
                    if (at7Var instanceof sb1) {
                        wb1Var.j((sb1) objectVolatile, th);
                    } else if (at7Var instanceof a6a) {
                        wb1Var.l((a6a) objectVolatile, th);
                    }
                    if (!wb1Var.w()) {
                        wb1Var.n();
                    }
                    wb1Var.o(wb1Var.c);
                    return true;
                }
                if (unsafe2.getObjectVolatile(wb1Var, j) != objectVolatile) {
                    break;
                }
                this = wb1Var;
            }
            this = wb1Var;
        }
    }

    public final void n() {
        Unsafe unsafe = rx.a;
        long j = h;
        gr3 gr3Var = (gr3) unsafe.getObjectVolatile(this, j);
        if (gr3Var == null) {
            return;
        }
        gr3Var.dispose();
        unsafe.putObjectVolatile(this, j, zs7.a);
    }

    public final void o(int i) {
        while (true) {
            Unsafe unsafe = rx.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            int i2 = intVolatile >> 29;
            if (i2 != 0) {
                if (i2 != 1) {
                    xob.c("Already resumed");
                    return;
                }
                boolean z = i == 4;
                wy2 wy2Var = this.d;
                if (!z && (wy2Var instanceof ar3)) {
                    boolean z2 = i == 1 || i == 2;
                    int i3 = this.c;
                    if (z2 == (i3 == 1 || i3 == 2)) {
                        ar3 ar3Var = (ar3) wy2Var;
                        mz2 mz2Var = ar3Var.d;
                        jz2 context = ar3Var.e.getContext();
                        if (mz2Var.d(context)) {
                            mz2Var.c(context, this);
                            return;
                        }
                        a74 a = qyb.a();
                        if (a.c >= 4294967296L) {
                            xs xsVar = a.e;
                            if (xsVar == null) {
                                xsVar = new xs();
                                a.e = xsVar;
                            }
                            xsVar.addLast(this);
                            return;
                        }
                        a.g(true);
                        try {
                            ire.a(this, wy2Var, true);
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
                ire.a(this, wy2Var, z);
                return;
            }
            wb1 wb1Var = this;
            if (unsafe.compareAndSwapInt(wb1Var, j, intVolatile, TLObject.FLAG_30 + (536870911 & intVolatile))) {
                return;
            } else {
                this = wb1Var;
            }
        }
    }

    public Throwable p(a06 a06Var) {
        return a06Var.getCancellationException();
    }

    public final Object q() {
        mz5 mz5Var;
        boolean w = w();
        while (true) {
            Unsafe unsafe = rx.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            int i = intVolatile >> 29;
            if (i != 0) {
                if (i != 2) {
                    xob.c("Already suspended");
                    return null;
                }
                if (w) {
                    this.z();
                }
                Object r = this.r();
                if (r instanceof pr2) {
                    throw ((pr2) r).a;
                }
                int i2 = this.c;
                if ((i2 != 1 && i2 != 2) || (mz5Var = (mz5) this.e.get(tj5.c)) == null || mz5Var.isActive()) {
                    return this.g(r);
                }
                CancellationException cancellationException = mz5Var.getCancellationException();
                this.c(cancellationException);
                throw cancellationException;
            }
            wb1 wb1Var = this;
            if (unsafe.compareAndSwapInt(wb1Var, j, intVolatile, TLObject.FLAG_29 + (536870911 & intVolatile))) {
                if (((gr3) unsafe.getObjectVolatile(wb1Var, h)) == null) {
                    wb1Var.t();
                }
                if (w) {
                    wb1Var.z();
                }
                return sz2.a;
            }
            this = wb1Var;
        }
    }

    public final Object r() {
        return rx.a.getObjectVolatile(this, n);
    }

    @Override // wy2
    public final void resumeWith(Object obj) {
        Throwable a = yk9.a(obj);
        if (a != null) {
            obj = new pr2(a, false);
        }
        B(obj, this.c, null);
    }

    public final void s() {
        gr3 t = t();
        if (t == null || (r() instanceof at7)) {
            return;
        }
        t.dispose();
        rx.a.putObjectVolatile(this, h, zs7.a);
    }

    public final gr3 t() {
        mz5 mz5Var = (mz5) this.e.get(tj5.c);
        if (mz5Var == null) {
            return null;
        }
        gr3 c = tye.c(mz5Var, true, new li2(this));
        while (true) {
            Unsafe unsafe = rx.a;
            long j = h;
            wb1 wb1Var = this;
            if (unsafe.compareAndSwapObject(wb1Var, j, (Object) null, c) || unsafe.getObjectVolatile(wb1Var, j) != null) {
                break;
            }
            this = wb1Var;
        }
        return c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(y());
        sb.append('(');
        sb.append(kb3.d(this.d));
        sb.append("){");
        Object r = r();
        sb.append(r instanceof at7 ? "Active" : r instanceof yb1 ? "Cancelled" : "Completed");
        sb.append("}@");
        sb.append(kb3.a(this));
        return sb.toString();
    }

    public final void u(vu4 vu4Var) {
        v(new rb1(vu4Var, (byte) 1));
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
    public final void v(at7 at7Var) {
        at7 at7Var2;
        wb1 wb1Var;
        wb1 wb1Var2;
        Unsafe unsafe;
        while (true) {
            Unsafe unsafe2 = rx.a;
            long j = n;
            Object objectVolatile = unsafe2.getObjectVolatile(this, j);
            if (objectVolatile instanceof i9) {
                while (true) {
                    Unsafe unsafe3 = rx.a;
                    wb1 wb1Var3 = this;
                    at7 at7Var3 = at7Var;
                    wb1Var = wb1Var3;
                    at7Var2 = at7Var3;
                    if (!unsafe3.compareAndSwapObject(wb1Var3, n, objectVolatile, at7Var3)) {
                        if (unsafe3.getObjectVolatile(wb1Var, j) != objectVolatile) {
                            break;
                        }
                        this = wb1Var;
                        at7Var = at7Var2;
                    } else {
                        return;
                    }
                }
            } else {
                at7Var2 = at7Var;
                wb1Var = this;
                if ((objectVolatile instanceof sb1) || (objectVolatile instanceof a6a)) {
                    break;
                }
                if (objectVolatile instanceof pr2) {
                    pr2 pr2Var = (pr2) objectVolatile;
                    if (!unsafe2.compareAndSwapInt(pr2Var, pr2.b, 0, 1)) {
                        x(at7Var2, objectVolatile);
                        throw null;
                    }
                    if (objectVolatile instanceof yb1) {
                        Throwable th = pr2Var.a;
                        if (at7Var2 instanceof sb1) {
                            wb1Var.j((sb1) at7Var2, th);
                            return;
                        } else {
                            wb1Var.l((a6a) at7Var2, th);
                            return;
                        }
                    }
                    return;
                }
                if (objectVolatile instanceof nr2) {
                    nr2 nr2Var = (nr2) objectVolatile;
                    if (nr2Var.b != null) {
                        x(at7Var2, objectVolatile);
                        throw null;
                    }
                    if (at7Var2 instanceof a6a) {
                        return;
                    }
                    sb1 sb1Var = (sb1) at7Var2;
                    Throwable th2 = nr2Var.e;
                    if (th2 != null) {
                        wb1Var.j(sb1Var, th2);
                        return;
                    }
                    nr2 a = nr2.a(nr2Var, sb1Var, null, 29);
                    do {
                        unsafe = rx.a;
                        if (unsafe.compareAndSwapObject(wb1Var, n, objectVolatile, a)) {
                            return;
                        }
                    } while (unsafe.getObjectVolatile(wb1Var, j) == objectVolatile);
                } else {
                    if (at7Var2 instanceof a6a) {
                        return;
                    }
                    nr2 nr2Var2 = new nr2(objectVolatile, (sb1) at7Var2, (lv4) null, (CancellationException) null, 28);
                    while (true) {
                        nr2 nr2Var3 = nr2Var2;
                        Unsafe unsafe4 = rx.a;
                        wb1Var2 = wb1Var;
                        boolean compareAndSwapObject = unsafe4.compareAndSwapObject(wb1Var2, n, objectVolatile, nr2Var3);
                        nr2Var2 = nr2Var3;
                        if (compareAndSwapObject) {
                            return;
                        }
                        if (unsafe4.getObjectVolatile(wb1Var2, j) != objectVolatile) {
                            break;
                        } else {
                            wb1Var = wb1Var2;
                        }
                    }
                    this = wb1Var2;
                    at7Var = at7Var2;
                }
            }
            wb1Var2 = wb1Var;
            this = wb1Var2;
            at7Var = at7Var2;
        }
    }

    public final boolean w() {
        if (this.c == 2) {
            return rx.a.getObjectVolatile((ar3) this.d, ar3.n) != null;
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
        wb1 wb1Var;
        Unsafe unsafe;
        wy2 wy2Var = this.d;
        Throwable th = null;
        ar3 ar3Var = wy2Var instanceof ar3 ? (ar3) wy2Var : null;
        if (ar3Var == null) {
            return;
        }
        long j = ar3.n;
        loop0: while (true) {
            Object objectVolatile = rx.a.getObjectVolatile(ar3Var, j);
            ct8 ct8Var = gfc.b;
            if (objectVolatile != ct8Var) {
                wb1Var = this;
                if (!(objectVolatile instanceof Throwable)) {
                    ea5.i(objectVolatile, "Inconsistent state ");
                    return;
                }
                do {
                    unsafe = rx.a;
                    if (unsafe.compareAndSwapObject(ar3Var, ar3.n, objectVolatile, (Object) null)) {
                        th = (Throwable) objectVolatile;
                    }
                } while (unsafe.getObjectVolatile(ar3Var, j) == objectVolatile);
                zf6.i("Failed requirement.");
                return;
            }
            while (true) {
                Unsafe unsafe2 = rx.a;
                wb1 wb1Var2 = this;
                wb1Var = wb1Var2;
                if (unsafe2.compareAndSwapObject(ar3Var, ar3.n, ct8Var, wb1Var2)) {
                    break loop0;
                } else if (unsafe2.getObjectVolatile(ar3Var, j) != ct8Var) {
                    break;
                } else {
                    this = wb1Var;
                }
            }
            this = wb1Var;
        }
    }
}
