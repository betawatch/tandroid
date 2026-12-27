// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class yq6 {
    public static final /* synthetic */ long a;
    public static final /* synthetic */ long b;
    public static final /* synthetic */ long c;
    private volatile /* synthetic */ Object _next$volatile = this;
    private volatile /* synthetic */ Object _prev$volatile = this;
    private volatile /* synthetic */ Object _removedRef$volatile;

    static {
        Unsafe unsafe = cz.a;
        a = unsafe.objectFieldOffset(yq6.class.getDeclaredField("_next$volatile"));
        b = unsafe.objectFieldOffset(yq6.class.getDeclaredField("_prev$volatile"));
        c = unsafe.objectFieldOffset(yq6.class.getDeclaredField("_removedRef$volatile"));
    }

    public final boolean c(yq6 yq6Var, int i) {
        yq6 yq6Var2;
        yq6 yq6Var3;
        while (true) {
            yq6 h = this.h();
            if (h instanceof gk6) {
                return (((gk6) h).d & i) == 0 && h.c(yq6Var, i);
            }
            Unsafe unsafe = cz.a;
            unsafe.putObjectVolatile(yq6Var, b, h);
            long j = a;
            unsafe.putObjectVolatile(yq6Var, j, this);
            while (true) {
                Unsafe unsafe2 = cz.a;
                yq6Var2 = this;
                yq6Var3 = yq6Var;
                if (unsafe2.compareAndSwapObject(h, a, yq6Var2, yq6Var3)) {
                    yq6Var3.e(yq6Var2);
                    return true;
                }
                if (unsafe2.getObjectVolatile(h, j) != yq6Var2) {
                    break;
                }
                this = yq6Var2;
                yq6Var = yq6Var3;
            }
            this = yq6Var2;
            yq6Var = yq6Var3;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x0029, code lost:
    
        return r8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final yq6 d() {
        yq6 yq6Var;
        Unsafe unsafe;
        loop0: while (true) {
            Unsafe unsafe2 = cz.a;
            long j = b;
            yq6 yq6Var2 = (yq6) unsafe2.getObjectVolatile(this, j);
            yq6 yq6Var3 = null;
            yq6 yq6Var4 = yq6Var2;
            while (yq6Var4 != null) {
                Unsafe unsafe3 = cz.a;
                long j2 = a;
                Object objectVolatile = unsafe3.getObjectVolatile(yq6Var4, j2);
                if (objectVolatile != this) {
                    yq6 yq6Var5 = yq6Var2;
                    yq6Var = this;
                    if (yq6Var.i()) {
                        return null;
                    }
                    if (!(objectVolatile instanceof pr9)) {
                        objectVolatile.getClass();
                        yq6Var3 = yq6Var4;
                        yq6Var4 = (yq6) objectVolatile;
                    } else if (yq6Var3 != null) {
                        yq6 yq6Var6 = ((pr9) objectVolatile).a;
                        do {
                            yq6 yq6Var7 = yq6Var4;
                            unsafe = cz.a;
                            boolean compareAndSwapObject = unsafe.compareAndSwapObject(yq6Var3, a, yq6Var7, yq6Var6);
                            yq6Var4 = yq6Var7;
                            if (compareAndSwapObject) {
                                this = yq6Var;
                                yq6Var4 = yq6Var3;
                                yq6Var2 = yq6Var5;
                                yq6Var3 = null;
                            }
                        } while (unsafe.getObjectVolatile(yq6Var3, j2) == yq6Var4);
                    } else {
                        if (yq6Var4 == null) {
                            zwd.f();
                            return null;
                        }
                        yq6Var4 = (yq6) unsafe3.getObjectVolatile(yq6Var4, j);
                    }
                    this = yq6Var;
                    yq6Var2 = yq6Var5;
                } else {
                    if (yq6Var2 == yq6Var4) {
                        break;
                    }
                    while (true) {
                        Unsafe unsafe4 = cz.a;
                        yq6 yq6Var8 = this;
                        boolean compareAndSwapObject2 = unsafe4.compareAndSwapObject(yq6Var8, b, yq6Var2, yq6Var4);
                        yq6 yq6Var9 = yq6Var2;
                        yq6Var = yq6Var8;
                        if (compareAndSwapObject2) {
                            break loop0;
                        }
                        if (unsafe4.getObjectVolatile(yq6Var, j) == yq6Var9) {
                            this = yq6Var;
                            yq6Var2 = yq6Var9;
                        }
                    }
                }
                this = yq6Var;
            }
            zwd.f();
            return null;
        }
    }

    public final void e(yq6 yq6Var) {
        yq6 yq6Var2;
        while (true) {
            Unsafe unsafe = cz.a;
            long j = b;
            yq6 yq6Var3 = (yq6) unsafe.getObjectVolatile(yq6Var, j);
            if (this.f() != yq6Var) {
                return;
            }
            while (true) {
                Unsafe unsafe2 = cz.a;
                yq6Var2 = this;
                yq6 yq6Var4 = yq6Var;
                if (unsafe2.compareAndSwapObject(yq6Var4, b, yq6Var3, yq6Var2)) {
                    if (yq6Var2.i()) {
                        yq6Var4.d();
                        return;
                    }
                    return;
                } else {
                    yq6Var = yq6Var4;
                    if (unsafe2.getObjectVolatile(yq6Var4, j) != yq6Var3) {
                        break;
                    } else {
                        this = yq6Var2;
                    }
                }
            }
            this = yq6Var2;
        }
    }

    public final Object f() {
        return cz.a.getObjectVolatile(this, a);
    }

    public final yq6 g() {
        Object f = f();
        pr9 pr9Var = f instanceof pr9 ? (pr9) f : null;
        if (pr9Var != null) {
            return pr9Var.a;
        }
        f.getClass();
        return (yq6) f;
    }

    public final yq6 h() {
        yq6 d = d();
        if (d != null) {
            return d;
        }
        Unsafe unsafe = cz.a;
        long j = b;
        Object objectVolatile = unsafe.getObjectVolatile(this, j);
        while (true) {
            yq6 yq6Var = (yq6) objectVolatile;
            if (!yq6Var.i()) {
                return yq6Var;
            }
            objectVolatile = cz.a.getObjectVolatile(yq6Var, j);
        }
    }

    public boolean i() {
        return f() instanceof pr9;
    }

    public String toString() {
        return new xq6(this, ie3.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", 1) + '@' + ie3.a(this);
    }
}
