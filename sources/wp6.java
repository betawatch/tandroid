// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class wp6 {
    public static final /* synthetic */ long a;
    public static final /* synthetic */ long b;
    public static final /* synthetic */ long c;
    private volatile /* synthetic */ Object _next$volatile = this;
    private volatile /* synthetic */ Object _prev$volatile = this;
    private volatile /* synthetic */ Object _removedRef$volatile;

    static {
        Unsafe unsafe = ey.a;
        a = unsafe.objectFieldOffset(wp6.class.getDeclaredField("_next$volatile"));
        b = unsafe.objectFieldOffset(wp6.class.getDeclaredField("_prev$volatile"));
        c = unsafe.objectFieldOffset(wp6.class.getDeclaredField("_removedRef$volatile"));
    }

    public final boolean c(wp6 wp6Var, int i) {
        wp6 wp6Var2;
        wp6 wp6Var3;
        while (true) {
            wp6 h = this.h();
            if (h instanceof dj6) {
                return (((dj6) h).d & i) == 0 && h.c(wp6Var, i);
            }
            Unsafe unsafe = ey.a;
            unsafe.putObjectVolatile(wp6Var, b, h);
            long j = a;
            unsafe.putObjectVolatile(wp6Var, j, this);
            while (true) {
                Unsafe unsafe2 = ey.a;
                wp6Var2 = this;
                wp6Var3 = wp6Var;
                if (unsafe2.compareAndSwapObject(h, a, wp6Var2, wp6Var3)) {
                    wp6Var3.e(wp6Var2);
                    return true;
                }
                if (unsafe2.getObjectVolatile(h, j) != wp6Var2) {
                    break;
                }
                this = wp6Var2;
                wp6Var = wp6Var3;
            }
            this = wp6Var2;
            wp6Var = wp6Var3;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x0029, code lost:
    
        return r8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final wp6 d() {
        wp6 wp6Var;
        Unsafe unsafe;
        loop0: while (true) {
            Unsafe unsafe2 = ey.a;
            long j = b;
            wp6 wp6Var2 = (wp6) unsafe2.getObjectVolatile(this, j);
            wp6 wp6Var3 = null;
            wp6 wp6Var4 = wp6Var2;
            while (wp6Var4 != null) {
                Unsafe unsafe3 = ey.a;
                long j2 = a;
                Object objectVolatile = unsafe3.getObjectVolatile(wp6Var4, j2);
                if (objectVolatile != this) {
                    wp6 wp6Var5 = wp6Var2;
                    wp6Var = this;
                    if (wp6Var.i()) {
                        return null;
                    }
                    if (!(objectVolatile instanceof dq9)) {
                        objectVolatile.getClass();
                        wp6Var3 = wp6Var4;
                        wp6Var4 = (wp6) objectVolatile;
                    } else if (wp6Var3 != null) {
                        wp6 wp6Var6 = ((dq9) objectVolatile).a;
                        do {
                            wp6 wp6Var7 = wp6Var4;
                            unsafe = ey.a;
                            boolean compareAndSwapObject = unsafe.compareAndSwapObject(wp6Var3, a, wp6Var7, wp6Var6);
                            wp6Var4 = wp6Var7;
                            if (compareAndSwapObject) {
                                this = wp6Var;
                                wp6Var4 = wp6Var3;
                                wp6Var2 = wp6Var5;
                                wp6Var3 = null;
                            }
                        } while (unsafe.getObjectVolatile(wp6Var3, j2) == wp6Var4);
                    } else {
                        if (wp6Var4 == null) {
                            nhc.g();
                            return null;
                        }
                        wp6Var4 = (wp6) unsafe3.getObjectVolatile(wp6Var4, j);
                    }
                    this = wp6Var;
                    wp6Var2 = wp6Var5;
                } else {
                    if (wp6Var2 == wp6Var4) {
                        break;
                    }
                    while (true) {
                        Unsafe unsafe4 = ey.a;
                        wp6 wp6Var8 = this;
                        boolean compareAndSwapObject2 = unsafe4.compareAndSwapObject(wp6Var8, b, wp6Var2, wp6Var4);
                        wp6 wp6Var9 = wp6Var2;
                        wp6Var = wp6Var8;
                        if (compareAndSwapObject2) {
                            break loop0;
                        }
                        if (unsafe4.getObjectVolatile(wp6Var, j) == wp6Var9) {
                            this = wp6Var;
                            wp6Var2 = wp6Var9;
                        }
                    }
                }
                this = wp6Var;
            }
            nhc.g();
            return null;
        }
    }

    public final void e(wp6 wp6Var) {
        wp6 wp6Var2;
        while (true) {
            Unsafe unsafe = ey.a;
            long j = b;
            wp6 wp6Var3 = (wp6) unsafe.getObjectVolatile(wp6Var, j);
            if (this.f() != wp6Var) {
                return;
            }
            while (true) {
                Unsafe unsafe2 = ey.a;
                wp6Var2 = this;
                wp6 wp6Var4 = wp6Var;
                if (unsafe2.compareAndSwapObject(wp6Var4, b, wp6Var3, wp6Var2)) {
                    if (wp6Var2.i()) {
                        wp6Var4.d();
                        return;
                    }
                    return;
                } else {
                    wp6Var = wp6Var4;
                    if (unsafe2.getObjectVolatile(wp6Var4, j) != wp6Var3) {
                        break;
                    } else {
                        this = wp6Var2;
                    }
                }
            }
            this = wp6Var2;
        }
    }

    public final Object f() {
        return ey.a.getObjectVolatile(this, a);
    }

    public final wp6 g() {
        Object f = f();
        dq9 dq9Var = f instanceof dq9 ? (dq9) f : null;
        if (dq9Var != null) {
            return dq9Var.a;
        }
        f.getClass();
        return (wp6) f;
    }

    public final wp6 h() {
        wp6 d = d();
        if (d != null) {
            return d;
        }
        Unsafe unsafe = ey.a;
        long j = b;
        Object objectVolatile = unsafe.getObjectVolatile(this, j);
        while (true) {
            wp6 wp6Var = (wp6) objectVolatile;
            if (!wp6Var.i()) {
                return wp6Var;
            }
            objectVolatile = ey.a.getObjectVolatile(wp6Var, j);
        }
    }

    public boolean i() {
        return f() instanceof dq9;
    }

    public String toString() {
        return new vp6(this, md3.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", 1) + '@' + md3.a(this);
    }
}
