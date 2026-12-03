// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public abstract class xh6 {
    public static final /* synthetic */ long a;
    public static final /* synthetic */ long b;
    public static final /* synthetic */ long c;
    private volatile /* synthetic */ Object _next$volatile = this;
    private volatile /* synthetic */ Object _prev$volatile = this;
    private volatile /* synthetic */ Object _removedRef$volatile;

    static {
        Unsafe unsafe = rx.a;
        a = unsafe.objectFieldOffset(xh6.class.getDeclaredField("_next$volatile"));
        b = unsafe.objectFieldOffset(xh6.class.getDeclaredField("_prev$volatile"));
        c = unsafe.objectFieldOffset(xh6.class.getDeclaredField("_removedRef$volatile"));
    }

    public final boolean c(xh6 xh6Var, int i) {
        xh6 xh6Var2;
        xh6 xh6Var3;
        while (true) {
            xh6 h = this.h();
            if (h instanceof fb6) {
                return (((fb6) h).d & i) == 0 && h.c(xh6Var, i);
            }
            Unsafe unsafe = rx.a;
            unsafe.putObjectVolatile(xh6Var, b, h);
            long j = a;
            unsafe.putObjectVolatile(xh6Var, j, this);
            while (true) {
                Unsafe unsafe2 = rx.a;
                xh6Var2 = this;
                xh6Var3 = xh6Var;
                if (unsafe2.compareAndSwapObject(h, a, xh6Var2, xh6Var3)) {
                    xh6Var3.e(xh6Var2);
                    return true;
                }
                if (unsafe2.getObjectVolatile(h, j) != xh6Var2) {
                    break;
                }
                this = xh6Var2;
                xh6Var = xh6Var3;
            }
            this = xh6Var2;
            xh6Var = xh6Var3;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x0029, code lost:
    
        return r8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final xh6 d() {
        xh6 xh6Var;
        Unsafe unsafe;
        loop0: while (true) {
            Unsafe unsafe2 = rx.a;
            long j = b;
            xh6 xh6Var2 = (xh6) unsafe2.getObjectVolatile(this, j);
            xh6 xh6Var3 = null;
            xh6 xh6Var4 = xh6Var2;
            while (xh6Var4 != null) {
                Unsafe unsafe3 = rx.a;
                long j2 = a;
                Object objectVolatile = unsafe3.getObjectVolatile(xh6Var4, j2);
                if (objectVolatile != this) {
                    xh6 xh6Var5 = xh6Var2;
                    xh6Var = this;
                    if (xh6Var.i()) {
                        return null;
                    }
                    if (!(objectVolatile instanceof pf9)) {
                        objectVolatile.getClass();
                        xh6Var3 = xh6Var4;
                        xh6Var4 = (xh6) objectVolatile;
                    } else if (xh6Var3 != null) {
                        xh6 xh6Var6 = ((pf9) objectVolatile).a;
                        do {
                            xh6 xh6Var7 = xh6Var4;
                            unsafe = rx.a;
                            boolean compareAndSwapObject = unsafe.compareAndSwapObject(xh6Var3, a, xh6Var7, xh6Var6);
                            xh6Var4 = xh6Var7;
                            if (compareAndSwapObject) {
                                this = xh6Var;
                                xh6Var4 = xh6Var3;
                                xh6Var2 = xh6Var5;
                                xh6Var3 = null;
                            }
                        } while (unsafe.getObjectVolatile(xh6Var3, j2) == xh6Var4);
                    } else {
                        if (xh6Var4 == null) {
                            rkc.c();
                            return null;
                        }
                        xh6Var4 = (xh6) unsafe3.getObjectVolatile(xh6Var4, j);
                    }
                    this = xh6Var;
                    xh6Var2 = xh6Var5;
                } else {
                    if (xh6Var2 == xh6Var4) {
                        break;
                    }
                    while (true) {
                        Unsafe unsafe4 = rx.a;
                        xh6 xh6Var8 = this;
                        boolean compareAndSwapObject2 = unsafe4.compareAndSwapObject(xh6Var8, b, xh6Var2, xh6Var4);
                        xh6 xh6Var9 = xh6Var2;
                        xh6Var = xh6Var8;
                        if (compareAndSwapObject2) {
                            break loop0;
                        }
                        if (unsafe4.getObjectVolatile(xh6Var, j) == xh6Var9) {
                            this = xh6Var;
                            xh6Var2 = xh6Var9;
                        }
                    }
                }
                this = xh6Var;
            }
            rkc.c();
            return null;
        }
    }

    public final void e(xh6 xh6Var) {
        xh6 xh6Var2;
        while (true) {
            Unsafe unsafe = rx.a;
            long j = b;
            xh6 xh6Var3 = (xh6) unsafe.getObjectVolatile(xh6Var, j);
            if (this.f() != xh6Var) {
                return;
            }
            while (true) {
                Unsafe unsafe2 = rx.a;
                xh6Var2 = this;
                xh6 xh6Var4 = xh6Var;
                if (unsafe2.compareAndSwapObject(xh6Var4, b, xh6Var3, xh6Var2)) {
                    if (xh6Var2.i()) {
                        xh6Var4.d();
                        return;
                    }
                    return;
                } else {
                    xh6Var = xh6Var4;
                    if (unsafe2.getObjectVolatile(xh6Var4, j) != xh6Var3) {
                        break;
                    } else {
                        this = xh6Var2;
                    }
                }
            }
            this = xh6Var2;
        }
    }

    public final Object f() {
        return rx.a.getObjectVolatile(this, a);
    }

    public final xh6 g() {
        Object f = f();
        pf9 pf9Var = f instanceof pf9 ? (pf9) f : null;
        if (pf9Var != null) {
            return pf9Var.a;
        }
        f.getClass();
        return (xh6) f;
    }

    public final xh6 h() {
        xh6 d = d();
        if (d != null) {
            return d;
        }
        Unsafe unsafe = rx.a;
        long j = b;
        Object objectVolatile = unsafe.getObjectVolatile(this, j);
        while (true) {
            xh6 xh6Var = (xh6) objectVolatile;
            if (!xh6Var.i()) {
                return xh6Var;
            }
            objectVolatile = rx.a.getObjectVolatile(xh6Var, j);
        }
    }

    public boolean i() {
        return f() instanceof pf9;
    }

    public String toString() {
        return new wh6(this, lb3.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", 1) + '@' + lb3.a(this);
    }
}
