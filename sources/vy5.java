// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class vy5 implements hy5, ci2 {
    public static final /* synthetic */ long a;
    public static final /* synthetic */ long b;
    public static final /* synthetic */ int c = 0;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    static {
        Unsafe unsafe = dx.a;
        b = unsafe.objectFieldOffset(vy5.class.getDeclaredField("_state$volatile"));
        a = unsafe.objectFieldOffset(vy5.class.getDeclaredField("_parentHandle$volatile"));
    }

    public vy5(boolean z) {
        this._state$volatile = z ? vkd.g : vkd.f;
    }

    public static ai2 E(ch6 ch6Var) {
        while (ch6Var.i()) {
            ch6Var = ch6Var.h();
        }
        while (true) {
            ch6Var = ch6Var.g();
            if (!ch6Var.i()) {
                if (ch6Var instanceof ai2) {
                    return (ai2) ch6Var;
                }
                if (ch6Var instanceof uq7) {
                    return null;
                }
            }
        }
    }

    public static String L(Object obj) {
        if (!(obj instanceof oy5)) {
            return obj instanceof hs5 ? ((hs5) obj).isActive() ? "Active" : "New" : obj instanceof br2 ? "Cancelled" : "Completed";
        }
        oy5 oy5Var = (oy5) obj;
        return oy5Var.d() ? "Cancelling" : oy5Var.e() ? "Completing" : "Active";
    }

    public static CancellationException M(vy5 vy5Var, Throwable th) {
        vy5Var.getClass();
        CancellationException cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
        return cancellationException == null ? new iy5(vy5Var.l(), th, vy5Var) : cancellationException;
    }

    public boolean A() {
        return this instanceof al0;
    }

    public final boolean B(Object obj) {
        Object N;
        do {
            N = N(v(), obj);
            if (N == vkd.a) {
                return false;
            }
            if (N == vkd.b) {
                return true;
            }
        } while (N == vkd.c);
        f(N);
        return true;
    }

    public final Object C(Object obj) {
        Object N;
        do {
            N = N(v(), obj);
            if (N == vkd.a) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                br2 br2Var = obj instanceof br2 ? (br2) obj : null;
                throw new IllegalStateException(str, br2Var != null ? br2Var.a : null);
            }
        } while (N == vkd.c);
        return N;
    }

    public String D() {
        return getClass().getSimpleName();
    }

    public final void F(uq7 uq7Var, Throwable th) {
        uq7Var.c(new ka6(4), 4);
        Object f = uq7Var.f();
        f.getClass();
        cr2 cr2Var = null;
        for (ch6 ch6Var = (ch6) f; !ch6Var.equals(uq7Var); ch6Var = ch6Var.g()) {
            if ((ch6Var instanceof ly5) && ((ly5) ch6Var).k()) {
                try {
                    ((ly5) ch6Var).l(th);
                } catch (Throwable th2) {
                    if (cr2Var != null) {
                        hqe.a(cr2Var, th2);
                    } else {
                        cr2Var = new cr2("Exception in completion handler " + ch6Var + " for " + this, th2);
                    }
                }
            }
        }
        if (cr2Var != null) {
            x(cr2Var);
        }
        k(th);
    }

    public final void I(z34 z34Var) {
        uq7 uq7Var = new uq7();
        Object gs5Var = z34Var.a ? uq7Var : new gs5(uq7Var);
        while (true) {
            Unsafe unsafe = dx.a;
            long j = b;
            vy5 vy5Var = this;
            z34 z34Var2 = z34Var;
            if (unsafe.compareAndSwapObject(vy5Var, j, z34Var2, gs5Var) || unsafe.getObjectVolatile(vy5Var, j) != z34Var2) {
                return;
            }
            this = vy5Var;
            z34Var = z34Var2;
        }
    }

    public final void J(ly5 ly5Var) {
        ly5 ly5Var2;
        vy5 vy5Var;
        uq7 uq7Var = new uq7();
        Unsafe unsafe = dx.a;
        unsafe.putObjectVolatile(uq7Var, ch6.b, ly5Var);
        long j = ch6.a;
        unsafe.putObjectVolatile(uq7Var, j, ly5Var);
        loop0: while (true) {
            if (ly5Var.f() != ly5Var) {
                ly5Var2 = ly5Var;
                break;
            }
            while (true) {
                Unsafe unsafe2 = dx.a;
                ly5Var2 = ly5Var;
                if (unsafe2.compareAndSwapObject(ly5Var2, ch6.a, ly5Var, uq7Var)) {
                    uq7Var.e(ly5Var2);
                    break loop0;
                }
                vy5Var = this;
                ly5Var = ly5Var2;
                if (unsafe2.getObjectVolatile(ly5Var2, j) != ly5Var2) {
                    break;
                } else {
                    this = vy5Var;
                }
            }
            this = vy5Var;
        }
        ch6 g = ly5Var2.g();
        while (true) {
            Unsafe unsafe3 = dx.a;
            long j2 = b;
            vy5 vy5Var2 = this;
            if (unsafe3.compareAndSwapObject(vy5Var2, j2, ly5Var2, g) || unsafe3.getObjectVolatile(vy5Var2, j2) != ly5Var2) {
                return;
            } else {
                this = vy5Var2;
            }
        }
    }

    public final int K(Object obj) {
        Unsafe unsafe;
        boolean z = obj instanceof z34;
        long j = b;
        if (!z) {
            vy5 vy5Var = this;
            Object obj2 = obj;
            if (!(obj2 instanceof gs5)) {
                return 0;
            }
            uq7 uq7Var = ((gs5) obj2).a;
            do {
                vy5 vy5Var2 = vy5Var;
                unsafe = dx.a;
                Object obj3 = obj2;
                boolean compareAndSwapObject = unsafe.compareAndSwapObject(vy5Var2, b, obj3, uq7Var);
                vy5Var = vy5Var2;
                obj2 = obj3;
                if (compareAndSwapObject) {
                    return 1;
                }
            } while (unsafe.getObjectVolatile(vy5Var, j) == obj2);
            return -1;
        }
        if (((z34) obj).a) {
            return 0;
        }
        while (true) {
            Unsafe unsafe2 = dx.a;
            vy5 vy5Var3 = this;
            Object obj4 = obj;
            if (unsafe2.compareAndSwapObject(vy5Var3, b, obj4, vkd.g)) {
                return 1;
            }
            if (unsafe2.getObjectVolatile(vy5Var3, j) != obj4) {
                return -1;
            }
            this = vy5Var3;
            obj = obj4;
        }
    }

    public final Object N(Object obj, Object obj2) {
        Unsafe unsafe;
        long j;
        if (!(obj instanceof hs5)) {
            return vkd.a;
        }
        if ((!(obj instanceof z34) && !(obj instanceof ly5)) || (obj instanceof ai2) || (obj2 instanceof br2)) {
            vy5 vy5Var = this;
            hs5 hs5Var = (hs5) obj;
            uq7 u = vy5Var.u(hs5Var);
            if (u == null) {
                return vkd.c;
            }
            oy5 oy5Var = hs5Var instanceof oy5 ? (oy5) hs5Var : null;
            if (oy5Var == null) {
                oy5Var = new oy5(u, null);
            }
            oy5 oy5Var2 = oy5Var;
            synchronized (oy5Var2) {
                if (oy5Var2.e()) {
                    return vkd.a;
                }
                dx.a.putIntVolatile(oy5Var2, oy5.c, 1);
                if (oy5Var2 != hs5Var) {
                    do {
                        unsafe = dx.a;
                        j = b;
                        vy5 vy5Var2 = vy5Var;
                        vy5Var = vy5Var2;
                        if (!unsafe.compareAndSwapObject(vy5Var2, j, hs5Var, oy5Var2)) {
                        }
                    } while (unsafe.getObjectVolatile(vy5Var, j) == hs5Var);
                    return vkd.c;
                }
                boolean d = oy5Var2.d();
                br2 br2Var = obj2 instanceof br2 ? (br2) obj2 : null;
                if (br2Var != null) {
                    oy5Var2.a(br2Var.a);
                }
                Throwable c2 = d ? null : oy5Var2.c();
                if (c2 != null) {
                    vy5Var.F(u, c2);
                }
                ai2 E = E(u);
                if (E != null && vy5Var.O(oy5Var2, E, obj2)) {
                    return vkd.b;
                }
                u.c(new ka6(2), 2);
                ai2 E2 = E(u);
                return (E2 == null || !vy5Var.O(oy5Var2, E2, obj2)) ? vy5Var.p(oy5Var2, obj2) : vkd.b;
            }
        }
        hs5 hs5Var2 = (hs5) obj;
        Object is5Var = obj2 instanceof hs5 ? new is5((hs5) obj2) : obj2;
        while (true) {
            Unsafe unsafe2 = dx.a;
            long j2 = b;
            vy5 vy5Var3 = this;
            if (unsafe2.compareAndSwapObject(vy5Var3, j2, hs5Var2, is5Var)) {
                vy5Var3.G(obj2);
                vy5Var3.n(hs5Var2, obj2);
                return obj2;
            }
            if (unsafe2.getObjectVolatile(vy5Var3, j2) != hs5Var2) {
                return vkd.c;
            }
            this = vy5Var3;
        }
    }

    public final boolean O(oy5 oy5Var, ai2 ai2Var, Object obj) {
        while (ewe.c(ai2Var.e, false, new ny5(this, oy5Var, ai2Var, obj)) == vq7.a) {
            ai2Var = E(ai2Var);
            if (ai2Var == null) {
                return false;
            }
        }
        return true;
    }

    @Override // hy5
    public final zh2 attachChild(ci2 ci2Var) {
        vy5 vy5Var;
        ai2 ai2Var = new ai2(ci2Var);
        ai2Var.d = this;
        loop0: while (true) {
            Object v = this.v();
            if (v instanceof z34) {
                z34 z34Var = (z34) v;
                if (z34Var.a) {
                    while (true) {
                        Unsafe unsafe = dx.a;
                        long j = b;
                        vy5Var = this;
                        if (unsafe.compareAndSwapObject(vy5Var, j, v, ai2Var)) {
                            break loop0;
                        }
                        if (unsafe.getObjectVolatile(vy5Var, j) == v) {
                            this = vy5Var;
                        }
                    }
                } else {
                    vy5Var = this;
                    vy5Var.I(z34Var);
                }
                this = vy5Var;
            } else {
                vy5Var = this;
                boolean z = v instanceof hs5;
                vq7 vq7Var = vq7.a;
                if (!z) {
                    Object v2 = vy5Var.v();
                    br2 br2Var = v2 instanceof br2 ? (br2) v2 : null;
                    ai2Var.l(br2Var != null ? br2Var.a : null);
                    return vq7Var;
                }
                uq7 b2 = ((hs5) v).b();
                if (b2 == null) {
                    vy5Var.J((ly5) v);
                    this = vy5Var;
                } else if (!b2.c(ai2Var, 7)) {
                    boolean c2 = b2.c(ai2Var, 3);
                    Object v3 = vy5Var.v();
                    if (v3 instanceof oy5) {
                        r0 = ((oy5) v3).c();
                    } else {
                        br2 br2Var2 = v3 instanceof br2 ? (br2) v3 : null;
                        if (br2Var2 != null) {
                            r0 = br2Var2.a;
                        }
                    }
                    ai2Var.l(r0);
                    if (c2) {
                        break loop0;
                    }
                    return vq7Var;
                }
            }
        }
        return ai2Var;
    }

    public final Object await(dy2 dy2Var) {
        return h(dy2Var);
    }

    @Override // hy5
    public void cancel(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new iy5(l(), null, this);
        }
        j(cancellationException);
    }

    @Override // qy2
    public final Object fold(Object obj, hu4 hu4Var) {
        return hu4Var.invoke(obj, this);
    }

    public void g(Object obj) {
        f(obj);
    }

    @Override // qy2
    public final oy2 get(py2 py2Var) {
        return kje.a(this, py2Var);
    }

    @Override // hy5
    public final CancellationException getCancellationException() {
        Object v = v();
        if (!(v instanceof oy5)) {
            if (!(v instanceof hs5)) {
                return v instanceof br2 ? M(this, ((br2) v).a) : new iy5(getClass().getSimpleName().concat(" has completed normally"), null, this);
            }
            b95.h(this, "Job is still new or active: ");
            return null;
        }
        Throwable c2 = ((oy5) v).c();
        if (c2 == null) {
            b95.h(this, "Job is still new or active: ");
            return null;
        }
        String concat = getClass().getSimpleName().concat(" is cancelling");
        CancellationException cancellationException = c2 instanceof CancellationException ? (CancellationException) c2 : null;
        return cancellationException == null ? new iy5(concat, c2, this) : cancellationException;
    }

    @Override // hy5
    public final cda getChildren() {
        return new ida(new ry5(null, this), (byte) 0);
    }

    public final Object getCompleted() {
        return q();
    }

    public final Throwable getCompletionExceptionOrNull() {
        Object v = v();
        if (v instanceof hs5) {
            qmb.g("This job has not completed yet");
            return null;
        }
        br2 br2Var = v instanceof br2 ? (br2) v : null;
        if (br2Var != null) {
            return br2Var.a;
        }
        return null;
    }

    @Override // oy2
    public final py2 getKey() {
        return qi5.c;
    }

    public final Object h(dy2 dy2Var) {
        Object v;
        do {
            v = v();
            if (!(v instanceof hs5)) {
                if (v instanceof br2) {
                    throw ((br2) v).a;
                }
                return vkd.a(v);
            }
        } while (K(v) < 0);
        my5 my5Var = new my5(sve.a(dy2Var), this);
        my5Var.s();
        my5Var.v(new eb1(ewe.c(this, true, new ij9(my5Var)), (byte) 2));
        return my5Var.q();
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0035, code lost:
    
        if (r0 != vkd.b) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(Object obj) {
        vy5 vy5Var;
        yd3 yd3Var;
        Object obj2;
        Object obj3 = vkd.a;
        if (t()) {
            do {
                Object v = v();
                if (!(v instanceof hs5) || ((v instanceof oy5) && ((oy5) v).e())) {
                    obj3 = vkd.a;
                    break;
                }
                obj3 = N(v, new br2(o(obj), false));
            } while (obj3 == vkd.c);
        }
        if (obj3 == vkd.a) {
            Throwable th = null;
            loop1: while (true) {
                Object v2 = this.v();
                if (!(v2 instanceof oy5)) {
                    if (!(v2 instanceof hs5)) {
                        vy5Var = this;
                        obj2 = vkd.d;
                        break;
                    }
                    if (th == null) {
                        th = this.o(obj);
                    }
                    hs5 hs5Var = (hs5) v2;
                    if (hs5Var.isActive()) {
                        uq7 u = this.u(hs5Var);
                        if (u == null) {
                            vy5Var = this;
                        } else {
                            oy5 oy5Var = new oy5(u, th);
                            while (true) {
                                Unsafe unsafe = dx.a;
                                long j = b;
                                vy5Var = this;
                                if (unsafe.compareAndSwapObject(vy5Var, j, hs5Var, oy5Var)) {
                                    vy5Var.F(u, th);
                                    obj2 = vkd.a;
                                    break loop1;
                                }
                                if (unsafe.getObjectVolatile(vy5Var, j) == hs5Var) {
                                    this = vy5Var;
                                }
                            }
                        }
                        this = vy5Var;
                    } else {
                        vy5Var = this;
                        obj2 = vy5Var.N(v2, new br2(th, false));
                        if (obj2 == vkd.a) {
                            b95.h(v2, "Cannot happen in ");
                            return false;
                        }
                        if (obj2 != vkd.c) {
                            break;
                        }
                        this = vy5Var;
                    }
                } else {
                    synchronized (v2) {
                        if (dx.a.getObjectVolatile((oy5) v2, oy5.b) == vkd.e) {
                            yd3Var = vkd.d;
                        } else {
                            boolean d = ((oy5) v2).d();
                            if (th == null) {
                                th = this.o(obj);
                            }
                            ((oy5) v2).a(th);
                            Throwable c2 = d ? null : ((oy5) v2).c();
                            if (c2 != null) {
                                this.F(((oy5) v2).a, c2);
                            }
                            yd3Var = vkd.a;
                        }
                    }
                    vy5Var = this;
                    obj3 = yd3Var;
                }
            }
            obj3 = obj2;
        } else {
            vy5Var = this;
        }
        if (obj3 != vkd.a && obj3 != vkd.b) {
            if (obj3 == vkd.d) {
                return false;
            }
            vy5Var.f(obj3);
            return true;
        }
        return true;
    }

    @Override // hy5
    public final lq3 invokeOnCompletion(boolean z, boolean z2, tt4 tt4Var) {
        return z(z2, z ? new pw5(tt4Var) : new qw5(tt4Var));
    }

    @Override // hy5
    public final boolean isActive() {
        Object v = v();
        return (v instanceof hs5) && ((hs5) v).isActive();
    }

    @Override // hy5
    public final boolean isCancelled() {
        Object v = v();
        if (v instanceof br2) {
            return true;
        }
        return (v instanceof oy5) && ((oy5) v).d();
    }

    public void j(CancellationException cancellationException) {
        i(cancellationException);
    }

    @Override // hy5
    public final Object join(dy2 dy2Var) {
        Object v;
        jec jecVar;
        do {
            v = v();
            boolean z = v instanceof hs5;
            jecVar = jec.a;
            if (!z) {
                ewe.a(dy2Var.getContext());
                return jecVar;
            }
        } while (K(v) < 0);
        jb1 jb1Var = new jb1(1, sve.a(dy2Var));
        jb1Var.s();
        jb1Var.v(new eb1(ewe.c(this, true, new jj9(jb1Var)), (byte) 2));
        Object q = jb1Var.q();
        zy2 zy2Var = zy2.a;
        if (q != zy2Var) {
            q = jecVar;
        }
        return q == zy2Var ? q : jecVar;
    }

    public final boolean k(Throwable th) {
        if (A()) {
            return true;
        }
        boolean z = th instanceof CancellationException;
        zh2 zh2Var = (zh2) dx.a.getObjectVolatile(this, a);
        return (zh2Var == null || zh2Var == vq7.a) ? z : zh2Var.a(th) || z;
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

    @Override // qy2
    public final qy2 minusKey(py2 py2Var) {
        return kje.b(this, py2Var);
    }

    public final void n(hs5 hs5Var, Object obj) {
        Unsafe unsafe = dx.a;
        long j = a;
        zh2 zh2Var = (zh2) unsafe.getObjectVolatile(this, j);
        if (zh2Var != null) {
            zh2Var.dispose();
            unsafe.putObjectVolatile(this, j, vq7.a);
        }
        cr2 cr2Var = null;
        br2 br2Var = obj instanceof br2 ? (br2) obj : null;
        Throwable th = br2Var != null ? br2Var.a : null;
        if (hs5Var instanceof ly5) {
            try {
                ((ly5) hs5Var).l(th);
                return;
            } catch (Throwable th2) {
                x(new cr2("Exception in completion handler " + hs5Var + " for " + this, th2));
                return;
            }
        }
        uq7 b2 = hs5Var.b();
        if (b2 != null) {
            b2.c(new ka6(1), 1);
            Object f = b2.f();
            f.getClass();
            for (ch6 ch6Var = (ch6) f; !ch6Var.equals(b2); ch6Var = ch6Var.g()) {
                if (ch6Var instanceof ly5) {
                    try {
                        ((ly5) ch6Var).l(th);
                    } catch (Throwable th3) {
                        if (cr2Var != null) {
                            hqe.a(cr2Var, th3);
                        } else {
                            cr2Var = new cr2("Exception in completion handler " + ch6Var + " for " + this, th3);
                        }
                    }
                }
            }
            if (cr2Var != null) {
                x(cr2Var);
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
        vy5 vy5Var = (vy5) obj;
        Object v = vy5Var.v();
        if (v instanceof oy5) {
            cancellationException = ((oy5) v).c();
        } else if (v instanceof br2) {
            cancellationException = ((br2) v).a;
        } else {
            if (v instanceof hs5) {
                b95.h(v, "Cannot be cancelling child in this state: ");
                return null;
            }
            cancellationException = null;
        }
        CancellationException cancellationException2 = cancellationException instanceof CancellationException ? cancellationException : null;
        return cancellationException2 == null ? new iy5("Parent job is ".concat(L(v)), cancellationException, vy5Var) : cancellationException2;
    }

    public final Object p(oy5 oy5Var, Object obj) {
        oy5 oy5Var2;
        Throwable th;
        Throwable r;
        vy5 vy5Var;
        oy5 oy5Var3;
        br2 br2Var = obj instanceof br2 ? (br2) obj : null;
        Throwable th2 = br2Var != null ? br2Var.a : null;
        synchronized (oy5Var) {
            try {
                oy5Var.d();
                ArrayList f = oy5Var.f(th2);
                r = r(oy5Var, f);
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
                                    hqe.a(r, th3);
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        oy5Var2 = oy5Var;
                        throw th;
                    }
                }
            } catch (Throwable th5) {
                oy5Var2 = oy5Var;
                th = th5;
            }
        }
        if (r != null && r != th2) {
            obj = new br2(r, false);
        }
        if (r != null && (k(r) || w(r))) {
            obj.getClass();
            dx.a.compareAndSwapInt((br2) obj, br2.b, 0, 1);
        }
        G(obj);
        Object is5Var = obj instanceof hs5 ? new is5((hs5) obj) : obj;
        while (true) {
            Unsafe unsafe = dx.a;
            long j = b;
            vy5Var = this;
            oy5Var3 = oy5Var;
            if (unsafe.compareAndSwapObject(vy5Var, j, oy5Var3, is5Var) || unsafe.getObjectVolatile(vy5Var, j) != oy5Var3) {
                break;
            }
            this = vy5Var;
            oy5Var = oy5Var3;
        }
        vy5Var.n(oy5Var3, obj);
        return obj;
    }

    @Override // qy2
    public final qy2 plus(qy2 qy2Var) {
        return kje.c(this, qy2Var);
    }

    public final Object q() {
        Object v = v();
        if (v instanceof hs5) {
            qmb.g("This job has not completed yet");
            return null;
        }
        if (v instanceof br2) {
            throw ((br2) v).a;
        }
        return vkd.a(v);
    }

    public final Throwable r(oy5 oy5Var, ArrayList arrayList) {
        Object obj;
        Object obj2 = null;
        if (arrayList.isEmpty()) {
            if (oy5Var.d()) {
                return new iy5(l(), null, this);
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
        if (th2 instanceof pxb) {
            int size2 = arrayList.size();
            while (true) {
                if (i >= size2) {
                    break;
                }
                Object obj3 = arrayList.get(i);
                i++;
                Throwable th3 = (Throwable) obj3;
                if (th3 != th2 && (th3 instanceof pxb)) {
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

    @Override // hy5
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
        return this instanceof yq2;
    }

    public final String toString() {
        return (D() + '{' + L(v()) + '}') + '@' + ra3.a(this);
    }

    public final uq7 u(hs5 hs5Var) {
        uq7 b2 = hs5Var.b();
        if (b2 != null) {
            return b2;
        }
        if (hs5Var instanceof z34) {
            return new uq7();
        }
        if (hs5Var instanceof ly5) {
            J((ly5) hs5Var);
            return null;
        }
        b95.h(hs5Var, "State should have list: ");
        return null;
    }

    public final Object v() {
        return dx.a.getObjectVolatile(this, b);
    }

    public boolean w(Throwable th) {
        return false;
    }

    public final void y(hy5 hy5Var) {
        long j = a;
        vq7 vq7Var = vq7.a;
        if (hy5Var == null) {
            dx.a.putObjectVolatile(this, j, vq7Var);
            return;
        }
        hy5Var.start();
        zh2 attachChild = hy5Var.attachChild(this);
        Unsafe unsafe = dx.a;
        unsafe.putObjectVolatile(this, j, attachChild);
        if (v() instanceof hs5) {
            return;
        }
        attachChild.dispose();
        unsafe.putObjectVolatile(this, j, vq7Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x006d, code lost:
    
        return r5;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final lq3 z(boolean z, ly5 ly5Var) {
        vy5 vy5Var;
        ly5 ly5Var2;
        vq7 vq7Var;
        boolean c2;
        ly5Var.d = this;
        loop0: while (true) {
            Object v = this.v();
            if (v instanceof z34) {
                z34 z34Var = (z34) v;
                if (z34Var.a) {
                    while (true) {
                        Unsafe unsafe = dx.a;
                        long j = b;
                        vy5Var = this;
                        ly5Var2 = ly5Var;
                        if (unsafe.compareAndSwapObject(vy5Var, j, v, ly5Var2)) {
                            break loop0;
                        }
                        if (unsafe.getObjectVolatile(vy5Var, j) == v) {
                            this = vy5Var;
                            ly5Var = ly5Var2;
                        }
                    }
                } else {
                    vy5Var = this;
                    ly5Var2 = ly5Var;
                    vy5Var.I(z34Var);
                }
                this = vy5Var;
                ly5Var = ly5Var2;
            } else {
                vy5Var = this;
                ly5Var2 = ly5Var;
                boolean z2 = v instanceof hs5;
                vq7Var = vq7.a;
                if (z2) {
                    hs5 hs5Var = (hs5) v;
                    uq7 b2 = hs5Var.b();
                    if (b2 == null) {
                        vy5Var.J((ly5) v);
                    } else {
                        if (ly5Var2.k()) {
                            oy5 oy5Var = hs5Var instanceof oy5 ? (oy5) hs5Var : null;
                            Throwable c3 = oy5Var != null ? oy5Var.c() : null;
                            if (c3 == null) {
                                c2 = b2.c(ly5Var2, 5);
                            } else if (z) {
                                ly5Var2.l(c3);
                                return vq7Var;
                            }
                        } else {
                            c2 = b2.c(ly5Var2, 1);
                        }
                        if (c2) {
                            break;
                        }
                    }
                    this = vy5Var;
                    ly5Var = ly5Var2;
                } else if (z) {
                    Object v2 = vy5Var.v();
                    br2 br2Var = v2 instanceof br2 ? (br2) v2 : null;
                    ly5Var2.l(br2Var != null ? br2Var.a : null);
                }
            }
        }
        return vq7Var;
    }

    @Override // hy5
    public final lq3 invokeOnCompletion(tt4 tt4Var) {
        return z(true, new qw5(tt4Var));
    }

    public final void H() {
    }

    public void G(Object obj) {
    }

    public void f(Object obj) {
    }

    public void x(cr2 cr2Var) {
        throw cr2Var;
    }
}
