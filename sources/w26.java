// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class w26 implements i26, vi2 {
    public static final /* synthetic */ long a;
    public static final /* synthetic */ long b;
    public static final /* synthetic */ int c = 0;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    static {
        Unsafe unsafe = ny.a;
        b = unsafe.objectFieldOffset(w26.class.getDeclaredField("_state$volatile"));
        a = unsafe.objectFieldOffset(w26.class.getDeclaredField("_parentHandle$volatile"));
    }

    public w26(boolean z) {
        this._state$volatile = z ? ogg.g : ogg.f;
    }

    public static ti2 E(ml6 ml6Var) {
        while (ml6Var.i()) {
            ml6Var = ml6Var.h();
        }
        while (true) {
            ml6Var = ml6Var.g();
            if (!ml6Var.i()) {
                if (ml6Var instanceof ti2) {
                    return (ti2) ml6Var;
                }
                if (ml6Var instanceof kw7) {
                    return null;
                }
            }
        }
    }

    public static String L(Object obj) {
        if (!(obj instanceof p26)) {
            return obj instanceof zv5 ? ((zv5) obj).isActive() ? "Active" : "New" : obj instanceof vr2 ? "Cancelled" : "Completed";
        }
        p26 p26Var = (p26) obj;
        return p26Var.d() ? "Cancelling" : p26Var.e() ? "Completing" : "Active";
    }

    public static CancellationException M(w26 w26Var, Throwable th) {
        w26Var.getClass();
        CancellationException cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
        return cancellationException == null ? new j26(w26Var.l(), th, w26Var) : cancellationException;
    }

    public boolean A() {
        return this instanceof qm0;
    }

    public final boolean B(Object obj) {
        Object N;
        do {
            N = N(v(), obj);
            if (N == ogg.a) {
                return false;
            }
            if (N == ogg.b) {
                return true;
            }
        } while (N == ogg.c);
        f(N);
        return true;
    }

    public final Object C(Object obj) {
        Object N;
        do {
            N = N(v(), obj);
            if (N == ogg.a) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                vr2 vr2Var = obj instanceof vr2 ? (vr2) obj : null;
                throw new IllegalStateException(str, vr2Var != null ? vr2Var.a : null);
            }
        } while (N == ogg.c);
        return N;
    }

    public String D() {
        return getClass().getSimpleName();
    }

    public final void F(kw7 kw7Var, Throwable th) {
        kw7Var.c(new fe6(4), 4);
        Object f = kw7Var.f();
        f.getClass();
        wr2 wr2Var = null;
        for (ml6 ml6Var = (ml6) f; !ml6Var.equals(kw7Var); ml6Var = ml6Var.g()) {
            if ((ml6Var instanceof m26) && ((m26) ml6Var).k()) {
                try {
                    ((m26) ml6Var).l(th);
                } catch (Throwable th2) {
                    if (wr2Var != null) {
                        unh.a(wr2Var, th2);
                    } else {
                        wr2Var = new wr2("Exception in completion handler " + ml6Var + " for " + this, th2);
                    }
                }
            }
        }
        if (wr2Var != null) {
            x(wr2Var);
        }
        k(th);
    }

    public final void I(w54 w54Var) {
        kw7 kw7Var = new kw7();
        zv5 yv5Var = w54Var.a ? kw7Var : new yv5(kw7Var);
        while (true) {
            Unsafe unsafe = ny.a;
            long j = b;
            w26 w26Var = this;
            w54 w54Var2 = w54Var;
            if (unsafe.compareAndSwapObject(w26Var, j, w54Var2, yv5Var) || unsafe.getObjectVolatile(w26Var, j) != w54Var2) {
                return;
            }
            this = w26Var;
            w54Var = w54Var2;
        }
    }

    public final void J(m26 m26Var) {
        m26 m26Var2;
        w26 w26Var;
        kw7 kw7Var = new kw7();
        Unsafe unsafe = ny.a;
        unsafe.putObjectVolatile(kw7Var, ml6.b, m26Var);
        long j = ml6.a;
        unsafe.putObjectVolatile(kw7Var, j, m26Var);
        loop0: while (true) {
            if (m26Var.f() != m26Var) {
                m26Var2 = m26Var;
                break;
            }
            while (true) {
                Unsafe unsafe2 = ny.a;
                m26Var2 = m26Var;
                if (unsafe2.compareAndSwapObject(m26Var2, ml6.a, m26Var, kw7Var)) {
                    kw7Var.e(m26Var2);
                    break loop0;
                }
                w26Var = this;
                m26Var = m26Var2;
                if (unsafe2.getObjectVolatile(m26Var2, j) != m26Var2) {
                    break;
                } else {
                    this = w26Var;
                }
            }
            this = w26Var;
        }
        ml6 g = m26Var2.g();
        while (true) {
            Unsafe unsafe3 = ny.a;
            long j2 = b;
            w26 w26Var2 = this;
            if (unsafe3.compareAndSwapObject(w26Var2, j2, m26Var2, g) || unsafe3.getObjectVolatile(w26Var2, j2) != m26Var2) {
                return;
            } else {
                this = w26Var2;
            }
        }
    }

    public final int K(Object obj) {
        Unsafe unsafe;
        boolean z = obj instanceof w54;
        long j = b;
        if (!z) {
            w26 w26Var = this;
            Object obj2 = obj;
            if (!(obj2 instanceof yv5)) {
                return 0;
            }
            kw7 kw7Var = ((yv5) obj2).a;
            do {
                w26 w26Var2 = w26Var;
                unsafe = ny.a;
                Object obj3 = obj2;
                boolean compareAndSwapObject = unsafe.compareAndSwapObject(w26Var2, b, obj3, kw7Var);
                w26Var = w26Var2;
                obj2 = obj3;
                if (compareAndSwapObject) {
                    return 1;
                }
            } while (unsafe.getObjectVolatile(w26Var, j) == obj2);
            return -1;
        }
        if (((w54) obj).a) {
            return 0;
        }
        while (true) {
            Unsafe unsafe2 = ny.a;
            w26 w26Var3 = this;
            Object obj4 = obj;
            if (unsafe2.compareAndSwapObject(w26Var3, b, obj4, ogg.g)) {
                return 1;
            }
            if (unsafe2.getObjectVolatile(w26Var3, j) != obj4) {
                return -1;
            }
            this = w26Var3;
            obj = obj4;
        }
    }

    public final Object N(Object obj, Object obj2) {
        Unsafe unsafe;
        long j;
        if (!(obj instanceof zv5)) {
            return ogg.a;
        }
        if ((!(obj instanceof w54) && !(obj instanceof m26)) || (obj instanceof ti2) || (obj2 instanceof vr2)) {
            w26 w26Var = this;
            zv5 zv5Var = (zv5) obj;
            kw7 u = w26Var.u(zv5Var);
            if (u == null) {
                return ogg.c;
            }
            p26 p26Var = zv5Var instanceof p26 ? (p26) zv5Var : null;
            if (p26Var == null) {
                p26Var = new p26(u, null);
            }
            p26 p26Var2 = p26Var;
            synchronized (p26Var2) {
                if (p26Var2.e()) {
                    return ogg.a;
                }
                ny.a.putIntVolatile(p26Var2, p26.c, 1);
                if (p26Var2 != zv5Var) {
                    do {
                        unsafe = ny.a;
                        j = b;
                        w26 w26Var2 = w26Var;
                        w26Var = w26Var2;
                        if (!unsafe.compareAndSwapObject(w26Var2, j, zv5Var, p26Var2)) {
                        }
                    } while (unsafe.getObjectVolatile(w26Var, j) == zv5Var);
                    return ogg.c;
                }
                boolean d = p26Var2.d();
                vr2 vr2Var = obj2 instanceof vr2 ? (vr2) obj2 : null;
                if (vr2Var != null) {
                    p26Var2.a(vr2Var.a);
                }
                Throwable c2 = d ? null : p26Var2.c();
                if (c2 != null) {
                    w26Var.F(u, c2);
                }
                ti2 E = E(u);
                if (E != null && w26Var.O(p26Var2, E, obj2)) {
                    return ogg.b;
                }
                u.c(new fe6(2), 2);
                ti2 E2 = E(u);
                return (E2 == null || !w26Var.O(p26Var2, E2, obj2)) ? w26Var.p(p26Var2, obj2) : ogg.b;
            }
        }
        zv5 zv5Var2 = (zv5) obj;
        Object aw5Var = obj2 instanceof zv5 ? new aw5((zv5) obj2) : obj2;
        while (true) {
            Unsafe unsafe2 = ny.a;
            long j2 = b;
            w26 w26Var3 = this;
            if (unsafe2.compareAndSwapObject(w26Var3, j2, zv5Var2, aw5Var)) {
                w26Var3.G(obj2);
                w26Var3.n(zv5Var2, obj2);
                return obj2;
            }
            if (unsafe2.getObjectVolatile(w26Var3, j2) != zv5Var2) {
                return ogg.c;
            }
            this = w26Var3;
        }
    }

    public final boolean O(p26 p26Var, ti2 ti2Var, Object obj) {
        while (mth.c(ti2Var.e, false, new o26(this, p26Var, ti2Var, obj)) == lw7.a) {
            ti2Var = E(ti2Var);
            if (ti2Var == null) {
                return false;
            }
        }
        return true;
    }

    @Override // i26
    public final si2 attachChild(vi2 vi2Var) {
        w26 w26Var;
        ti2 ti2Var = new ti2(vi2Var);
        ti2Var.d = this;
        loop0: while (true) {
            Object v = this.v();
            if (v instanceof w54) {
                w54 w54Var = (w54) v;
                if (w54Var.a) {
                    while (true) {
                        Unsafe unsafe = ny.a;
                        long j = b;
                        w26Var = this;
                        if (unsafe.compareAndSwapObject(w26Var, j, v, ti2Var)) {
                            break loop0;
                        }
                        if (unsafe.getObjectVolatile(w26Var, j) == v) {
                            this = w26Var;
                        }
                    }
                } else {
                    w26Var = this;
                    w26Var.I(w54Var);
                }
                this = w26Var;
            } else {
                w26Var = this;
                boolean z = v instanceof zv5;
                lw7 lw7Var = lw7.a;
                if (!z) {
                    Object v2 = w26Var.v();
                    vr2 vr2Var = v2 instanceof vr2 ? (vr2) v2 : null;
                    ti2Var.l(vr2Var != null ? vr2Var.a : null);
                    return lw7Var;
                }
                kw7 b2 = ((zv5) v).b();
                if (b2 == null) {
                    w26Var.J((m26) v);
                    this = w26Var;
                } else if (!b2.c(ti2Var, 7)) {
                    boolean c2 = b2.c(ti2Var, 3);
                    Object v3 = w26Var.v();
                    if (v3 instanceof p26) {
                        r0 = ((p26) v3).c();
                    } else {
                        vr2 vr2Var2 = v3 instanceof vr2 ? (vr2) v3 : null;
                        if (vr2Var2 != null) {
                            r0 = vr2Var2.a;
                        }
                    }
                    ti2Var.l(r0);
                    if (c2) {
                        break loop0;
                    }
                    return lw7Var;
                }
            }
        }
        return ti2Var;
    }

    public final Object await(wy2 wy2Var) {
        return h(wy2Var);
    }

    @Override // i26
    public void cancel(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new j26(l(), null, this);
        }
        j(cancellationException);
    }

    @Override // jz2
    public final Object fold(Object obj, lx4 lx4Var) {
        return lx4Var.invoke(obj, this);
    }

    public void g(Object obj) {
        f(obj);
    }

    @Override // jz2
    public final hz2 get(iz2 iz2Var) {
        return ghh.a(this, iz2Var);
    }

    @Override // i26
    public final CancellationException getCancellationException() {
        Object v = v();
        if (!(v instanceof p26)) {
            if (!(v instanceof zv5)) {
                return v instanceof vr2 ? M(this, ((vr2) v).a) : new j26(getClass().getSimpleName().concat(" has completed normally"), null, this);
            }
            wa5.j(this, "Job is still new or active: ");
            return null;
        }
        Throwable c2 = ((p26) v).c();
        if (c2 == null) {
            wa5.j(this, "Job is still new or active: ");
            return null;
        }
        String concat = getClass().getSimpleName().concat(" is cancelling");
        CancellationException cancellationException = c2 instanceof CancellationException ? (CancellationException) c2 : null;
        return cancellationException == null ? new j26(concat, c2, this) : cancellationException;
    }

    @Override // i26
    public final cia getChildren() {
        return new lia(new s26(null, this), (byte) 0);
    }

    public final Object getCompleted() {
        return q();
    }

    public final Throwable getCompletionExceptionOrNull() {
        Object v = v();
        if (v instanceof zv5) {
            rfe.b("This job has not completed yet");
            return null;
        }
        vr2 vr2Var = v instanceof vr2 ? (vr2) v : null;
        if (vr2Var != null) {
            return vr2Var.a;
        }
        return null;
    }

    @Override // hz2
    public final iz2 getKey() {
        return lo7.b;
    }

    public final Object h(wy2 wy2Var) {
        Object v;
        do {
            v = v();
            if (!(v instanceof zv5)) {
                if (v instanceof vr2) {
                    throw ((vr2) v).a;
                }
                return ogg.a(v);
            }
        } while (K(v) < 0);
        n26 n26Var = new n26(ish.a(wy2Var), this);
        n26Var.s();
        n26Var.v(new hc1(mth.c(this, true, new io9(n26Var)), (byte) 2));
        return n26Var.q();
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0035, code lost:
    
        if (r0 != ogg.b) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(Object obj) {
        w26 w26Var;
        mv2 mv2Var;
        Object obj2;
        Object obj3 = ogg.a;
        if (t()) {
            do {
                Object v = v();
                if (!(v instanceof zv5) || ((v instanceof p26) && ((p26) v).e())) {
                    obj3 = ogg.a;
                    break;
                }
                obj3 = N(v, new vr2(o(obj), false));
            } while (obj3 == ogg.c);
        }
        if (obj3 == ogg.a) {
            Throwable th = null;
            loop1: while (true) {
                Object v2 = this.v();
                if (!(v2 instanceof p26)) {
                    if (!(v2 instanceof zv5)) {
                        w26Var = this;
                        obj2 = ogg.d;
                        break;
                    }
                    if (th == null) {
                        th = this.o(obj);
                    }
                    zv5 zv5Var = (zv5) v2;
                    if (zv5Var.isActive()) {
                        kw7 u = this.u(zv5Var);
                        if (u == null) {
                            w26Var = this;
                        } else {
                            p26 p26Var = new p26(u, th);
                            while (true) {
                                Unsafe unsafe = ny.a;
                                long j = b;
                                w26Var = this;
                                if (unsafe.compareAndSwapObject(w26Var, j, zv5Var, p26Var)) {
                                    w26Var.F(u, th);
                                    obj2 = ogg.a;
                                    break loop1;
                                }
                                if (unsafe.getObjectVolatile(w26Var, j) == zv5Var) {
                                    this = w26Var;
                                }
                            }
                        }
                        this = w26Var;
                    } else {
                        w26Var = this;
                        obj2 = w26Var.N(v2, new vr2(th, false));
                        if (obj2 == ogg.a) {
                            wa5.j(v2, "Cannot happen in ");
                            return false;
                        }
                        if (obj2 != ogg.c) {
                            break;
                        }
                        this = w26Var;
                    }
                } else {
                    synchronized (v2) {
                        if (ny.a.getObjectVolatile((p26) v2, p26.b) == ogg.e) {
                            mv2Var = ogg.d;
                        } else {
                            boolean d = ((p26) v2).d();
                            if (th == null) {
                                th = this.o(obj);
                            }
                            ((p26) v2).a(th);
                            Throwable c2 = d ? null : ((p26) v2).c();
                            if (c2 != null) {
                                this.F(((p26) v2).a, c2);
                            }
                            mv2Var = ogg.a;
                        }
                    }
                    w26Var = this;
                    obj3 = mv2Var;
                }
            }
            obj3 = obj2;
        } else {
            w26Var = this;
        }
        if (obj3 != ogg.a && obj3 != ogg.b) {
            if (obj3 == ogg.d) {
                return false;
            }
            w26Var.f(obj3);
            return true;
        }
        return true;
    }

    @Override // i26
    public final us3 invokeOnCompletion(boolean z, boolean z2, xw4 xw4Var) {
        return z(z2, z ? new n06(xw4Var) : new o06(xw4Var));
    }

    @Override // i26
    public final boolean isActive() {
        Object v = v();
        return (v instanceof zv5) && ((zv5) v).isActive();
    }

    @Override // i26
    public final boolean isCancelled() {
        Object v = v();
        if (v instanceof vr2) {
            return true;
        }
        return (v instanceof p26) && ((p26) v).d();
    }

    public void j(CancellationException cancellationException) {
        i(cancellationException);
    }

    @Override // i26
    public final Object join(wy2 wy2Var) {
        Object v;
        a8f a8fVar;
        do {
            v = v();
            boolean z = v instanceof zv5;
            a8fVar = a8f.a;
            if (!z) {
                mth.a(wy2Var.getContext());
                return a8fVar;
            }
        } while (K(v) < 0);
        mc1 mc1Var = new mc1(1, ish.a(wy2Var));
        mc1Var.s();
        mc1Var.v(new hc1(mth.c(this, true, new jo9(mc1Var)), (byte) 2));
        Object q = mc1Var.q();
        sz2 sz2Var = sz2.a;
        if (q != sz2Var) {
            q = a8fVar;
        }
        return q == sz2Var ? q : a8fVar;
    }

    public final boolean k(Throwable th) {
        if (A()) {
            return true;
        }
        boolean z = th instanceof CancellationException;
        si2 si2Var = (si2) ny.a.getObjectVolatile(this, a);
        return (si2Var == null || si2Var == lw7.a) ? z : si2Var.a(th) || z;
    }

    public String l() {
        return "Job was cancelled";
    }

    public boolean m(Throwable th) {
        if (th instanceof CancellationException) {
            return true;
        }
        return i(th) && s();
    }

    @Override // jz2
    public final jz2 minusKey(iz2 iz2Var) {
        return ghh.b(this, iz2Var);
    }

    public final void n(zv5 zv5Var, Object obj) {
        Unsafe unsafe = ny.a;
        long j = a;
        si2 si2Var = (si2) unsafe.getObjectVolatile(this, j);
        if (si2Var != null) {
            si2Var.dispose();
            unsafe.putObjectVolatile(this, j, lw7.a);
        }
        wr2 wr2Var = null;
        vr2 vr2Var = obj instanceof vr2 ? (vr2) obj : null;
        Throwable th = vr2Var != null ? vr2Var.a : null;
        if (zv5Var instanceof m26) {
            try {
                ((m26) zv5Var).l(th);
                return;
            } catch (Throwable th2) {
                x(new wr2("Exception in completion handler " + zv5Var + " for " + this, th2));
                return;
            }
        }
        kw7 b2 = zv5Var.b();
        if (b2 != null) {
            b2.c(new fe6(1), 1);
            Object f = b2.f();
            f.getClass();
            for (ml6 ml6Var = (ml6) f; !ml6Var.equals(b2); ml6Var = ml6Var.g()) {
                if (ml6Var instanceof m26) {
                    try {
                        ((m26) ml6Var).l(th);
                    } catch (Throwable th3) {
                        if (wr2Var != null) {
                            unh.a(wr2Var, th3);
                        } else {
                            wr2Var = new wr2("Exception in completion handler " + ml6Var + " for " + this, th3);
                        }
                    }
                }
            }
            if (wr2Var != null) {
                x(wr2Var);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Throwable] */
    public final Throwable o(Object obj) {
        CancellationException cancellationException;
        if (obj instanceof Throwable) {
            return (Throwable) obj;
        }
        w26 w26Var = (w26) obj;
        Object v = w26Var.v();
        if (v instanceof p26) {
            cancellationException = ((p26) v).c();
        } else if (v instanceof vr2) {
            cancellationException = ((vr2) v).a;
        } else {
            if (v instanceof zv5) {
                wa5.j(v, "Cannot be cancelling child in this state: ");
                return null;
            }
            cancellationException = null;
        }
        CancellationException cancellationException2 = cancellationException instanceof CancellationException ? cancellationException : null;
        return cancellationException2 == null ? new j26("Parent job is ".concat(L(v)), cancellationException, w26Var) : cancellationException2;
    }

    public final Object p(p26 p26Var, Object obj) {
        p26 p26Var2;
        Throwable th;
        Throwable r;
        w26 w26Var;
        p26 p26Var3;
        vr2 vr2Var = obj instanceof vr2 ? (vr2) obj : null;
        Throwable th2 = vr2Var != null ? vr2Var.a : null;
        synchronized (p26Var) {
            try {
                p26Var.d();
                ArrayList f = p26Var.f(th2);
                r = r(p26Var, f);
                if (r != null) {
                    try {
                        if (f.size() > 1) {
                            Set newSetFromMap = Collections.newSetFromMap(new IdentityHashMap(f.size()));
                            int size = f.size();
                            int i = 0;
                            while (i < size) {
                                Object obj2 = f.get(i);
                                i++;
                                Throwable th3 = (Throwable) obj2;
                                if (th3 != r && th3 != r && !(th3 instanceof CancellationException) && newSetFromMap.add(th3)) {
                                    unh.a(r, th3);
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        p26Var2 = p26Var;
                        throw th;
                    }
                }
            } catch (Throwable th5) {
                p26Var2 = p26Var;
                th = th5;
            }
        }
        if (r != null && r != th2) {
            obj = new vr2(r, false);
        }
        if (r != null && (k(r) || w(r))) {
            obj.getClass();
            ny.a.compareAndSwapInt((vr2) obj, vr2.b, 0, 1);
        }
        G(obj);
        Object aw5Var = obj instanceof zv5 ? new aw5((zv5) obj) : obj;
        while (true) {
            Unsafe unsafe = ny.a;
            long j = b;
            w26Var = this;
            p26Var3 = p26Var;
            if (unsafe.compareAndSwapObject(w26Var, j, p26Var3, aw5Var) || unsafe.getObjectVolatile(w26Var, j) != p26Var3) {
                break;
            }
            this = w26Var;
            p26Var = p26Var3;
        }
        w26Var.n(p26Var3, obj);
        return obj;
    }

    @Override // jz2
    public final jz2 plus(jz2 jz2Var) {
        return ghh.c(this, jz2Var);
    }

    public final Object q() {
        Object v = v();
        if (v instanceof zv5) {
            rfe.b("This job has not completed yet");
            return null;
        }
        if (v instanceof vr2) {
            throw ((vr2) v).a;
        }
        return ogg.a(v);
    }

    public final Throwable r(p26 p26Var, ArrayList arrayList) {
        Object obj;
        Object obj2 = null;
        if (arrayList.isEmpty()) {
            if (p26Var.d()) {
                return new j26(l(), null, this);
            }
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i2);
            i2++;
            if (!(((Throwable) obj) instanceof CancellationException)) {
                break;
            }
        }
        Throwable th = (Throwable) obj;
        if (th != null) {
            return th;
        }
        Throwable th2 = (Throwable) arrayList.get(0);
        if (th2 instanceof tqe) {
            int size2 = arrayList.size();
            while (true) {
                if (i >= size2) {
                    break;
                }
                Object obj3 = arrayList.get(i);
                i++;
                Throwable th3 = (Throwable) obj3;
                if (th3 != th2 && (th3 instanceof tqe)) {
                    obj2 = obj3;
                    break;
                }
            }
            Throwable th4 = (Throwable) obj2;
            if (th4 != null) {
                return th4;
            }
        }
        return th2;
    }

    public boolean s() {
        return true;
    }

    @Override // i26
    public final boolean start() {
        int K;
        do {
            K = K(v());
            if (K == 0) {
                return false;
            }
        } while (K != 1);
        return true;
    }

    public boolean t() {
        return this instanceof sr2;
    }

    public final String toString() {
        return (D() + '{' + L(v()) + '}') + '@' + mb3.a(this);
    }

    public final kw7 u(zv5 zv5Var) {
        kw7 b2 = zv5Var.b();
        if (b2 != null) {
            return b2;
        }
        if (zv5Var instanceof w54) {
            return new kw7();
        }
        if (zv5Var instanceof m26) {
            J((m26) zv5Var);
            return null;
        }
        wa5.j(zv5Var, "State should have list: ");
        return null;
    }

    public final Object v() {
        return ny.a.getObjectVolatile(this, b);
    }

    public boolean w(Throwable th) {
        return false;
    }

    public final void y(i26 i26Var) {
        long j = a;
        lw7 lw7Var = lw7.a;
        if (i26Var == null) {
            ny.a.putObjectVolatile(this, j, lw7Var);
            return;
        }
        i26Var.start();
        si2 attachChild = i26Var.attachChild(this);
        Unsafe unsafe = ny.a;
        unsafe.putObjectVolatile(this, j, attachChild);
        if (v() instanceof zv5) {
            return;
        }
        attachChild.dispose();
        unsafe.putObjectVolatile(this, j, lw7Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x006d, code lost:
    
        return r5;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final us3 z(boolean z, m26 m26Var) {
        w26 w26Var;
        m26 m26Var2;
        lw7 lw7Var;
        boolean c2;
        m26Var.d = this;
        loop0: while (true) {
            Object v = this.v();
            if (v instanceof w54) {
                w54 w54Var = (w54) v;
                if (w54Var.a) {
                    while (true) {
                        Unsafe unsafe = ny.a;
                        long j = b;
                        w26Var = this;
                        m26Var2 = m26Var;
                        if (unsafe.compareAndSwapObject(w26Var, j, v, m26Var2)) {
                            break loop0;
                        }
                        if (unsafe.getObjectVolatile(w26Var, j) == v) {
                            this = w26Var;
                            m26Var = m26Var2;
                        }
                    }
                } else {
                    w26Var = this;
                    m26Var2 = m26Var;
                    w26Var.I(w54Var);
                }
                this = w26Var;
                m26Var = m26Var2;
            } else {
                w26Var = this;
                m26Var2 = m26Var;
                boolean z2 = v instanceof zv5;
                lw7Var = lw7.a;
                if (z2) {
                    zv5 zv5Var = (zv5) v;
                    kw7 b2 = zv5Var.b();
                    if (b2 == null) {
                        w26Var.J((m26) v);
                    } else {
                        if (m26Var2.k()) {
                            p26 p26Var = zv5Var instanceof p26 ? (p26) zv5Var : null;
                            Throwable c3 = p26Var != null ? p26Var.c() : null;
                            if (c3 == null) {
                                c2 = b2.c(m26Var2, 5);
                            } else if (z) {
                                m26Var2.l(c3);
                                return lw7Var;
                            }
                        } else {
                            c2 = b2.c(m26Var2, 1);
                        }
                        if (c2) {
                            break;
                        }
                    }
                    this = w26Var;
                    m26Var = m26Var2;
                } else if (z) {
                    Object v2 = w26Var.v();
                    vr2 vr2Var = v2 instanceof vr2 ? (vr2) v2 : null;
                    m26Var2.l(vr2Var != null ? vr2Var.a : null);
                }
            }
        }
        return lw7Var;
    }

    @Override // i26
    public final us3 invokeOnCompletion(xw4 xw4Var) {
        return z(true, new o06(xw4Var));
    }

    public final void H() {
    }

    public void G(Object obj) {
    }

    public void f(Object obj) {
    }

    public void x(wr2 wr2Var) {
        throw wr2Var;
    }
}
