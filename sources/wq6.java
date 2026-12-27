// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class wq6 {
    public static final /* synthetic */ long a;
    public static final /* synthetic */ long b;
    public static final /* synthetic */ long c;
    private volatile /* synthetic */ Object _next$volatile = this;
    private volatile /* synthetic */ Object _prev$volatile = this;
    private volatile /* synthetic */ Object _removedRef$volatile;

    static {
        Unsafe unsafe = cz.a;
        a = unsafe.objectFieldOffset(wq6.class.getDeclaredField("_next$volatile"));
        b = unsafe.objectFieldOffset(wq6.class.getDeclaredField("_prev$volatile"));
        c = unsafe.objectFieldOffset(wq6.class.getDeclaredField("_removedRef$volatile"));
    }

    public final boolean c(wq6 wq6Var, int i) {
        wq6 wq6Var2;
        wq6 wq6Var3;
        while (true) {
            wq6 h = this.h();
            if (h instanceof ek6) {
                return (((ek6) h).d & i) == 0 && h.c(wq6Var, i);
            }
            Unsafe unsafe = cz.a;
            unsafe.putObjectVolatile(wq6Var, b, h);
            long j = a;
            unsafe.putObjectVolatile(wq6Var, j, this);
            while (true) {
                Unsafe unsafe2 = cz.a;
                wq6Var2 = this;
                wq6Var3 = wq6Var;
                if (unsafe2.compareAndSwapObject(h, a, wq6Var2, wq6Var3)) {
                    wq6Var3.e(wq6Var2);
                    return true;
                }
                if (unsafe2.getObjectVolatile(h, j) != wq6Var2) {
                    break;
                }
                this = wq6Var2;
                wq6Var = wq6Var3;
            }
            this = wq6Var2;
            wq6Var = wq6Var3;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x0029, code lost:
    
        return r8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final wq6 d() {
        wq6 wq6Var;
        Unsafe unsafe;
        loop0: while (true) {
            Unsafe unsafe2 = cz.a;
            long j = b;
            wq6 wq6Var2 = (wq6) unsafe2.getObjectVolatile(this, j);
            wq6 wq6Var3 = null;
            wq6 wq6Var4 = wq6Var2;
            while (wq6Var4 != null) {
                Unsafe unsafe3 = cz.a;
                long j2 = a;
                Object objectVolatile = unsafe3.getObjectVolatile(wq6Var4, j2);
                if (objectVolatile != this) {
                    wq6 wq6Var5 = wq6Var2;
                    wq6Var = this;
                    if (wq6Var.i()) {
                        return null;
                    }
                    if (!(objectVolatile instanceof qq9)) {
                        objectVolatile.getClass();
                        wq6Var3 = wq6Var4;
                        wq6Var4 = (wq6) objectVolatile;
                    } else if (wq6Var3 != null) {
                        wq6 wq6Var6 = ((qq9) objectVolatile).a;
                        do {
                            wq6 wq6Var7 = wq6Var4;
                            unsafe = cz.a;
                            boolean compareAndSwapObject = unsafe.compareAndSwapObject(wq6Var3, a, wq6Var7, wq6Var6);
                            wq6Var4 = wq6Var7;
                            if (compareAndSwapObject) {
                                this = wq6Var;
                                wq6Var4 = wq6Var3;
                                wq6Var2 = wq6Var5;
                                wq6Var3 = null;
                            }
                        } while (unsafe.getObjectVolatile(wq6Var3, j2) == wq6Var4);
                    } else {
                        if (wq6Var4 == null) {
                            mvd.f();
                            return null;
                        }
                        wq6Var4 = (wq6) unsafe3.getObjectVolatile(wq6Var4, j);
                    }
                    this = wq6Var;
                    wq6Var2 = wq6Var5;
                } else {
                    if (wq6Var2 == wq6Var4) {
                        break;
                    }
                    while (true) {
                        Unsafe unsafe4 = cz.a;
                        wq6 wq6Var8 = this;
                        boolean compareAndSwapObject2 = unsafe4.compareAndSwapObject(wq6Var8, b, wq6Var2, wq6Var4);
                        wq6 wq6Var9 = wq6Var2;
                        wq6Var = wq6Var8;
                        if (compareAndSwapObject2) {
                            break loop0;
                        }
                        if (unsafe4.getObjectVolatile(wq6Var, j) == wq6Var9) {
                            this = wq6Var;
                            wq6Var2 = wq6Var9;
                        }
                    }
                }
                this = wq6Var;
            }
            mvd.f();
            return null;
        }
    }

    public final void e(wq6 wq6Var) {
        wq6 wq6Var2;
        while (true) {
            Unsafe unsafe = cz.a;
            long j = b;
            wq6 wq6Var3 = (wq6) unsafe.getObjectVolatile(wq6Var, j);
            if (this.f() != wq6Var) {
                return;
            }
            while (true) {
                Unsafe unsafe2 = cz.a;
                wq6Var2 = this;
                wq6 wq6Var4 = wq6Var;
                if (unsafe2.compareAndSwapObject(wq6Var4, b, wq6Var3, wq6Var2)) {
                    if (wq6Var2.i()) {
                        wq6Var4.d();
                        return;
                    }
                    return;
                } else {
                    wq6Var = wq6Var4;
                    if (unsafe2.getObjectVolatile(wq6Var4, j) != wq6Var3) {
                        break;
                    } else {
                        this = wq6Var2;
                    }
                }
            }
            this = wq6Var2;
        }
    }

    public final Object f() {
        return cz.a.getObjectVolatile(this, a);
    }

    public final wq6 g() {
        Object f = f();
        qq9 qq9Var = f instanceof qq9 ? (qq9) f : null;
        if (qq9Var != null) {
            return qq9Var.a;
        }
        f.getClass();
        return (wq6) f;
    }

    public final wq6 h() {
        wq6 d = d();
        if (d != null) {
            return d;
        }
        Unsafe unsafe = cz.a;
        long j = b;
        Object objectVolatile = unsafe.getObjectVolatile(this, j);
        while (true) {
            wq6 wq6Var = (wq6) objectVolatile;
            if (!wq6Var.i()) {
                return wq6Var;
            }
            objectVolatile = cz.a.getObjectVolatile(wq6Var, j);
        }
    }

    public boolean i() {
        return f() instanceof qq9;
    }

    public String toString() {
        return new vq6(this, he3.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", 1) + '@' + he3.a(this);
    }
}
