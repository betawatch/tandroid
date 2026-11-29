// default package

import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class xf6 {
    public static final ky5 e;
    public static final /* synthetic */ long f;
    public static final /* synthetic */ long g;
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ long _state$volatile;
    public final int a;
    public final boolean b;
    public final int c;
    public final /* synthetic */ AtomicReferenceArray d;

    static {
        Unsafe unsafe = fy.a;
        f = unsafe.objectFieldOffset(xf6.class.getDeclaredField("_next$volatile"));
        g = unsafe.objectFieldOffset(xf6.class.getDeclaredField("_state$volatile"));
        e = new ky5("REMOVE_FROZEN", (byte) 1);
    }

    public xf6(int i, boolean z) {
        this.a = i;
        this.b = z;
        int i2 = i - 1;
        this.c = i2;
        this.d = new AtomicReferenceArray(i);
        if (i2 > 1073741823) {
            okb.g("Check failed.");
            throw null;
        }
        if ((i & i2) == 0) {
            return;
        }
        okb.g("Check failed.");
        throw null;
    }

    public final int a(Runnable runnable) {
        xf6 xf6Var = this;
        while (true) {
            Unsafe unsafe = fy.a;
            long j = g;
            long longVolatile = unsafe.getLongVolatile(xf6Var, j);
            if ((3458764513820540928L & longVolatile) != 0) {
                return (longVolatile & 2305843009213693952L) != 0 ? 2 : 1;
            }
            int i = (int) (1073741823 & longVolatile);
            int i2 = (int) ((1152921503533105152L & longVolatile) >> 30);
            int i3 = xf6Var.c;
            if (((i2 + 2) & i3) == (i & i3)) {
                return 1;
            }
            boolean z = xf6Var.b;
            AtomicReferenceArray atomicReferenceArray = xf6Var.d;
            if (z || atomicReferenceArray.get(i2 & i3) == null) {
                if (unsafe.compareAndSwapLong(xf6Var, g, longVolatile, ((-1152921503533105153L) & longVolatile) | (((i2 + 1) & 1073741823) << 30))) {
                    atomicReferenceArray.set(i3 & i2, runnable);
                    xf6 xf6Var2 = this;
                    while ((fy.a.getLongVolatile(xf6Var2, j) & 1152921504606846976L) != 0) {
                        xf6Var2 = xf6Var2.c();
                        AtomicReferenceArray atomicReferenceArray2 = xf6Var2.d;
                        int i4 = xf6Var2.c & i2;
                        Object obj = atomicReferenceArray2.get(i4);
                        if ((obj instanceof wf6) && ((wf6) obj).a == i2) {
                            atomicReferenceArray2.set(i4, runnable);
                        } else {
                            xf6Var2 = null;
                        }
                        if (xf6Var2 == null) {
                            return 0;
                        }
                    }
                    return 0;
                }
                xf6Var = this;
            } else {
                int i5 = xf6Var.a;
                if (i5 < 1024 || ((i2 - i) & 1073741823) > (i5 >> 1)) {
                    return 1;
                }
            }
        }
    }

    public final boolean b() {
        while (true) {
            long longVolatile = fy.a.getLongVolatile(this, g);
            if ((longVolatile & 2305843009213693952L) != 0) {
                return true;
            }
            if ((1152921504606846976L & longVolatile) != 0) {
                return false;
            }
            xf6 xf6Var = this;
            if (fy.a.compareAndSwapLong(xf6Var, g, longVolatile, longVolatile | 2305843009213693952L)) {
                return true;
            }
            this = xf6Var;
        }
    }

    public final xf6 c() {
        long j;
        Unsafe unsafe;
        while (true) {
            Unsafe unsafe2 = fy.a;
            long j2 = g;
            long longVolatile = unsafe2.getLongVolatile(this, j2);
            if ((longVolatile & 1152921504606846976L) != 0) {
                j = longVolatile;
                break;
            }
            j = 1152921504606846976L | longVolatile;
            if (unsafe2.compareAndSwapLong(this, j2, longVolatile, j)) {
                break;
            }
        }
        while (true) {
            Unsafe unsafe3 = fy.a;
            long j3 = f;
            xf6 xf6Var = (xf6) unsafe3.getObjectVolatile(this, j3);
            if (xf6Var != null) {
                return xf6Var;
            }
            xf6 xf6Var2 = new xf6(this.a << 1, this.b);
            int i = (int) (1073741823 & j);
            int i2 = (int) ((1152921503533105152L & j) >> 30);
            while (true) {
                int i3 = this.c;
                int i4 = i & i3;
                if (i4 == (i3 & i2)) {
                    break;
                }
                Object obj = this.d.get(i4);
                if (obj == null) {
                    obj = new wf6(i);
                }
                xf6Var2.d.set(xf6Var2.c & i, obj);
                i++;
            }
            fy.a.putLongVolatile(xf6Var2, g, j & (-1152921504606846977L));
            do {
                unsafe = fy.a;
                if (!unsafe.compareAndSwapObject(this, f, (Object) null, xf6Var2)) {
                }
            } while (unsafe.getObjectVolatile(this, j3) == null);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0043, code lost:
    
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d() {
        xf6 xf6Var = this;
        while (true) {
            Unsafe unsafe = fy.a;
            long j = g;
            long longVolatile = unsafe.getLongVolatile(xf6Var, j);
            if ((longVolatile & 1152921504606846976L) == 0) {
                int i = (int) (longVolatile & 1073741823);
                int i2 = xf6Var.c;
                int i3 = ((int) ((1152921503533105152L & longVolatile) >> 30)) & i2;
                int i4 = i2 & i;
                if (i3 == i4) {
                    break;
                }
                AtomicReferenceArray atomicReferenceArray = xf6Var.d;
                Object obj = atomicReferenceArray.get(i4);
                boolean z = xf6Var.b;
                if (obj == null) {
                    if (z) {
                        break;
                    }
                } else {
                    if (obj instanceof wf6) {
                        break;
                    }
                    long j2 = (i + 1) & 1073741823;
                    if (unsafe.compareAndSwapLong(xf6Var, j, longVolatile, (longVolatile & (-1073741824)) | j2)) {
                        atomicReferenceArray.set(i4, null);
                        return obj;
                    }
                    xf6Var = this;
                    if (z) {
                        while (true) {
                            Unsafe unsafe2 = fy.a;
                            long j3 = g;
                            long longVolatile2 = unsafe2.getLongVolatile(xf6Var, j3);
                            int i5 = (int) (longVolatile2 & 1073741823);
                            if ((longVolatile2 & 1152921504606846976L) != 0) {
                                xf6Var = xf6Var.c();
                            } else {
                                if (unsafe2.compareAndSwapLong(xf6Var, j3, longVolatile2, (longVolatile2 & (-1073741824)) | j2)) {
                                    xf6Var.d.set(i5 & xf6Var.c, null);
                                    xf6Var = null;
                                } else {
                                    continue;
                                }
                            }
                            if (xf6Var == null) {
                                return obj;
                            }
                        }
                    }
                }
            } else {
                return e;
            }
        }
    }
}
