// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public abstract class wh6 {
    public static final /* synthetic */ long a;
    public static final /* synthetic */ long b;
    public static final /* synthetic */ long c;
    private volatile /* synthetic */ Object _next$volatile = this;
    private volatile /* synthetic */ Object _prev$volatile = this;
    private volatile /* synthetic */ Object _removedRef$volatile;

    static {
        Unsafe unsafe = qx.a;
        a = unsafe.objectFieldOffset(wh6.class.getDeclaredField("_next$volatile"));
        b = unsafe.objectFieldOffset(wh6.class.getDeclaredField("_prev$volatile"));
        c = unsafe.objectFieldOffset(wh6.class.getDeclaredField("_removedRef$volatile"));
    }

    public final boolean c(wh6 wh6Var, int i) {
        wh6 wh6Var2;
        wh6 wh6Var3;
        while (true) {
            wh6 h = this.h();
            if (h instanceof eb6) {
                return (((eb6) h).d & i) == 0 && h.c(wh6Var, i);
            }
            Unsafe unsafe = qx.a;
            unsafe.putObjectVolatile(wh6Var, b, h);
            long j = a;
            unsafe.putObjectVolatile(wh6Var, j, this);
            while (true) {
                Unsafe unsafe2 = qx.a;
                wh6Var2 = this;
                wh6Var3 = wh6Var;
                if (unsafe2.compareAndSwapObject(h, a, wh6Var2, wh6Var3)) {
                    wh6Var3.e(wh6Var2);
                    return true;
                }
                if (unsafe2.getObjectVolatile(h, j) != wh6Var2) {
                    break;
                }
                this = wh6Var2;
                wh6Var = wh6Var3;
            }
            this = wh6Var2;
            wh6Var = wh6Var3;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x0029, code lost:
    
        return r8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final wh6 d() {
        wh6 wh6Var;
        Unsafe unsafe;
        loop0: while (true) {
            Unsafe unsafe2 = qx.a;
            long j = b;
            wh6 wh6Var2 = (wh6) unsafe2.getObjectVolatile(this, j);
            wh6 wh6Var3 = null;
            wh6 wh6Var4 = wh6Var2;
            while (wh6Var4 != null) {
                Unsafe unsafe3 = qx.a;
                long j2 = a;
                Object objectVolatile = unsafe3.getObjectVolatile(wh6Var4, j2);
                if (objectVolatile != this) {
                    wh6 wh6Var5 = wh6Var2;
                    wh6Var = this;
                    if (wh6Var.i()) {
                        return null;
                    }
                    if (!(objectVolatile instanceof pf9)) {
                        objectVolatile.getClass();
                        wh6Var3 = wh6Var4;
                        wh6Var4 = (wh6) objectVolatile;
                    } else if (wh6Var3 != null) {
                        wh6 wh6Var6 = ((pf9) objectVolatile).a;
                        do {
                            wh6 wh6Var7 = wh6Var4;
                            unsafe = qx.a;
                            boolean compareAndSwapObject = unsafe.compareAndSwapObject(wh6Var3, a, wh6Var7, wh6Var6);
                            wh6Var4 = wh6Var7;
                            if (compareAndSwapObject) {
                                this = wh6Var;
                                wh6Var4 = wh6Var3;
                                wh6Var2 = wh6Var5;
                                wh6Var3 = null;
                            }
                        } while (unsafe.getObjectVolatile(wh6Var3, j2) == wh6Var4);
                    } else {
                        if (wh6Var4 == null) {
                            rkc.c();
                            return null;
                        }
                        wh6Var4 = (wh6) unsafe3.getObjectVolatile(wh6Var4, j);
                    }
                    this = wh6Var;
                    wh6Var2 = wh6Var5;
                } else {
                    if (wh6Var2 == wh6Var4) {
                        break;
                    }
                    while (true) {
                        Unsafe unsafe4 = qx.a;
                        wh6 wh6Var8 = this;
                        boolean compareAndSwapObject2 = unsafe4.compareAndSwapObject(wh6Var8, b, wh6Var2, wh6Var4);
                        wh6 wh6Var9 = wh6Var2;
                        wh6Var = wh6Var8;
                        if (compareAndSwapObject2) {
                            break loop0;
                        }
                        if (unsafe4.getObjectVolatile(wh6Var, j) == wh6Var9) {
                            this = wh6Var;
                            wh6Var2 = wh6Var9;
                        }
                    }
                }
                this = wh6Var;
            }
            rkc.c();
            return null;
        }
    }

    public final void e(wh6 wh6Var) {
        wh6 wh6Var2;
        while (true) {
            Unsafe unsafe = qx.a;
            long j = b;
            wh6 wh6Var3 = (wh6) unsafe.getObjectVolatile(wh6Var, j);
            if (this.f() != wh6Var) {
                return;
            }
            while (true) {
                Unsafe unsafe2 = qx.a;
                wh6Var2 = this;
                wh6 wh6Var4 = wh6Var;
                if (unsafe2.compareAndSwapObject(wh6Var4, b, wh6Var3, wh6Var2)) {
                    if (wh6Var2.i()) {
                        wh6Var4.d();
                        return;
                    }
                    return;
                } else {
                    wh6Var = wh6Var4;
                    if (unsafe2.getObjectVolatile(wh6Var4, j) != wh6Var3) {
                        break;
                    } else {
                        this = wh6Var2;
                    }
                }
            }
            this = wh6Var2;
        }
    }

    public final Object f() {
        return qx.a.getObjectVolatile(this, a);
    }

    public final wh6 g() {
        Object f = f();
        pf9 pf9Var = f instanceof pf9 ? (pf9) f : null;
        if (pf9Var != null) {
            return pf9Var.a;
        }
        f.getClass();
        return (wh6) f;
    }

    public final wh6 h() {
        wh6 d = d();
        if (d != null) {
            return d;
        }
        Unsafe unsafe = qx.a;
        long j = b;
        Object objectVolatile = unsafe.getObjectVolatile(this, j);
        while (true) {
            wh6 wh6Var = (wh6) objectVolatile;
            if (!wh6Var.i()) {
                return wh6Var;
            }
            objectVolatile = qx.a.getObjectVolatile(wh6Var, j);
        }
    }

    public boolean i() {
        return f() instanceof pf9;
    }

    public String toString() {
        return new vh6(this, kb3.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", 1) + '@' + kb3.a(this);
    }
}
