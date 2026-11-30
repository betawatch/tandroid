// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class wx5 implements ix5, jh2 {
    public static final /* synthetic */ long a;
    public static final /* synthetic */ long b;
    public static final /* synthetic */ int c = 0;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    static {
        Unsafe unsafe = ex.a;
        b = unsafe.objectFieldOffset(wx5.class.getDeclaredField("_state$volatile"));
        a = unsafe.objectFieldOffset(wx5.class.getDeclaredField("_parentHandle$volatile"));
    }

    public wx5(boolean z) {
        this._state$volatile = z ? sjd.g : sjd.f;
    }

    public static hh2 E(eg6 eg6Var) {
        while (eg6Var.i()) {
            eg6Var = eg6Var.h();
        }
        while (true) {
            eg6Var = eg6Var.g();
            if (!eg6Var.i()) {
                if (eg6Var instanceof hh2) {
                    return (hh2) eg6Var;
                }
                if (eg6Var instanceof sp7) {
                    return null;
                }
            }
        }
    }

    public static String L(Object obj) {
        if (!(obj instanceof px5)) {
            return obj instanceof kr5 ? ((kr5) obj).isActive() ? "Active" : "New" : obj instanceof iq2 ? "Cancelled" : "Completed";
        }
        px5 px5Var = (px5) obj;
        return px5Var.d() ? "Cancelling" : px5Var.e() ? "Completing" : "Active";
    }

    public static CancellationException M(wx5 wx5Var, Throwable th) {
        wx5Var.getClass();
        CancellationException cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
        return cancellationException == null ? new jx5(wx5Var.l(), th, wx5Var) : cancellationException;
    }

    public boolean A() {
        return this instanceof pk0;
    }

    public final boolean B(Object obj) {
        Object N;
        do {
            N = N(v(), obj);
            if (N == sjd.a) {
                return false;
            }
            if (N == sjd.b) {
                return true;
            }
        } while (N == sjd.c);
        f(N);
        return true;
    }

    public final Object C(Object obj) {
        Object N;
        do {
            N = N(v(), obj);
            if (N == sjd.a) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                iq2 iq2Var = obj instanceof iq2 ? (iq2) obj : null;
                throw new IllegalStateException(str, iq2Var != null ? iq2Var.a : null);
            }
        } while (N == sjd.c);
        return N;
    }

    public String D() {
        return getClass().getSimpleName();
    }

    public final void F(sp7 sp7Var, Throwable th) {
        sp7Var.c(new m96(4), 4);
        Object f = sp7Var.f();
        f.getClass();
        jq2 jq2Var = null;
        for (eg6 eg6Var = (eg6) f; !eg6Var.equals(sp7Var); eg6Var = eg6Var.g()) {
            if ((eg6Var instanceof mx5) && ((mx5) eg6Var).k()) {
                try {
                    ((mx5) eg6Var).l(th);
                } catch (Throwable th2) {
                    if (jq2Var != null) {
                        epe.a(jq2Var, th2);
                    } else {
                        jq2Var = new jq2("Exception in completion handler " + eg6Var + " for " + this, th2);
                    }
                }
            }
        }
        if (jq2Var != null) {
            x(jq2Var);
        }
        k(th);
    }

    public final void I(c34 c34Var) {
        sp7 sp7Var = new sp7();
        Object jr5Var = c34Var.a ? sp7Var : new jr5(sp7Var);
        while (true) {
            Unsafe unsafe = ex.a;
            long j = b;
            wx5 wx5Var = this;
            c34 c34Var2 = c34Var;
            if (unsafe.compareAndSwapObject(wx5Var, j, c34Var2, jr5Var) || unsafe.getObjectVolatile(wx5Var, j) != c34Var2) {
                return;
            }
            this = wx5Var;
            c34Var = c34Var2;
        }
    }

    public final void J(mx5 mx5Var) {
        mx5 mx5Var2;
        wx5 wx5Var;
        sp7 sp7Var = new sp7();
        Unsafe unsafe = ex.a;
        unsafe.putObjectVolatile(sp7Var, eg6.b, mx5Var);
        long j = eg6.a;
        unsafe.putObjectVolatile(sp7Var, j, mx5Var);
        loop0: while (true) {
            if (mx5Var.f() != mx5Var) {
                mx5Var2 = mx5Var;
                break;
            }
            while (true) {
                Unsafe unsafe2 = ex.a;
                mx5Var2 = mx5Var;
                if (unsafe2.compareAndSwapObject(mx5Var2, eg6.a, mx5Var, sp7Var)) {
                    sp7Var.e(mx5Var2);
                    break loop0;
                }
                wx5Var = this;
                mx5Var = mx5Var2;
                if (unsafe2.getObjectVolatile(mx5Var2, j) != mx5Var2) {
                    break;
                } else {
                    this = wx5Var;
                }
            }
            this = wx5Var;
        }
        eg6 g = mx5Var2.g();
        while (true) {
            Unsafe unsafe3 = ex.a;
            long j2 = b;
            wx5 wx5Var2 = this;
            if (unsafe3.compareAndSwapObject(wx5Var2, j2, mx5Var2, g) || unsafe3.getObjectVolatile(wx5Var2, j2) != mx5Var2) {
                return;
            } else {
                this = wx5Var2;
            }
        }
    }

    public final int K(Object obj) {
        Unsafe unsafe;
        boolean z = obj instanceof c34;
        long j = b;
        if (!z) {
            wx5 wx5Var = this;
            Object obj2 = obj;
            if (!(obj2 instanceof jr5)) {
                return 0;
            }
            sp7 sp7Var = ((jr5) obj2).a;
            do {
                wx5 wx5Var2 = wx5Var;
                unsafe = ex.a;
                Object obj3 = obj2;
                boolean compareAndSwapObject = unsafe.compareAndSwapObject(wx5Var2, b, obj3, sp7Var);
                wx5Var = wx5Var2;
                obj2 = obj3;
                if (compareAndSwapObject) {
                    return 1;
                }
            } while (unsafe.getObjectVolatile(wx5Var, j) == obj2);
            return -1;
        }
        if (((c34) obj).a) {
            return 0;
        }
        while (true) {
            Unsafe unsafe2 = ex.a;
            wx5 wx5Var3 = this;
            Object obj4 = obj;
            if (unsafe2.compareAndSwapObject(wx5Var3, b, obj4, sjd.g)) {
                return 1;
            }
            if (unsafe2.getObjectVolatile(wx5Var3, j) != obj4) {
                return -1;
            }
            this = wx5Var3;
            obj = obj4;
        }
    }

    public final Object N(Object obj, Object obj2) {
        Unsafe unsafe;
        long j;
        if (!(obj instanceof kr5)) {
            return sjd.a;
        }
        if ((!(obj instanceof c34) && !(obj instanceof mx5)) || (obj instanceof hh2) || (obj2 instanceof iq2)) {
            wx5 wx5Var = this;
            kr5 kr5Var = (kr5) obj;
            sp7 u = wx5Var.u(kr5Var);
            if (u == null) {
                return sjd.c;
            }
            px5 px5Var = kr5Var instanceof px5 ? (px5) kr5Var : null;
            if (px5Var == null) {
                px5Var = new px5(u, null);
            }
            px5 px5Var2 = px5Var;
            synchronized (px5Var2) {
                if (px5Var2.e()) {
                    return sjd.a;
                }
                ex.a.putIntVolatile(px5Var2, px5.c, 1);
                if (px5Var2 != kr5Var) {
                    do {
                        unsafe = ex.a;
                        j = b;
                        wx5 wx5Var2 = wx5Var;
                        wx5Var = wx5Var2;
                        if (!unsafe.compareAndSwapObject(wx5Var2, j, kr5Var, px5Var2)) {
                        }
                    } while (unsafe.getObjectVolatile(wx5Var, j) == kr5Var);
                    return sjd.c;
                }
                boolean d = px5Var2.d();
                iq2 iq2Var = obj2 instanceof iq2 ? (iq2) obj2 : null;
                if (iq2Var != null) {
                    px5Var2.a(iq2Var.a);
                }
                Throwable c2 = d ? null : px5Var2.c();
                if (c2 != null) {
                    wx5Var.F(u, c2);
                }
                hh2 E = E(u);
                if (E != null && wx5Var.O(px5Var2, E, obj2)) {
                    return sjd.b;
                }
                u.c(new m96(2), 2);
                hh2 E2 = E(u);
                return (E2 == null || !wx5Var.O(px5Var2, E2, obj2)) ? wx5Var.p(px5Var2, obj2) : sjd.b;
            }
        }
        kr5 kr5Var2 = (kr5) obj;
        Object lr5Var = obj2 instanceof kr5 ? new lr5((kr5) obj2) : obj2;
        while (true) {
            Unsafe unsafe2 = ex.a;
            long j2 = b;
            wx5 wx5Var3 = this;
            if (unsafe2.compareAndSwapObject(wx5Var3, j2, kr5Var2, lr5Var)) {
                wx5Var3.G(obj2);
                wx5Var3.n(kr5Var2, obj2);
                return obj2;
            }
            if (unsafe2.getObjectVolatile(wx5Var3, j2) != kr5Var2) {
                return sjd.c;
            }
            this = wx5Var3;
        }
    }

    public final boolean O(px5 px5Var, hh2 hh2Var, Object obj) {
        while (yue.c(hh2Var.e, false, new ox5(this, px5Var, hh2Var, obj)) == tp7.a) {
            hh2Var = E(hh2Var);
            if (hh2Var == null) {
                return false;
            }
        }
        return true;
    }

    @Override // ix5
    public final gh2 attachChild(jh2 jh2Var) {
        wx5 wx5Var;
        hh2 hh2Var = new hh2(jh2Var);
        hh2Var.d = this;
        loop0: while (true) {
            Object v = this.v();
            if (v instanceof c34) {
                c34 c34Var = (c34) v;
                if (c34Var.a) {
                    while (true) {
                        Unsafe unsafe = ex.a;
                        long j = b;
                        wx5Var = this;
                        if (unsafe.compareAndSwapObject(wx5Var, j, v, hh2Var)) {
                            break loop0;
                        }
                        if (unsafe.getObjectVolatile(wx5Var, j) == v) {
                            this = wx5Var;
                        }
                    }
                } else {
                    wx5Var = this;
                    wx5Var.I(c34Var);
                }
                this = wx5Var;
            } else {
                wx5Var = this;
                boolean z = v instanceof kr5;
                tp7 tp7Var = tp7.a;
                if (!z) {
                    Object v2 = wx5Var.v();
                    iq2 iq2Var = v2 instanceof iq2 ? (iq2) v2 : null;
                    hh2Var.l(iq2Var != null ? iq2Var.a : null);
                    return tp7Var;
                }
                sp7 b2 = ((kr5) v).b();
                if (b2 == null) {
                    wx5Var.J((mx5) v);
                    this = wx5Var;
                } else if (!b2.c(hh2Var, 7)) {
                    boolean c2 = b2.c(hh2Var, 3);
                    Object v3 = wx5Var.v();
                    if (v3 instanceof px5) {
                        r0 = ((px5) v3).c();
                    } else {
                        iq2 iq2Var2 = v3 instanceof iq2 ? (iq2) v3 : null;
                        if (iq2Var2 != null) {
                            r0 = iq2Var2.a;
                        }
                    }
                    hh2Var.l(r0);
                    if (c2) {
                        break loop0;
                    }
                    return tp7Var;
                }
            }
        }
        return hh2Var;
    }

    public final Object await(kx2 kx2Var) {
        return h(kx2Var);
    }

    @Override // ix5
    public void cancel(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new jx5(l(), null, this);
        }
        j(cancellationException);
    }

    @Override // xx2
    public final Object fold(Object obj, kt4 kt4Var) {
        return kt4Var.invoke(obj, this);
    }

    public void g(Object obj) {
        f(obj);
    }

    @Override // xx2
    public final vx2 get(wx2 wx2Var) {
        return cie.a(this, wx2Var);
    }

    @Override // ix5
    public final CancellationException getCancellationException() {
        Object v = v();
        if (!(v instanceof px5)) {
            if (!(v instanceof kr5)) {
                return v instanceof iq2 ? M(this, ((iq2) v).a) : new jx5(getClass().getSimpleName().concat(" has completed normally"), null, this);
            }
            d85.h(this, "Job is still new or active: ");
            return null;
        }
        Throwable c2 = ((px5) v).c();
        if (c2 == null) {
            d85.h(this, "Job is still new or active: ");
            return null;
        }
        String concat = getClass().getSimpleName().concat(" is cancelling");
        CancellationException cancellationException = c2 instanceof CancellationException ? (CancellationException) c2 : null;
        return cancellationException == null ? new jx5(concat, c2, this) : cancellationException;
    }

    @Override // ix5
    public final yba getChildren() {
        return new eca(new sx5(null, this), (byte) 0);
    }

    public final Object getCompleted() {
        return q();
    }

    public final Throwable getCompletionExceptionOrNull() {
        Object v = v();
        if (v instanceof kr5) {
            llb.g("This job has not completed yet");
            return null;
        }
        iq2 iq2Var = v instanceof iq2 ? (iq2) v : null;
        if (iq2Var != null) {
            return iq2Var.a;
        }
        return null;
    }

    @Override // vx2
    public final wx2 getKey() {
        return sh5.c;
    }

    public final Object h(kx2 kx2Var) {
        Object v;
        do {
            v = v();
            if (!(v instanceof kr5)) {
                if (v instanceof iq2) {
                    throw ((iq2) v).a;
                }
                return sjd.a(v);
            }
        } while (K(v) < 0);
        nx5 nx5Var = new nx5(pue.a(kx2Var), this);
        nx5Var.s();
        nx5Var.v(new sa1(yue.c(this, true, new ei9(nx5Var)), (byte) 2));
        return nx5Var.q();
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0035, code lost:
    
        if (r0 != sjd.b) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(Object obj) {
        wx5 wx5Var;
        sy5 sy5Var;
        Object obj2;
        Object obj3 = sjd.a;
        if (t()) {
            do {
                Object v = v();
                if (!(v instanceof kr5) || ((v instanceof px5) && ((px5) v).e())) {
                    obj3 = sjd.a;
                    break;
                }
                obj3 = N(v, new iq2(o(obj), false));
            } while (obj3 == sjd.c);
        }
        if (obj3 == sjd.a) {
            Throwable th = null;
            loop1: while (true) {
                Object v2 = this.v();
                if (!(v2 instanceof px5)) {
                    if (!(v2 instanceof kr5)) {
                        wx5Var = this;
                        obj2 = sjd.d;
                        break;
                    }
                    if (th == null) {
                        th = this.o(obj);
                    }
                    kr5 kr5Var = (kr5) v2;
                    if (kr5Var.isActive()) {
                        sp7 u = this.u(kr5Var);
                        if (u == null) {
                            wx5Var = this;
                        } else {
                            px5 px5Var = new px5(u, th);
                            while (true) {
                                Unsafe unsafe = ex.a;
                                long j = b;
                                wx5Var = this;
                                if (unsafe.compareAndSwapObject(wx5Var, j, kr5Var, px5Var)) {
                                    wx5Var.F(u, th);
                                    obj2 = sjd.a;
                                    break loop1;
                                }
                                if (unsafe.getObjectVolatile(wx5Var, j) == kr5Var) {
                                    this = wx5Var;
                                }
                            }
                        }
                        this = wx5Var;
                    } else {
                        wx5Var = this;
                        obj2 = wx5Var.N(v2, new iq2(th, false));
                        if (obj2 == sjd.a) {
                            d85.h(v2, "Cannot happen in ");
                            return false;
                        }
                        if (obj2 != sjd.c) {
                            break;
                        }
                        this = wx5Var;
                    }
                } else {
                    synchronized (v2) {
                        if (ex.a.getObjectVolatile((px5) v2, px5.b) == sjd.e) {
                            sy5Var = sjd.d;
                        } else {
                            boolean d = ((px5) v2).d();
                            if (th == null) {
                                th = this.o(obj);
                            }
                            ((px5) v2).a(th);
                            Throwable c2 = d ? null : ((px5) v2).c();
                            if (c2 != null) {
                                this.F(((px5) v2).a, c2);
                            }
                            sy5Var = sjd.a;
                        }
                    }
                    wx5Var = this;
                    obj3 = sy5Var;
                }
            }
            obj3 = obj2;
        } else {
            wx5Var = this;
        }
        if (obj3 != sjd.a && obj3 != sjd.b) {
            if (obj3 == sjd.d) {
                return false;
            }
            wx5Var.f(obj3);
            return true;
        }
        return true;
    }

    @Override // ix5
    public final rp3 invokeOnCompletion(boolean z, boolean z2, ws4 ws4Var) {
        return z(z2, z ? new qv5(ws4Var) : new rv5(ws4Var));
    }

    @Override // ix5
    public final boolean isActive() {
        Object v = v();
        return (v instanceof kr5) && ((kr5) v).isActive();
    }

    @Override // ix5
    public final boolean isCancelled() {
        Object v = v();
        if (v instanceof iq2) {
            return true;
        }
        return (v instanceof px5) && ((px5) v).d();
    }

    public void j(CancellationException cancellationException) {
        i(cancellationException);
    }

    @Override // ix5
    public final Object join(kx2 kx2Var) {
        Object v;
        edc edcVar;
        do {
            v = v();
            boolean z = v instanceof kr5;
            edcVar = edc.a;
            if (!z) {
                yue.a(kx2Var.getContext());
                return edcVar;
            }
        } while (K(v) < 0);
        xa1 xa1Var = new xa1(1, pue.a(kx2Var));
        xa1Var.s();
        xa1Var.v(new sa1(yue.c(this, true, new fi9(xa1Var)), (byte) 2));
        Object q = xa1Var.q();
        gy2 gy2Var = gy2.a;
        if (q != gy2Var) {
            q = edcVar;
        }
        return q == gy2Var ? q : edcVar;
    }

    public final boolean k(Throwable th) {
        if (A()) {
            return true;
        }
        boolean z = th instanceof CancellationException;
        gh2 gh2Var = (gh2) ex.a.getObjectVolatile(this, a);
        return (gh2Var == null || gh2Var == tp7.a) ? z : gh2Var.a(th) || z;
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

    @Override // xx2
    public final xx2 minusKey(wx2 wx2Var) {
        return cie.b(this, wx2Var);
    }

    public final void n(kr5 kr5Var, Object obj) {
        Unsafe unsafe = ex.a;
        long j = a;
        gh2 gh2Var = (gh2) unsafe.getObjectVolatile(this, j);
        if (gh2Var != null) {
            gh2Var.dispose();
            unsafe.putObjectVolatile(this, j, tp7.a);
        }
        jq2 jq2Var = null;
        iq2 iq2Var = obj instanceof iq2 ? (iq2) obj : null;
        Throwable th = iq2Var != null ? iq2Var.a : null;
        if (kr5Var instanceof mx5) {
            try {
                ((mx5) kr5Var).l(th);
                return;
            } catch (Throwable th2) {
                x(new jq2("Exception in completion handler " + kr5Var + " for " + this, th2));
                return;
            }
        }
        sp7 b2 = kr5Var.b();
        if (b2 != null) {
            b2.c(new m96(1), 1);
            Object f = b2.f();
            f.getClass();
            for (eg6 eg6Var = (eg6) f; !eg6Var.equals(b2); eg6Var = eg6Var.g()) {
                if (eg6Var instanceof mx5) {
                    try {
                        ((mx5) eg6Var).l(th);
                    } catch (Throwable th3) {
                        if (jq2Var != null) {
                            epe.a(jq2Var, th3);
                        } else {
                            jq2Var = new jq2("Exception in completion handler " + eg6Var + " for " + this, th3);
                        }
                    }
                }
            }
            if (jq2Var != null) {
                x(jq2Var);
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
        wx5 wx5Var = (wx5) obj;
        Object v = wx5Var.v();
        if (v instanceof px5) {
            cancellationException = ((px5) v).c();
        } else if (v instanceof iq2) {
            cancellationException = ((iq2) v).a;
        } else {
            if (v instanceof kr5) {
                d85.h(v, "Cannot be cancelling child in this state: ");
                return null;
            }
            cancellationException = null;
        }
        CancellationException cancellationException2 = cancellationException instanceof CancellationException ? cancellationException : null;
        return cancellationException2 == null ? new jx5("Parent job is ".concat(L(v)), cancellationException, wx5Var) : cancellationException2;
    }

    public final Object p(px5 px5Var, Object obj) {
        px5 px5Var2;
        Throwable th;
        Throwable r;
        wx5 wx5Var;
        px5 px5Var3;
        iq2 iq2Var = obj instanceof iq2 ? (iq2) obj : null;
        Throwable th2 = iq2Var != null ? iq2Var.a : null;
        synchronized (px5Var) {
            try {
                px5Var.d();
                ArrayList f = px5Var.f(th2);
                r = r(px5Var, f);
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
                                    epe.a(r, th3);
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        px5Var2 = px5Var;
                        throw th;
                    }
                }
            } catch (Throwable th5) {
                px5Var2 = px5Var;
                th = th5;
            }
        }
        if (r != null && r != th2) {
            obj = new iq2(r, false);
        }
        if (r != null && (k(r) || w(r))) {
            obj.getClass();
            ex.a.compareAndSwapInt((iq2) obj, iq2.b, 0, 1);
        }
        G(obj);
        Object lr5Var = obj instanceof kr5 ? new lr5((kr5) obj) : obj;
        while (true) {
            Unsafe unsafe = ex.a;
            long j = b;
            wx5Var = this;
            px5Var3 = px5Var;
            if (unsafe.compareAndSwapObject(wx5Var, j, px5Var3, lr5Var) || unsafe.getObjectVolatile(wx5Var, j) != px5Var3) {
                break;
            }
            this = wx5Var;
            px5Var = px5Var3;
        }
        wx5Var.n(px5Var3, obj);
        return obj;
    }

    @Override // xx2
    public final xx2 plus(xx2 xx2Var) {
        return cie.c(this, xx2Var);
    }

    public final Object q() {
        Object v = v();
        if (v instanceof kr5) {
            llb.g("This job has not completed yet");
            return null;
        }
        if (v instanceof iq2) {
            throw ((iq2) v).a;
        }
        return sjd.a(v);
    }

    public final Throwable r(px5 px5Var, ArrayList arrayList) {
        Object obj;
        Object obj2 = null;
        if (arrayList.isEmpty()) {
            if (px5Var.d()) {
                return new jx5(l(), null, this);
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
        if (th2 instanceof jwb) {
            int size2 = arrayList.size();
            while (true) {
                if (i >= size2) {
                    break;
                }
                Object obj3 = arrayList.get(i);
                i++;
                Throwable th3 = (Throwable) obj3;
                if (th3 != th2 && (th3 instanceof jwb)) {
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

    @Override // ix5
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
        return this instanceof fq2;
    }

    public final String toString() {
        return (D() + '{' + L(v()) + '}') + '@' + x93.a(this);
    }

    public final sp7 u(kr5 kr5Var) {
        sp7 b2 = kr5Var.b();
        if (b2 != null) {
            return b2;
        }
        if (kr5Var instanceof c34) {
            return new sp7();
        }
        if (kr5Var instanceof mx5) {
            J((mx5) kr5Var);
            return null;
        }
        d85.h(kr5Var, "State should have list: ");
        return null;
    }

    public final Object v() {
        return ex.a.getObjectVolatile(this, b);
    }

    public boolean w(Throwable th) {
        return false;
    }

    public final void y(ix5 ix5Var) {
        long j = a;
        tp7 tp7Var = tp7.a;
        if (ix5Var == null) {
            ex.a.putObjectVolatile(this, j, tp7Var);
            return;
        }
        ix5Var.start();
        gh2 attachChild = ix5Var.attachChild(this);
        Unsafe unsafe = ex.a;
        unsafe.putObjectVolatile(this, j, attachChild);
        if (v() instanceof kr5) {
            return;
        }
        attachChild.dispose();
        unsafe.putObjectVolatile(this, j, tp7Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x006d, code lost:
    
        return r5;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final rp3 z(boolean z, mx5 mx5Var) {
        wx5 wx5Var;
        mx5 mx5Var2;
        tp7 tp7Var;
        boolean c2;
        mx5Var.d = this;
        loop0: while (true) {
            Object v = this.v();
            if (v instanceof c34) {
                c34 c34Var = (c34) v;
                if (c34Var.a) {
                    while (true) {
                        Unsafe unsafe = ex.a;
                        long j = b;
                        wx5Var = this;
                        mx5Var2 = mx5Var;
                        if (unsafe.compareAndSwapObject(wx5Var, j, v, mx5Var2)) {
                            break loop0;
                        }
                        if (unsafe.getObjectVolatile(wx5Var, j) == v) {
                            this = wx5Var;
                            mx5Var = mx5Var2;
                        }
                    }
                } else {
                    wx5Var = this;
                    mx5Var2 = mx5Var;
                    wx5Var.I(c34Var);
                }
                this = wx5Var;
                mx5Var = mx5Var2;
            } else {
                wx5Var = this;
                mx5Var2 = mx5Var;
                boolean z2 = v instanceof kr5;
                tp7Var = tp7.a;
                if (z2) {
                    kr5 kr5Var = (kr5) v;
                    sp7 b2 = kr5Var.b();
                    if (b2 == null) {
                        wx5Var.J((mx5) v);
                    } else {
                        if (mx5Var2.k()) {
                            px5 px5Var = kr5Var instanceof px5 ? (px5) kr5Var : null;
                            Throwable c3 = px5Var != null ? px5Var.c() : null;
                            if (c3 == null) {
                                c2 = b2.c(mx5Var2, 5);
                            } else if (z) {
                                mx5Var2.l(c3);
                                return tp7Var;
                            }
                        } else {
                            c2 = b2.c(mx5Var2, 1);
                        }
                        if (c2) {
                            break;
                        }
                    }
                    this = wx5Var;
                    mx5Var = mx5Var2;
                } else if (z) {
                    Object v2 = wx5Var.v();
                    iq2 iq2Var = v2 instanceof iq2 ? (iq2) v2 : null;
                    mx5Var2.l(iq2Var != null ? iq2Var.a : null);
                }
            }
        }
        return tp7Var;
    }

    @Override // ix5
    public final rp3 invokeOnCompletion(ws4 ws4Var) {
        return z(true, new rv5(ws4Var));
    }

    public final void H() {
    }

    public void G(Object obj) {
    }

    public void f(Object obj) {
    }

    public void x(jq2 jq2Var) {
        throw jq2Var;
    }
}
