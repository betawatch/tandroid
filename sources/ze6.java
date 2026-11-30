// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class ze6 {
    public static final /* synthetic */ long a;
    public static final /* synthetic */ long b;
    public static final /* synthetic */ long c;
    private volatile /* synthetic */ Object _next$volatile = this;
    private volatile /* synthetic */ Object _prev$volatile = this;
    private volatile /* synthetic */ Object _removedRef$volatile;

    static {
        Unsafe unsafe = ex.a;
        a = unsafe.objectFieldOffset(ze6.class.getDeclaredField("_next$volatile"));
        b = unsafe.objectFieldOffset(ze6.class.getDeclaredField("_prev$volatile"));
        c = unsafe.objectFieldOffset(ze6.class.getDeclaredField("_removedRef$volatile"));
    }

    public final boolean c(ze6 ze6Var, int i) {
        ze6 ze6Var2;
        ze6 ze6Var3;
        while (true) {
            ze6 h = this.h();
            if (h instanceof j86) {
                return (((j86) h).d & i) == 0 && h.c(ze6Var, i);
            }
            Unsafe unsafe = ex.a;
            unsafe.putObjectVolatile(ze6Var, b, h);
            long j = a;
            unsafe.putObjectVolatile(ze6Var, j, this);
            while (true) {
                Unsafe unsafe2 = ex.a;
                ze6Var2 = this;
                ze6Var3 = ze6Var;
                if (unsafe2.compareAndSwapObject(h, a, ze6Var2, ze6Var3)) {
                    ze6Var3.e(ze6Var2);
                    return true;
                }
                if (unsafe2.getObjectVolatile(h, j) != ze6Var2) {
                    break;
                }
                this = ze6Var2;
                ze6Var = ze6Var3;
            }
            this = ze6Var2;
            ze6Var = ze6Var3;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x0029, code lost:
    
        return r8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ze6 d() {
        ze6 ze6Var;
        Unsafe unsafe;
        loop0: while (true) {
            Unsafe unsafe2 = ex.a;
            long j = b;
            ze6 ze6Var2 = (ze6) unsafe2.getObjectVolatile(this, j);
            ze6 ze6Var3 = null;
            ze6 ze6Var4 = ze6Var2;
            while (ze6Var4 != null) {
                Unsafe unsafe3 = ex.a;
                long j2 = a;
                Object objectVolatile = unsafe3.getObjectVolatile(ze6Var4, j2);
                if (objectVolatile != this) {
                    ze6 ze6Var5 = ze6Var2;
                    ze6Var = this;
                    if (ze6Var.i()) {
                        return null;
                    }
                    if (!(objectVolatile instanceof nc9)) {
                        objectVolatile.getClass();
                        ze6Var3 = ze6Var4;
                        ze6Var4 = (ze6) objectVolatile;
                    } else if (ze6Var3 != null) {
                        ze6 ze6Var6 = ((nc9) objectVolatile).a;
                        do {
                            ze6 ze6Var7 = ze6Var4;
                            unsafe = ex.a;
                            boolean compareAndSwapObject = unsafe.compareAndSwapObject(ze6Var3, a, ze6Var7, ze6Var6);
                            ze6Var4 = ze6Var7;
                            if (compareAndSwapObject) {
                                this = ze6Var;
                                ze6Var4 = ze6Var3;
                                ze6Var2 = ze6Var5;
                                ze6Var3 = null;
                            }
                        } while (unsafe.getObjectVolatile(ze6Var3, j2) == ze6Var4);
                    } else {
                        if (ze6Var4 == null) {
                            wtb.o();
                            return null;
                        }
                        ze6Var4 = (ze6) unsafe3.getObjectVolatile(ze6Var4, j);
                    }
                    this = ze6Var;
                    ze6Var2 = ze6Var5;
                } else {
                    if (ze6Var2 == ze6Var4) {
                        break;
                    }
                    while (true) {
                        Unsafe unsafe4 = ex.a;
                        ze6 ze6Var8 = this;
                        boolean compareAndSwapObject2 = unsafe4.compareAndSwapObject(ze6Var8, b, ze6Var2, ze6Var4);
                        ze6 ze6Var9 = ze6Var2;
                        ze6Var = ze6Var8;
                        if (compareAndSwapObject2) {
                            break loop0;
                        }
                        if (unsafe4.getObjectVolatile(ze6Var, j) == ze6Var9) {
                            this = ze6Var;
                            ze6Var2 = ze6Var9;
                        }
                    }
                }
                this = ze6Var;
            }
            wtb.o();
            return null;
        }
    }

    public final void e(ze6 ze6Var) {
        ze6 ze6Var2;
        while (true) {
            Unsafe unsafe = ex.a;
            long j = b;
            ze6 ze6Var3 = (ze6) unsafe.getObjectVolatile(ze6Var, j);
            if (this.f() != ze6Var) {
                return;
            }
            while (true) {
                Unsafe unsafe2 = ex.a;
                ze6Var2 = this;
                ze6 ze6Var4 = ze6Var;
                if (unsafe2.compareAndSwapObject(ze6Var4, b, ze6Var3, ze6Var2)) {
                    if (ze6Var2.i()) {
                        ze6Var4.d();
                        return;
                    }
                    return;
                } else {
                    ze6Var = ze6Var4;
                    if (unsafe2.getObjectVolatile(ze6Var4, j) != ze6Var3) {
                        break;
                    } else {
                        this = ze6Var2;
                    }
                }
            }
            this = ze6Var2;
        }
    }

    public final Object f() {
        return ex.a.getObjectVolatile(this, a);
    }

    public final ze6 g() {
        Object f = f();
        nc9 nc9Var = f instanceof nc9 ? (nc9) f : null;
        if (nc9Var != null) {
            return nc9Var.a;
        }
        f.getClass();
        return (ze6) f;
    }

    public final ze6 h() {
        ze6 d = d();
        if (d != null) {
            return d;
        }
        Unsafe unsafe = ex.a;
        long j = b;
        Object objectVolatile = unsafe.getObjectVolatile(this, j);
        while (true) {
            ze6 ze6Var = (ze6) objectVolatile;
            if (!ze6Var.i()) {
                return ze6Var;
            }
            objectVolatile = ex.a.getObjectVolatile(ze6Var, j);
        }
    }

    public boolean i() {
        return f() instanceof nc9;
    }

    public String toString() {
        return new ye6(this, u93.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", 1) + '@' + u93.a(this);
    }
}
