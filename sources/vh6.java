// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class vh6 {
    public static final /* synthetic */ long a;
    public static final /* synthetic */ long b;
    public static final /* synthetic */ long c;
    private volatile /* synthetic */ Object _next$volatile = this;
    private volatile /* synthetic */ Object _prev$volatile = this;
    private volatile /* synthetic */ Object _removedRef$volatile;

    static {
        Unsafe unsafe = qx.a;
        a = unsafe.objectFieldOffset(vh6.class.getDeclaredField("_next$volatile"));
        b = unsafe.objectFieldOffset(vh6.class.getDeclaredField("_prev$volatile"));
        c = unsafe.objectFieldOffset(vh6.class.getDeclaredField("_removedRef$volatile"));
    }

    public final boolean c(vh6 vh6Var, int i) {
        vh6 vh6Var2;
        vh6 vh6Var3;
        while (true) {
            vh6 h = this.h();
            if (h instanceof db6) {
                return (((db6) h).d & i) == 0 && h.c(vh6Var, i);
            }
            Unsafe unsafe = qx.a;
            unsafe.putObjectVolatile(vh6Var, b, h);
            long j = a;
            unsafe.putObjectVolatile(vh6Var, j, this);
            while (true) {
                Unsafe unsafe2 = qx.a;
                vh6Var2 = this;
                vh6Var3 = vh6Var;
                if (unsafe2.compareAndSwapObject(h, a, vh6Var2, vh6Var3)) {
                    vh6Var3.e(vh6Var2);
                    return true;
                }
                if (unsafe2.getObjectVolatile(h, j) != vh6Var2) {
                    break;
                }
                this = vh6Var2;
                vh6Var = vh6Var3;
            }
            this = vh6Var2;
            vh6Var = vh6Var3;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x0029, code lost:
    
        return r8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final vh6 d() {
        vh6 vh6Var;
        Unsafe unsafe;
        loop0: while (true) {
            Unsafe unsafe2 = qx.a;
            long j = b;
            vh6 vh6Var2 = (vh6) unsafe2.getObjectVolatile(this, j);
            vh6 vh6Var3 = null;
            vh6 vh6Var4 = vh6Var2;
            while (vh6Var4 != null) {
                Unsafe unsafe3 = qx.a;
                long j2 = a;
                Object objectVolatile = unsafe3.getObjectVolatile(vh6Var4, j2);
                if (objectVolatile != this) {
                    vh6 vh6Var5 = vh6Var2;
                    vh6Var = this;
                    if (vh6Var.i()) {
                        return null;
                    }
                    if (!(objectVolatile instanceof of9)) {
                        objectVolatile.getClass();
                        vh6Var3 = vh6Var4;
                        vh6Var4 = (vh6) objectVolatile;
                    } else if (vh6Var3 != null) {
                        vh6 vh6Var6 = ((of9) objectVolatile).a;
                        do {
                            vh6 vh6Var7 = vh6Var4;
                            unsafe = qx.a;
                            boolean compareAndSwapObject = unsafe.compareAndSwapObject(vh6Var3, a, vh6Var7, vh6Var6);
                            vh6Var4 = vh6Var7;
                            if (compareAndSwapObject) {
                                this = vh6Var;
                                vh6Var4 = vh6Var3;
                                vh6Var2 = vh6Var5;
                                vh6Var3 = null;
                            }
                        } while (unsafe.getObjectVolatile(vh6Var3, j2) == vh6Var4);
                    } else {
                        if (vh6Var4 == null) {
                            qkc.c();
                            return null;
                        }
                        vh6Var4 = (vh6) unsafe3.getObjectVolatile(vh6Var4, j);
                    }
                    this = vh6Var;
                    vh6Var2 = vh6Var5;
                } else {
                    if (vh6Var2 == vh6Var4) {
                        break;
                    }
                    while (true) {
                        Unsafe unsafe4 = qx.a;
                        vh6 vh6Var8 = this;
                        boolean compareAndSwapObject2 = unsafe4.compareAndSwapObject(vh6Var8, b, vh6Var2, vh6Var4);
                        vh6 vh6Var9 = vh6Var2;
                        vh6Var = vh6Var8;
                        if (compareAndSwapObject2) {
                            break loop0;
                        }
                        if (unsafe4.getObjectVolatile(vh6Var, j) == vh6Var9) {
                            this = vh6Var;
                            vh6Var2 = vh6Var9;
                        }
                    }
                }
                this = vh6Var;
            }
            qkc.c();
            return null;
        }
    }

    public final void e(vh6 vh6Var) {
        vh6 vh6Var2;
        while (true) {
            Unsafe unsafe = qx.a;
            long j = b;
            vh6 vh6Var3 = (vh6) unsafe.getObjectVolatile(vh6Var, j);
            if (this.f() != vh6Var) {
                return;
            }
            while (true) {
                Unsafe unsafe2 = qx.a;
                vh6Var2 = this;
                vh6 vh6Var4 = vh6Var;
                if (unsafe2.compareAndSwapObject(vh6Var4, b, vh6Var3, vh6Var2)) {
                    if (vh6Var2.i()) {
                        vh6Var4.d();
                        return;
                    }
                    return;
                } else {
                    vh6Var = vh6Var4;
                    if (unsafe2.getObjectVolatile(vh6Var4, j) != vh6Var3) {
                        break;
                    } else {
                        this = vh6Var2;
                    }
                }
            }
            this = vh6Var2;
        }
    }

    public final Object f() {
        return qx.a.getObjectVolatile(this, a);
    }

    public final vh6 g() {
        Object f = f();
        of9 of9Var = f instanceof of9 ? (of9) f : null;
        if (of9Var != null) {
            return of9Var.a;
        }
        f.getClass();
        return (vh6) f;
    }

    public final vh6 h() {
        vh6 d = d();
        if (d != null) {
            return d;
        }
        Unsafe unsafe = qx.a;
        long j = b;
        Object objectVolatile = unsafe.getObjectVolatile(this, j);
        while (true) {
            vh6 vh6Var = (vh6) objectVolatile;
            if (!vh6Var.i()) {
                return vh6Var;
            }
            objectVolatile = qx.a.getObjectVolatile(vh6Var, j);
        }
    }

    public boolean i() {
        return f() instanceof of9;
    }

    public String toString() {
        return new uh6(this, kb3.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", 1) + '@' + kb3.a(this);
    }
}
