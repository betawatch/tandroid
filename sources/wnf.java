// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class wnf {
    public static /* synthetic */ boolean a(Unsafe unsafe, xuf xufVar, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(xufVar, j, obj, obj2)) {
            if (unsafe.getObject(xufVar, j) != obj && unsafe.getObject(xufVar, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
