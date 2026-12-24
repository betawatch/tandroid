// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class v86 implements h86, ql2 {
    public static final /* synthetic */ long a;
    public static final /* synthetic */ long b;
    public static final /* synthetic */ int c = 0;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    static {
        Unsafe unsafe = ez.a;
        b = unsafe.objectFieldOffset(v86.class.getDeclaredField("_state$volatile"));
        a = unsafe.objectFieldOffset(v86.class.getDeclaredField("_parentHandle$volatile"));
    }

    public v86(boolean z) {
        this._state$volatile = z ? e3e.g : e3e.f;
    }

    public static ol2 E(fr6 fr6Var) {
        while (fr6Var.i()) {
            fr6Var = fr6Var.h();
        }
        while (true) {
            fr6Var = fr6Var.g();
            if (!fr6Var.i()) {
                if (fr6Var instanceof ol2) {
                    return (ol2) fr6Var;
                }
                if (fr6Var instanceof o28) {
                    return null;
                }
            }
        }
    }

    public static String L(Object obj) {
        if (!(obj instanceof o86)) {
            return obj instanceof v16 ? ((v16) obj).isActive() ? "Active" : "New" : obj instanceof ru2 ? "Cancelled" : "Completed";
        }
        o86 o86Var = (o86) obj;
        return o86Var.d() ? "Cancelling" : o86Var.e() ? "Completing" : "Active";
    }

    public static CancellationException M(v86 v86Var, Throwable th) {
        v86Var.getClass();
        CancellationException cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
        return cancellationException == null ? new i86(v86Var.l(), th, v86Var) : cancellationException;
    }

    public boolean A() {
        return this instanceof qn0;
    }

    public final boolean B(Object obj) {
        Object N;
        do {
            N = N(v(), obj);
            if (N == e3e.a) {
                return false;
            }
            if (N == e3e.b) {
                return true;
            }
        } while (N == e3e.c);
        f(N);
        return true;
    }

    public final Object C(Object obj) {
        Object N;
        do {
            N = N(v(), obj);
            if (N == e3e.a) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                ru2 ru2Var = obj instanceof ru2 ? (ru2) obj : null;
                throw new IllegalStateException(str, ru2Var != null ? ru2Var.a : null);
            }
        } while (N == e3e.c);
        return N;
    }

    public String D() {
        return getClass().getSimpleName();
    }

    public final void F(o28 o28Var, Throwable th) {
        o28Var.c(new mk6(4), 4);
        Object f = o28Var.f();
        f.getClass();
        su2 su2Var = null;
        for (fr6 fr6Var = (fr6) f; !fr6Var.equals(o28Var); fr6Var = fr6Var.g()) {
            if ((fr6Var instanceof l86) && ((l86) fr6Var).k()) {
                try {
                    ((l86) fr6Var).l(th);
                } catch (Throwable th2) {
                    if (su2Var != null) {
                        i9f.a(su2Var, th2);
                    } else {
                        su2Var = new su2("Exception in completion handler " + fr6Var + " for " + this, th2);
                    }
                }
            }
        }
        if (su2Var != null) {
            x(su2Var);
        }
        k(th);
    }

    public final void I(r94 r94Var) {
        o28 o28Var = new o28();
        Object u16Var = r94Var.a ? o28Var : new u16(o28Var);
        while (true) {
            Unsafe unsafe = ez.a;
            long j = b;
            v86 v86Var = this;
            r94 r94Var2 = r94Var;
            if (unsafe.compareAndSwapObject(v86Var, j, r94Var2, u16Var) || unsafe.getObjectVolatile(v86Var, j) != r94Var2) {
                return;
            }
            this = v86Var;
            r94Var = r94Var2;
        }
    }

    public final void J(l86 l86Var) {
        l86 l86Var2;
        v86 v86Var;
        o28 o28Var = new o28();
        Unsafe unsafe = ez.a;
        unsafe.putObjectVolatile(o28Var, fr6.b, l86Var);
        long j = fr6.a;
        unsafe.putObjectVolatile(o28Var, j, l86Var);
        loop0: while (true) {
            if (l86Var.f() != l86Var) {
                l86Var2 = l86Var;
                break;
            }
            while (true) {
                Unsafe unsafe2 = ez.a;
                l86Var2 = l86Var;
                if (unsafe2.compareAndSwapObject(l86Var2, fr6.a, l86Var, o28Var)) {
                    o28Var.e(l86Var2);
                    break loop0;
                }
                v86Var = this;
                l86Var = l86Var2;
                if (unsafe2.getObjectVolatile(l86Var2, j) != l86Var2) {
                    break;
                } else {
                    this = v86Var;
                }
            }
            this = v86Var;
        }
        fr6 g = l86Var2.g();
        while (true) {
            Unsafe unsafe3 = ez.a;
            long j2 = b;
            v86 v86Var2 = this;
            if (unsafe3.compareAndSwapObject(v86Var2, j2, l86Var2, g) || unsafe3.getObjectVolatile(v86Var2, j2) != l86Var2) {
                return;
            } else {
                this = v86Var2;
            }
        }
    }

    public final int K(Object obj) {
        Unsafe unsafe;
        boolean z = obj instanceof r94;
        long j = b;
        if (!z) {
            v86 v86Var = this;
            Object obj2 = obj;
            if (!(obj2 instanceof u16)) {
                return 0;
            }
            o28 o28Var = ((u16) obj2).a;
            do {
                v86 v86Var2 = v86Var;
                unsafe = ez.a;
                Object obj3 = obj2;
                boolean compareAndSwapObject = unsafe.compareAndSwapObject(v86Var2, b, obj3, o28Var);
                v86Var = v86Var2;
                obj2 = obj3;
                if (compareAndSwapObject) {
                    return 1;
                }
            } while (unsafe.getObjectVolatile(v86Var, j) == obj2);
            return -1;
        }
        if (((r94) obj).a) {
            return 0;
        }
        while (true) {
            Unsafe unsafe2 = ez.a;
            v86 v86Var3 = this;
            Object obj4 = obj;
            if (unsafe2.compareAndSwapObject(v86Var3, b, obj4, e3e.g)) {
                return 1;
            }
            if (unsafe2.getObjectVolatile(v86Var3, j) != obj4) {
                return -1;
            }
            this = v86Var3;
            obj = obj4;
        }
    }

    public final Object N(Object obj, Object obj2) {
        Unsafe unsafe;
        long j;
        if (!(obj instanceof v16)) {
            return e3e.a;
        }
        if ((!(obj instanceof r94) && !(obj instanceof l86)) || (obj instanceof ol2) || (obj2 instanceof ru2)) {
            v86 v86Var = this;
            v16 v16Var = (v16) obj;
            o28 u = v86Var.u(v16Var);
            if (u == null) {
                return e3e.c;
            }
            o86 o86Var = v16Var instanceof o86 ? (o86) v16Var : null;
            if (o86Var == null) {
                o86Var = new o86(u, null);
            }
            o86 o86Var2 = o86Var;
            synchronized (o86Var2) {
                if (o86Var2.e()) {
                    return e3e.a;
                }
                ez.a.putIntVolatile(o86Var2, o86.c, 1);
                if (o86Var2 != v16Var) {
                    do {
                        unsafe = ez.a;
                        j = b;
                        v86 v86Var2 = v86Var;
                        v86Var = v86Var2;
                        if (!unsafe.compareAndSwapObject(v86Var2, j, v16Var, o86Var2)) {
                        }
                    } while (unsafe.getObjectVolatile(v86Var, j) == v16Var);
                    return e3e.c;
                }
                boolean d = o86Var2.d();
                ru2 ru2Var = obj2 instanceof ru2 ? (ru2) obj2 : null;
                if (ru2Var != null) {
                    o86Var2.a(ru2Var.a);
                }
                Throwable c2 = d ? null : o86Var2.c();
                if (c2 != null) {
                    v86Var.F(u, c2);
                }
                ol2 E = E(u);
                if (E != null && v86Var.O(o86Var2, E, obj2)) {
                    return e3e.b;
                }
                u.c(new mk6(2), 2);
                ol2 E2 = E(u);
                return (E2 == null || !v86Var.O(o86Var2, E2, obj2)) ? v86Var.p(o86Var2, obj2) : e3e.b;
            }
        }
        v16 v16Var2 = (v16) obj;
        Object w16Var = obj2 instanceof v16 ? new w16((v16) obj2) : obj2;
        while (true) {
            Unsafe unsafe2 = ez.a;
            long j2 = b;
            v86 v86Var3 = this;
            if (unsafe2.compareAndSwapObject(v86Var3, j2, v16Var2, w16Var)) {
                v86Var3.G(obj2);
                v86Var3.n(v16Var2, obj2);
                return obj2;
            }
            if (unsafe2.getObjectVolatile(v86Var3, j2) != v16Var2) {
                return e3e.c;
            }
            this = v86Var3;
        }
    }

    public final boolean O(o86 o86Var, ol2 ol2Var, Object obj) {
        while (qff.c(ol2Var.e, false, new n86(this, o86Var, ol2Var, obj)) == p28.a) {
            ol2Var = E(ol2Var);
            if (ol2Var == null) {
                return false;
            }
        }
        return true;
    }

    @Override // h86
    public final nl2 attachChild(ql2 ql2Var) {
        v86 v86Var;
        ol2 ol2Var = new ol2(ql2Var);
        ol2Var.d = this;
        loop0: while (true) {
            Object v = this.v();
            if (v instanceof r94) {
                r94 r94Var = (r94) v;
                if (r94Var.a) {
                    while (true) {
                        Unsafe unsafe = ez.a;
                        long j = b;
                        v86Var = this;
                        if (unsafe.compareAndSwapObject(v86Var, j, v, ol2Var)) {
                            break loop0;
                        }
                        if (unsafe.getObjectVolatile(v86Var, j) == v) {
                            this = v86Var;
                        }
                    }
                } else {
                    v86Var = this;
                    v86Var.I(r94Var);
                }
                this = v86Var;
            } else {
                v86Var = this;
                boolean z = v instanceof v16;
                p28 p28Var = p28.a;
                if (!z) {
                    Object v2 = v86Var.v();
                    ru2 ru2Var = v2 instanceof ru2 ? (ru2) v2 : null;
                    ol2Var.l(ru2Var != null ? ru2Var.a : null);
                    return p28Var;
                }
                o28 b2 = ((v16) v).b();
                if (b2 == null) {
                    v86Var.J((l86) v);
                    this = v86Var;
                } else if (!b2.c(ol2Var, 7)) {
                    boolean c2 = b2.c(ol2Var, 3);
                    Object v3 = v86Var.v();
                    if (v3 instanceof o86) {
                        r0 = ((o86) v3).c();
                    } else {
                        ru2 ru2Var2 = v3 instanceof ru2 ? (ru2) v3 : null;
                        if (ru2Var2 != null) {
                            r0 = ru2Var2.a;
                        }
                    }
                    ol2Var.l(r0);
                    if (c2) {
                        break loop0;
                    }
                    return p28Var;
                }
            }
        }
        return ol2Var;
    }

    public final Object await(x13 x13Var) {
        return h(x13Var);
    }

    @Override // h86
    public void cancel(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new i86(l(), null, this);
        }
        j(cancellationException);
    }

    @Override // k23
    public final Object fold(Object obj, q15 q15Var) {
        return q15Var.invoke(obj, this);
    }

    public void g(Object obj) {
        f(obj);
    }

    @Override // k23
    public final i23 get(j23 j23Var) {
        return t2f.a(this, j23Var);
    }

    @Override // h86
    public final CancellationException getCancellationException() {
        Object v = v();
        if (!(v instanceof o86)) {
            if (!(v instanceof v16)) {
                return v instanceof ru2 ? M(this, ((ru2) v).a) : new i86(getClass().getSimpleName().concat(" has completed normally"), null, this);
            }
            ff5.j(this, "Job is still new or active: ");
            return null;
        }
        Throwable c2 = ((o86) v).c();
        if (c2 == null) {
            ff5.j(this, "Job is still new or active: ");
            return null;
        }
        String concat = getClass().getSimpleName().concat(" is cancelling");
        CancellationException cancellationException = c2 instanceof CancellationException ? (CancellationException) c2 : null;
        return cancellationException == null ? new i86(concat, c2, this) : cancellationException;
    }

    @Override // h86
    public final tqa getChildren() {
        return new cra(new r86(null, this), (byte) 0);
    }

    public final Object getCompleted() {
        return q();
    }

    public final Throwable getCompletionExceptionOrNull() {
        Object v = v();
        if (v instanceof v16) {
            w5c.h("This job has not completed yet");
            return null;
        }
        ru2 ru2Var = v instanceof ru2 ? (ru2) v : null;
        if (ru2Var != null) {
            return ru2Var.a;
        }
        return null;
    }

    @Override // i23
    public final j23 getKey() {
        return nu7.b;
    }

    public final Object h(x13 x13Var) {
        Object v;
        do {
            v = v();
            if (!(v instanceof v16)) {
                if (v instanceof ru2) {
                    throw ((ru2) v).a;
                }
                return e3e.a(v);
            }
        } while (K(v) < 0);
        m86 m86Var = new m86(jef.a(x13Var), this);
        m86Var.s();
        m86Var.v(new ud1(qff.c(this, true, new aw9(m86Var)), (byte) 2));
        return m86Var.q();
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0035, code lost:
    
        if (r0 != e3e.b) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(Object obj) {
        v86 v86Var;
        e36 e36Var;
        Object obj2;
        Object obj3 = e3e.a;
        if (t()) {
            do {
                Object v = v();
                if (!(v instanceof v16) || ((v instanceof o86) && ((o86) v).e())) {
                    obj3 = e3e.a;
                    break;
                }
                obj3 = N(v, new ru2(o(obj), false));
            } while (obj3 == e3e.c);
        }
        if (obj3 == e3e.a) {
            Throwable th = null;
            loop1: while (true) {
                Object v2 = this.v();
                if (!(v2 instanceof o86)) {
                    if (!(v2 instanceof v16)) {
                        v86Var = this;
                        obj2 = e3e.d;
                        break;
                    }
                    if (th == null) {
                        th = this.o(obj);
                    }
                    v16 v16Var = (v16) v2;
                    if (v16Var.isActive()) {
                        o28 u = this.u(v16Var);
                        if (u == null) {
                            v86Var = this;
                        } else {
                            o86 o86Var = new o86(u, th);
                            while (true) {
                                Unsafe unsafe = ez.a;
                                long j = b;
                                v86Var = this;
                                if (unsafe.compareAndSwapObject(v86Var, j, v16Var, o86Var)) {
                                    v86Var.F(u, th);
                                    obj2 = e3e.a;
                                    break loop1;
                                }
                                if (unsafe.getObjectVolatile(v86Var, j) == v16Var) {
                                    this = v86Var;
                                }
                            }
                        }
                        this = v86Var;
                    } else {
                        v86Var = this;
                        obj2 = v86Var.N(v2, new ru2(th, false));
                        if (obj2 == e3e.a) {
                            ff5.j(v2, "Cannot happen in ");
                            return false;
                        }
                        if (obj2 != e3e.c) {
                            break;
                        }
                        this = v86Var;
                    }
                } else {
                    synchronized (v2) {
                        if (ez.a.getObjectVolatile((o86) v2, o86.b) == e3e.e) {
                            e36Var = e3e.d;
                        } else {
                            boolean d = ((o86) v2).d();
                            if (th == null) {
                                th = this.o(obj);
                            }
                            ((o86) v2).a(th);
                            Throwable c2 = d ? null : ((o86) v2).c();
                            if (c2 != null) {
                                this.F(((o86) v2).a, c2);
                            }
                            e36Var = e3e.a;
                        }
                    }
                    v86Var = this;
                    obj3 = e36Var;
                }
            }
            obj3 = obj2;
        } else {
            v86Var = this;
        }
        if (obj3 != e3e.a && obj3 != e3e.b) {
            if (obj3 == e3e.d) {
                return false;
            }
            v86Var.f(obj3);
            return true;
        }
        return true;
    }

    @Override // h86
    public final aw3 invokeOnCompletion(boolean z, boolean z2, c15 c15Var) {
        return z(z2, z ? new m66(c15Var) : new n66(c15Var));
    }

    @Override // h86
    public final boolean isActive() {
        Object v = v();
        return (v instanceof v16) && ((v16) v).isActive();
    }

    @Override // h86
    public final boolean isCancelled() {
        Object v = v();
        if (v instanceof ru2) {
            return true;
        }
        return (v instanceof o86) && ((o86) v).d();
    }

    public void j(CancellationException cancellationException) {
        i(cancellationException);
    }

    @Override // h86
    public final Object join(x13 x13Var) {
        Object v;
        nuc nucVar;
        do {
            v = v();
            boolean z = v instanceof v16;
            nucVar = nuc.a;
            if (!z) {
                qff.a(x13Var.getContext());
                return nucVar;
            }
        } while (K(v) < 0);
        zd1 zd1Var = new zd1(1, jef.a(x13Var));
        zd1Var.s();
        zd1Var.v(new ud1(qff.c(this, true, new bw9(zd1Var)), (byte) 2));
        Object q = zd1Var.q();
        t23 t23Var = t23.a;
        if (q != t23Var) {
            q = nucVar;
        }
        return q == t23Var ? q : nucVar;
    }

    public final boolean k(Throwable th) {
        if (A()) {
            return true;
        }
        boolean z = th instanceof CancellationException;
        nl2 nl2Var = (nl2) ez.a.getObjectVolatile(this, a);
        return (nl2Var == null || nl2Var == p28.a) ? z : nl2Var.a(th) || z;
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

    @Override // k23
    public final k23 minusKey(j23 j23Var) {
        return t2f.b(this, j23Var);
    }

    public final void n(v16 v16Var, Object obj) {
        Unsafe unsafe = ez.a;
        long j = a;
        nl2 nl2Var = (nl2) unsafe.getObjectVolatile(this, j);
        if (nl2Var != null) {
            nl2Var.dispose();
            unsafe.putObjectVolatile(this, j, p28.a);
        }
        su2 su2Var = null;
        ru2 ru2Var = obj instanceof ru2 ? (ru2) obj : null;
        Throwable th = ru2Var != null ? ru2Var.a : null;
        if (v16Var instanceof l86) {
            try {
                ((l86) v16Var).l(th);
                return;
            } catch (Throwable th2) {
                x(new su2("Exception in completion handler " + v16Var + " for " + this, th2));
                return;
            }
        }
        o28 b2 = v16Var.b();
        if (b2 != null) {
            b2.c(new mk6(1), 1);
            Object f = b2.f();
            f.getClass();
            for (fr6 fr6Var = (fr6) f; !fr6Var.equals(b2); fr6Var = fr6Var.g()) {
                if (fr6Var instanceof l86) {
                    try {
                        ((l86) fr6Var).l(th);
                    } catch (Throwable th3) {
                        if (su2Var != null) {
                            i9f.a(su2Var, th3);
                        } else {
                            su2Var = new su2("Exception in completion handler " + fr6Var + " for " + this, th3);
                        }
                    }
                }
            }
            if (su2Var != null) {
                x(su2Var);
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
        v86 v86Var = (v86) obj;
        Object v = v86Var.v();
        if (v instanceof o86) {
            cancellationException = ((o86) v).c();
        } else if (v instanceof ru2) {
            cancellationException = ((ru2) v).a;
        } else {
            if (v instanceof v16) {
                ff5.j(v, "Cannot be cancelling child in this state: ");
                return null;
            }
            cancellationException = null;
        }
        CancellationException cancellationException2 = cancellationException instanceof CancellationException ? cancellationException : null;
        return cancellationException2 == null ? new i86("Parent job is ".concat(L(v)), cancellationException, v86Var) : cancellationException2;
    }

    public final Object p(o86 o86Var, Object obj) {
        o86 o86Var2;
        Throwable th;
        Throwable r;
        v86 v86Var;
        o86 o86Var3;
        ru2 ru2Var = obj instanceof ru2 ? (ru2) obj : null;
        Throwable th2 = ru2Var != null ? ru2Var.a : null;
        synchronized (o86Var) {
            try {
                o86Var.d();
                ArrayList f = o86Var.f(th2);
                r = r(o86Var, f);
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
                                    i9f.a(r, th3);
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        o86Var2 = o86Var;
                        throw th;
                    }
                }
            } catch (Throwable th5) {
                o86Var2 = o86Var;
                th = th5;
            }
        }
        if (r != null && r != th2) {
            obj = new ru2(r, false);
        }
        if (r != null && (k(r) || w(r))) {
            obj.getClass();
            ez.a.compareAndSwapInt((ru2) obj, ru2.b, 0, 1);
        }
        G(obj);
        Object w16Var = obj instanceof v16 ? new w16((v16) obj) : obj;
        while (true) {
            Unsafe unsafe = ez.a;
            long j = b;
            v86Var = this;
            o86Var3 = o86Var;
            if (unsafe.compareAndSwapObject(v86Var, j, o86Var3, w16Var) || unsafe.getObjectVolatile(v86Var, j) != o86Var3) {
                break;
            }
            this = v86Var;
            o86Var = o86Var3;
        }
        v86Var.n(o86Var3, obj);
        return obj;
    }

    @Override // k23
    public final k23 plus(k23 k23Var) {
        return t2f.c(this, k23Var);
    }

    public final Object q() {
        Object v = v();
        if (v instanceof v16) {
            w5c.h("This job has not completed yet");
            return null;
        }
        if (v instanceof ru2) {
            throw ((ru2) v).a;
        }
        return e3e.a(v);
    }

    public final Throwable r(o86 o86Var, ArrayList arrayList) {
        Object obj;
        Object obj2 = null;
        if (arrayList.isEmpty()) {
            if (o86Var.d()) {
                return new i86(l(), null, this);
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
        if (th2 instanceof mdc) {
            int size2 = arrayList.size();
            while (true) {
                if (i >= size2) {
                    break;
                }
                Object obj3 = arrayList.get(i);
                i++;
                Throwable th3 = (Throwable) obj3;
                if (th3 != th2 && (th3 instanceof mdc)) {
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

    @Override // h86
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
        return this instanceof ou2;
    }

    public final String toString() {
        return (D() + '{' + L(v()) + '}') + '@' + qe3.a(this);
    }

    public final o28 u(v16 v16Var) {
        o28 b2 = v16Var.b();
        if (b2 != null) {
            return b2;
        }
        if (v16Var instanceof r94) {
            return new o28();
        }
        if (v16Var instanceof l86) {
            J((l86) v16Var);
            return null;
        }
        ff5.j(v16Var, "State should have list: ");
        return null;
    }

    public final Object v() {
        return ez.a.getObjectVolatile(this, b);
    }

    public boolean w(Throwable th) {
        return false;
    }

    public final void y(h86 h86Var) {
        long j = a;
        p28 p28Var = p28.a;
        if (h86Var == null) {
            ez.a.putObjectVolatile(this, j, p28Var);
            return;
        }
        h86Var.start();
        nl2 attachChild = h86Var.attachChild(this);
        Unsafe unsafe = ez.a;
        unsafe.putObjectVolatile(this, j, attachChild);
        if (v() instanceof v16) {
            return;
        }
        attachChild.dispose();
        unsafe.putObjectVolatile(this, j, p28Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x006d, code lost:
    
        return r5;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final aw3 z(boolean z, l86 l86Var) {
        v86 v86Var;
        l86 l86Var2;
        p28 p28Var;
        boolean c2;
        l86Var.d = this;
        loop0: while (true) {
            Object v = this.v();
            if (v instanceof r94) {
                r94 r94Var = (r94) v;
                if (r94Var.a) {
                    while (true) {
                        Unsafe unsafe = ez.a;
                        long j = b;
                        v86Var = this;
                        l86Var2 = l86Var;
                        if (unsafe.compareAndSwapObject(v86Var, j, v, l86Var2)) {
                            break loop0;
                        }
                        if (unsafe.getObjectVolatile(v86Var, j) == v) {
                            this = v86Var;
                            l86Var = l86Var2;
                        }
                    }
                } else {
                    v86Var = this;
                    l86Var2 = l86Var;
                    v86Var.I(r94Var);
                }
                this = v86Var;
                l86Var = l86Var2;
            } else {
                v86Var = this;
                l86Var2 = l86Var;
                boolean z2 = v instanceof v16;
                p28Var = p28.a;
                if (z2) {
                    v16 v16Var = (v16) v;
                    o28 b2 = v16Var.b();
                    if (b2 == null) {
                        v86Var.J((l86) v);
                    } else {
                        if (l86Var2.k()) {
                            o86 o86Var = v16Var instanceof o86 ? (o86) v16Var : null;
                            Throwable c3 = o86Var != null ? o86Var.c() : null;
                            if (c3 == null) {
                                c2 = b2.c(l86Var2, 5);
                            } else if (z) {
                                l86Var2.l(c3);
                                return p28Var;
                            }
                        } else {
                            c2 = b2.c(l86Var2, 1);
                        }
                        if (c2) {
                            break;
                        }
                    }
                    this = v86Var;
                    l86Var = l86Var2;
                } else if (z) {
                    Object v2 = v86Var.v();
                    ru2 ru2Var = v2 instanceof ru2 ? (ru2) v2 : null;
                    l86Var2.l(ru2Var != null ? ru2Var.a : null);
                }
            }
        }
        return p28Var;
    }

    @Override // h86
    public final aw3 invokeOnCompletion(c15 c15Var) {
        return z(true, new n66(c15Var));
    }

    public final void H() {
    }

    public void G(Object obj) {
    }

    public void f(Object obj) {
    }

    public void x(su2 su2Var) {
        throw su2Var;
    }
}
